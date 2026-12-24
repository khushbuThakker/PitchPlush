package com.pitchpulse.ai.ui.screens.analysis;

import androidx.lifecycle.SavedStateHandle;
import com.pitchpulse.ai.domain.repository.PitchRepository;
import com.pitchpulse.ai.util.DemoModeConfig;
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
public final class AnalysisViewModel_Factory implements Factory<AnalysisViewModel> {
  private final Provider<SavedStateHandle> savedStateHandleProvider;

  private final Provider<PitchRepository> pitchRepositoryProvider;

  private final Provider<DemoModeConfig> demoModeConfigProvider;

  public AnalysisViewModel_Factory(Provider<SavedStateHandle> savedStateHandleProvider,
      Provider<PitchRepository> pitchRepositoryProvider,
      Provider<DemoModeConfig> demoModeConfigProvider) {
    this.savedStateHandleProvider = savedStateHandleProvider;
    this.pitchRepositoryProvider = pitchRepositoryProvider;
    this.demoModeConfigProvider = demoModeConfigProvider;
  }

  @Override
  public AnalysisViewModel get() {
    return newInstance(savedStateHandleProvider.get(), pitchRepositoryProvider.get(), demoModeConfigProvider.get());
  }

  public static AnalysisViewModel_Factory create(
      Provider<SavedStateHandle> savedStateHandleProvider,
      Provider<PitchRepository> pitchRepositoryProvider,
      Provider<DemoModeConfig> demoModeConfigProvider) {
    return new AnalysisViewModel_Factory(savedStateHandleProvider, pitchRepositoryProvider, demoModeConfigProvider);
  }

  public static AnalysisViewModel newInstance(SavedStateHandle savedStateHandle,
      PitchRepository pitchRepository, DemoModeConfig demoModeConfig) {
    return new AnalysisViewModel(savedStateHandle, pitchRepository, demoModeConfig);
  }
}
