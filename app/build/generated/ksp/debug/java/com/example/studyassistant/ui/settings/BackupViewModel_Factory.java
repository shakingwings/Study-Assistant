package com.example.studyassistant.ui.settings;

import android.content.Context;
import com.example.studyassistant.data.local.database.AppDatabase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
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
public final class BackupViewModel_Factory implements Factory<BackupViewModel> {
  private final Provider<Context> contextProvider;

  private final Provider<AppDatabase> databaseProvider;

  public BackupViewModel_Factory(Provider<Context> contextProvider,
      Provider<AppDatabase> databaseProvider) {
    this.contextProvider = contextProvider;
    this.databaseProvider = databaseProvider;
  }

  @Override
  public BackupViewModel get() {
    return newInstance(contextProvider.get(), databaseProvider.get());
  }

  public static BackupViewModel_Factory create(Provider<Context> contextProvider,
      Provider<AppDatabase> databaseProvider) {
    return new BackupViewModel_Factory(contextProvider, databaseProvider);
  }

  public static BackupViewModel newInstance(Context context, AppDatabase database) {
    return new BackupViewModel(context, database);
  }
}
