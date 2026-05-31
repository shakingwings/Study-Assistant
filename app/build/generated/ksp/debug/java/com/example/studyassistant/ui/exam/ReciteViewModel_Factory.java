package com.example.studyassistant.ui.exam;

import com.example.studyassistant.data.repository.ReciteRepository;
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
public final class ReciteViewModel_Factory implements Factory<ReciteViewModel> {
  private final Provider<UserRepository> userRepositoryProvider;

  private final Provider<ReciteRepository> reciteRepositoryProvider;

  public ReciteViewModel_Factory(Provider<UserRepository> userRepositoryProvider,
      Provider<ReciteRepository> reciteRepositoryProvider) {
    this.userRepositoryProvider = userRepositoryProvider;
    this.reciteRepositoryProvider = reciteRepositoryProvider;
  }

  @Override
  public ReciteViewModel get() {
    return newInstance(userRepositoryProvider.get(), reciteRepositoryProvider.get());
  }

  public static ReciteViewModel_Factory create(Provider<UserRepository> userRepositoryProvider,
      Provider<ReciteRepository> reciteRepositoryProvider) {
    return new ReciteViewModel_Factory(userRepositoryProvider, reciteRepositoryProvider);
  }

  public static ReciteViewModel newInstance(UserRepository userRepository,
      ReciteRepository reciteRepository) {
    return new ReciteViewModel(userRepository, reciteRepository);
  }
}
