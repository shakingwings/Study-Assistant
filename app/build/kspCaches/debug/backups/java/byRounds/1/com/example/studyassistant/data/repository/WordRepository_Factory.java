package com.example.studyassistant.data.repository;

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
public final class WordRepository_Factory implements Factory<WordRepository> {
  private final Provider<WordDao> wordDaoProvider;

  public WordRepository_Factory(Provider<WordDao> wordDaoProvider) {
    this.wordDaoProvider = wordDaoProvider;
  }

  @Override
  public WordRepository get() {
    return newInstance(wordDaoProvider.get());
  }

  public static WordRepository_Factory create(Provider<WordDao> wordDaoProvider) {
    return new WordRepository_Factory(wordDaoProvider);
  }

  public static WordRepository newInstance(WordDao wordDao) {
    return new WordRepository(wordDao);
  }
}
