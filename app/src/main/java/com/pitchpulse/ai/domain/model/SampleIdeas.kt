package com.pitchpulse.ai.domain.model

data class SampleIdea(
    val label: String,
    val pitch: String,
    val targetCustomer: String,
)

object SampleIdeas {
    val all: List<SampleIdea> = listOf(
        SampleIdea(
            label = "AI study buddy for college students",
            pitch = "An AI study buddy that converts lecture slides and syllabi into adaptive practice quizzes and spaced-repetition flashcards before midterms.",
            targetCustomer = "Undergraduate STEM students preparing for weekly quizzes and exams",
        ),
        SampleIdea(
            label = "Smart inventory management for small retailers",
            pitch = "A mobile-first inventory co-pilot that connects to Square or Shopify POS to forecast weekly SKU demand and send one-tap reorder alerts.",
            targetCustomer = "Independent neighborhood grocers and boutique retailers with 1-3 locations",
        ),
        SampleIdea(
            label = "Dairy supply chain tracking for local farms",
            pitch = "A lightweight batch-tracking and cold-chain alert app for small dairy cooperatives to log milk collection, chill temperatures, and creamery handoffs.",
            targetCustomer = "Small and mid-sized local dairy farms and regional milk cooperatives",
        ),
    )
}
