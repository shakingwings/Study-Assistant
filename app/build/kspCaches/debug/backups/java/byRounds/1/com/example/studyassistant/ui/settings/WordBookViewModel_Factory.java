package com.example.studyassistant.ui.settings;

import android.content.Context;
import com.example.studyassistant.data.repository.UserRepository;
import com.example.studyassistant.data.repository.WordRepository;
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
public final class WordBookViewModel_Factory implements Factory<WordBookViewModel> {
  private final Provider<Context> contextProvider;

  private final Provider<UserRepository> userRepositoryProvider;

  private final Provider<WordRepository> wordRepositoryProvider;

  public WordBookViewModel_Factory(Provider<Context> contextProvider,
      Provider<UserRepository> userRepositoryProvider,
      Provider<WordRepository> wordRepositoryProvider) {
    this.contextProvider = contextProvider;
    this.userRepositoryProvider = userRepositoryProvider;
    this.wordRepositoryProvider = wordRepositoryProvider;
  }

  @Override
  public WordBookViewModel get() {
    return newInstance(contextProvider.get(), userRepositoryProvider.get(), wordRepositoryProvider.get());
  }

  public static WordBookViewModel_Factory create(Provider<Context> contextProvider,
      Provider<UserRepository> userRepositoryProvider,
      Provider<WordRepository> wordRepositoryProvider) {
    return new WordBookViewModel_Factory(contextProvider, userRepositoryProvider, wordRepositoryProvider);
  }

  public static WordBookViewModel newInstance(Context context, UserRepository userRepository,
      WordRepository wordRepository) {
    return new WordBookViewModel(context, userRepository, wordRepository);
  }
}
