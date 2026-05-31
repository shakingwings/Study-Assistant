package com.example.studyassistant.data.repository;

import com.example.studyassistant.data.local.dao.MistakeDao;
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
public final class MistakeRepository_Factory implements Factory<MistakeRepository> {
  private final Provider<MistakeDao> mistakeDaoProvider;

  public MistakeRepository_Factory(Provider<MistakeDao> mistakeDaoProvider) {
    this.mistakeDaoProvider = mistakeDaoProvider;
  }

  @Override
  public MistakeRepository get() {
    return newInstance(mistakeDaoProvider.get());
  }

  public static MistakeRepository_Factory create(Provider<MistakeDao> mistakeDaoProvider) {
    return new MistakeRepository_Factory(mistakeDaoProvider);
  }

  public static MistakeRepository newInstance(MistakeDao mistakeDao) {
    return new MistakeRepository(mistakeDao);
  }
}
