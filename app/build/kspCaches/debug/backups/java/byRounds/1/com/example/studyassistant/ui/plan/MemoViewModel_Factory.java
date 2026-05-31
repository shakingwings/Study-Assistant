package com.example.studyassistant.ui.plan;

import com.example.studyassistant.data.repository.MemoRepository;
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
public final class MemoViewModel_Factory implements Factory<MemoViewModel> {
  private final Provider<UserRepository> userRepositoryProvider;

  private final Provider<MemoRepository> memoRepositoryProvider;

  public MemoViewModel_Factory(Provider<UserRepository> userRepositoryProvider,
      Provider<MemoRepository> memoRepositoryProvider) {
    this.userRepositoryProvider = userRepositoryProvider;
    this.memoRepositoryProvider = memoRepositoryProvider;
  }

  @Override
  public MemoViewModel get() {
    return newInstance(userRepositoryProvider.get(), memoRepositoryProvider.get());
  }

  public static MemoViewModel_Factory create(Provider<UserRepository> userRepositoryProvider,
      Provider<MemoRepository> memoRepositoryProvider) {
    return new MemoViewModel_Factory(userRepositoryProvider, memoRepositoryProvider);
  }

  public static MemoViewModel newInstance(UserRepository userRepository,
      MemoRepository memoRepository) {
    return new MemoViewModel(userRepository, memoRepository);
  }
}
