package com.example.studyassistant.ui.plan;

import com.example.studyassistant.data.repository.CountdownRepository;
import com.example.studyassistant.data.repository.TaskRepository;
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
public final class PlanViewModel_Factory implements Factory<PlanViewModel> {
  private final Provider<UserRepository> userRepositoryProvider;

  private final Provider<TaskRepository> taskRepositoryProvider;

  private final Provider<CountdownRepository> countdownRepositoryProvider;

  public PlanViewModel_Factory(Provider<UserRepository> userRepositoryProvider,
      Provider<TaskRepository> taskRepositoryProvider,
      Provider<CountdownRepository> countdownRepositoryProvider) {
    this.userRepositoryProvider = userRepositoryProvider;
    this.taskRepositoryProvider = taskRepositoryProvider;
    this.countdownRepositoryProvider = countdownRepositoryProvider;
  }

  @Override
  public PlanViewModel get() {
    return newInstance(userRepositoryProvider.get(), taskRepositoryProvider.get(), countdownRepositoryProvider.get());
  }

  public static PlanViewModel_Factory create(Provider<UserRepository> userRepositoryProvider,
      Provider<TaskRepository> taskRepositoryProvider,
      Provider<CountdownRepository> countdownRepositoryProvider) {
    return new PlanViewModel_Factory(userRepositoryProvider, taskRepositoryProvider, countdownRepositoryProvider);
  }

  public static PlanViewModel newInstance(UserRepository userRepository,
      TaskRepository taskRepository, CountdownRepository countdownRepository) {
    return new PlanViewModel(userRepository, taskRepository, countdownRepository);
  }
}
