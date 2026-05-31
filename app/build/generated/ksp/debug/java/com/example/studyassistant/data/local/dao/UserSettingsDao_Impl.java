package com.example.studyassistant.data.local.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.example.studyassistant.data.local.entity.UserSettings;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Integer;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class UserSettingsDao_Impl implements UserSettingsDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<UserSettings> __insertionAdapterOfUserSettings;

  private final EntityDeletionOrUpdateAdapter<UserSettings> __updateAdapterOfUserSettings;

  private final SharedSQLiteStatement __preparedStmtOfUpdateExamMode;

  private final SharedSQLiteStatement __preparedStmtOfUpdateCustomExamName;

  private final SharedSQLiteStatement __preparedStmtOfUpdateExamDate;

  private final SharedSQLiteStatement __preparedStmtOfUpdateThemeId;

  private final SharedSQLiteStatement __preparedStmtOfUpdateDarkMode;

  private final SharedSQLiteStatement __preparedStmtOfUpdateDarkModeFollowSystem;

  private final SharedSQLiteStatement __preparedStmtOfUpdatePomodoroSettings;

  public UserSettingsDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfUserSettings = new EntityInsertionAdapter<UserSettings>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `user_settings` (`id`,`examMode`,`examDate`,`customExamName`,`darkMode`,`darkModeFollowSystem`,`fontSize`,`fontFamily`,`notificationEnabled`,`themeId`,`customPrimaryColor`,`customSecondaryColor`,`cardStyle`,`buttonStyle`,`iconStyle`,`pageTransition`,`animationEnabled`,`checkInButtonShape`,`progressBarStyle`,`pomodoroFocusDuration`,`pomodoroBreakDuration`,`pomodoroLongBreakDuration`,`pomodoroCycles`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final UserSettings entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getExamMode());
        statement.bindLong(3, entity.getExamDate());
        if (entity.getCustomExamName() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getCustomExamName());
        }
        final int _tmp = entity.getDarkMode() ? 1 : 0;
        statement.bindLong(5, _tmp);
        final int _tmp_1 = entity.getDarkModeFollowSystem() ? 1 : 0;
        statement.bindLong(6, _tmp_1);
        statement.bindLong(7, entity.getFontSize());
        statement.bindString(8, entity.getFontFamily());
        final int _tmp_2 = entity.getNotificationEnabled() ? 1 : 0;
        statement.bindLong(9, _tmp_2);
        statement.bindString(10, entity.getThemeId());
        if (entity.getCustomPrimaryColor() == null) {
          statement.bindNull(11);
        } else {
          statement.bindLong(11, entity.getCustomPrimaryColor());
        }
        if (entity.getCustomSecondaryColor() == null) {
          statement.bindNull(12);
        } else {
          statement.bindLong(12, entity.getCustomSecondaryColor());
        }
        statement.bindString(13, entity.getCardStyle());
        statement.bindString(14, entity.getButtonStyle());
        statement.bindString(15, entity.getIconStyle());
        statement.bindString(16, entity.getPageTransition());
        final int _tmp_3 = entity.getAnimationEnabled() ? 1 : 0;
        statement.bindLong(17, _tmp_3);
        statement.bindString(18, entity.getCheckInButtonShape());
        statement.bindString(19, entity.getProgressBarStyle());
        statement.bindLong(20, entity.getPomodoroFocusDuration());
        statement.bindLong(21, entity.getPomodoroBreakDuration());
        statement.bindLong(22, entity.getPomodoroLongBreakDuration());
        statement.bindLong(23, entity.getPomodoroCycles());
      }
    };
    this.__updateAdapterOfUserSettings = new EntityDeletionOrUpdateAdapter<UserSettings>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `user_settings` SET `id` = ?,`examMode` = ?,`examDate` = ?,`customExamName` = ?,`darkMode` = ?,`darkModeFollowSystem` = ?,`fontSize` = ?,`fontFamily` = ?,`notificationEnabled` = ?,`themeId` = ?,`customPrimaryColor` = ?,`customSecondaryColor` = ?,`cardStyle` = ?,`buttonStyle` = ?,`iconStyle` = ?,`pageTransition` = ?,`animationEnabled` = ?,`checkInButtonShape` = ?,`progressBarStyle` = ?,`pomodoroFocusDuration` = ?,`pomodoroBreakDuration` = ?,`pomodoroLongBreakDuration` = ?,`pomodoroCycles` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final UserSettings entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getExamMode());
        statement.bindLong(3, entity.getExamDate());
        if (entity.getCustomExamName() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getCustomExamName());
        }
        final int _tmp = entity.getDarkMode() ? 1 : 0;
        statement.bindLong(5, _tmp);
        final int _tmp_1 = entity.getDarkModeFollowSystem() ? 1 : 0;
        statement.bindLong(6, _tmp_1);
        statement.bindLong(7, entity.getFontSize());
        statement.bindString(8, entity.getFontFamily());
        final int _tmp_2 = entity.getNotificationEnabled() ? 1 : 0;
        statement.bindLong(9, _tmp_2);
        statement.bindString(10, entity.getThemeId());
        if (entity.getCustomPrimaryColor() == null) {
          statement.bindNull(11);
        } else {
          statement.bindLong(11, entity.getCustomPrimaryColor());
        }
        if (entity.getCustomSecondaryColor() == null) {
          statement.bindNull(12);
        } else {
          statement.bindLong(12, entity.getCustomSecondaryColor());
        }
        statement.bindString(13, entity.getCardStyle());
        statement.bindString(14, entity.getButtonStyle());
        statement.bindString(15, entity.getIconStyle());
        statement.bindString(16, entity.getPageTransition());
        final int _tmp_3 = entity.getAnimationEnabled() ? 1 : 0;
        statement.bindLong(17, _tmp_3);
        statement.bindString(18, entity.getCheckInButtonShape());
        statement.bindString(19, entity.getProgressBarStyle());
        statement.bindLong(20, entity.getPomodoroFocusDuration());
        statement.bindLong(21, entity.getPomodoroBreakDuration());
        statement.bindLong(22, entity.getPomodoroLongBreakDuration());
        statement.bindLong(23, entity.getPomodoroCycles());
        statement.bindLong(24, entity.getId());
      }
    };
    this.__preparedStmtOfUpdateExamMode = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE user_settings SET examMode = ? WHERE id = 1";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateCustomExamName = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE user_settings SET customExamName = ? WHERE id = 1";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateExamDate = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE user_settings SET examDate = ? WHERE id = 1";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateThemeId = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE user_settings SET themeId = ? WHERE id = 1";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateDarkMode = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE user_settings SET darkMode = ? WHERE id = 1";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateDarkModeFollowSystem = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE user_settings SET darkModeFollowSystem = ? WHERE id = 1";
        return _query;
      }
    };
    this.__preparedStmtOfUpdatePomodoroSettings = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE user_settings SET pomodoroFocusDuration = ?, pomodoroBreakDuration = ?, pomodoroLongBreakDuration = ?, pomodoroCycles = ? WHERE id = 1";
        return _query;
      }
    };
  }

  @Override
  public Object insertUserSettings(final UserSettings settings,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfUserSettings.insert(settings);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateUserSettings(final UserSettings settings,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfUserSettings.handle(settings);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateExamMode(final String examMode,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateExamMode.acquire();
        int _argIndex = 1;
        _stmt.bindString(_argIndex, examMode);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfUpdateExamMode.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object updateCustomExamName(final String name,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateCustomExamName.acquire();
        int _argIndex = 1;
        if (name == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindString(_argIndex, name);
        }
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfUpdateCustomExamName.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object updateExamDate(final long examDate, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateExamDate.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, examDate);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfUpdateExamDate.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object updateThemeId(final String themeId, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateThemeId.acquire();
        int _argIndex = 1;
        _stmt.bindString(_argIndex, themeId);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfUpdateThemeId.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object updateDarkMode(final boolean darkMode,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateDarkMode.acquire();
        int _argIndex = 1;
        final int _tmp = darkMode ? 1 : 0;
        _stmt.bindLong(_argIndex, _tmp);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfUpdateDarkMode.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object updateDarkModeFollowSystem(final boolean followSystem,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateDarkModeFollowSystem.acquire();
        int _argIndex = 1;
        final int _tmp = followSystem ? 1 : 0;
        _stmt.bindLong(_argIndex, _tmp);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfUpdateDarkModeFollowSystem.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object updatePomodoroSettings(final int focus, final int brk, final int longBreak,
      final int cycles, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdatePomodoroSettings.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, focus);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, brk);
        _argIndex = 3;
        _stmt.bindLong(_argIndex, longBreak);
        _argIndex = 4;
        _stmt.bindLong(_argIndex, cycles);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfUpdatePomodoroSettings.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<UserSettings> getUserSettings() {
    final String _sql = "SELECT * FROM user_settings WHERE id = 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"user_settings"}, new Callable<UserSettings>() {
      @Override
      @Nullable
      public UserSettings call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfExamMode = CursorUtil.getColumnIndexOrThrow(_cursor, "examMode");
          final int _cursorIndexOfExamDate = CursorUtil.getColumnIndexOrThrow(_cursor, "examDate");
          final int _cursorIndexOfCustomExamName = CursorUtil.getColumnIndexOrThrow(_cursor, "customExamName");
          final int _cursorIndexOfDarkMode = CursorUtil.getColumnIndexOrThrow(_cursor, "darkMode");
          final int _cursorIndexOfDarkModeFollowSystem = CursorUtil.getColumnIndexOrThrow(_cursor, "darkModeFollowSystem");
          final int _cursorIndexOfFontSize = CursorUtil.getColumnIndexOrThrow(_cursor, "fontSize");
          final int _cursorIndexOfFontFamily = CursorUtil.getColumnIndexOrThrow(_cursor, "fontFamily");
          final int _cursorIndexOfNotificationEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "notificationEnabled");
          final int _cursorIndexOfThemeId = CursorUtil.getColumnIndexOrThrow(_cursor, "themeId");
          final int _cursorIndexOfCustomPrimaryColor = CursorUtil.getColumnIndexOrThrow(_cursor, "customPrimaryColor");
          final int _cursorIndexOfCustomSecondaryColor = CursorUtil.getColumnIndexOrThrow(_cursor, "customSecondaryColor");
          final int _cursorIndexOfCardStyle = CursorUtil.getColumnIndexOrThrow(_cursor, "cardStyle");
          final int _cursorIndexOfButtonStyle = CursorUtil.getColumnIndexOrThrow(_cursor, "buttonStyle");
          final int _cursorIndexOfIconStyle = CursorUtil.getColumnIndexOrThrow(_cursor, "iconStyle");
          final int _cursorIndexOfPageTransition = CursorUtil.getColumnIndexOrThrow(_cursor, "pageTransition");
          final int _cursorIndexOfAnimationEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "animationEnabled");
          final int _cursorIndexOfCheckInButtonShape = CursorUtil.getColumnIndexOrThrow(_cursor, "checkInButtonShape");
          final int _cursorIndexOfProgressBarStyle = CursorUtil.getColumnIndexOrThrow(_cursor, "progressBarStyle");
          final int _cursorIndexOfPomodoroFocusDuration = CursorUtil.getColumnIndexOrThrow(_cursor, "pomodoroFocusDuration");
          final int _cursorIndexOfPomodoroBreakDuration = CursorUtil.getColumnIndexOrThrow(_cursor, "pomodoroBreakDuration");
          final int _cursorIndexOfPomodoroLongBreakDuration = CursorUtil.getColumnIndexOrThrow(_cursor, "pomodoroLongBreakDuration");
          final int _cursorIndexOfPomodoroCycles = CursorUtil.getColumnIndexOrThrow(_cursor, "pomodoroCycles");
          final UserSettings _result;
          if (_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpExamMode;
            _tmpExamMode = _cursor.getString(_cursorIndexOfExamMode);
            final long _tmpExamDate;
            _tmpExamDate = _cursor.getLong(_cursorIndexOfExamDate);
            final String _tmpCustomExamName;
            if (_cursor.isNull(_cursorIndexOfCustomExamName)) {
              _tmpCustomExamName = null;
            } else {
              _tmpCustomExamName = _cursor.getString(_cursorIndexOfCustomExamName);
            }
            final boolean _tmpDarkMode;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfDarkMode);
            _tmpDarkMode = _tmp != 0;
            final boolean _tmpDarkModeFollowSystem;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfDarkModeFollowSystem);
            _tmpDarkModeFollowSystem = _tmp_1 != 0;
            final int _tmpFontSize;
            _tmpFontSize = _cursor.getInt(_cursorIndexOfFontSize);
            final String _tmpFontFamily;
            _tmpFontFamily = _cursor.getString(_cursorIndexOfFontFamily);
            final boolean _tmpNotificationEnabled;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfNotificationEnabled);
            _tmpNotificationEnabled = _tmp_2 != 0;
            final String _tmpThemeId;
            _tmpThemeId = _cursor.getString(_cursorIndexOfThemeId);
            final Integer _tmpCustomPrimaryColor;
            if (_cursor.isNull(_cursorIndexOfCustomPrimaryColor)) {
              _tmpCustomPrimaryColor = null;
            } else {
              _tmpCustomPrimaryColor = _cursor.getInt(_cursorIndexOfCustomPrimaryColor);
            }
            final Integer _tmpCustomSecondaryColor;
            if (_cursor.isNull(_cursorIndexOfCustomSecondaryColor)) {
              _tmpCustomSecondaryColor = null;
            } else {
              _tmpCustomSecondaryColor = _cursor.getInt(_cursorIndexOfCustomSecondaryColor);
            }
            final String _tmpCardStyle;
            _tmpCardStyle = _cursor.getString(_cursorIndexOfCardStyle);
            final String _tmpButtonStyle;
            _tmpButtonStyle = _cursor.getString(_cursorIndexOfButtonStyle);
            final String _tmpIconStyle;
            _tmpIconStyle = _cursor.getString(_cursorIndexOfIconStyle);
            final String _tmpPageTransition;
            _tmpPageTransition = _cursor.getString(_cursorIndexOfPageTransition);
            final boolean _tmpAnimationEnabled;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfAnimationEnabled);
            _tmpAnimationEnabled = _tmp_3 != 0;
            final String _tmpCheckInButtonShape;
            _tmpCheckInButtonShape = _cursor.getString(_cursorIndexOfCheckInButtonShape);
            final String _tmpProgressBarStyle;
            _tmpProgressBarStyle = _cursor.getString(_cursorIndexOfProgressBarStyle);
            final int _tmpPomodoroFocusDuration;
            _tmpPomodoroFocusDuration = _cursor.getInt(_cursorIndexOfPomodoroFocusDuration);
            final int _tmpPomodoroBreakDuration;
            _tmpPomodoroBreakDuration = _cursor.getInt(_cursorIndexOfPomodoroBreakDuration);
            final int _tmpPomodoroLongBreakDuration;
            _tmpPomodoroLongBreakDuration = _cursor.getInt(_cursorIndexOfPomodoroLongBreakDuration);
            final int _tmpPomodoroCycles;
            _tmpPomodoroCycles = _cursor.getInt(_cursorIndexOfPomodoroCycles);
            _result = new UserSettings(_tmpId,_tmpExamMode,_tmpExamDate,_tmpCustomExamName,_tmpDarkMode,_tmpDarkModeFollowSystem,_tmpFontSize,_tmpFontFamily,_tmpNotificationEnabled,_tmpThemeId,_tmpCustomPrimaryColor,_tmpCustomSecondaryColor,_tmpCardStyle,_tmpButtonStyle,_tmpIconStyle,_tmpPageTransition,_tmpAnimationEnabled,_tmpCheckInButtonShape,_tmpProgressBarStyle,_tmpPomodoroFocusDuration,_tmpPomodoroBreakDuration,_tmpPomodoroLongBreakDuration,_tmpPomodoroCycles);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Object getUserSettingsOnce(final Continuation<? super UserSettings> $completion) {
    final String _sql = "SELECT * FROM user_settings WHERE id = 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<UserSettings>() {
      @Override
      @Nullable
      public UserSettings call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfExamMode = CursorUtil.getColumnIndexOrThrow(_cursor, "examMode");
          final int _cursorIndexOfExamDate = CursorUtil.getColumnIndexOrThrow(_cursor, "examDate");
          final int _cursorIndexOfCustomExamName = CursorUtil.getColumnIndexOrThrow(_cursor, "customExamName");
          final int _cursorIndexOfDarkMode = CursorUtil.getColumnIndexOrThrow(_cursor, "darkMode");
          final int _cursorIndexOfDarkModeFollowSystem = CursorUtil.getColumnIndexOrThrow(_cursor, "darkModeFollowSystem");
          final int _cursorIndexOfFontSize = CursorUtil.getColumnIndexOrThrow(_cursor, "fontSize");
          final int _cursorIndexOfFontFamily = CursorUtil.getColumnIndexOrThrow(_cursor, "fontFamily");
          final int _cursorIndexOfNotificationEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "notificationEnabled");
          final int _cursorIndexOfThemeId = CursorUtil.getColumnIndexOrThrow(_cursor, "themeId");
          final int _cursorIndexOfCustomPrimaryColor = CursorUtil.getColumnIndexOrThrow(_cursor, "customPrimaryColor");
          final int _cursorIndexOfCustomSecondaryColor = CursorUtil.getColumnIndexOrThrow(_cursor, "customSecondaryColor");
          final int _cursorIndexOfCardStyle = CursorUtil.getColumnIndexOrThrow(_cursor, "cardStyle");
          final int _cursorIndexOfButtonStyle = CursorUtil.getColumnIndexOrThrow(_cursor, "buttonStyle");
          final int _cursorIndexOfIconStyle = CursorUtil.getColumnIndexOrThrow(_cursor, "iconStyle");
          final int _cursorIndexOfPageTransition = CursorUtil.getColumnIndexOrThrow(_cursor, "pageTransition");
          final int _cursorIndexOfAnimationEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "animationEnabled");
          final int _cursorIndexOfCheckInButtonShape = CursorUtil.getColumnIndexOrThrow(_cursor, "checkInButtonShape");
          final int _cursorIndexOfProgressBarStyle = CursorUtil.getColumnIndexOrThrow(_cursor, "progressBarStyle");
          final int _cursorIndexOfPomodoroFocusDuration = CursorUtil.getColumnIndexOrThrow(_cursor, "pomodoroFocusDuration");
          final int _cursorIndexOfPomodoroBreakDuration = CursorUtil.getColumnIndexOrThrow(_cursor, "pomodoroBreakDuration");
          final int _cursorIndexOfPomodoroLongBreakDuration = CursorUtil.getColumnIndexOrThrow(_cursor, "pomodoroLongBreakDuration");
          final int _cursorIndexOfPomodoroCycles = CursorUtil.getColumnIndexOrThrow(_cursor, "pomodoroCycles");
          final UserSettings _result;
          if (_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpExamMode;
            _tmpExamMode = _cursor.getString(_cursorIndexOfExamMode);
            final long _tmpExamDate;
            _tmpExamDate = _cursor.getLong(_cursorIndexOfExamDate);
            final String _tmpCustomExamName;
            if (_cursor.isNull(_cursorIndexOfCustomExamName)) {
              _tmpCustomExamName = null;
            } else {
              _tmpCustomExamName = _cursor.getString(_cursorIndexOfCustomExamName);
            }
            final boolean _tmpDarkMode;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfDarkMode);
            _tmpDarkMode = _tmp != 0;
            final boolean _tmpDarkModeFollowSystem;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfDarkModeFollowSystem);
            _tmpDarkModeFollowSystem = _tmp_1 != 0;
            final int _tmpFontSize;
            _tmpFontSize = _cursor.getInt(_cursorIndexOfFontSize);
            final String _tmpFontFamily;
            _tmpFontFamily = _cursor.getString(_cursorIndexOfFontFamily);
            final boolean _tmpNotificationEnabled;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfNotificationEnabled);
            _tmpNotificationEnabled = _tmp_2 != 0;
            final String _tmpThemeId;
            _tmpThemeId = _cursor.getString(_cursorIndexOfThemeId);
            final Integer _tmpCustomPrimaryColor;
            if (_cursor.isNull(_cursorIndexOfCustomPrimaryColor)) {
              _tmpCustomPrimaryColor = null;
            } else {
              _tmpCustomPrimaryColor = _cursor.getInt(_cursorIndexOfCustomPrimaryColor);
            }
            final Integer _tmpCustomSecondaryColor;
            if (_cursor.isNull(_cursorIndexOfCustomSecondaryColor)) {
              _tmpCustomSecondaryColor = null;
            } else {
              _tmpCustomSecondaryColor = _cursor.getInt(_cursorIndexOfCustomSecondaryColor);
            }
            final String _tmpCardStyle;
            _tmpCardStyle = _cursor.getString(_cursorIndexOfCardStyle);
            final String _tmpButtonStyle;
            _tmpButtonStyle = _cursor.getString(_cursorIndexOfButtonStyle);
            final String _tmpIconStyle;
            _tmpIconStyle = _cursor.getString(_cursorIndexOfIconStyle);
            final String _tmpPageTransition;
            _tmpPageTransition = _cursor.getString(_cursorIndexOfPageTransition);
            final boolean _tmpAnimationEnabled;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfAnimationEnabled);
            _tmpAnimationEnabled = _tmp_3 != 0;
            final String _tmpCheckInButtonShape;
            _tmpCheckInButtonShape = _cursor.getString(_cursorIndexOfCheckInButtonShape);
            final String _tmpProgressBarStyle;
            _tmpProgressBarStyle = _cursor.getString(_cursorIndexOfProgressBarStyle);
            final int _tmpPomodoroFocusDuration;
            _tmpPomodoroFocusDuration = _cursor.getInt(_cursorIndexOfPomodoroFocusDuration);
            final int _tmpPomodoroBreakDuration;
            _tmpPomodoroBreakDuration = _cursor.getInt(_cursorIndexOfPomodoroBreakDuration);
            final int _tmpPomodoroLongBreakDuration;
            _tmpPomodoroLongBreakDuration = _cursor.getInt(_cursorIndexOfPomodoroLongBreakDuration);
            final int _tmpPomodoroCycles;
            _tmpPomodoroCycles = _cursor.getInt(_cursorIndexOfPomodoroCycles);
            _result = new UserSettings(_tmpId,_tmpExamMode,_tmpExamDate,_tmpCustomExamName,_tmpDarkMode,_tmpDarkModeFollowSystem,_tmpFontSize,_tmpFontFamily,_tmpNotificationEnabled,_tmpThemeId,_tmpCustomPrimaryColor,_tmpCustomSecondaryColor,_tmpCardStyle,_tmpButtonStyle,_tmpIconStyle,_tmpPageTransition,_tmpAnimationEnabled,_tmpCheckInButtonShape,_tmpProgressBarStyle,_tmpPomodoroFocusDuration,_tmpPomodoroBreakDuration,_tmpPomodoroLongBreakDuration,_tmpPomodoroCycles);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
