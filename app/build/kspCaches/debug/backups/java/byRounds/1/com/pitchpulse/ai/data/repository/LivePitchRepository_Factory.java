package com.pitchpulse.ai.data.repository;

import com.pitchpulse.ai.data.remote.FirestorePitchDataSource;
import com.pitchpulse.ai.data.remote.GeminiDataSource;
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
public final class LivePitchRepository_Factory implements Factory<LivePitchRepository> {
  private final Provider<FirestorePitchDataSource> firestoreDataSourceProvider;

  private final Provider<GeminiDataSource> geminiDataSourceProvider;

  public LivePitchRepository_Factory(Provider<FirestorePitchDataSource> firestoreDataSourceProvider,
      Provider<GeminiDataSource> geminiDataSourceProvider) {
    this.firestoreDataSourceProvider = firestoreDataSourceProvider;
    this.geminiDataSourceProvider = geminiDataSourceProvider;
  }

  @Override
  public LivePitchRepository get() {
    return newInstance(firestoreDataSourceProvider.get(), geminiDataSourceProvider.get());
  }

  public static LivePitchRepository_Factory create(
      Provider<FirestorePitchDataSource> firestoreDataSourceProvider,
      Provider<GeminiDataSource> geminiDataSourceProvider) {
    return new LivePitchRepository_Factory(firestoreDataSourceProvider, geminiDataSourceProvider);
  }

  public static LivePitchRepository newInstance(FirestorePitchDataSource firestoreDataSource,
      GeminiDataSource geminiDataSource) {
    return new LivePitchRepository(firestoreDataSource, geminiDataSource);
  }
}
