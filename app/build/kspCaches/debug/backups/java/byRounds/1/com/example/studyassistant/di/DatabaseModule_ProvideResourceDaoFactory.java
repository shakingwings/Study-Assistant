package com.example.studyassistant.di;

import com.example.studyassistant.data.local.dao.ResourceDao;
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
public final class DatabaseModule_ProvideResourceDaoFactory implements Factory<ResourceDao> {
  private final Provider<AppDatabase> databaseProvider;

  public DatabaseModule_ProvideResourceDaoFactory(Provider<AppDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public ResourceDao get() {
    return provideResourceDao(databaseProvider.get());
  }

  public static DatabaseModule_ProvideResourceDaoFactory create(
      Provider<AppDatabase> databaseProvider) {
    return new DatabaseModule_ProvideResourceDaoFactory(databaseProvider);
  }

  public static ResourceDao provideResourceDao(AppDatabase database) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideResourceDao(database));
  }
}
