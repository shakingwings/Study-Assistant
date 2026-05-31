package com.example.studyassistant.ui.profile;

import com.example.studyassistant.data.repository.CheckInRepository;
import com.example.studyassistant.data.repository.PomodoroRepository;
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
public final class ProfileViewModel_Factory implements Factory<ProfileViewModel> {
  private final Provider<UserRepository> userRepositoryProvider;

  private final Provider<CheckInRepository> checkInRepositoryProvider;

  private final Provider<PomodoroRepository> pomodoroRepositoryProvider;

  private final Provider<WordRepository> wordRepositoryProvider;

  public ProfileViewModel_Factory(Provider<UserRepository> userRepositoryProvider,
      Provider<CheckInRepository> checkInRepositoryProvider,
      Provider<PomodoroRepository> pomodoroRepositoryProvider,
      Provider<WordRepository> wordRepositoryProvider) {
    this.userRepositoryProvider = userRepositoryProvider;
    this.checkInRepositoryProvider = checkInRepositoryProvider;
    this.pomodoroRepositoryProvider = pomodoroRepositoryProvider;
    this.wordRepositoryProvider = wordRepositoryProvider;
  }

  @Override
  public ProfileViewModel get() {
    return newInstance(userRepositoryProvider.get(), checkInRepositoryProvider.get(), pomodoroRepositoryProvider.get(), wordRepositoryProvider.get());
  }

  public static ProfileViewModel_Factory create(Provider<UserRepository> userRepositoryProvider,
      Provider<CheckInRepository> checkInRepositoryProvider,
      Provider<PomodoroRepository> pomodoroRepositoryProvider,
      Provider<WordRepository> wordRepositoryProvider) {
    return new ProfileViewModel_Factory(userRepositoryProvider, checkInRepositoryProvider, pomodoroRepositoryProvider, wordRepositoryProvider);
  }

  public static ProfileViewModel newInstance(UserRepository userRepository,
      CheckInRepository checkInRepository, PomodoroRepository pomodoroRepository,
      WordRepository wordRepository) {
    return new ProfileViewModel(userRepository, checkInRepository, pomodoroRepository, wordRepository);
  }
}
