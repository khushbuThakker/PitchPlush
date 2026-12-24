package com.pitchpulse.ai.data.repository;

import com.pitchpulse.ai.util.DemoModeConfig;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata("javax.inject.Singleton")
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
public final class SwitchingPitchRepository_Factory implements Factory<SwitchingPitchRepository> {
  private final Provider<LivePitchRepository> liveRepositoryProvider;

  private final Provider<DemoPitchRepository> demoRepositoryProvider;

  private final Provider<DemoModeConfig> demoModeConfigProvider;

  public SwitchingPitchRepository_Factory(Provider<LivePitchRepository> liveRepositoryProvider,
      Provider<DemoPitchRepository> demoRepositoryProvider,
      Provider<DemoModeConfig> demoModeConfigProvider) {
    this.liveRepositoryProvider = liveRepositoryProvider;
    this.demoRepositoryProvider = demoRepositoryProvider;
    this.demoModeConfigProvider = demoModeConfigProvider;
  }

  @Override
  public SwitchingPitchRepository get() {
    return newInstance(liveRepositoryProvider.get(), demoRepositoryProvider.get(), demoModeConfigProvider.get());
  }

  public static SwitchingPitchRepository_Factory create(
      Provider<LivePitchRepository> liveRepositoryProvider,
      Provider<DemoPitchRepository> demoRepositoryProvider,
      Provider<DemoModeConfig> demoModeConfigProvider) {
    return new SwitchingPitchRepository_Factory(liveRepositoryProvider, demoRepositoryProvider, demoModeConfigProvider);
  }

  public static SwitchingPitchRepository newInstance(LivePitchRepository liveRepository,
      DemoPitchRepository demoRepository, DemoModeConfig demoModeConfig) {
    return new SwitchingPitchRepository(liveRepository, demoRepository, demoModeConfig);
  }
}
