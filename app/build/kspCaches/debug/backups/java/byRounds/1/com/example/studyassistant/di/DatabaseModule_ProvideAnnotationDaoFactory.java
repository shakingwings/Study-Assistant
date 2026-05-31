package com.example.studyassistant.di;

import com.example.studyassistant.data.local.dao.AnnotationDao;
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
public final class DatabaseModule_ProvideAnnotationDaoFactory implements Factory<AnnotationDao> {
  private final Provider<AppDatabase> databaseProvider;

  public DatabaseModule_ProvideAnnotationDaoFactory(Provider<AppDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public AnnotationDao get() {
    return provideAnnotationDao(databaseProvider.get());
  }

  public static DatabaseModule_ProvideAnnotationDaoFactory create(
      Provider<AppDatabase> databaseProvider) {
    return new DatabaseModule_ProvideAnnotationDaoFactory(databaseProvider);
  }

  public static AnnotationDao provideAnnotationDao(AppDatabase database) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideAnnotationDao(database));
  }
}
