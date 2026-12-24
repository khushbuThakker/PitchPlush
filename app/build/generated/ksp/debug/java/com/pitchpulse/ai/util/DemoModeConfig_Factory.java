package com.pitchpulse.ai.util;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class DemoModeConfig_Factory implements Factory<DemoModeConfig> {
  @Override
  public DemoModeConfig get() {
    return newInstance();
  }

  public static DemoModeConfig_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static DemoModeConfig newInstance() {
    return new DemoModeConfig();
  }

  private static final class InstanceHolder {
    static final DemoModeConfig_Factory INSTANCE = new DemoModeConfig_Factory();
  }
}
