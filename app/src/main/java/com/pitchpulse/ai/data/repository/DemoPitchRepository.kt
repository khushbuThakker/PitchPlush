package com.pitchpulse.ai.data.repository

import com.pitchpulse.ai.domain.model.PitchBrief
import com.pitchpulse.ai.domain.model.PitchStatus
import com.pitchpulse.ai.domain.model.ValidationReport
import com.pitchpulse.ai.domain.repository.PitchRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import java.util.concurrent.atomic.AtomicInteger
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DemoPitchRepository @Inject constructor() : PitchRepository {

    private val idCounter = AtomicInteger(1)
    private val store = MutableStateFlow<Map<String, PitchBrief>>(initialDemoApprovedBriefs())

    override suspend fun submitPitch(pitch: String, targetCustomer: String): Result<PitchBrief> {
        val id = "demo-${idCounter.getAndIncrement()}"
        val brief = PitchBrief(
            id = id,
            pitch = pitch,
            targetCustomer = targetCustomer,
            status = PitchStatus.SUBMITTED,
            createdAtMillis = System.currentTimeMillis(),
        )
        store.update { it + (id to brief) }
        return Result.success(brief)
    }

    override suspend fun analyzePitch(
        pitchId: String,
        pitch: String,
        targetCustomer: String,
    ): Result<ValidationReport> {
        updateBrief(pitchId) { it.copy(status = PitchStatus.ANALYZING) }
        delay(1_100L)
        return Result.success(buildDemoReport(pitch, targetCustomer))
    }

    override suspend fun saveAnalysis(pitchId: String, report: ValidationReport): Result<Unit> {
        updateBrief(pitchId) { current ->
            current.copy(
                problem = report.problemStatement,
                solution = report.proposedSolution,
                targetCustomer = report.targetCustomerSummary,
                assumptions = report.keyAssumptions,
                biggestRisk = report.biggestRisk,
                competitorSummary = report.marketHypotheses,
                interviewQuestions = report.interviewQuestions,
                status = PitchStatus.COMPLETED,
            )
        }
        return Result.success(Unit)
    }

    override suspend fun markFailed(pitchId: String, reason: String): Result<Unit> {
        updateBrief(pitchId) { it.copy(status = PitchStatus.FAILED) }
        return Result.success(Unit)
    }

    override suspend fun getPitchById(pitchId: String): Result<PitchBrief> {
        val brief = store.value[pitchId]
            ?: return Result.failure(NoSuchElementException("Demo brief $pitchId not found."))
        return Result.success(brief)
    }

    override fun observePitch(pitchId: String): Flow<PitchBrief?> =
        store.map { it[pitchId] }

    override fun observeApprovedBriefs(): Flow<List<PitchBrief>> =
        store.map { map ->
            map.values
                .filter { it.approved || it.status == PitchStatus.APPROVED }
                .sortedByDescending { it.createdAtMillis }
        }

    override suspend fun approveBrief(pitchId: String, editedQuestions: List<String>): Result<Unit> {
        updateBrief(pitchId) { current ->
            current.copy(
                interviewQuestions = editedQuestions,
                approved = true,
                status = PitchStatus.APPROVED,
            )
        }
        return Result.success(Unit)
    }

    private fun updateBrief(pitchId: String, transform: (PitchBrief) -> PitchBrief) {
        store.update { map ->
            val existing = map[pitchId] ?: return@update map
            map + (pitchId to transform(existing))
        }
    }

    private fun buildDemoReport(pitch: String, targetCustomer: String): ValidationReport {
        val lower = pitch.lowercase()
        return when {
            "study" in lower || "student" in lower -> ValidationReport(
                problemStatement = "College students spend hours re-reading dense lecture slides without knowing which concepts they actually fail to recall until exam week.",
                proposedSolution = "An AI study companion that turns uploaded syllabi and lecture decks into adaptive practice quizzes and spaced-repetition flashcards.",
                targetCustomerSummary = "$targetCustomer who juggle 4-5 courses and rely on last-minute cramming or generic flashcard decks.",
                keyAssumptions = listOf(
                    "Students have digital lecture slides or PDFs available at least 1 week before exams.",
                    "Generated quiz questions match the depth and style of professor-written exams.",
                    "Students will return 3+ times per week rather than only the night before a midterm.",
                    "Free university tools or Quizlet do not already solve this workflow adequately.",
                ),
                biggestRisk = "Episodic usage & low retention: if students only open the app 48 hours before midterms, acquisition costs may outweigh subscription retention.",
                marketHypotheses = "Students currently combine static Quizlet decks, Anki, Notion notes, and general-purpose chatbots. These require manual prompt crafting and lack syllabus-aware pacing.",
                interviewQuestions = listOf(
                    "Walk me through how you prepared for your most recent midterm or quiz—what did you do day by day?",
                    "Which study tools or apps did you open in the past 7 days, and where did you get stuck?",
                    "Tell me about the last time you felt surprised by a question on an exam. How had you studied that topic?",
                    "How much time did you spend creating flashcards or practice questions this semester?",
                    "Have you ever tried an AI study tool and stopped using it? What happened?",
                ),
            )

            "inventory" in lower || "retail" in lower -> ValidationReport(
                problemStatement = "Independent neighborhood retailers lose revenue to stockouts of fast-moving items and over-ordering slow-moving perishables because manual counts take hours.",
                proposedSolution = "A mobile-first inventory co-pilot that connects to Square or Shopify POS to forecast weekly SKU demand and send one-tap reorder alerts.",
                targetCustomerSummary = "$targetCustomer operating 1-3 locations who manage hundreds of SKUs with spreadsheets or gut feel.",
                keyAssumptions = listOf(
                    "Retailers maintain clean enough POS SKU data to generate reliable 14-day forecasts.",
                    "Store owners trust automated reorder suggestions without recounting shelves.",
                    "SMS or mobile push alerts fit daily store routines better than a desktop dashboard.",
                    "Reducing stockouts and spoilage saves enough margin to justify a monthly tool.",
                ),
                biggestRisk = "Dirty POS data & onboarding friction: if generic categories like 'Misc Produce' distort early forecasts, owners will lose trust within 14 days.",
                marketHypotheses = "Many micro-retailers rely on spreadsheets, pen-and-paper clipboards, or basic POS low-stock alerts, while mid-market ERP tools feel too complex and expensive.",
                interviewQuestions = listOf(
                    "Walk me through the last time you ran out of a top-selling item or had to throw away expired stock.",
                    "How did you decide how much to order from your suppliers last week?",
                    "What spreadsheets, clipboards, or POS reports are you currently using to track inventory?",
                    "How many hours did you personally spend counting shelves or placing vendor orders in the past 7 days?",
                    "Have you ever tried an inventory management app before? If so, why did you stop using it?",
                ),
            )

            "dairy" in lower || "farm" in lower -> ValidationReport(
                problemStatement = "Small dairy farms and local cooperatives lose milk batches to temperature excursions and manual paper handoff logs between barns, tankers, and creameries.",
                proposedSolution = "A lightweight mobile batch-tracking app that logs milk collection volumes, chill temperatures, and quality checks with instant handoff alerts.",
                targetCustomerSummary = "$targetCustomer managing daily pickup routes and regional cold-chain compliance.",
                keyAssumptions = listOf(
                    "Farmhands and drivers have reliable smartphone access in barns and rural pickup zones.",
                    "Offline-first logging is essential when cellular connectivity drops.",
                    "Cooperatives will standardize on one shared tracking workflow across member farms.",
                    "Digital batch logs reduce rejected loads enough to justify onboarding effort.",
                ),
                biggestRisk = "Field adoption in low-connectivity environments: if logging takes longer than a clipboard or fails offline, drivers will revert to paper.",
                marketHypotheses = "Local dairy co-ops typically rely on paper clipboards, WhatsApp photos of temperature gauges, and manual spreadsheets, while enterprise AgTech suites target industrial processors.",
                interviewQuestions = listOf(
                    "Tell me about the last time a milk batch was delayed, flagged, or rejected during handoff. What happened?",
                    "How do drivers and farm staff currently record chill temperatures and batch volumes each morning?",
                    "What happens when someone forgets to log a handoff or cellular service drops on a route?",
                    "How much time does your co-op spend reconciling paper logs or spreadsheets at the end of the week?",
                    "Have you tested any digital farm or route-tracking software in the past? What worked or failed?",
                ),
            )

            else -> ValidationReport(
                problemStatement = "Early adopters in $targetCustomer currently rely on fragmented manual workarounds to solve the core workflow described in your pitch.",
                proposedSolution = "A focused mobile workflow built around: $pitch",
                targetCustomerSummary = "$targetCustomer experiencing frequent, measurable friction in their existing weekly process.",
                keyAssumptions = listOf(
                    "The target customer experiences this problem frequently enough to seek a dedicated tool.",
                    "Current spreadsheets or manual workarounds create measurable time or revenue loss.",
                    "Users can adopt the solution without heavy data migration or team retraining.",
                    "The primary buyer is also the daily user—or has a clear budget owner.",
                ),
                biggestRisk = "Low urgency vs. status quo: if customers already tolerate their current workaround, switching friction may stall early adoption.",
                marketHypotheses = "Preliminary alternatives likely include spreadsheets, email/chat threads, or generic horizontal tools adapted manually for this niche.",
                interviewQuestions = listOf(
                    "Walk me through the last time you encountered this problem—what triggered it and what did you do?",
                    "What tools, spreadsheets, or manual workarounds are you currently using to handle this?",
                    "How much time or money did this workflow cost you in the past 2 weeks?",
                    "What is the most frustrating step in how you handle this today?",
                    "Have you ever tried another product or service to fix this? Why did you keep or drop it?",
                ),
            )
        }
    }

    private fun initialDemoApprovedBriefs(): Map<String, PitchBrief> {
        val now = System.currentTimeMillis()
        val studyReport = buildDemoReport("AI study companion", "College students")
        val retailReport = buildDemoReport("inventory co-pilot", "Independent neighborhood retailers")
        val studyBrief = PitchBrief(
            id = "demo-approved-1",
            pitch = "An AI study companion that turns lecture slides into adaptive quizzes and spaced-repetition flashcards.",
            targetCustomer = studyReport.targetCustomerSummary,
            status = PitchStatus.APPROVED,
            problem = studyReport.problemStatement,
            solution = studyReport.proposedSolution,
            assumptions = studyReport.keyAssumptions,
            biggestRisk = studyReport.biggestRisk,
            competitorSummary = studyReport.marketHypotheses,
            interviewQuestions = studyReport.interviewQuestions,
            approved = true,
            createdAtMillis = now - 86_400_000L,
        )
        val retailBrief = PitchBrief(
            id = "demo-approved-2",
            pitch = "Mobile-first inventory co-pilot that connects to POS to forecast weekly SKU demand and reorder alerts.",
            targetCustomer = retailReport.targetCustomerSummary,
            status = PitchStatus.APPROVED,
            problem = retailReport.problemStatement,
            solution = retailReport.proposedSolution,
            assumptions = retailReport.keyAssumptions,
            biggestRisk = retailReport.biggestRisk,
            competitorSummary = retailReport.marketHypotheses,
            interviewQuestions = retailReport.interviewQuestions,
            approved = true,
            createdAtMillis = now - 172_800_000L,
        )
        return mapOf(
            studyBrief.id to studyBrief,
            retailBrief.id to retailBrief,
        )
    }
}
