package com.pitchpulse.ai.ui.screens.approved;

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
public final class ApprovedProjectsViewModel_Factory implements Factory<ApprovedProjectsViewModel> {
  private final Provider<PitchRepository> pitchRepositoryProvider;

  private final Provider<DemoModeConfig> demoModeConfigProvider;

  public ApprovedProjectsViewModel_Factory(Provider<PitchRepository> pitchRepositoryProvider,
      Provider<DemoModeConfig> demoModeConfigProvider) {
    this.pitchRepositoryProvider = pitchRepositoryProvider;
    this.demoModeConfigProvider = demoModeConfigProvider;
  }

  @Override
  public ApprovedProjectsViewModel get() {
    return newInstance(pitchRepositoryProvider.get(), demoModeConfigProvider.get());
  }

  public static ApprovedProjectsViewModel_Factory create(
      Provider<PitchRepository> pitchRepositoryProvider,
      Provider<DemoModeConfig> demoModeConfigProvider) {
    return new ApprovedProjectsViewModel_Factory(pitchRepositoryProvider, demoModeConfigProvider);
  }

  public static ApprovedProjectsViewModel newInstance(PitchRepository pitchRepository,
      DemoModeConfig demoModeConfig) {
    return new ApprovedProjectsViewModel(pitchRepository, demoModeConfig);
  }
}
