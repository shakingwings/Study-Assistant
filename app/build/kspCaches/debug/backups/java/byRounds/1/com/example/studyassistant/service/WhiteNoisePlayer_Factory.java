package com.example.studyassistant.service;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class WhiteNoisePlayer_Factory implements Factory<WhiteNoisePlayer> {
  private final Provider<Context> contextProvider;

  public WhiteNoisePlayer_Factory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public WhiteNoisePlayer get() {
    return newInstance(contextProvider.get());
  }

  public static WhiteNoisePlayer_Factory create(Provider<Context> contextProvider) {
    return new WhiteNoisePlayer_Factory(contextProvider);
  }

  public static WhiteNoisePlayer newInstance(Context context) {
    return new WhiteNoisePlayer(context);
  }
}
