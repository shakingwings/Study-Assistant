package com.example.studyassistant.data.repository;

import com.example.studyassistant.data.local.dao.GoalDao;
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
public final class GoalRepository_Factory implements Factory<GoalRepository> {
  private final Provider<GoalDao> goalDaoProvider;

  public GoalRepository_Factory(Provider<GoalDao> goalDaoProvider) {
    this.goalDaoProvider = goalDaoProvider;
  }

  @Override
  public GoalRepository get() {
    return newInstance(goalDaoProvider.get());
  }

  public static GoalRepository_Factory create(Provider<GoalDao> goalDaoProvider) {
    return new GoalRepository_Factory(goalDaoProvider);
  }

  public static GoalRepository newInstance(GoalDao goalDao) {
    return new GoalRepository(goalDao);
  }
}
