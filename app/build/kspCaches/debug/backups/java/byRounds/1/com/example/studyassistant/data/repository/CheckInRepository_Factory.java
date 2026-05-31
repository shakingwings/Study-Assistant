package com.example.studyassistant.data.repository;

import com.example.studyassistant.data.local.dao.CheckInDao;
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
public final class CheckInRepository_Factory implements Factory<CheckInRepository> {
  private final Provider<CheckInDao> checkInDaoProvider;

  public CheckInRepository_Factory(Provider<CheckInDao> checkInDaoProvider) {
    this.checkInDaoProvider = checkInDaoProvider;
  }

  @Override
  public CheckInRepository get() {
    return newInstance(checkInDaoProvider.get());
  }

  public static CheckInRepository_Factory create(Provider<CheckInDao> checkInDaoProvider) {
    return new CheckInRepository_Factory(checkInDaoProvider);
  }

  public static CheckInRepository newInstance(CheckInDao checkInDao) {
    return new CheckInRepository(checkInDao);
  }
}
