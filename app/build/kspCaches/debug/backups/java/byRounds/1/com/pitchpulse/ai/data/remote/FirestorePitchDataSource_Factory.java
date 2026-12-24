package com.pitchpulse.ai.data.remote;

import com.google.firebase.firestore.FirebaseFirestore;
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
public final class FirestorePitchDataSource_Factory implements Factory<FirestorePitchDataSource> {
  private final Provider<FirebaseFirestore> firestoreProvider;

  public FirestorePitchDataSource_Factory(Provider<FirebaseFirestore> firestoreProvider) {
    this.firestoreProvider = firestoreProvider;
  }

  @Override
  public FirestorePitchDataSource get() {
    return newInstance(firestoreProvider.get());
  }

  public static FirestorePitchDataSource_Factory create(
      Provider<FirebaseFirestore> firestoreProvider) {
    return new FirestorePitchDataSource_Factory(firestoreProvider);
  }

  public static FirestorePitchDataSource newInstance(FirebaseFirestore firestore) {
    return new FirestorePitchDataSource(firestore);
  }
}
