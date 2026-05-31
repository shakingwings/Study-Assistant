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
import com.example.studyassistant.data.local.entity.LearningGoal;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class GoalDao_Impl implements GoalDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<LearningGoal> __insertionAdapterOfLearningGoal;

  private final EntityDeletionOrUpdateAdapter<LearningGoal> __updateAdapterOfLearningGoal;

  private final SharedSQLiteStatement __preparedStmtOfIncrementWordCompleted;

  private final SharedSQLiteStatement __preparedStmtOfIncrementMorningMinutes;

  private final SharedSQLiteStatement __preparedStmtOfIncrementAfternoonMinutes;

  private final SharedSQLiteStatement __preparedStmtOfIncrementEveningMinutes;

  private final SharedSQLiteStatement __preparedStmtOfIncrementPomodoroCompleted;

  private final SharedSQLiteStatement __preparedStmtOfIncrementTaskCompleted;

  public GoalDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfLearningGoal = new EntityInsertionAdapter<LearningGoal>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `learning_goals` (`id`,`examMode`,`date`,`wordTarget`,`wordCompleted`,`morningTarget`,`morningCompleted`,`afternoonTarget`,`afternoonCompleted`,`eveningTarget`,`eveningCompleted`,`pomodoroTarget`,`pomodoroCompleted`,`taskTarget`,`taskCompleted`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final LearningGoal entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getExamMode());
        statement.bindString(3, entity.getDate());
        statement.bindLong(4, entity.getWordTarget());
        statement.bindLong(5, entity.getWordCompleted());
        statement.bindLong(6, entity.getMorningTarget());
        statement.bindLong(7, entity.getMorningCompleted());
        statement.bindLong(8, entity.getAfternoonTarget());
        statement.bindLong(9, entity.getAfternoonCompleted());
        statement.bindLong(10, entity.getEveningTarget());
        statement.bindLong(11, entity.getEveningCompleted());
        statement.bindLong(12, entity.getPomodoroTarget());
        statement.bindLong(13, entity.getPomodoroCompleted());
        statement.bindLong(14, entity.getTaskTarget());
        statement.bindLong(15, entity.getTaskCompleted());
      }
    };
    this.__updateAdapterOfLearningGoal = new EntityDeletionOrUpdateAdapter<LearningGoal>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `learning_goals` SET `id` = ?,`examMode` = ?,`date` = ?,`wordTarget` = ?,`wordCompleted` = ?,`morningTarget` = ?,`morningCompleted` = ?,`afternoonTarget` = ?,`afternoonCompleted` = ?,`eveningTarget` = ?,`eveningCompleted` = ?,`pomodoroTarget` = ?,`pomodoroCompleted` = ?,`taskTarget` = ?,`taskCompleted` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final LearningGoal entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getExamMode());
        statement.bindString(3, entity.getDate());
        statement.bindLong(4, entity.getWordTarget());
        statement.bindLong(5, entity.getWordCompleted());
        statement.bindLong(6, entity.getMorningTarget());
        statement.bindLong(7, entity.getMorningCompleted());
        statement.bindLong(8, entity.getAfternoonTarget());
        statement.bindLong(9, entity.getAfternoonCompleted());
        statement.bindLong(10, entity.getEveningTarget());
        statement.bindLong(11, entity.getEveningCompleted());
        statement.bindLong(12, entity.getPomodoroTarget());
        statement.bindLong(13, entity.getPomodoroCompleted());
        statement.bindLong(14, entity.getTaskTarget());
        statement.bindLong(15, entity.getTaskCompleted());
        statement.bindLong(16, entity.getId());
      }
    };
    this.__preparedStmtOfIncrementWordCompleted = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE learning_goals SET wordCompleted = wordCompleted + ? WHERE examMode = ? AND date = ?";
        return _query;
      }
    };
    this.__preparedStmtOfIncrementMorningMinutes = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE learning_goals SET morningCompleted = morningCompleted + ? WHERE examMode = ? AND date = ?";
        return _query;
      }
    };
    this.__preparedStmtOfIncrementAfternoonMinutes = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE learning_goals SET afternoonCompleted = afternoonCompleted + ? WHERE examMode = ? AND date = ?";
        return _query;
      }
    };
    this.__preparedStmtOfIncrementEveningMinutes = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE learning_goals SET eveningCompleted = eveningCompleted + ? WHERE examMode = ? AND date = ?";
        return _query;
      }
    };
    this.__preparedStmtOfIncrementPomodoroCompleted = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE learning_goals SET pomodoroCompleted = pomodoroCompleted + 1 WHERE examMode = ? AND date = ?";
        return _query;
      }
    };
    this.__preparedStmtOfIncrementTaskCompleted = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE learning_goals SET taskCompleted = taskCompleted + 1 WHERE examMode = ? AND date = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insertGoal(final LearningGoal goal, final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfLearningGoal.insertAndReturnId(goal);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateGoal(final LearningGoal goal, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfLearningGoal.handle(goal);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object incrementWordCompleted(final String examMode, final String date, final int count,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfIncrementWordCompleted.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, count);
        _argIndex = 2;
        _stmt.bindString(_argIndex, examMode);
        _argIndex = 3;
        _stmt.bindString(_argIndex, date);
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
          __preparedStmtOfIncrementWordCompleted.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object incrementMorningMinutes(final String examMode, final String date, final int minutes,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfIncrementMorningMinutes.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, minutes);
        _argIndex = 2;
        _stmt.bindString(_argIndex, examMode);
        _argIndex = 3;
        _stmt.bindString(_argIndex, date);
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
          __preparedStmtOfIncrementMorningMinutes.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object incrementAfternoonMinutes(final String examMode, final String date,
      final int minutes, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfIncrementAfternoonMinutes.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, minutes);
        _argIndex = 2;
        _stmt.bindString(_argIndex, examMode);
        _argIndex = 3;
        _stmt.bindString(_argIndex, date);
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
          __preparedStmtOfIncrementAfternoonMinutes.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object incrementEveningMinutes(final String examMode, final String date, final int minutes,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfIncrementEveningMinutes.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, minutes);
        _argIndex = 2;
        _stmt.bindString(_argIndex, examMode);
        _argIndex = 3;
        _stmt.bindString(_argIndex, date);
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
          __preparedStmtOfIncrementEveningMinutes.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object incrementPomodoroCompleted(final String examMode, final String date,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfIncrementPomodoroCompleted.acquire();
        int _argIndex = 1;
        _stmt.bindString(_argIndex, examMode);
        _argIndex = 2;
        _stmt.bindString(_argIndex, date);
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
          __preparedStmtOfIncrementPomodoroCompleted.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object incrementTaskCompleted(final String examMode, final String date,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfIncrementTaskCompleted.acquire();
        int _argIndex = 1;
        _stmt.bindString(_argIndex, examMode);
        _argIndex = 2;
        _stmt.bindString(_argIndex, date);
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
          __preparedStmtOfIncrementTaskCompleted.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<LearningGoal> getGoalByDate(final String examMode, final String date) {
    final String _sql = "SELECT * FROM learning_goals WHERE examMode = ? AND date = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindString(_argIndex, examMode);
    _argIndex = 2;
    _statement.bindString(_argIndex, date);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"learning_goals"}, new Callable<LearningGoal>() {
      @Override
      @Nullable
      public LearningGoal call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfExamMode = CursorUtil.getColumnIndexOrThrow(_cursor, "examMode");
          final int _cursorIndexOfDate = CursorUtil.getColumnIndexOrThrow(_cursor, "date");
          final int _cursorIndexOfWordTarget = CursorUtil.getColumnIndexOrThrow(_cursor, "wordTarget");
          final int _cursorIndexOfWordCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "wordCompleted");
          final int _cursorIndexOfMorningTarget = CursorUtil.getColumnIndexOrThrow(_cursor, "morningTarget");
          final int _cursorIndexOfMorningCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "morningCompleted");
          final int _cursorIndexOfAfternoonTarget = CursorUtil.getColumnIndexOrThrow(_cursor, "afternoonTarget");
          final int _cursorIndexOfAfternoonCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "afternoonCompleted");
          final int _cursorIndexOfEveningTarget = CursorUtil.getColumnIndexOrThrow(_cursor, "eveningTarget");
          final int _cursorIndexOfEveningCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "eveningCompleted");
          final int _cursorIndexOfPomodoroTarget = CursorUtil.getColumnIndexOrThrow(_cursor, "pomodoroTarget");
          final int _cursorIndexOfPomodoroCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "pomodoroCompleted");
          final int _cursorIndexOfTaskTarget = CursorUtil.getColumnIndexOrThrow(_cursor, "taskTarget");
          final int _cursorIndexOfTaskCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "taskCompleted");
          final LearningGoal _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpExamMode;
            _tmpExamMode = _cursor.getString(_cursorIndexOfExamMode);
            final String _tmpDate;
            _tmpDate = _cursor.getString(_cursorIndexOfDate);
            final int _tmpWordTarget;
            _tmpWordTarget = _cursor.getInt(_cursorIndexOfWordTarget);
            final int _tmpWordCompleted;
            _tmpWordCompleted = _cursor.getInt(_cursorIndexOfWordCompleted);
            final int _tmpMorningTarget;
            _tmpMorningTarget = _cursor.getInt(_cursorIndexOfMorningTarget);
            final int _tmpMorningCompleted;
            _tmpMorningCompleted = _cursor.getInt(_cursorIndexOfMorningCompleted);
            final int _tmpAfternoonTarget;
            _tmpAfternoonTarget = _cursor.getInt(_cursorIndexOfAfternoonTarget);
            final int _tmpAfternoonCompleted;
            _tmpAfternoonCompleted = _cursor.getInt(_cursorIndexOfAfternoonCompleted);
            final int _tmpEveningTarget;
            _tmpEveningTarget = _cursor.getInt(_cursorIndexOfEveningTarget);
            final int _tmpEveningCompleted;
            _tmpEveningCompleted = _cursor.getInt(_cursorIndexOfEveningCompleted);
            final int _tmpPomodoroTarget;
            _tmpPomodoroTarget = _cursor.getInt(_cursorIndexOfPomodoroTarget);
            final int _tmpPomodoroCompleted;
            _tmpPomodoroCompleted = _cursor.getInt(_cursorIndexOfPomodoroCompleted);
            final int _tmpTaskTarget;
            _tmpTaskTarget = _cursor.getInt(_cursorIndexOfTaskTarget);
            final int _tmpTaskCompleted;
            _tmpTaskCompleted = _cursor.getInt(_cursorIndexOfTaskCompleted);
            _result = new LearningGoal(_tmpId,_tmpExamMode,_tmpDate,_tmpWordTarget,_tmpWordCompleted,_tmpMorningTarget,_tmpMorningCompleted,_tmpAfternoonTarget,_tmpAfternoonCompleted,_tmpEveningTarget,_tmpEveningCompleted,_tmpPomodoroTarget,_tmpPomodoroCompleted,_tmpTaskTarget,_tmpTaskCompleted);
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
  public Object getGoalByDateOnce(final String examMode, final String date,
      final Continuation<? super LearningGoal> $completion) {
    final String _sql = "SELECT * FROM learning_goals WHERE examMode = ? AND date = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindString(_argIndex, examMode);
    _argIndex = 2;
    _statement.bindString(_argIndex, date);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<LearningGoal>() {
      @Override
      @Nullable
      public LearningGoal call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfExamMode = CursorUtil.getColumnIndexOrThrow(_cursor, "examMode");
          final int _cursorIndexOfDate = CursorUtil.getColumnIndexOrThrow(_cursor, "date");
          final int _cursorIndexOfWordTarget = CursorUtil.getColumnIndexOrThrow(_cursor, "wordTarget");
          final int _cursorIndexOfWordCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "wordCompleted");
          final int _cursorIndexOfMorningTarget = CursorUtil.getColumnIndexOrThrow(_cursor, "morningTarget");
          final int _cursorIndexOfMorningCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "morningCompleted");
          final int _cursorIndexOfAfternoonTarget = CursorUtil.getColumnIndexOrThrow(_cursor, "afternoonTarget");
          final int _cursorIndexOfAfternoonCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "afternoonCompleted");
          final int _cursorIndexOfEveningTarget = CursorUtil.getColumnIndexOrThrow(_cursor, "eveningTarget");
          final int _cursorIndexOfEveningCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "eveningCompleted");
          final int _cursorIndexOfPomodoroTarget = CursorUtil.getColumnIndexOrThrow(_cursor, "pomodoroTarget");
          final int _cursorIndexOfPomodoroCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "pomodoroCompleted");
          final int _cursorIndexOfTaskTarget = CursorUtil.getColumnIndexOrThrow(_cursor, "taskTarget");
          final int _cursorIndexOfTaskCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "taskCompleted");
          final LearningGoal _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpExamMode;
            _tmpExamMode = _cursor.getString(_cursorIndexOfExamMode);
            final String _tmpDate;
            _tmpDate = _cursor.getString(_cursorIndexOfDate);
            final int _tmpWordTarget;
            _tmpWordTarget = _cursor.getInt(_cursorIndexOfWordTarget);
            final int _tmpWordCompleted;
            _tmpWordCompleted = _cursor.getInt(_cursorIndexOfWordCompleted);
            final int _tmpMorningTarget;
            _tmpMorningTarget = _cursor.getInt(_cursorIndexOfMorningTarget);
            final int _tmpMorningCompleted;
            _tmpMorningCompleted = _cursor.getInt(_cursorIndexOfMorningCompleted);
            final int _tmpAfternoonTarget;
            _tmpAfternoonTarget = _cursor.getInt(_cursorIndexOfAfternoonTarget);
            final int _tmpAfternoonCompleted;
            _tmpAfternoonCompleted = _cursor.getInt(_cursorIndexOfAfternoonCompleted);
            final int _tmpEveningTarget;
            _tmpEveningTarget = _cursor.getInt(_cursorIndexOfEveningTarget);
            final int _tmpEveningCompleted;
            _tmpEveningCompleted = _cursor.getInt(_cursorIndexOfEveningCompleted);
            final int _tmpPomodoroTarget;
            _tmpPomodoroTarget = _cursor.getInt(_cursorIndexOfPomodoroTarget);
            final int _tmpPomodoroCompleted;
            _tmpPomodoroCompleted = _cursor.getInt(_cursorIndexOfPomodoroCompleted);
            final int _tmpTaskTarget;
            _tmpTaskTarget = _cursor.getInt(_cursorIndexOfTaskTarget);
            final int _tmpTaskCompleted;
            _tmpTaskCompleted = _cursor.getInt(_cursorIndexOfTaskCompleted);
            _result = new LearningGoal(_tmpId,_tmpExamMode,_tmpDate,_tmpWordTarget,_tmpWordCompleted,_tmpMorningTarget,_tmpMorningCompleted,_tmpAfternoonTarget,_tmpAfternoonCompleted,_tmpEveningTarget,_tmpEveningCompleted,_tmpPomodoroTarget,_tmpPomodoroCompleted,_tmpTaskTarget,_tmpTaskCompleted);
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

  @Override
  public Flow<List<LearningGoal>> getRecentGoals(final String examMode, final int limit) {
    final String _sql = "SELECT * FROM learning_goals WHERE examMode = ? ORDER BY date DESC LIMIT ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindString(_argIndex, examMode);
    _argIndex = 2;
    _statement.bindLong(_argIndex, limit);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"learning_goals"}, new Callable<List<LearningGoal>>() {
      @Override
      @NonNull
      public List<LearningGoal> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfExamMode = CursorUtil.getColumnIndexOrThrow(_cursor, "examMode");
          final int _cursorIndexOfDate = CursorUtil.getColumnIndexOrThrow(_cursor, "date");
          final int _cursorIndexOfWordTarget = CursorUtil.getColumnIndexOrThrow(_cursor, "wordTarget");
          final int _cursorIndexOfWordCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "wordCompleted");
          final int _cursorIndexOfMorningTarget = CursorUtil.getColumnIndexOrThrow(_cursor, "morningTarget");
          final int _cursorIndexOfMorningCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "morningCompleted");
          final int _cursorIndexOfAfternoonTarget = CursorUtil.getColumnIndexOrThrow(_cursor, "afternoonTarget");
          final int _cursorIndexOfAfternoonCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "afternoonCompleted");
          final int _cursorIndexOfEveningTarget = CursorUtil.getColumnIndexOrThrow(_cursor, "eveningTarget");
          final int _cursorIndexOfEveningCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "eveningCompleted");
          final int _cursorIndexOfPomodoroTarget = CursorUtil.getColumnIndexOrThrow(_cursor, "pomodoroTarget");
          final int _cursorIndexOfPomodoroCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "pomodoroCompleted");
          final int _cursorIndexOfTaskTarget = CursorUtil.getColumnIndexOrThrow(_cursor, "taskTarget");
          final int _cursorIndexOfTaskCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "taskCompleted");
          final List<LearningGoal> _result = new ArrayList<LearningGoal>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final LearningGoal _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpExamMode;
            _tmpExamMode = _cursor.getString(_cursorIndexOfExamMode);
            final String _tmpDate;
            _tmpDate = _cursor.getString(_cursorIndexOfDate);
            final int _tmpWordTarget;
            _tmpWordTarget = _cursor.getInt(_cursorIndexOfWordTarget);
            final int _tmpWordCompleted;
            _tmpWordCompleted = _cursor.getInt(_cursorIndexOfWordCompleted);
            final int _tmpMorningTarget;
            _tmpMorningTarget = _cursor.getInt(_cursorIndexOfMorningTarget);
            final int _tmpMorningCompleted;
            _tmpMorningCompleted = _cursor.getInt(_cursorIndexOfMorningCompleted);
            final int _tmpAfternoonTarget;
            _tmpAfternoonTarget = _cursor.getInt(_cursorIndexOfAfternoonTarget);
            final int _tmpAfternoonCompleted;
            _tmpAfternoonCompleted = _cursor.getInt(_cursorIndexOfAfternoonCompleted);
            final int _tmpEveningTarget;
            _tmpEveningTarget = _cursor.getInt(_cursorIndexOfEveningTarget);
            final int _tmpEveningCompleted;
            _tmpEveningCompleted = _cursor.getInt(_cursorIndexOfEveningCompleted);
            final int _tmpPomodoroTarget;
            _tmpPomodoroTarget = _cursor.getInt(_cursorIndexOfPomodoroTarget);
            final int _tmpPomodoroCompleted;
            _tmpPomodoroCompleted = _cursor.getInt(_cursorIndexOfPomodoroCompleted);
            final int _tmpTaskTarget;
            _tmpTaskTarget = _cursor.getInt(_cursorIndexOfTaskTarget);
            final int _tmpTaskCompleted;
            _tmpTaskCompleted = _cursor.getInt(_cursorIndexOfTaskCompleted);
            _item = new LearningGoal(_tmpId,_tmpExamMode,_tmpDate,_tmpWordTarget,_tmpWordCompleted,_tmpMorningTarget,_tmpMorningCompleted,_tmpAfternoonTarget,_tmpAfternoonCompleted,_tmpEveningTarget,_tmpEveningCompleted,_tmpPomodoroTarget,_tmpPomodoroCompleted,_tmpTaskTarget,_tmpTaskCompleted);
            _result.add(_item);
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

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
