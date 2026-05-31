package com.example.studyassistant.data.local.database;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import com.example.studyassistant.data.local.dao.AchievementDao;
import com.example.studyassistant.data.local.dao.AchievementDao_Impl;
import com.example.studyassistant.data.local.dao.AnnotationDao;
import com.example.studyassistant.data.local.dao.AnnotationDao_Impl;
import com.example.studyassistant.data.local.dao.CheckInDao;
import com.example.studyassistant.data.local.dao.CheckInDao_Impl;
import com.example.studyassistant.data.local.dao.CountdownDao;
import com.example.studyassistant.data.local.dao.CountdownDao_Impl;
import com.example.studyassistant.data.local.dao.GoalDao;
import com.example.studyassistant.data.local.dao.GoalDao_Impl;
import com.example.studyassistant.data.local.dao.MemoDao;
import com.example.studyassistant.data.local.dao.MemoDao_Impl;
import com.example.studyassistant.data.local.dao.MistakeDao;
import com.example.studyassistant.data.local.dao.MistakeDao_Impl;
import com.example.studyassistant.data.local.dao.PomodoroDao;
import com.example.studyassistant.data.local.dao.PomodoroDao_Impl;
import com.example.studyassistant.data.local.dao.ReciteDao;
import com.example.studyassistant.data.local.dao.ReciteDao_Impl;
import com.example.studyassistant.data.local.dao.ResourceDao;
import com.example.studyassistant.data.local.dao.ResourceDao_Impl;
import com.example.studyassistant.data.local.dao.TaskDao;
import com.example.studyassistant.data.local.dao.TaskDao_Impl;
import com.example.studyassistant.data.local.dao.UserSettingsDao;
import com.example.studyassistant.data.local.dao.UserSettingsDao_Impl;
import com.example.studyassistant.data.local.dao.WordDao;
import com.example.studyassistant.data.local.dao.WordDao_Impl;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class AppDatabase_Impl extends AppDatabase {
  private volatile UserSettingsDao _userSettingsDao;

  private volatile WordDao _wordDao;

  private volatile TaskDao _taskDao;

  private volatile CheckInDao _checkInDao;

  private volatile PomodoroDao _pomodoroDao;

  private volatile MistakeDao _mistakeDao;

  private volatile ReciteDao _reciteDao;

  private volatile MemoDao _memoDao;

  private volatile CountdownDao _countdownDao;

  private volatile GoalDao _goalDao;

  private volatile ResourceDao _resourceDao;

  private volatile AchievementDao _achievementDao;

  private volatile AnnotationDao _annotationDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(4) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `user_settings` (`id` INTEGER NOT NULL, `examMode` TEXT NOT NULL, `examDate` INTEGER NOT NULL, `customExamName` TEXT, `darkMode` INTEGER NOT NULL, `darkModeFollowSystem` INTEGER NOT NULL, `fontSize` INTEGER NOT NULL, `fontFamily` TEXT NOT NULL, `notificationEnabled` INTEGER NOT NULL, `themeId` TEXT NOT NULL, `customPrimaryColor` INTEGER, `customSecondaryColor` INTEGER, `cardStyle` TEXT NOT NULL, `buttonStyle` TEXT NOT NULL, `iconStyle` TEXT NOT NULL, `pageTransition` TEXT NOT NULL, `animationEnabled` INTEGER NOT NULL, `checkInButtonShape` TEXT NOT NULL, `progressBarStyle` TEXT NOT NULL, `pomodoroFocusDuration` INTEGER NOT NULL, `pomodoroBreakDuration` INTEGER NOT NULL, `pomodoroLongBreakDuration` INTEGER NOT NULL, `pomodoroCycles` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `words` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `examMode` TEXT NOT NULL, `word` TEXT NOT NULL, `phonetic` TEXT, `meaning` TEXT NOT NULL, `example` TEXT, `bookType` TEXT NOT NULL, `masteryLevel` INTEGER NOT NULL, `learnCount` INTEGER NOT NULL, `lastLearnTime` INTEGER NOT NULL, `nextReviewTime` INTEGER NOT NULL, `isCustom` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `tasks` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `examMode` TEXT NOT NULL, `title` TEXT NOT NULL, `description` TEXT, `date` TEXT NOT NULL, `priority` INTEGER NOT NULL, `isCompleted` INTEGER NOT NULL, `isSystemGenerated` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL, `completedAt` INTEGER)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `check_in_records` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `examMode` TEXT NOT NULL, `date` TEXT NOT NULL, `isCheckedIn` INTEGER NOT NULL, `checkInTime` INTEGER NOT NULL, `consecutiveDays` INTEGER NOT NULL, `isSupplement` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `pomodoro_records` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `examMode` TEXT NOT NULL, `date` TEXT NOT NULL, `startTime` INTEGER NOT NULL, `duration` INTEGER NOT NULL, `isCompleted` INTEGER NOT NULL, `breakDuration` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `mistake_questions` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `examMode` TEXT NOT NULL, `subject` TEXT NOT NULL, `questionContent` TEXT NOT NULL, `answer` TEXT NOT NULL, `userAnswer` TEXT, `analysis` TEXT, `imageUrl` TEXT, `createdAt` INTEGER NOT NULL, `reviewCount` INTEGER NOT NULL, `nextReviewTime` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `recite_contents` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `examMode` TEXT NOT NULL, `title` TEXT NOT NULL, `content` TEXT NOT NULL, `category` TEXT NOT NULL, `subject` TEXT, `createdAt` INTEGER NOT NULL, `lastReciteTime` INTEGER NOT NULL, `nextReviewTime` INTEGER NOT NULL, `reciteCount` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `memos` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `examMode` TEXT NOT NULL, `title` TEXT NOT NULL, `content` TEXT NOT NULL, `createdAt` INTEGER NOT NULL, `updatedAt` INTEGER NOT NULL, `isPinned` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `countdowns` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `examMode` TEXT NOT NULL, `title` TEXT NOT NULL, `targetDate` INTEGER NOT NULL, `isExamDate` INTEGER NOT NULL, `color` TEXT NOT NULL, `createdAt` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `learning_goals` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `examMode` TEXT NOT NULL, `date` TEXT NOT NULL, `wordTarget` INTEGER NOT NULL, `wordCompleted` INTEGER NOT NULL, `morningTarget` INTEGER NOT NULL, `morningCompleted` INTEGER NOT NULL, `afternoonTarget` INTEGER NOT NULL, `afternoonCompleted` INTEGER NOT NULL, `eveningTarget` INTEGER NOT NULL, `eveningCompleted` INTEGER NOT NULL, `pomodoroTarget` INTEGER NOT NULL, `pomodoroCompleted` INTEGER NOT NULL, `taskTarget` INTEGER NOT NULL, `taskCompleted` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `study_resources` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `examMode` TEXT NOT NULL, `fileName` TEXT NOT NULL, `filePath` TEXT NOT NULL, `fileType` TEXT NOT NULL, `categoryId` INTEGER NOT NULL, `fileSize` INTEGER NOT NULL, `uri` TEXT NOT NULL, `content` TEXT NOT NULL, `parentFolderId` INTEGER, `sortOrder` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL, `isPinned` INTEGER NOT NULL, `isFavorite` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `resource_categories` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `examMode` TEXT NOT NULL, `name` TEXT NOT NULL, `icon` TEXT, `sortOrder` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `achievements` (`id` TEXT NOT NULL, `name` TEXT NOT NULL, `description` TEXT NOT NULL, `iconResId` INTEGER NOT NULL, `isUnlocked` INTEGER NOT NULL, `unlockedAt` INTEGER, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `pdf_annotations` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `resourceUri` TEXT NOT NULL, `pageIndex` INTEGER NOT NULL, `pathData` TEXT NOT NULL, `color` INTEGER NOT NULL, `strokeWidth` REAL NOT NULL, `annotationType` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'f51a9473ba0589a5a247d7b941288ac7')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `user_settings`");
        db.execSQL("DROP TABLE IF EXISTS `words`");
        db.execSQL("DROP TABLE IF EXISTS `tasks`");
        db.execSQL("DROP TABLE IF EXISTS `check_in_records`");
        db.execSQL("DROP TABLE IF EXISTS `pomodoro_records`");
        db.execSQL("DROP TABLE IF EXISTS `mistake_questions`");
        db.execSQL("DROP TABLE IF EXISTS `recite_contents`");
        db.execSQL("DROP TABLE IF EXISTS `memos`");
        db.execSQL("DROP TABLE IF EXISTS `countdowns`");
        db.execSQL("DROP TABLE IF EXISTS `learning_goals`");
        db.execSQL("DROP TABLE IF EXISTS `study_resources`");
        db.execSQL("DROP TABLE IF EXISTS `resource_categories`");
        db.execSQL("DROP TABLE IF EXISTS `achievements`");
        db.execSQL("DROP TABLE IF EXISTS `pdf_annotations`");
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onDestructiveMigration(db);
          }
        }
      }

      @Override
      public void onCreate(@NonNull final SupportSQLiteDatabase db) {
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onCreate(db);
          }
        }
      }

      @Override
      public void onOpen(@NonNull final SupportSQLiteDatabase db) {
        mDatabase = db;
        internalInitInvalidationTracker(db);
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onOpen(db);
          }
        }
      }

      @Override
      public void onPreMigrate(@NonNull final SupportSQLiteDatabase db) {
        DBUtil.dropFtsSyncTriggers(db);
      }

      @Override
      public void onPostMigrate(@NonNull final SupportSQLiteDatabase db) {
      }

      @Override
      @NonNull
      public RoomOpenHelper.ValidationResult onValidateSchema(
          @NonNull final SupportSQLiteDatabase db) {
        final HashMap<String, TableInfo.Column> _columnsUserSettings = new HashMap<String, TableInfo.Column>(23);
        _columnsUserSettings.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserSettings.put("examMode", new TableInfo.Column("examMode", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserSettings.put("examDate", new TableInfo.Column("examDate", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserSettings.put("customExamName", new TableInfo.Column("customExamName", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserSettings.put("darkMode", new TableInfo.Column("darkMode", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserSettings.put("darkModeFollowSystem", new TableInfo.Column("darkModeFollowSystem", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserSettings.put("fontSize", new TableInfo.Column("fontSize", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserSettings.put("fontFamily", new TableInfo.Column("fontFamily", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserSettings.put("notificationEnabled", new TableInfo.Column("notificationEnabled", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserSettings.put("themeId", new TableInfo.Column("themeId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserSettings.put("customPrimaryColor", new TableInfo.Column("customPrimaryColor", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserSettings.put("customSecondaryColor", new TableInfo.Column("customSecondaryColor", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserSettings.put("cardStyle", new TableInfo.Column("cardStyle", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserSettings.put("buttonStyle", new TableInfo.Column("buttonStyle", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserSettings.put("iconStyle", new TableInfo.Column("iconStyle", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserSettings.put("pageTransition", new TableInfo.Column("pageTransition", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserSettings.put("animationEnabled", new TableInfo.Column("animationEnabled", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserSettings.put("checkInButtonShape", new TableInfo.Column("checkInButtonShape", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserSettings.put("progressBarStyle", new TableInfo.Column("progressBarStyle", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserSettings.put("pomodoroFocusDuration", new TableInfo.Column("pomodoroFocusDuration", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserSettings.put("pomodoroBreakDuration", new TableInfo.Column("pomodoroBreakDuration", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserSettings.put("pomodoroLongBreakDuration", new TableInfo.Column("pomodoroLongBreakDuration", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserSettings.put("pomodoroCycles", new TableInfo.Column("pomodoroCycles", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysUserSettings = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesUserSettings = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoUserSettings = new TableInfo("user_settings", _columnsUserSettings, _foreignKeysUserSettings, _indicesUserSettings);
        final TableInfo _existingUserSettings = TableInfo.read(db, "user_settings");
        if (!_infoUserSettings.equals(_existingUserSettings)) {
          return new RoomOpenHelper.ValidationResult(false, "user_settings(com.example.studyassistant.data.local.entity.UserSettings).\n"
                  + " Expected:\n" + _infoUserSettings + "\n"
                  + " Found:\n" + _existingUserSettings);
        }
        final HashMap<String, TableInfo.Column> _columnsWords = new HashMap<String, TableInfo.Column>(13);
        _columnsWords.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWords.put("examMode", new TableInfo.Column("examMode", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWords.put("word", new TableInfo.Column("word", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWords.put("phonetic", new TableInfo.Column("phonetic", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWords.put("meaning", new TableInfo.Column("meaning", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWords.put("example", new TableInfo.Column("example", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWords.put("bookType", new TableInfo.Column("bookType", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWords.put("masteryLevel", new TableInfo.Column("masteryLevel", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWords.put("learnCount", new TableInfo.Column("learnCount", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWords.put("lastLearnTime", new TableInfo.Column("lastLearnTime", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWords.put("nextReviewTime", new TableInfo.Column("nextReviewTime", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWords.put("isCustom", new TableInfo.Column("isCustom", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWords.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysWords = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesWords = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoWords = new TableInfo("words", _columnsWords, _foreignKeysWords, _indicesWords);
        final TableInfo _existingWords = TableInfo.read(db, "words");
        if (!_infoWords.equals(_existingWords)) {
          return new RoomOpenHelper.ValidationResult(false, "words(com.example.studyassistant.data.local.entity.Word).\n"
                  + " Expected:\n" + _infoWords + "\n"
                  + " Found:\n" + _existingWords);
        }
        final HashMap<String, TableInfo.Column> _columnsTasks = new HashMap<String, TableInfo.Column>(10);
        _columnsTasks.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTasks.put("examMode", new TableInfo.Column("examMode", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTasks.put("title", new TableInfo.Column("title", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTasks.put("description", new TableInfo.Column("description", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTasks.put("date", new TableInfo.Column("date", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTasks.put("priority", new TableInfo.Column("priority", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTasks.put("isCompleted", new TableInfo.Column("isCompleted", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTasks.put("isSystemGenerated", new TableInfo.Column("isSystemGenerated", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTasks.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTasks.put("completedAt", new TableInfo.Column("completedAt", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysTasks = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesTasks = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoTasks = new TableInfo("tasks", _columnsTasks, _foreignKeysTasks, _indicesTasks);
        final TableInfo _existingTasks = TableInfo.read(db, "tasks");
        if (!_infoTasks.equals(_existingTasks)) {
          return new RoomOpenHelper.ValidationResult(false, "tasks(com.example.studyassistant.data.local.entity.Task).\n"
                  + " Expected:\n" + _infoTasks + "\n"
                  + " Found:\n" + _existingTasks);
        }
        final HashMap<String, TableInfo.Column> _columnsCheckInRecords = new HashMap<String, TableInfo.Column>(7);
        _columnsCheckInRecords.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCheckInRecords.put("examMode", new TableInfo.Column("examMode", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCheckInRecords.put("date", new TableInfo.Column("date", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCheckInRecords.put("isCheckedIn", new TableInfo.Column("isCheckedIn", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCheckInRecords.put("checkInTime", new TableInfo.Column("checkInTime", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCheckInRecords.put("consecutiveDays", new TableInfo.Column("consecutiveDays", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCheckInRecords.put("isSupplement", new TableInfo.Column("isSupplement", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysCheckInRecords = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesCheckInRecords = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoCheckInRecords = new TableInfo("check_in_records", _columnsCheckInRecords, _foreignKeysCheckInRecords, _indicesCheckInRecords);
        final TableInfo _existingCheckInRecords = TableInfo.read(db, "check_in_records");
        if (!_infoCheckInRecords.equals(_existingCheckInRecords)) {
          return new RoomOpenHelper.ValidationResult(false, "check_in_records(com.example.studyassistant.data.local.entity.CheckIn).\n"
                  + " Expected:\n" + _infoCheckInRecords + "\n"
                  + " Found:\n" + _existingCheckInRecords);
        }
        final HashMap<String, TableInfo.Column> _columnsPomodoroRecords = new HashMap<String, TableInfo.Column>(7);
        _columnsPomodoroRecords.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPomodoroRecords.put("examMode", new TableInfo.Column("examMode", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPomodoroRecords.put("date", new TableInfo.Column("date", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPomodoroRecords.put("startTime", new TableInfo.Column("startTime", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPomodoroRecords.put("duration", new TableInfo.Column("duration", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPomodoroRecords.put("isCompleted", new TableInfo.Column("isCompleted", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPomodoroRecords.put("breakDuration", new TableInfo.Column("breakDuration", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysPomodoroRecords = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesPomodoroRecords = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoPomodoroRecords = new TableInfo("pomodoro_records", _columnsPomodoroRecords, _foreignKeysPomodoroRecords, _indicesPomodoroRecords);
        final TableInfo _existingPomodoroRecords = TableInfo.read(db, "pomodoro_records");
        if (!_infoPomodoroRecords.equals(_existingPomodoroRecords)) {
          return new RoomOpenHelper.ValidationResult(false, "pomodoro_records(com.example.studyassistant.data.local.entity.PomodoroRecord).\n"
                  + " Expected:\n" + _infoPomodoroRecords + "\n"
                  + " Found:\n" + _existingPomodoroRecords);
        }
        final HashMap<String, TableInfo.Column> _columnsMistakeQuestions = new HashMap<String, TableInfo.Column>(11);
        _columnsMistakeQuestions.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMistakeQuestions.put("examMode", new TableInfo.Column("examMode", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMistakeQuestions.put("subject", new TableInfo.Column("subject", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMistakeQuestions.put("questionContent", new TableInfo.Column("questionContent", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMistakeQuestions.put("answer", new TableInfo.Column("answer", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMistakeQuestions.put("userAnswer", new TableInfo.Column("userAnswer", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMistakeQuestions.put("analysis", new TableInfo.Column("analysis", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMistakeQuestions.put("imageUrl", new TableInfo.Column("imageUrl", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMistakeQuestions.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMistakeQuestions.put("reviewCount", new TableInfo.Column("reviewCount", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMistakeQuestions.put("nextReviewTime", new TableInfo.Column("nextReviewTime", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysMistakeQuestions = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesMistakeQuestions = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoMistakeQuestions = new TableInfo("mistake_questions", _columnsMistakeQuestions, _foreignKeysMistakeQuestions, _indicesMistakeQuestions);
        final TableInfo _existingMistakeQuestions = TableInfo.read(db, "mistake_questions");
        if (!_infoMistakeQuestions.equals(_existingMistakeQuestions)) {
          return new RoomOpenHelper.ValidationResult(false, "mistake_questions(com.example.studyassistant.data.local.entity.MistakeQuestion).\n"
                  + " Expected:\n" + _infoMistakeQuestions + "\n"
                  + " Found:\n" + _existingMistakeQuestions);
        }
        final HashMap<String, TableInfo.Column> _columnsReciteContents = new HashMap<String, TableInfo.Column>(10);
        _columnsReciteContents.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReciteContents.put("examMode", new TableInfo.Column("examMode", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReciteContents.put("title", new TableInfo.Column("title", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReciteContents.put("content", new TableInfo.Column("content", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReciteContents.put("category", new TableInfo.Column("category", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReciteContents.put("subject", new TableInfo.Column("subject", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReciteContents.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReciteContents.put("lastReciteTime", new TableInfo.Column("lastReciteTime", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReciteContents.put("nextReviewTime", new TableInfo.Column("nextReviewTime", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReciteContents.put("reciteCount", new TableInfo.Column("reciteCount", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysReciteContents = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesReciteContents = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoReciteContents = new TableInfo("recite_contents", _columnsReciteContents, _foreignKeysReciteContents, _indicesReciteContents);
        final TableInfo _existingReciteContents = TableInfo.read(db, "recite_contents");
        if (!_infoReciteContents.equals(_existingReciteContents)) {
          return new RoomOpenHelper.ValidationResult(false, "recite_contents(com.example.studyassistant.data.local.entity.ReciteContent).\n"
                  + " Expected:\n" + _infoReciteContents + "\n"
                  + " Found:\n" + _existingReciteContents);
        }
        final HashMap<String, TableInfo.Column> _columnsMemos = new HashMap<String, TableInfo.Column>(7);
        _columnsMemos.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMemos.put("examMode", new TableInfo.Column("examMode", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMemos.put("title", new TableInfo.Column("title", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMemos.put("content", new TableInfo.Column("content", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMemos.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMemos.put("updatedAt", new TableInfo.Column("updatedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMemos.put("isPinned", new TableInfo.Column("isPinned", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysMemos = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesMemos = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoMemos = new TableInfo("memos", _columnsMemos, _foreignKeysMemos, _indicesMemos);
        final TableInfo _existingMemos = TableInfo.read(db, "memos");
        if (!_infoMemos.equals(_existingMemos)) {
          return new RoomOpenHelper.ValidationResult(false, "memos(com.example.studyassistant.data.local.entity.Memo).\n"
                  + " Expected:\n" + _infoMemos + "\n"
                  + " Found:\n" + _existingMemos);
        }
        final HashMap<String, TableInfo.Column> _columnsCountdowns = new HashMap<String, TableInfo.Column>(7);
        _columnsCountdowns.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCountdowns.put("examMode", new TableInfo.Column("examMode", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCountdowns.put("title", new TableInfo.Column("title", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCountdowns.put("targetDate", new TableInfo.Column("targetDate", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCountdowns.put("isExamDate", new TableInfo.Column("isExamDate", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCountdowns.put("color", new TableInfo.Column("color", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCountdowns.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysCountdowns = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesCountdowns = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoCountdowns = new TableInfo("countdowns", _columnsCountdowns, _foreignKeysCountdowns, _indicesCountdowns);
        final TableInfo _existingCountdowns = TableInfo.read(db, "countdowns");
        if (!_infoCountdowns.equals(_existingCountdowns)) {
          return new RoomOpenHelper.ValidationResult(false, "countdowns(com.example.studyassistant.data.local.entity.Countdown).\n"
                  + " Expected:\n" + _infoCountdowns + "\n"
                  + " Found:\n" + _existingCountdowns);
        }
        final HashMap<String, TableInfo.Column> _columnsLearningGoals = new HashMap<String, TableInfo.Column>(15);
        _columnsLearningGoals.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLearningGoals.put("examMode", new TableInfo.Column("examMode", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLearningGoals.put("date", new TableInfo.Column("date", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLearningGoals.put("wordTarget", new TableInfo.Column("wordTarget", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLearningGoals.put("wordCompleted", new TableInfo.Column("wordCompleted", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLearningGoals.put("morningTarget", new TableInfo.Column("morningTarget", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLearningGoals.put("morningCompleted", new TableInfo.Column("morningCompleted", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLearningGoals.put("afternoonTarget", new TableInfo.Column("afternoonTarget", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLearningGoals.put("afternoonCompleted", new TableInfo.Column("afternoonCompleted", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLearningGoals.put("eveningTarget", new TableInfo.Column("eveningTarget", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLearningGoals.put("eveningCompleted", new TableInfo.Column("eveningCompleted", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLearningGoals.put("pomodoroTarget", new TableInfo.Column("pomodoroTarget", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLearningGoals.put("pomodoroCompleted", new TableInfo.Column("pomodoroCompleted", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLearningGoals.put("taskTarget", new TableInfo.Column("taskTarget", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLearningGoals.put("taskCompleted", new TableInfo.Column("taskCompleted", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysLearningGoals = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesLearningGoals = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoLearningGoals = new TableInfo("learning_goals", _columnsLearningGoals, _foreignKeysLearningGoals, _indicesLearningGoals);
        final TableInfo _existingLearningGoals = TableInfo.read(db, "learning_goals");
        if (!_infoLearningGoals.equals(_existingLearningGoals)) {
          return new RoomOpenHelper.ValidationResult(false, "learning_goals(com.example.studyassistant.data.local.entity.LearningGoal).\n"
                  + " Expected:\n" + _infoLearningGoals + "\n"
                  + " Found:\n" + _existingLearningGoals);
        }
        final HashMap<String, TableInfo.Column> _columnsStudyResources = new HashMap<String, TableInfo.Column>(14);
        _columnsStudyResources.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsStudyResources.put("examMode", new TableInfo.Column("examMode", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsStudyResources.put("fileName", new TableInfo.Column("fileName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsStudyResources.put("filePath", new TableInfo.Column("filePath", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsStudyResources.put("fileType", new TableInfo.Column("fileType", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsStudyResources.put("categoryId", new TableInfo.Column("categoryId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsStudyResources.put("fileSize", new TableInfo.Column("fileSize", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsStudyResources.put("uri", new TableInfo.Column("uri", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsStudyResources.put("content", new TableInfo.Column("content", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsStudyResources.put("parentFolderId", new TableInfo.Column("parentFolderId", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsStudyResources.put("sortOrder", new TableInfo.Column("sortOrder", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsStudyResources.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsStudyResources.put("isPinned", new TableInfo.Column("isPinned", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsStudyResources.put("isFavorite", new TableInfo.Column("isFavorite", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysStudyResources = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesStudyResources = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoStudyResources = new TableInfo("study_resources", _columnsStudyResources, _foreignKeysStudyResources, _indicesStudyResources);
        final TableInfo _existingStudyResources = TableInfo.read(db, "study_resources");
        if (!_infoStudyResources.equals(_existingStudyResources)) {
          return new RoomOpenHelper.ValidationResult(false, "study_resources(com.example.studyassistant.data.local.entity.StudyResource).\n"
                  + " Expected:\n" + _infoStudyResources + "\n"
                  + " Found:\n" + _existingStudyResources);
        }
        final HashMap<String, TableInfo.Column> _columnsResourceCategories = new HashMap<String, TableInfo.Column>(6);
        _columnsResourceCategories.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsResourceCategories.put("examMode", new TableInfo.Column("examMode", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsResourceCategories.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsResourceCategories.put("icon", new TableInfo.Column("icon", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsResourceCategories.put("sortOrder", new TableInfo.Column("sortOrder", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsResourceCategories.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysResourceCategories = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesResourceCategories = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoResourceCategories = new TableInfo("resource_categories", _columnsResourceCategories, _foreignKeysResourceCategories, _indicesResourceCategories);
        final TableInfo _existingResourceCategories = TableInfo.read(db, "resource_categories");
        if (!_infoResourceCategories.equals(_existingResourceCategories)) {
          return new RoomOpenHelper.ValidationResult(false, "resource_categories(com.example.studyassistant.data.local.entity.ResourceCategory).\n"
                  + " Expected:\n" + _infoResourceCategories + "\n"
                  + " Found:\n" + _existingResourceCategories);
        }
        final HashMap<String, TableInfo.Column> _columnsAchievements = new HashMap<String, TableInfo.Column>(6);
        _columnsAchievements.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAchievements.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAchievements.put("description", new TableInfo.Column("description", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAchievements.put("iconResId", new TableInfo.Column("iconResId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAchievements.put("isUnlocked", new TableInfo.Column("isUnlocked", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAchievements.put("unlockedAt", new TableInfo.Column("unlockedAt", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysAchievements = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesAchievements = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoAchievements = new TableInfo("achievements", _columnsAchievements, _foreignKeysAchievements, _indicesAchievements);
        final TableInfo _existingAchievements = TableInfo.read(db, "achievements");
        if (!_infoAchievements.equals(_existingAchievements)) {
          return new RoomOpenHelper.ValidationResult(false, "achievements(com.example.studyassistant.data.local.entity.Achievement).\n"
                  + " Expected:\n" + _infoAchievements + "\n"
                  + " Found:\n" + _existingAchievements);
        }
        final HashMap<String, TableInfo.Column> _columnsPdfAnnotations = new HashMap<String, TableInfo.Column>(8);
        _columnsPdfAnnotations.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPdfAnnotations.put("resourceUri", new TableInfo.Column("resourceUri", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPdfAnnotations.put("pageIndex", new TableInfo.Column("pageIndex", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPdfAnnotations.put("pathData", new TableInfo.Column("pathData", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPdfAnnotations.put("color", new TableInfo.Column("color", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPdfAnnotations.put("strokeWidth", new TableInfo.Column("strokeWidth", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPdfAnnotations.put("annotationType", new TableInfo.Column("annotationType", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPdfAnnotations.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysPdfAnnotations = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesPdfAnnotations = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoPdfAnnotations = new TableInfo("pdf_annotations", _columnsPdfAnnotations, _foreignKeysPdfAnnotations, _indicesPdfAnnotations);
        final TableInfo _existingPdfAnnotations = TableInfo.read(db, "pdf_annotations");
        if (!_infoPdfAnnotations.equals(_existingPdfAnnotations)) {
          return new RoomOpenHelper.ValidationResult(false, "pdf_annotations(com.example.studyassistant.data.local.entity.PdfAnnotation).\n"
                  + " Expected:\n" + _infoPdfAnnotations + "\n"
                  + " Found:\n" + _existingPdfAnnotations);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "f51a9473ba0589a5a247d7b941288ac7", "12ee4c2534b7e3ad1784333581ab8f05");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "user_settings","words","tasks","check_in_records","pomodoro_records","mistake_questions","recite_contents","memos","countdowns","learning_goals","study_resources","resource_categories","achievements","pdf_annotations");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    try {
      super.beginTransaction();
      _db.execSQL("DELETE FROM `user_settings`");
      _db.execSQL("DELETE FROM `words`");
      _db.execSQL("DELETE FROM `tasks`");
      _db.execSQL("DELETE FROM `check_in_records`");
      _db.execSQL("DELETE FROM `pomodoro_records`");
      _db.execSQL("DELETE FROM `mistake_questions`");
      _db.execSQL("DELETE FROM `recite_contents`");
      _db.execSQL("DELETE FROM `memos`");
      _db.execSQL("DELETE FROM `countdowns`");
      _db.execSQL("DELETE FROM `learning_goals`");
      _db.execSQL("DELETE FROM `study_resources`");
      _db.execSQL("DELETE FROM `resource_categories`");
      _db.execSQL("DELETE FROM `achievements`");
      _db.execSQL("DELETE FROM `pdf_annotations`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      _db.query("PRAGMA wal_checkpoint(FULL)").close();
      if (!_db.inTransaction()) {
        _db.execSQL("VACUUM");
      }
    }
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(UserSettingsDao.class, UserSettingsDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(WordDao.class, WordDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(TaskDao.class, TaskDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(CheckInDao.class, CheckInDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(PomodoroDao.class, PomodoroDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(MistakeDao.class, MistakeDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(ReciteDao.class, ReciteDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(MemoDao.class, MemoDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(CountdownDao.class, CountdownDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(GoalDao.class, GoalDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(ResourceDao.class, ResourceDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(AchievementDao.class, AchievementDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(AnnotationDao.class, AnnotationDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public UserSettingsDao userDao() {
    if (_userSettingsDao != null) {
      return _userSettingsDao;
    } else {
      synchronized(this) {
        if(_userSettingsDao == null) {
          _userSettingsDao = new UserSettingsDao_Impl(this);
        }
        return _userSettingsDao;
      }
    }
  }

  @Override
  public WordDao wordDao() {
    if (_wordDao != null) {
      return _wordDao;
    } else {
      synchronized(this) {
        if(_wordDao == null) {
          _wordDao = new WordDao_Impl(this);
        }
        return _wordDao;
      }
    }
  }

  @Override
  public TaskDao taskDao() {
    if (_taskDao != null) {
      return _taskDao;
    } else {
      synchronized(this) {
        if(_taskDao == null) {
          _taskDao = new TaskDao_Impl(this);
        }
        return _taskDao;
      }
    }
  }

  @Override
  public CheckInDao checkInDao() {
    if (_checkInDao != null) {
      return _checkInDao;
    } else {
      synchronized(this) {
        if(_checkInDao == null) {
          _checkInDao = new CheckInDao_Impl(this);
        }
        return _checkInDao;
      }
    }
  }

  @Override
  public PomodoroDao pomodoroDao() {
    if (_pomodoroDao != null) {
      return _pomodoroDao;
    } else {
      synchronized(this) {
        if(_pomodoroDao == null) {
          _pomodoroDao = new PomodoroDao_Impl(this);
        }
        return _pomodoroDao;
      }
    }
  }

  @Override
  public MistakeDao mistakeDao() {
    if (_mistakeDao != null) {
      return _mistakeDao;
    } else {
      synchronized(this) {
        if(_mistakeDao == null) {
          _mistakeDao = new MistakeDao_Impl(this);
        }
        return _mistakeDao;
      }
    }
  }

  @Override
  public ReciteDao reciteDao() {
    if (_reciteDao != null) {
      return _reciteDao;
    } else {
      synchronized(this) {
        if(_reciteDao == null) {
          _reciteDao = new ReciteDao_Impl(this);
        }
        return _reciteDao;
      }
    }
  }

  @Override
  public MemoDao memoDao() {
    if (_memoDao != null) {
      return _memoDao;
    } else {
      synchronized(this) {
        if(_memoDao == null) {
          _memoDao = new MemoDao_Impl(this);
        }
        return _memoDao;
      }
    }
  }

  @Override
  public CountdownDao countdownDao() {
    if (_countdownDao != null) {
      return _countdownDao;
    } else {
      synchronized(this) {
        if(_countdownDao == null) {
          _countdownDao = new CountdownDao_Impl(this);
        }
        return _countdownDao;
      }
    }
  }

  @Override
  public GoalDao goalDao() {
    if (_goalDao != null) {
      return _goalDao;
    } else {
      synchronized(this) {
        if(_goalDao == null) {
          _goalDao = new GoalDao_Impl(this);
        }
        return _goalDao;
      }
    }
  }

  @Override
  public ResourceDao resourceDao() {
    if (_resourceDao != null) {
      return _resourceDao;
    } else {
      synchronized(this) {
        if(_resourceDao == null) {
          _resourceDao = new ResourceDao_Impl(this);
        }
        return _resourceDao;
      }
    }
  }

  @Override
  public AchievementDao achievementDao() {
    if (_achievementDao != null) {
      return _achievementDao;
    } else {
      synchronized(this) {
        if(_achievementDao == null) {
          _achievementDao = new AchievementDao_Impl(this);
        }
        return _achievementDao;
      }
    }
  }

  @Override
  public AnnotationDao annotationDao() {
    if (_annotationDao != null) {
      return _annotationDao;
    } else {
      synchronized(this) {
        if(_annotationDao == null) {
          _annotationDao = new AnnotationDao_Impl(this);
        }
        return _annotationDao;
      }
    }
  }
}
