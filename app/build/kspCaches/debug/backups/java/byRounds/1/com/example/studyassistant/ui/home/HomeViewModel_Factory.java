package com.example.studyassistant.ui.home;

import com.example.studyassistant.data.repository.CheckInRepository;
import com.example.studyassistant.data.repository.CountdownRepository;
import com.example.studyassistant.data.repository.GoalRepository;
import com.example.studyassistant.data.repository.PomodoroRepository;
import com.example.studyassistant.data.repository.TaskRepository;
import com.example.studyassistant.data.repository.UserRepository;
import com.example.studyassistant.data.repository.WordRepository;
import com.example.studyassistant.widget.WidgetRefresher;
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
public final class HomeViewModel_Factory implements Factory<HomeViewModel> {
  private final Provider<UserRepository> userRepositoryProvider;

  private final Provider<CheckInRepository> checkInRepositoryProvider;

  private final Provider<PomodoroRepository> pomodoroRepositoryProvider;

  private final Provider<WordRepository> wordRepositoryProvider;

  private final Provider<TaskRepository> taskRepositoryProvider;

  private final Provider<GoalRepository> goalRepositoryProvider;

  private final Provider<CountdownRepository> countdownRepositoryProvider;

  private final Provider<WidgetRefresher> widgetRefresherProvider;

  public HomeViewModel_Factory(Provider<UserRepository> userRepositoryProvider,
      Provider<CheckInRepository> checkInRepositoryProvider,
      Provider<PomodoroRepository> pomodoroRepositoryProvider,
      Provider<WordRepository> wordRepositoryProvider,
      Provider<TaskRepository> taskRepositoryProvider,
      Provider<GoalRepository> goalRepositoryProvider,
      Provider<CountdownRepository> countdownRepositoryProvider,
      Provider<WidgetRefresher> widgetRefresherProvider) {
    this.userRepositoryProvider = userRepositoryProvider;
    this.checkInRepositoryProvider = checkInRepositoryProvider;
    this.pomodoroRepositoryProvider = pomodoroRepositoryProvider;
    this.wordRepositoryProvider = wordRepositoryProvider;
    this.taskRepositoryProvider = taskRepositoryProvider;
    this.goalRepositoryProvider = goalRepositoryProvider;
    this.countdownRepositoryProvider = countdownRepositoryProvider;
    this.widgetRefresherProvider = widgetRefresherProvider;
  }

  @Override
  public HomeViewModel get() {
    return newInstance(userRepositoryProvider.get(), checkInRepositoryProvider.get(), pomodoroRepositoryProvider.get(), wordRepositoryProvider.get(), taskRepositoryProvider.get(), goalRepositoryProvider.get(), countdownRepositoryProvider.get(), widgetRefresherProvider.get());
  }

  public static HomeViewModel_Factory create(Provider<UserRepository> userRepositoryProvider,
      Provider<CheckInRepository> checkInRepositoryProvider,
      Provider<PomodoroRepository> pomodoroRepositoryProvider,
      Provider<WordRepository> wordRepositoryProvider,
      Provider<TaskRepository> taskRepositoryProvider,
      Provider<GoalRepository> goalRepositoryProvider,
      Provider<CountdownRepository> countdownRepositoryProvider,
      Provider<WidgetRefresher> widgetRefresherProvider) {
    return new HomeViewModel_Factory(userRepositoryProvider, checkInRepositoryProvider, pomodoroRepositoryProvider, wordRepositoryProvider, taskRepositoryProvider, goalRepositoryProvider, countdownRepositoryProvider, widgetRefresherProvider);
  }

  public static HomeViewModel newInstance(UserRepository userRepository,
      CheckInRepository checkInRepository, PomodoroRepository pomodoroRepository,
      WordRepository wordRepository, TaskRepository taskRepository, GoalRepository goalRepository,
      CountdownRepository countdownRepository, WidgetRefresher widgetRefresher) {
    return new HomeViewModel(userRepository, checkInRepository, pomodoroRepository, wordRepository, taskRepository, goalRepository, countdownRepository, widgetRefresher);
  }
}
