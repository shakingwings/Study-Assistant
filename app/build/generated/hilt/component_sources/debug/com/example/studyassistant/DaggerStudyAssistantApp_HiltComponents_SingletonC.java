package com.example.studyassistant;

import android.app.Activity;
import android.app.Service;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.example.studyassistant.data.local.dao.AnnotationDao;
import com.example.studyassistant.data.local.dao.CheckInDao;
import com.example.studyassistant.data.local.dao.CountdownDao;
import com.example.studyassistant.data.local.dao.GoalDao;
import com.example.studyassistant.data.local.dao.MemoDao;
import com.example.studyassistant.data.local.dao.MistakeDao;
import com.example.studyassistant.data.local.dao.PomodoroDao;
import com.example.studyassistant.data.local.dao.ReciteDao;
import com.example.studyassistant.data.local.dao.ResourceDao;
import com.example.studyassistant.data.local.dao.TaskDao;
import com.example.studyassistant.data.local.dao.UserSettingsDao;
import com.example.studyassistant.data.local.dao.WordDao;
import com.example.studyassistant.data.local.database.AppDatabase;
import com.example.studyassistant.data.repository.AnnotationRepository;
import com.example.studyassistant.data.repository.CheckInRepository;
import com.example.studyassistant.data.repository.CountdownRepository;
import com.example.studyassistant.data.repository.GoalRepository;
import com.example.studyassistant.data.repository.MemoRepository;
import com.example.studyassistant.data.repository.MistakeRepository;
import com.example.studyassistant.data.repository.PomodoroRepository;
import com.example.studyassistant.data.repository.ReciteRepository;
import com.example.studyassistant.data.repository.ResourceRepository;
import com.example.studyassistant.data.repository.TaskRepository;
import com.example.studyassistant.data.repository.UserRepository;
import com.example.studyassistant.data.repository.WordRepository;
import com.example.studyassistant.di.DatabaseModule;
import com.example.studyassistant.di.DatabaseModule_ProvideAnnotationDaoFactory;
import com.example.studyassistant.di.DatabaseModule_ProvideCheckInDaoFactory;
import com.example.studyassistant.di.DatabaseModule_ProvideCountdownDaoFactory;
import com.example.studyassistant.di.DatabaseModule_ProvideDatabaseFactory;
import com.example.studyassistant.di.DatabaseModule_ProvideGoalDaoFactory;
import com.example.studyassistant.di.DatabaseModule_ProvideMemoDaoFactory;
import com.example.studyassistant.di.DatabaseModule_ProvideMistakeDaoFactory;
import com.example.studyassistant.di.DatabaseModule_ProvidePomodoroDaoFactory;
import com.example.studyassistant.di.DatabaseModule_ProvideReciteDaoFactory;
import com.example.studyassistant.di.DatabaseModule_ProvideResourceDaoFactory;
import com.example.studyassistant.di.DatabaseModule_ProvideTaskDaoFactory;
import com.example.studyassistant.di.DatabaseModule_ProvideUserSettingsDaoFactory;
import com.example.studyassistant.di.DatabaseModule_ProvideWordDaoFactory;
import com.example.studyassistant.service.PomodoroService;
import com.example.studyassistant.service.WhiteNoisePlayer;
import com.example.studyassistant.ui.exam.ReciteViewModel;
import com.example.studyassistant.ui.exam.ReciteViewModel_HiltModules_KeyModule_ProvideFactory;
import com.example.studyassistant.ui.home.HomeViewModel;
import com.example.studyassistant.ui.home.HomeViewModel_HiltModules_KeyModule_ProvideFactory;
import com.example.studyassistant.ui.plan.MemoViewModel;
import com.example.studyassistant.ui.plan.MemoViewModel_HiltModules_KeyModule_ProvideFactory;
import com.example.studyassistant.ui.plan.MistakeBookViewModel;
import com.example.studyassistant.ui.plan.MistakeBookViewModel_HiltModules_KeyModule_ProvideFactory;
import com.example.studyassistant.ui.plan.PlanViewModel;
import com.example.studyassistant.ui.plan.PlanViewModel_HiltModules_KeyModule_ProvideFactory;
import com.example.studyassistant.ui.pomodoro.PomodoroViewModel;
import com.example.studyassistant.ui.pomodoro.PomodoroViewModel_HiltModules_KeyModule_ProvideFactory;
import com.example.studyassistant.ui.profile.ProfileViewModel;
import com.example.studyassistant.ui.profile.ProfileViewModel_HiltModules_KeyModule_ProvideFactory;
import com.example.studyassistant.ui.resource.AnnotationViewModel;
import com.example.studyassistant.ui.resource.AnnotationViewModel_HiltModules_KeyModule_ProvideFactory;
import com.example.studyassistant.ui.resource.ResourceViewModel;
import com.example.studyassistant.ui.resource.ResourceViewModel_HiltModules_KeyModule_ProvideFactory;
import com.example.studyassistant.ui.settings.BackupViewModel;
import com.example.studyassistant.ui.settings.BackupViewModel_HiltModules_KeyModule_ProvideFactory;
import com.example.studyassistant.ui.settings.CountdownViewModel;
import com.example.studyassistant.ui.settings.CountdownViewModel_HiltModules_KeyModule_ProvideFactory;
import com.example.studyassistant.ui.settings.GoalViewModel;
import com.example.studyassistant.ui.settings.GoalViewModel_HiltModules_KeyModule_ProvideFactory;
import com.example.studyassistant.ui.settings.SettingsViewModel;
import com.example.studyassistant.ui.settings.SettingsViewModel_HiltModules_KeyModule_ProvideFactory;
import com.example.studyassistant.ui.settings.WhiteNoiseViewModel;
import com.example.studyassistant.ui.settings.WhiteNoiseViewModel_HiltModules_KeyModule_ProvideFactory;
import com.example.studyassistant.ui.settings.WordBookViewModel;
import com.example.studyassistant.ui.settings.WordBookViewModel_HiltModules_KeyModule_ProvideFactory;
import com.example.studyassistant.ui.word.WordViewModel;
import com.example.studyassistant.ui.word.WordViewModel_HiltModules_KeyModule_ProvideFactory;
import com.example.studyassistant.widget.WidgetDataProvider;
import com.example.studyassistant.widget.WidgetRefresher;
import dagger.hilt.android.ActivityRetainedLifecycle;
import dagger.hilt.android.ViewModelLifecycle;
import dagger.hilt.android.flags.HiltWrapper_FragmentGetContextFix_FragmentGetContextFixModule;
import dagger.hilt.android.internal.builders.ActivityComponentBuilder;
import dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder;
import dagger.hilt.android.internal.builders.FragmentComponentBuilder;
import dagger.hilt.android.internal.builders.ServiceComponentBuilder;
import dagger.hilt.android.internal.builders.ViewComponentBuilder;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories_InternalFactoryFactory_Factory;
import dagger.hilt.android.internal.managers.ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory;
import dagger.hilt.android.internal.modules.ApplicationContextModule;
import dagger.hilt.android.internal.modules.ApplicationContextModule_ProvideContextFactory;
import dagger.internal.DaggerGenerated;
import dagger.internal.DoubleCheck;
import dagger.internal.MapBuilder;
import dagger.internal.Preconditions;
import dagger.internal.SetBuilder;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class DaggerStudyAssistantApp_HiltComponents_SingletonC {
  private DaggerStudyAssistantApp_HiltComponents_SingletonC() {
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private ApplicationContextModule applicationContextModule;

    private Builder() {
    }

    public Builder applicationContextModule(ApplicationContextModule applicationContextModule) {
      this.applicationContextModule = Preconditions.checkNotNull(applicationContextModule);
      return this;
    }

    /**
     * @deprecated This module is declared, but an instance is not used in the component. This method is a no-op. For more, see https://dagger.dev/unused-modules.
     */
    @Deprecated
    public Builder databaseModule(DatabaseModule databaseModule) {
      Preconditions.checkNotNull(databaseModule);
      return this;
    }

    /**
     * @deprecated This module is declared, but an instance is not used in the component. This method is a no-op. For more, see https://dagger.dev/unused-modules.
     */
    @Deprecated
    public Builder hiltWrapper_FragmentGetContextFix_FragmentGetContextFixModule(
        HiltWrapper_FragmentGetContextFix_FragmentGetContextFixModule hiltWrapper_FragmentGetContextFix_FragmentGetContextFixModule) {
      Preconditions.checkNotNull(hiltWrapper_FragmentGetContextFix_FragmentGetContextFixModule);
      return this;
    }

    public StudyAssistantApp_HiltComponents.SingletonC build() {
      Preconditions.checkBuilderRequirement(applicationContextModule, ApplicationContextModule.class);
      return new SingletonCImpl(applicationContextModule);
    }
  }

  private static final class ActivityRetainedCBuilder implements StudyAssistantApp_HiltComponents.ActivityRetainedC.Builder {
    private final SingletonCImpl singletonCImpl;

    private ActivityRetainedCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public StudyAssistantApp_HiltComponents.ActivityRetainedC build() {
      return new ActivityRetainedCImpl(singletonCImpl);
    }
  }

  private static final class ActivityCBuilder implements StudyAssistantApp_HiltComponents.ActivityC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private Activity activity;

    private ActivityCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ActivityCBuilder activity(Activity activity) {
      this.activity = Preconditions.checkNotNull(activity);
      return this;
    }

    @Override
    public StudyAssistantApp_HiltComponents.ActivityC build() {
      Preconditions.checkBuilderRequirement(activity, Activity.class);
      return new ActivityCImpl(singletonCImpl, activityRetainedCImpl, activity);
    }
  }

  private static final class FragmentCBuilder implements StudyAssistantApp_HiltComponents.FragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private Fragment fragment;

    private FragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public FragmentCBuilder fragment(Fragment fragment) {
      this.fragment = Preconditions.checkNotNull(fragment);
      return this;
    }

    @Override
    public StudyAssistantApp_HiltComponents.FragmentC build() {
      Preconditions.checkBuilderRequirement(fragment, Fragment.class);
      return new FragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragment);
    }
  }

  private static final class ViewWithFragmentCBuilder implements StudyAssistantApp_HiltComponents.ViewWithFragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private View view;

    private ViewWithFragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;
    }

    @Override
    public ViewWithFragmentCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public StudyAssistantApp_HiltComponents.ViewWithFragmentC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewWithFragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl, view);
    }
  }

  private static final class ViewCBuilder implements StudyAssistantApp_HiltComponents.ViewC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private View view;

    private ViewCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public ViewCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public StudyAssistantApp_HiltComponents.ViewC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, view);
    }
  }

  private static final class ViewModelCBuilder implements StudyAssistantApp_HiltComponents.ViewModelC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private SavedStateHandle savedStateHandle;

    private ViewModelLifecycle viewModelLifecycle;

    private ViewModelCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ViewModelCBuilder savedStateHandle(SavedStateHandle handle) {
      this.savedStateHandle = Preconditions.checkNotNull(handle);
      return this;
    }

    @Override
    public ViewModelCBuilder viewModelLifecycle(ViewModelLifecycle viewModelLifecycle) {
      this.viewModelLifecycle = Preconditions.checkNotNull(viewModelLifecycle);
      return this;
    }

    @Override
    public StudyAssistantApp_HiltComponents.ViewModelC build() {
      Preconditions.checkBuilderRequirement(savedStateHandle, SavedStateHandle.class);
      Preconditions.checkBuilderRequirement(viewModelLifecycle, ViewModelLifecycle.class);
      return new ViewModelCImpl(singletonCImpl, activityRetainedCImpl, savedStateHandle, viewModelLifecycle);
    }
  }

  private static final class ServiceCBuilder implements StudyAssistantApp_HiltComponents.ServiceC.Builder {
    private final SingletonCImpl singletonCImpl;

    private Service service;

    private ServiceCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ServiceCBuilder service(Service service) {
      this.service = Preconditions.checkNotNull(service);
      return this;
    }

    @Override
    public StudyAssistantApp_HiltComponents.ServiceC build() {
      Preconditions.checkBuilderRequirement(service, Service.class);
      return new ServiceCImpl(singletonCImpl, service);
    }
  }

  private static final class ViewWithFragmentCImpl extends StudyAssistantApp_HiltComponents.ViewWithFragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private final ViewWithFragmentCImpl viewWithFragmentCImpl = this;

    private ViewWithFragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;


    }
  }

  private static final class FragmentCImpl extends StudyAssistantApp_HiltComponents.FragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl = this;

    private FragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        Fragment fragmentParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return activityCImpl.getHiltInternalFactoryFactory();
    }

    @Override
    public ViewWithFragmentComponentBuilder viewWithFragmentComponentBuilder() {
      return new ViewWithFragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl);
    }
  }

  private static final class ViewCImpl extends StudyAssistantApp_HiltComponents.ViewC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final ViewCImpl viewCImpl = this;

    private ViewCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }
  }

  private static final class ActivityCImpl extends StudyAssistantApp_HiltComponents.ActivityC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl = this;

    private ActivityCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, Activity activityParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;


    }

    @Override
    public void injectMainActivity(MainActivity mainActivity) {
    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return DefaultViewModelFactories_InternalFactoryFactory_Factory.newInstance(getViewModelKeys(), new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl));
    }

    @Override
    public Set<String> getViewModelKeys() {
      return SetBuilder.<String>newSetBuilder(16).add(AnnotationViewModel_HiltModules_KeyModule_ProvideFactory.provide()).add(BackupViewModel_HiltModules_KeyModule_ProvideFactory.provide()).add(CountdownViewModel_HiltModules_KeyModule_ProvideFactory.provide()).add(GoalViewModel_HiltModules_KeyModule_ProvideFactory.provide()).add(HomeViewModel_HiltModules_KeyModule_ProvideFactory.provide()).add(MemoViewModel_HiltModules_KeyModule_ProvideFactory.provide()).add(MistakeBookViewModel_HiltModules_KeyModule_ProvideFactory.provide()).add(PlanViewModel_HiltModules_KeyModule_ProvideFactory.provide()).add(PomodoroViewModel_HiltModules_KeyModule_ProvideFactory.provide()).add(ProfileViewModel_HiltModules_KeyModule_ProvideFactory.provide()).add(ReciteViewModel_HiltModules_KeyModule_ProvideFactory.provide()).add(ResourceViewModel_HiltModules_KeyModule_ProvideFactory.provide()).add(SettingsViewModel_HiltModules_KeyModule_ProvideFactory.provide()).add(WhiteNoiseViewModel_HiltModules_KeyModule_ProvideFactory.provide()).add(WordBookViewModel_HiltModules_KeyModule_ProvideFactory.provide()).add(WordViewModel_HiltModules_KeyModule_ProvideFactory.provide()).build();
    }

    @Override
    public ViewModelComponentBuilder getViewModelComponentBuilder() {
      return new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public FragmentComponentBuilder fragmentComponentBuilder() {
      return new FragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @Override
    public ViewComponentBuilder viewComponentBuilder() {
      return new ViewCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }
  }

  private static final class ViewModelCImpl extends StudyAssistantApp_HiltComponents.ViewModelC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ViewModelCImpl viewModelCImpl = this;

    private Provider<AnnotationViewModel> annotationViewModelProvider;

    private Provider<BackupViewModel> backupViewModelProvider;

    private Provider<CountdownViewModel> countdownViewModelProvider;

    private Provider<GoalViewModel> goalViewModelProvider;

    private Provider<HomeViewModel> homeViewModelProvider;

    private Provider<MemoViewModel> memoViewModelProvider;

    private Provider<MistakeBookViewModel> mistakeBookViewModelProvider;

    private Provider<PlanViewModel> planViewModelProvider;

    private Provider<PomodoroViewModel> pomodoroViewModelProvider;

    private Provider<ProfileViewModel> profileViewModelProvider;

    private Provider<ReciteViewModel> reciteViewModelProvider;

    private Provider<ResourceViewModel> resourceViewModelProvider;

    private Provider<SettingsViewModel> settingsViewModelProvider;

    private Provider<WhiteNoiseViewModel> whiteNoiseViewModelProvider;

    private Provider<WordBookViewModel> wordBookViewModelProvider;

    private Provider<WordViewModel> wordViewModelProvider;

    private ViewModelCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, SavedStateHandle savedStateHandleParam,
        ViewModelLifecycle viewModelLifecycleParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;

      initialize(savedStateHandleParam, viewModelLifecycleParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandle savedStateHandleParam,
        final ViewModelLifecycle viewModelLifecycleParam) {
      this.annotationViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 0);
      this.backupViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 1);
      this.countdownViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 2);
      this.goalViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 3);
      this.homeViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 4);
      this.memoViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 5);
      this.mistakeBookViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 6);
      this.planViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 7);
      this.pomodoroViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 8);
      this.profileViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 9);
      this.reciteViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 10);
      this.resourceViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 11);
      this.settingsViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 12);
      this.whiteNoiseViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 13);
      this.wordBookViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 14);
      this.wordViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 15);
    }

    @Override
    public Map<String, Provider<ViewModel>> getHiltViewModelMap() {
      return MapBuilder.<String, Provider<ViewModel>>newMapBuilder(16).put("com.example.studyassistant.ui.resource.AnnotationViewModel", ((Provider) annotationViewModelProvider)).put("com.example.studyassistant.ui.settings.BackupViewModel", ((Provider) backupViewModelProvider)).put("com.example.studyassistant.ui.settings.CountdownViewModel", ((Provider) countdownViewModelProvider)).put("com.example.studyassistant.ui.settings.GoalViewModel", ((Provider) goalViewModelProvider)).put("com.example.studyassistant.ui.home.HomeViewModel", ((Provider) homeViewModelProvider)).put("com.example.studyassistant.ui.plan.MemoViewModel", ((Provider) memoViewModelProvider)).put("com.example.studyassistant.ui.plan.MistakeBookViewModel", ((Provider) mistakeBookViewModelProvider)).put("com.example.studyassistant.ui.plan.PlanViewModel", ((Provider) planViewModelProvider)).put("com.example.studyassistant.ui.pomodoro.PomodoroViewModel", ((Provider) pomodoroViewModelProvider)).put("com.example.studyassistant.ui.profile.ProfileViewModel", ((Provider) profileViewModelProvider)).put("com.example.studyassistant.ui.exam.ReciteViewModel", ((Provider) reciteViewModelProvider)).put("com.example.studyassistant.ui.resource.ResourceViewModel", ((Provider) resourceViewModelProvider)).put("com.example.studyassistant.ui.settings.SettingsViewModel", ((Provider) settingsViewModelProvider)).put("com.example.studyassistant.ui.settings.WhiteNoiseViewModel", ((Provider) whiteNoiseViewModelProvider)).put("com.example.studyassistant.ui.settings.WordBookViewModel", ((Provider) wordBookViewModelProvider)).put("com.example.studyassistant.ui.word.WordViewModel", ((Provider) wordViewModelProvider)).build();
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final ViewModelCImpl viewModelCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          ViewModelCImpl viewModelCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.viewModelCImpl = viewModelCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.example.studyassistant.ui.resource.AnnotationViewModel 
          return (T) new AnnotationViewModel(singletonCImpl.annotationRepositoryProvider.get());

          case 1: // com.example.studyassistant.ui.settings.BackupViewModel 
          return (T) new BackupViewModel(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule), singletonCImpl.provideDatabaseProvider.get());

          case 2: // com.example.studyassistant.ui.settings.CountdownViewModel 
          return (T) new CountdownViewModel(singletonCImpl.countdownRepositoryProvider.get(), singletonCImpl.userRepositoryProvider.get());

          case 3: // com.example.studyassistant.ui.settings.GoalViewModel 
          return (T) new GoalViewModel(singletonCImpl.userRepositoryProvider.get(), singletonCImpl.goalRepositoryProvider.get());

          case 4: // com.example.studyassistant.ui.home.HomeViewModel 
          return (T) new HomeViewModel(singletonCImpl.userRepositoryProvider.get(), singletonCImpl.checkInRepositoryProvider.get(), singletonCImpl.pomodoroRepositoryProvider.get(), singletonCImpl.wordRepositoryProvider.get(), singletonCImpl.taskRepositoryProvider.get(), singletonCImpl.goalRepositoryProvider.get(), singletonCImpl.countdownRepositoryProvider.get(), singletonCImpl.widgetRefresherProvider.get());

          case 5: // com.example.studyassistant.ui.plan.MemoViewModel 
          return (T) new MemoViewModel(singletonCImpl.userRepositoryProvider.get(), singletonCImpl.memoRepositoryProvider.get());

          case 6: // com.example.studyassistant.ui.plan.MistakeBookViewModel 
          return (T) new MistakeBookViewModel(singletonCImpl.userRepositoryProvider.get(), singletonCImpl.mistakeRepositoryProvider.get());

          case 7: // com.example.studyassistant.ui.plan.PlanViewModel 
          return (T) new PlanViewModel(singletonCImpl.userRepositoryProvider.get(), singletonCImpl.taskRepositoryProvider.get(), singletonCImpl.countdownRepositoryProvider.get());

          case 8: // com.example.studyassistant.ui.pomodoro.PomodoroViewModel 
          return (T) new PomodoroViewModel(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule), singletonCImpl.userRepositoryProvider.get(), singletonCImpl.pomodoroRepositoryProvider.get(), singletonCImpl.goalRepositoryProvider.get(), singletonCImpl.whiteNoisePlayerProvider.get(), singletonCImpl.widgetRefresherProvider.get());

          case 9: // com.example.studyassistant.ui.profile.ProfileViewModel 
          return (T) new ProfileViewModel(singletonCImpl.userRepositoryProvider.get(), singletonCImpl.checkInRepositoryProvider.get(), singletonCImpl.pomodoroRepositoryProvider.get(), singletonCImpl.wordRepositoryProvider.get());

          case 10: // com.example.studyassistant.ui.exam.ReciteViewModel 
          return (T) new ReciteViewModel(singletonCImpl.userRepositoryProvider.get(), singletonCImpl.reciteRepositoryProvider.get());

          case 11: // com.example.studyassistant.ui.resource.ResourceViewModel 
          return (T) new ResourceViewModel(singletonCImpl.resourceRepositoryProvider.get(), singletonCImpl.userRepositoryProvider.get());

          case 12: // com.example.studyassistant.ui.settings.SettingsViewModel 
          return (T) new SettingsViewModel(singletonCImpl.userRepositoryProvider.get());

          case 13: // com.example.studyassistant.ui.settings.WhiteNoiseViewModel 
          return (T) new WhiteNoiseViewModel(singletonCImpl.whiteNoisePlayerProvider.get());

          case 14: // com.example.studyassistant.ui.settings.WordBookViewModel 
          return (T) new WordBookViewModel(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule), singletonCImpl.userRepositoryProvider.get(), singletonCImpl.wordRepositoryProvider.get());

          case 15: // com.example.studyassistant.ui.word.WordViewModel 
          return (T) new WordViewModel(singletonCImpl.userRepositoryProvider.get(), singletonCImpl.wordRepositoryProvider.get(), singletonCImpl.goalRepositoryProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ActivityRetainedCImpl extends StudyAssistantApp_HiltComponents.ActivityRetainedC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl = this;

    private Provider<ActivityRetainedLifecycle> provideActivityRetainedLifecycleProvider;

    private ActivityRetainedCImpl(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;

      initialize();

    }

    @SuppressWarnings("unchecked")
    private void initialize() {
      this.provideActivityRetainedLifecycleProvider = DoubleCheck.provider(new SwitchingProvider<ActivityRetainedLifecycle>(singletonCImpl, activityRetainedCImpl, 0));
    }

    @Override
    public ActivityComponentBuilder activityComponentBuilder() {
      return new ActivityCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public ActivityRetainedLifecycle getActivityRetainedLifecycle() {
      return provideActivityRetainedLifecycleProvider.get();
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // dagger.hilt.android.ActivityRetainedLifecycle 
          return (T) ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory.provideActivityRetainedLifecycle();

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ServiceCImpl extends StudyAssistantApp_HiltComponents.ServiceC {
    private final SingletonCImpl singletonCImpl;

    private final ServiceCImpl serviceCImpl = this;

    private ServiceCImpl(SingletonCImpl singletonCImpl, Service serviceParam) {
      this.singletonCImpl = singletonCImpl;


    }

    @Override
    public void injectPomodoroService(PomodoroService pomodoroService) {
    }
  }

  private static final class SingletonCImpl extends StudyAssistantApp_HiltComponents.SingletonC {
    private final ApplicationContextModule applicationContextModule;

    private final SingletonCImpl singletonCImpl = this;

    private Provider<AppDatabase> provideDatabaseProvider;

    private Provider<WidgetDataProvider> widgetDataProvider;

    private Provider<AnnotationRepository> annotationRepositoryProvider;

    private Provider<CountdownRepository> countdownRepositoryProvider;

    private Provider<UserRepository> userRepositoryProvider;

    private Provider<GoalRepository> goalRepositoryProvider;

    private Provider<CheckInRepository> checkInRepositoryProvider;

    private Provider<PomodoroRepository> pomodoroRepositoryProvider;

    private Provider<WordRepository> wordRepositoryProvider;

    private Provider<TaskRepository> taskRepositoryProvider;

    private Provider<WidgetRefresher> widgetRefresherProvider;

    private Provider<MemoRepository> memoRepositoryProvider;

    private Provider<MistakeRepository> mistakeRepositoryProvider;

    private Provider<WhiteNoisePlayer> whiteNoisePlayerProvider;

    private Provider<ReciteRepository> reciteRepositoryProvider;

    private Provider<ResourceRepository> resourceRepositoryProvider;

    private SingletonCImpl(ApplicationContextModule applicationContextModuleParam) {
      this.applicationContextModule = applicationContextModuleParam;
      initialize(applicationContextModuleParam);

    }

    private CountdownDao countdownDao() {
      return DatabaseModule_ProvideCountdownDaoFactory.provideCountdownDao(provideDatabaseProvider.get());
    }

    private TaskDao taskDao() {
      return DatabaseModule_ProvideTaskDaoFactory.provideTaskDao(provideDatabaseProvider.get());
    }

    private CheckInDao checkInDao() {
      return DatabaseModule_ProvideCheckInDaoFactory.provideCheckInDao(provideDatabaseProvider.get());
    }

    private PomodoroDao pomodoroDao() {
      return DatabaseModule_ProvidePomodoroDaoFactory.providePomodoroDao(provideDatabaseProvider.get());
    }

    private UserSettingsDao userSettingsDao() {
      return DatabaseModule_ProvideUserSettingsDaoFactory.provideUserSettingsDao(provideDatabaseProvider.get());
    }

    private AnnotationDao annotationDao() {
      return DatabaseModule_ProvideAnnotationDaoFactory.provideAnnotationDao(provideDatabaseProvider.get());
    }

    private GoalDao goalDao() {
      return DatabaseModule_ProvideGoalDaoFactory.provideGoalDao(provideDatabaseProvider.get());
    }

    private WordDao wordDao() {
      return DatabaseModule_ProvideWordDaoFactory.provideWordDao(provideDatabaseProvider.get());
    }

    private MemoDao memoDao() {
      return DatabaseModule_ProvideMemoDaoFactory.provideMemoDao(provideDatabaseProvider.get());
    }

    private MistakeDao mistakeDao() {
      return DatabaseModule_ProvideMistakeDaoFactory.provideMistakeDao(provideDatabaseProvider.get());
    }

    private ReciteDao reciteDao() {
      return DatabaseModule_ProvideReciteDaoFactory.provideReciteDao(provideDatabaseProvider.get());
    }

    private ResourceDao resourceDao() {
      return DatabaseModule_ProvideResourceDaoFactory.provideResourceDao(provideDatabaseProvider.get());
    }

    @SuppressWarnings("unchecked")
    private void initialize(final ApplicationContextModule applicationContextModuleParam) {
      this.provideDatabaseProvider = DoubleCheck.provider(new SwitchingProvider<AppDatabase>(singletonCImpl, 1));
      this.widgetDataProvider = DoubleCheck.provider(new SwitchingProvider<WidgetDataProvider>(singletonCImpl, 0));
      this.annotationRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<AnnotationRepository>(singletonCImpl, 2));
      this.countdownRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<CountdownRepository>(singletonCImpl, 3));
      this.userRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<UserRepository>(singletonCImpl, 4));
      this.goalRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<GoalRepository>(singletonCImpl, 5));
      this.checkInRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<CheckInRepository>(singletonCImpl, 6));
      this.pomodoroRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<PomodoroRepository>(singletonCImpl, 7));
      this.wordRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<WordRepository>(singletonCImpl, 8));
      this.taskRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<TaskRepository>(singletonCImpl, 9));
      this.widgetRefresherProvider = DoubleCheck.provider(new SwitchingProvider<WidgetRefresher>(singletonCImpl, 10));
      this.memoRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<MemoRepository>(singletonCImpl, 11));
      this.mistakeRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<MistakeRepository>(singletonCImpl, 12));
      this.whiteNoisePlayerProvider = DoubleCheck.provider(new SwitchingProvider<WhiteNoisePlayer>(singletonCImpl, 13));
      this.reciteRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<ReciteRepository>(singletonCImpl, 14));
      this.resourceRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<ResourceRepository>(singletonCImpl, 15));
    }

    @Override
    public void injectStudyAssistantApp(StudyAssistantApp studyAssistantApp) {
    }

    @Override
    public WidgetDataProvider widgetDataProvider() {
      return widgetDataProvider.get();
    }

    @Override
    public Set<Boolean> getDisableFragmentGetContextFix() {
      return Collections.<Boolean>emptySet();
    }

    @Override
    public ActivityRetainedComponentBuilder retainedComponentBuilder() {
      return new ActivityRetainedCBuilder(singletonCImpl);
    }

    @Override
    public ServiceComponentBuilder serviceComponentBuilder() {
      return new ServiceCBuilder(singletonCImpl);
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.example.studyassistant.widget.WidgetDataProvider 
          return (T) new WidgetDataProvider(singletonCImpl.countdownDao(), singletonCImpl.taskDao(), singletonCImpl.checkInDao(), singletonCImpl.pomodoroDao(), singletonCImpl.userSettingsDao());

          case 1: // com.example.studyassistant.data.local.database.AppDatabase 
          return (T) DatabaseModule_ProvideDatabaseFactory.provideDatabase(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 2: // com.example.studyassistant.data.repository.AnnotationRepository 
          return (T) new AnnotationRepository(singletonCImpl.annotationDao());

          case 3: // com.example.studyassistant.data.repository.CountdownRepository 
          return (T) new CountdownRepository(singletonCImpl.countdownDao());

          case 4: // com.example.studyassistant.data.repository.UserRepository 
          return (T) new UserRepository(singletonCImpl.userSettingsDao());

          case 5: // com.example.studyassistant.data.repository.GoalRepository 
          return (T) new GoalRepository(singletonCImpl.goalDao());

          case 6: // com.example.studyassistant.data.repository.CheckInRepository 
          return (T) new CheckInRepository(singletonCImpl.checkInDao());

          case 7: // com.example.studyassistant.data.repository.PomodoroRepository 
          return (T) new PomodoroRepository(singletonCImpl.pomodoroDao());

          case 8: // com.example.studyassistant.data.repository.WordRepository 
          return (T) new WordRepository(singletonCImpl.wordDao());

          case 9: // com.example.studyassistant.data.repository.TaskRepository 
          return (T) new TaskRepository(singletonCImpl.taskDao());

          case 10: // com.example.studyassistant.widget.WidgetRefresher 
          return (T) new WidgetRefresher(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 11: // com.example.studyassistant.data.repository.MemoRepository 
          return (T) new MemoRepository(singletonCImpl.memoDao());

          case 12: // com.example.studyassistant.data.repository.MistakeRepository 
          return (T) new MistakeRepository(singletonCImpl.mistakeDao());

          case 13: // com.example.studyassistant.service.WhiteNoisePlayer 
          return (T) new WhiteNoisePlayer(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 14: // com.example.studyassistant.data.repository.ReciteRepository 
          return (T) new ReciteRepository(singletonCImpl.reciteDao());

          case 15: // com.example.studyassistant.data.repository.ResourceRepository 
          return (T) new ResourceRepository(singletonCImpl.resourceDao(), ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          default: throw new AssertionError(id);
        }
      }
    }
  }
}
