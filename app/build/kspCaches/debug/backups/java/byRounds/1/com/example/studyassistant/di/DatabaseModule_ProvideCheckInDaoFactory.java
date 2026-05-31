package com.example.studyassistant.di;

import com.example.studyassistant.data.local.dao.CheckInDao;
import com.example.studyassistant.data.local.database.AppDatabase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class DatabaseModule_ProvideCheckInDaoFactory implements Factory<CheckInDao> {
  private final Provider<AppDatabase> databaseProvider;

  public DatabaseModule_ProvideCheckInDaoFactory(Provider<AppDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public CheckInDao get() {
    return provideCheckInDao(databaseProvider.get());
  }

  public static DatabaseModule_ProvideCheckInDaoFactory create(
      Provider<AppDatabase> databaseProvider) {
    return new DatabaseModule_ProvideCheckInDaoFactory(databaseProvider);
  }

  public static CheckInDao provideCheckInDao(AppDatabase database) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideCheckInDao(database));
  }
}
