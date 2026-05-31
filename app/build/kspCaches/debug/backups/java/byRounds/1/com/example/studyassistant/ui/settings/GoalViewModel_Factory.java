package com.example.studyassistant.ui.settings;

import com.example.studyassistant.data.repository.GoalRepository;
import com.example.studyassistant.data.repository.UserRepository;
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
public final class GoalViewModel_Factory implements Factory<GoalViewModel> {
  private final Provider<UserRepository> userRepositoryProvider;

  private final Provider<GoalRepository> goalRepositoryProvider;

  public GoalViewModel_Factory(Provider<UserRepository> userRepositoryProvider,
      Provider<GoalRepository> goalRepositoryProvider) {
    this.userRepositoryProvider = userRepositoryProvider;
    this.goalRepositoryProvider = goalRepositoryProvider;
  }

  @Override
  public GoalViewModel get() {
    return newInstance(userRepositoryProvider.get(), goalRepositoryProvider.get());
  }

  public static GoalViewModel_Factory create(Provider<UserRepository> userRepositoryProvider,
      Provider<GoalRepository> goalRepositoryProvider) {
    return new GoalViewModel_Factory(userRepositoryProvider, goalRepositoryProvider);
  }

  public static GoalViewModel newInstance(UserRepository userRepository,
      GoalRepository goalRepository) {
    return new GoalViewModel(userRepository, goalRepository);
  }
}
