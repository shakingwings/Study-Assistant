package com.example.studyassistant.data.repository;

import com.example.studyassistant.data.local.dao.AnnotationDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
    "KotlinInternalInJava"
})
public final class AnnotationRepository_Factory implements Factory<AnnotationRepository> {
  private final Provider<AnnotationDao> annotationDaoProvider;

  public AnnotationRepository_Factory(Provider<AnnotationDao> annotationDaoProvider) {
    this.annotationDaoProvider = annotationDaoProvider;
  }

  @Override
  public AnnotationRepository get() {
    return newInstance(annotationDaoProvider.get());
  }

  public static AnnotationRepository_Factory create(Provider<AnnotationDao> annotationDaoProvider) {
    return new AnnotationRepository_Factory(annotationDaoProvider);
  }

  public static AnnotationRepository newInstance(AnnotationDao annotationDao) {
    return new AnnotationRepository(annotationDao);
  }
}
