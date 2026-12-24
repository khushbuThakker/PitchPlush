package com.pitchpulse.ai.data.remote;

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
public final class GeminiDataSource_Factory implements Factory<GeminiDataSource> {
  @Override
  public GeminiDataSource get() {
    return newInstance();
  }

  public static GeminiDataSource_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static GeminiDataSource newInstance() {
    return new GeminiDataSource();
  }

  private static final class InstanceHolder {
    static final GeminiDataSource_Factory INSTANCE = new GeminiDataSource_Factory();
  }
}
