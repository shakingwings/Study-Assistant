package com.example.studyassistant.di;

import com.example.studyassistant.data.local.dao.MistakeDao;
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
public final class DatabaseModule_ProvideMistakeDaoFactory implements Factory<MistakeDao> {
  private final Provider<AppDatabase> databaseProvider;

  public DatabaseModule_ProvideMistakeDaoFactory(Provider<AppDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public MistakeDao get() {
    return provideMistakeDao(databaseProvider.get());
  }

  public static DatabaseModule_ProvideMistakeDaoFactory create(
      Provider<AppDatabase> databaseProvider) {
    return new DatabaseModule_ProvideMistakeDaoFactory(databaseProvider);
  }

  public static MistakeDao provideMistakeDao(AppDatabase database) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideMistakeDao(database));
  }
}
