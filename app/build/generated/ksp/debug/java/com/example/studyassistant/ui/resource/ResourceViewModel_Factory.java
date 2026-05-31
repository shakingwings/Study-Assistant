package com.example.studyassistant.ui.resource;

import com.example.studyassistant.data.repository.ResourceRepository;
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
public final class ResourceViewModel_Factory implements Factory<ResourceViewModel> {
  private final Provider<ResourceRepository> resourceRepositoryProvider;

  private final Provider<UserRepository> userRepositoryProvider;

  public ResourceViewModel_Factory(Provider<ResourceRepository> resourceRepositoryProvider,
      Provider<UserRepository> userRepositoryProvider) {
    this.resourceRepositoryProvider = resourceRepositoryProvider;
    this.userRepositoryProvider = userRepositoryProvider;
  }

  @Override
  public ResourceViewModel get() {
    return newInstance(resourceRepositoryProvider.get(), userRepositoryProvider.get());
  }

  public static ResourceViewModel_Factory create(
      Provider<ResourceRepository> resourceRepositoryProvider,
      Provider<UserRepository> userRepositoryProvider) {
    return new ResourceViewModel_Factory(resourceRepositoryProvider, userRepositoryProvider);
  }

  public static ResourceViewModel newInstance(ResourceRepository resourceRepository,
      UserRepository userRepository) {
    return new ResourceViewModel(resourceRepository, userRepository);
  }
}
