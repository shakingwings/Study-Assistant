package com.example.studyassistant.ui.settings;

import com.example.studyassistant.service.WhiteNoisePlayer;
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
public final class WhiteNoiseViewModel_Factory implements Factory<WhiteNoiseViewModel> {
  private final Provider<WhiteNoisePlayer> playerProvider;

  public WhiteNoiseViewModel_Factory(Provider<WhiteNoisePlayer> playerProvider) {
    this.playerProvider = playerProvider;
  }

  @Override
  public WhiteNoiseViewModel get() {
    return newInstance(playerProvider.get());
  }

  public static WhiteNoiseViewModel_Factory create(Provider<WhiteNoisePlayer> playerProvider) {
    return new WhiteNoiseViewModel_Factory(playerProvider);
  }

  public static WhiteNoiseViewModel newInstance(WhiteNoisePlayer player) {
    return new WhiteNoiseViewModel(player);
  }
}
