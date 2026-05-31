package com.example.studyassistant.data.repository;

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
public final class UserRepository_Factory implements Factory<UserRepository> {
  private final Provider<UserSettingsDao> userSettingsDaoProvider;

  public UserRepository_Factory(Provider<UserSettingsDao> userSettingsDaoProvider) {
    this.userSettingsDaoProvider = userSettingsDaoProvider;
  }

  @Override
  public UserRepository get() {
    return newInstance(userSettingsDaoProvider.get());
  }

  public static UserRepository_Factory create(Provider<UserSettingsDao> userSettingsDaoProvider) {
    return new UserRepository_Factory(userSettingsDaoProvider);
  }

  public static UserRepository newInstance(UserSettingsDao userSettingsDao) {
    return new UserRepository(userSettingsDao);
  }
}
