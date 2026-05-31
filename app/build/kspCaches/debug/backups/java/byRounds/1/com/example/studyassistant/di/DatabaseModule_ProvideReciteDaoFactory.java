package com.example.studyassistant.di;

import com.example.studyassistant.data.local.dao.ReciteDao;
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
public final class DatabaseModule_ProvideReciteDaoFactory implements Factory<ReciteDao> {
  private final Provider<AppDatabase> databaseProvider;

  public DatabaseModule_ProvideReciteDaoFactory(Provider<AppDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public ReciteDao get() {
    return provideReciteDao(databaseProvider.get());
  }

  public static DatabaseModule_ProvideReciteDaoFactory create(
      Provider<AppDatabase> databaseProvider) {
    return new DatabaseModule_ProvideReciteDaoFactory(databaseProvider);
  }

  public static ReciteDao provideReciteDao(AppDatabase database) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideReciteDao(database));
  }
}
