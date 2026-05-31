package com.example.studyassistant.widget;

import com.example.studyassistant.data.local.dao.CheckInDao;
import com.example.studyassistant.data.local.dao.CountdownDao;
import com.example.studyassistant.data.local.dao.PomodoroDao;
import com.example.studyassistant.data.local.dao.TaskDao;
import com.example.studyassistant.data.local.dao.UserSettingsDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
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
public final class WidgetDataProvider_Factory implements Factory<WidgetDataProvider> {
  private final Provider<CountdownDao> countdownDaoProvider;

  private final Provider<TaskDao> taskDaoProvider;

  private final Provider<CheckInDao> checkInDaoProvider;

  private final Provider<PomodoroDao> pomodoroDaoProvider;

  private final Provider<UserSettingsDao> userSettingsDaoProvider;

  public WidgetDataProvider_Factory(Provider<CountdownDao> countdownDaoProvider,
      Provider<TaskDao> taskDaoProvider, Provider<CheckInDao> checkInDaoProvider,
      Provider<PomodoroDao> pomodoroDaoProvider,
      Provider<UserSettingsDao> userSettingsDaoProvider) {
    this.countdownDaoProvider = countdownDaoProvider;
    this.taskDaoProvider = taskDaoProvider;
    this.checkInDaoProvider = checkInDaoProvider;
    this.pomodoroDaoProvider = pomodoroDaoProvider;
    this.userSettingsDaoProvider = userSettingsDaoProvider;
  }

  @Override
  public WidgetDataProvider get() {
    return newInstance(countdownDaoProvider.get(), taskDaoProvider.get(), checkInDaoProvider.get(), pomodoroDaoProvider.get(), userSettingsDaoProvider.get());
  }

  public static WidgetDataProvider_Factory create(Provider<CountdownDao> countdownDaoProvider,
      Provider<TaskDao> taskDaoProvider, Provider<CheckInDao> checkInDaoProvider,
      Provider<PomodoroDao> pomodoroDaoProvider,
      Provider<UserSettingsDao> userSettingsDaoProvider) {
    return new WidgetDataProvider_Factory(countdownDaoProvider, taskDaoProvider, checkInDaoProvider, pomodoroDaoProvider, userSettingsDaoProvider);
  }

  public static WidgetDataProvider newInstance(CountdownDao countdownDao, TaskDao taskDao,
      CheckInDao checkInDao, PomodoroDao pomodoroDao, UserSettingsDao userSettingsDao) {
    return new WidgetDataProvider(countdownDao, taskDao, checkInDao, pomodoroDao, userSettingsDao);
  }
}
