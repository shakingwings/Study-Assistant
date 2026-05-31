package com.example.studyassistant.ui.resource;

import com.example.studyassistant.data.repository.AnnotationRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
    "KotlinInternalInJava"
})
public final class AnnotationViewModel_Factory implements Factory<AnnotationViewModel> {
  private final Provider<AnnotationRepository> annotationRepositoryProvider;

  public AnnotationViewModel_Factory(Provider<AnnotationRepository> annotationRepositoryProvider) {
    this.annotationRepositoryProvider = annotationRepositoryProvider;
  }

  @Override
  public AnnotationViewModel get() {
    return newInstance(annotationRepositoryProvider.get());
  }

  public static AnnotationViewModel_Factory create(
      Provider<AnnotationRepository> annotationRepositoryProvider) {
    return new AnnotationViewModel_Factory(annotationRepositoryProvider);
  }

  public static AnnotationViewModel newInstance(AnnotationRepository annotationRepository) {
    return new AnnotationViewModel(annotationRepository);
  }
}
