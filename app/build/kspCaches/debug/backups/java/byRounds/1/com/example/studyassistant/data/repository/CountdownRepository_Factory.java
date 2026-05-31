package com.example.studyassistant.data.repository;

import com.example.studyassistant.data.local.dao.CountdownDao;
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
public final class CountdownRepository_Factory implements Factory<CountdownRepository> {
  private final Provider<CountdownDao> countdownDaoProvider;

  public CountdownRepository_Factory(Provider<CountdownDao> countdownDaoProvider) {
    this.countdownDaoProvider = countdownDaoProvider;
  }

  @Override
  public CountdownRepository get() {
    return newInstance(countdownDaoProvider.get());
  }

  public static CountdownRepository_Factory create(Provider<CountdownDao> countdownDaoProvider) {
    return new CountdownRepository_Factory(countdownDaoProvider);
  }

  public static CountdownRepository newInstance(CountdownDao countdownDao) {
    return new CountdownRepository(countdownDao);
  }
}
