package com.example.studyassistant.ui.plan;

import com.example.studyassistant.data.repository.MistakeRepository;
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
public final class MistakeBookViewModel_Factory implements Factory<MistakeBookViewModel> {
  private final Provider<UserRepository> userRepositoryProvider;

  private final Provider<MistakeRepository> mistakeRepositoryProvider;

  public MistakeBookViewModel_Factory(Provider<UserRepository> userRepositoryProvider,
      Provider<MistakeRepository> mistakeRepositoryProvider) {
    this.userRepositoryProvider = userRepositoryProvider;
    this.mistakeRepositoryProvider = mistakeRepositoryProvider;
  }

  @Override
  public MistakeBookViewModel get() {
    return newInstance(userRepositoryProvider.get(), mistakeRepositoryProvider.get());
  }

  public static MistakeBookViewModel_Factory create(Provider<UserRepository> userRepositoryProvider,
      Provider<MistakeRepository> mistakeRepositoryProvider) {
    return new MistakeBookViewModel_Factory(userRepositoryProvider, mistakeRepositoryProvider);
  }

  public static MistakeBookViewModel newInstance(UserRepository userRepository,
      MistakeRepository mistakeRepository) {
    return new MistakeBookViewModel(userRepository, mistakeRepository);
  }
}
