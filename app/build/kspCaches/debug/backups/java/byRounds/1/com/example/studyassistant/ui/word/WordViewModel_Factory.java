package com.example.studyassistant.ui.word;

import com.example.studyassistant.data.repository.GoalRepository;
import com.example.studyassistant.data.repository.UserRepository;
import com.example.studyassistant.data.repository.WordRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class WordViewModel_Factory implements Factory<WordViewModel> {
  private final Provider<UserRepository> userRepositoryProvider;

  private final Provider<WordRepository> wordRepositoryProvider;

  private final Provider<GoalRepository> goalRepositoryProvider;

  public WordViewModel_Factory(Provider<UserRepository> userRepositoryProvider,
      Provider<WordRepository> wordRepositoryProvider,
      Provider<GoalRepository> goalRepositoryProvider) {
    this.userRepositoryProvider = userRepositoryProvider;
    this.wordRepositoryProvider = wordRepositoryProvider;
    this.goalRepositoryProvider = goalRepositoryProvider;
  }

  @Override
  public WordViewModel get() {
    return newInstance(userRepositoryProvider.get(), wordRepositoryProvider.get(), goalRepositoryProvider.get());
  }

  public static WordViewModel_Factory create(Provider<UserRepository> userRepositoryProvider,
      Provider<WordRepository> wordRepositoryProvider,
      Provider<GoalRepository> goalRepositoryProvider) {
    return new WordViewModel_Factory(userRepositoryProvider, wordRepositoryProvider, goalRepositoryProvider);
  }

  public static WordViewModel newInstance(UserRepository userRepository,
      WordRepository wordRepository, GoalRepository goalRepository) {
    return new WordViewModel(userRepository, wordRepository, goalRepository);
  }
}
