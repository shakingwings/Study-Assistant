package com.example.studyassistant.data.repository;

import com.example.studyassistant.data.local.dao.ReciteDao;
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
public final class ReciteRepository_Factory implements Factory<ReciteRepository> {
  private final Provider<ReciteDao> reciteDaoProvider;

  public ReciteRepository_Factory(Provider<ReciteDao> reciteDaoProvider) {
    this.reciteDaoProvider = reciteDaoProvider;
  }

  @Override
  public ReciteRepository get() {
    return newInstance(reciteDaoProvider.get());
  }

  public static ReciteRepository_Factory create(Provider<ReciteDao> reciteDaoProvider) {
    return new ReciteRepository_Factory(reciteDaoProvider);
  }

  public static ReciteRepository newInstance(ReciteDao reciteDao) {
    return new ReciteRepository(reciteDao);
  }
}
