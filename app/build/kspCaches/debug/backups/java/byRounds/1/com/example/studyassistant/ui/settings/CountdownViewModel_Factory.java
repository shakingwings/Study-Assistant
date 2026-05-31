package com.example.studyassistant.ui.settings;

import com.example.studyassistant.data.repository.CountdownRepository;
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
public final class CountdownViewModel_Factory implements Factory<CountdownViewModel> {
  private final Provider<CountdownRepository> countdownRepositoryProvider;

  private final Provider<UserRepository> userRepositoryProvider;

  public CountdownViewModel_Factory(Provider<CountdownRepository> countdownRepositoryProvider,
      Provider<UserRepository> userRepositoryProvider) {
    this.countdownRepositoryProvider = countdownRepositoryProvider;
    this.userRepositoryProvider = userRepositoryProvider;
  }

  @Override
  public CountdownViewModel get() {
    return newInstance(countdownRepositoryProvider.get(), userRepositoryProvider.get());
  }

  public static CountdownViewModel_Factory create(
      Provider<CountdownRepository> countdownRepositoryProvider,
      Provider<UserRepository> userRepositoryProvider) {
    return new CountdownViewModel_Factory(countdownRepositoryProvider, userRepositoryProvider);
  }

  public static CountdownViewModel newInstance(CountdownRepository countdownRepository,
      UserRepository userRepository) {
    return new CountdownViewModel(countdownRepository, userRepository);
  }
}
