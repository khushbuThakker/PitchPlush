package com.pitchpulse.ai.ui.screens.home;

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
public final class HomeViewModel_Factory implements Factory<HomeViewModel> {
  private final Provider<PitchRepository> pitchRepositoryProvider;

  private final Provider<DemoModeConfig> demoModeConfigProvider;

  public HomeViewModel_Factory(Provider<PitchRepository> pitchRepositoryProvider,
      Provider<DemoModeConfig> demoModeConfigProvider) {
    this.pitchRepositoryProvider = pitchRepositoryProvider;
    this.demoModeConfigProvider = demoModeConfigProvider;
  }

  @Override
  public HomeViewModel get() {
    return newInstance(pitchRepositoryProvider.get(), demoModeConfigProvider.get());
  }

  public static HomeViewModel_Factory create(Provider<PitchRepository> pitchRepositoryProvider,
      Provider<DemoModeConfig> demoModeConfigProvider) {
    return new HomeViewModel_Factory(pitchRepositoryProvider, demoModeConfigProvider);
  }

  public static HomeViewModel newInstance(PitchRepository pitchRepository,
      DemoModeConfig demoModeConfig) {
    return new HomeViewModel(pitchRepository, demoModeConfig);
  }
}
