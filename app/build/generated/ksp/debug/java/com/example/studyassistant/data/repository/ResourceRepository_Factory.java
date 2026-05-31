package com.example.studyassistant.data.repository;

import android.content.Context;
import com.example.studyassistant.data.local.dao.ResourceDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class ResourceRepository_Factory implements Factory<ResourceRepository> {
  private final Provider<ResourceDao> resourceDaoProvider;

  private final Provider<Context> contextProvider;

  public ResourceRepository_Factory(Provider<ResourceDao> resourceDaoProvider,
      Provider<Context> contextProvider) {
    this.resourceDaoProvider = resourceDaoProvider;
    this.contextProvider = contextProvider;
  }

  @Override
  public ResourceRepository get() {
    return newInstance(resourceDaoProvider.get(), contextProvider.get());
  }

  public static ResourceRepository_Factory create(Provider<ResourceDao> resourceDaoProvider,
      Provider<Context> contextProvider) {
    return new ResourceRepository_Factory(resourceDaoProvider, contextProvider);
  }

  public static ResourceRepository newInstance(ResourceDao resourceDao, Context context) {
    return new ResourceRepository(resourceDao, context);
  }
}
