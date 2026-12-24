package com.pitchpulse.ai.data.repository;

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
public final class DemoPitchRepository_Factory implements Factory<DemoPitchRepository> {
  @Override
  public DemoPitchRepository get() {
    return newInstance();
  }

  public static DemoPitchRepository_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static DemoPitchRepository newInstance() {
    return new DemoPitchRepository();
  }

  private static final class InstanceHolder {
    static final DemoPitchRepository_Factory INSTANCE = new DemoPitchRepository_Factory();
  }
}
