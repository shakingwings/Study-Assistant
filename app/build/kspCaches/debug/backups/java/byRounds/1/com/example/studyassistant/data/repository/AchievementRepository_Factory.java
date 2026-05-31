package com.example.studyassistant.data.repository;

import com.example.studyassistant.data.local.dao.AchievementDao;
import com.example.studyassistant.data.local.dao.CheckInDao;
import com.example.studyassistant.data.local.dao.PomodoroDao;
import com.example.studyassistant.data.local.dao.WordDao;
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
public final class AchievementRepository_Factory implements Factory<AchievementRepository> {
  private final Provider<AchievementDao> achievementDaoProvider;

  private final Provider<CheckInDao> checkInDaoProvider;

  private final Provider<WordDao> wordDaoProvider;

  private final Provider<PomodoroDao> pomodoroDaoProvider;

  public AchievementRepository_Factory(Provider<AchievementDao> achievementDaoProvider,
      Provider<CheckInDao> checkInDaoProvider, Provider<WordDao> wordDaoProvider,
      Provider<PomodoroDao> pomodoroDaoProvider) {
    this.achievementDaoProvider = achievementDaoProvider;
    this.checkInDaoProvider = checkInDaoProvider;
    this.wordDaoProvider = wordDaoProvider;
    this.pomodoroDaoProvider = pomodoroDaoProvider;
  }

  @Override
  public AchievementRepository get() {
    return newInstance(achievementDaoProvider.get(), checkInDaoProvider.get(), wordDaoProvider.get(), pomodoroDaoProvider.get());
  }

  public static AchievementRepository_Factory create(
      Provider<AchievementDao> achievementDaoProvider, Provider<CheckInDao> checkInDaoProvider,
      Provider<WordDao> wordDaoProvider, Provider<PomodoroDao> pomodoroDaoProvider) {
    return new AchievementRepository_Factory(achievementDaoProvider, checkInDaoProvider, wordDaoProvider, pomodoroDaoProvider);
  }

  public static AchievementRepository newInstance(AchievementDao achievementDao,
      CheckInDao checkInDao, WordDao wordDao, PomodoroDao pomodoroDao) {
    return new AchievementRepository(achievementDao, checkInDao, wordDao, pomodoroDao);
  }
}
