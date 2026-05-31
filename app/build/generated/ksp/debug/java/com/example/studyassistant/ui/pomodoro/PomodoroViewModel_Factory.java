package com.example.studyassistant.ui.pomodoro;

import android.content.Context;
import com.example.studyassistant.data.repository.GoalRepository;
import com.example.studyassistant.data.repository.PomodoroRepository;
import com.example.studyassistant.data.repository.UserRepository;
import com.example.studyassistant.service.WhiteNoisePlayer;
import com.example.studyassistant.widget.WidgetRefresher;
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
public final class PomodoroViewModel_Factory implements Factory<PomodoroViewModel> {
  private final Provider<Context> contextProvider;

  private final Provider<UserRepository> userRepositoryProvider;

  private final Provider<PomodoroRepository> pomodoroRepositoryProvider;

  private final Provider<GoalRepository> goalRepositoryProvider;

  private final Provider<WhiteNoisePlayer> whiteNoisePlayerProvider;

  private final Provider<WidgetRefresher> widgetRefresherProvider;

  public PomodoroViewModel_Factory(Provider<Context> contextProvider,
      Provider<UserRepository> userRepositoryProvider,
      Provider<PomodoroRepository> pomodoroRepositoryProvider,
      Provider<GoalRepository> goalRepositoryProvider,
      Provider<WhiteNoisePlayer> whiteNoisePlayerProvider,
      Provider<WidgetRefresher> widgetRefresherProvider) {
    this.contextProvider = contextProvider;
    this.userRepositoryProvider = userRepositoryProvider;
    this.pomodoroRepositoryProvider = pomodoroRepositoryProvider;
    this.goalRepositoryProvider = goalRepositoryProvider;
    this.whiteNoisePlayerProvider = whiteNoisePlayerProvider;
    this.widgetRefresherProvider = widgetRefresherProvider;
  }

  @Override
  public PomodoroViewModel get() {
    return newInstance(contextProvider.get(), userRepositoryProvider.get(), pomodoroRepositoryProvider.get(), goalRepositoryProvider.get(), whiteNoisePlayerProvider.get(), widgetRefresherProvider.get());
  }

  public static PomodoroViewModel_Factory create(Provider<Context> contextProvider,
      Provider<UserRepository> userRepositoryProvider,
      Provider<PomodoroRepository> pomodoroRepositoryProvider,
      Provider<GoalRepository> goalRepositoryProvider,
      Provider<WhiteNoisePlayer> whiteNoisePlayerProvider,
      Provider<WidgetRefresher> widgetRefresherProvider) {
    return new PomodoroViewModel_Factory(contextProvider, userRepositoryProvider, pomodoroRepositoryProvider, goalRepositoryProvider, whiteNoisePlayerProvider, widgetRefresherProvider);
  }

  public static PomodoroViewModel newInstance(Context context, UserRepository userRepository,
      PomodoroRepository pomodoroRepository, GoalRepository goalRepository,
      WhiteNoisePlayer whiteNoisePlayer, WidgetRefresher widgetRefresher) {
    return new PomodoroViewModel(context, userRepository, pomodoroRepository, goalRepository, whiteNoisePlayer, widgetRefresher);
  }
}
