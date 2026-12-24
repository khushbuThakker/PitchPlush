package com.pitchpulse.ai.ui.screens.approval;

import androidx.lifecycle.SavedStateHandle;
import com.pitchpulse.ai.domain.repository.PitchRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast",
    "deprecation",
    "nullness:initialization.field.uninitialized"
})
public final class ApprovalViewModel_Factory implements Factory<ApprovalViewModel> {
  private final Provider<SavedStateHandle> savedStateHandleProvider;

  private final Provider<PitchRepository> pitchRepositoryProvider;

  public ApprovalViewModel_Factory(Provider<SavedStateHandle> savedStateHandleProvider,
      Provider<PitchRepository> pitchRepositoryProvider) {
    this.savedStateHandleProvider = savedStateHandleProvider;
    this.pitchRepositoryProvider = pitchRepositoryProvider;
  }

  @Override
  public ApprovalViewModel get() {
    return newInstance(savedStateHandleProvider.get(), pitchRepositoryProvider.get());
  }

  public static ApprovalViewModel_Factory create(
      Provider<SavedStateHandle> savedStateHandleProvider,
      Provider<PitchRepository> pitchRepositoryProvider) {
    return new ApprovalViewModel_Factory(savedStateHandleProvider, pitchRepositoryProvider);
  }

  public static ApprovalViewModel newInstance(SavedStateHandle savedStateHandle,
      PitchRepository pitchRepository) {
    return new ApprovalViewModel(savedStateHandle, pitchRepository);
  }
}
