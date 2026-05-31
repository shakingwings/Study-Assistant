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
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.example.studyassistant.data.local.entity.MistakeQuestion;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Integer;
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
public final class MistakeDao_Impl implements MistakeDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<MistakeQuestion> __insertionAdapterOfMistakeQuestion;

  private final EntityDeletionOrUpdateAdapter<MistakeQuestion> __deletionAdapterOfMistakeQuestion;

  private final EntityDeletionOrUpdateAdapter<MistakeQuestion> __updateAdapterOfMistakeQuestion;

  public MistakeDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfMistakeQuestion = new EntityInsertionAdapter<MistakeQuestion>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `mistake_questions` (`id`,`examMode`,`subject`,`questionContent`,`answer`,`userAnswer`,`analysis`,`imageUrl`,`createdAt`,`reviewCount`,`nextReviewTime`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final MistakeQuestion entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getExamMode());
        statement.bindString(3, entity.getSubject());
        statement.bindString(4, entity.getQuestionContent());
        statement.bindString(5, entity.getAnswer());
        if (entity.getUserAnswer() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getUserAnswer());
        }
        if (entity.getAnalysis() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getAnalysis());
        }
        if (entity.getImageUrl() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getImageUrl());
        }
        statement.bindLong(9, entity.getCreatedAt());
        statement.bindLong(10, entity.getReviewCount());
        statement.bindLong(11, entity.getNextReviewTime());
      }
    };
    this.__deletionAdapterOfMistakeQuestion = new EntityDeletionOrUpdateAdapter<MistakeQuestion>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `mistake_questions` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final MistakeQuestion entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfMistakeQuestion = new EntityDeletionOrUpdateAdapter<MistakeQuestion>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `mistake_questions` SET `id` = ?,`examMode` = ?,`subject` = ?,`questionContent` = ?,`answer` = ?,`userAnswer` = ?,`analysis` = ?,`imageUrl` = ?,`createdAt` = ?,`reviewCount` = ?,`nextReviewTime` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final MistakeQuestion entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getExamMode());
        statement.bindString(3, entity.getSubject());
        statement.bindString(4, entity.getQuestionContent());
        statement.bindString(5, entity.getAnswer());
        if (entity.getUserAnswer() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getUserAnswer());
        }
        if (entity.getAnalysis() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getAnalysis());
        }
        if (entity.getImageUrl() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getImageUrl());
        }
        statement.bindLong(9, entity.getCreatedAt());
        statement.bindLong(10, entity.getReviewCount());
        statement.bindLong(11, entity.getNextReviewTime());
        statement.bindLong(12, entity.getId());
      }
    };
  }

  @Override
  public Object insertMistake(final MistakeQuestion mistake,
      final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfMistakeQuestion.insertAndReturnId(mistake);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteMistake(final MistakeQuestion mistake,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfMistakeQuestion.handle(mistake);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateMistake(final MistakeQuestion mistake,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfMistakeQuestion.handle(mistake);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<MistakeQuestion>> getAllMistakes(final String examMode) {
    final String _sql = "SELECT * FROM mistake_questions WHERE examMode = ? ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, examMode);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"mistake_questions"}, new Callable<List<MistakeQuestion>>() {
      @Override
      @NonNull
      public List<MistakeQuestion> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfExamMode = CursorUtil.getColumnIndexOrThrow(_cursor, "examMode");
          final int _cursorIndexOfSubject = CursorUtil.getColumnIndexOrThrow(_cursor, "subject");
          final int _cursorIndexOfQuestionContent = CursorUtil.getColumnIndexOrThrow(_cursor, "questionContent");
          final int _cursorIndexOfAnswer = CursorUtil.getColumnIndexOrThrow(_cursor, "answer");
          final int _cursorIndexOfUserAnswer = CursorUtil.getColumnIndexOrThrow(_cursor, "userAnswer");
          final int _cursorIndexOfAnalysis = CursorUtil.getColumnIndexOrThrow(_cursor, "analysis");
          final int _cursorIndexOfImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrl");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfReviewCount = CursorUtil.getColumnIndexOrThrow(_cursor, "reviewCount");
          final int _cursorIndexOfNextReviewTime = CursorUtil.getColumnIndexOrThrow(_cursor, "nextReviewTime");
          final List<MistakeQuestion> _result = new ArrayList<MistakeQuestion>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final MistakeQuestion _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpExamMode;
            _tmpExamMode = _cursor.getString(_cursorIndexOfExamMode);
            final String _tmpSubject;
            _tmpSubject = _cursor.getString(_cursorIndexOfSubject);
            final String _tmpQuestionContent;
            _tmpQuestionContent = _cursor.getString(_cursorIndexOfQuestionContent);
            final String _tmpAnswer;
            _tmpAnswer = _cursor.getString(_cursorIndexOfAnswer);
            final String _tmpUserAnswer;
            if (_cursor.isNull(_cursorIndexOfUserAnswer)) {
              _tmpUserAnswer = null;
            } else {
              _tmpUserAnswer = _cursor.getString(_cursorIndexOfUserAnswer);
            }
            final String _tmpAnalysis;
            if (_cursor.isNull(_cursorIndexOfAnalysis)) {
              _tmpAnalysis = null;
            } else {
              _tmpAnalysis = _cursor.getString(_cursorIndexOfAnalysis);
            }
            final String _tmpImageUrl;
            if (_cursor.isNull(_cursorIndexOfImageUrl)) {
              _tmpImageUrl = null;
            } else {
              _tmpImageUrl = _cursor.getString(_cursorIndexOfImageUrl);
            }
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final int _tmpReviewCount;
            _tmpReviewCount = _cursor.getInt(_cursorIndexOfReviewCount);
            final long _tmpNextReviewTime;
            _tmpNextReviewTime = _cursor.getLong(_cursorIndexOfNextReviewTime);
            _item = new MistakeQuestion(_tmpId,_tmpExamMode,_tmpSubject,_tmpQuestionContent,_tmpAnswer,_tmpUserAnswer,_tmpAnalysis,_tmpImageUrl,_tmpCreatedAt,_tmpReviewCount,_tmpNextReviewTime);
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

  @Override
  public Flow<List<MistakeQuestion>> getMistakesBySubject(final String examMode,
      final String subject) {
    final String _sql = "SELECT * FROM mistake_questions WHERE examMode = ? AND subject = ? ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindString(_argIndex, examMode);
    _argIndex = 2;
    _statement.bindString(_argIndex, subject);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"mistake_questions"}, new Callable<List<MistakeQuestion>>() {
      @Override
      @NonNull
      public List<MistakeQuestion> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfExamMode = CursorUtil.getColumnIndexOrThrow(_cursor, "examMode");
          final int _cursorIndexOfSubject = CursorUtil.getColumnIndexOrThrow(_cursor, "subject");
          final int _cursorIndexOfQuestionContent = CursorUtil.getColumnIndexOrThrow(_cursor, "questionContent");
          final int _cursorIndexOfAnswer = CursorUtil.getColumnIndexOrThrow(_cursor, "answer");
          final int _cursorIndexOfUserAnswer = CursorUtil.getColumnIndexOrThrow(_cursor, "userAnswer");
          final int _cursorIndexOfAnalysis = CursorUtil.getColumnIndexOrThrow(_cursor, "analysis");
          final int _cursorIndexOfImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrl");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfReviewCount = CursorUtil.getColumnIndexOrThrow(_cursor, "reviewCount");
          final int _cursorIndexOfNextReviewTime = CursorUtil.getColumnIndexOrThrow(_cursor, "nextReviewTime");
          final List<MistakeQuestion> _result = new ArrayList<MistakeQuestion>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final MistakeQuestion _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpExamMode;
            _tmpExamMode = _cursor.getString(_cursorIndexOfExamMode);
            final String _tmpSubject;
            _tmpSubject = _cursor.getString(_cursorIndexOfSubject);
            final String _tmpQuestionContent;
            _tmpQuestionContent = _cursor.getString(_cursorIndexOfQuestionContent);
            final String _tmpAnswer;
            _tmpAnswer = _cursor.getString(_cursorIndexOfAnswer);
            final String _tmpUserAnswer;
            if (_cursor.isNull(_cursorIndexOfUserAnswer)) {
              _tmpUserAnswer = null;
            } else {
              _tmpUserAnswer = _cursor.getString(_cursorIndexOfUserAnswer);
            }
            final String _tmpAnalysis;
            if (_cursor.isNull(_cursorIndexOfAnalysis)) {
              _tmpAnalysis = null;
            } else {
              _tmpAnalysis = _cursor.getString(_cursorIndexOfAnalysis);
            }
            final String _tmpImageUrl;
            if (_cursor.isNull(_cursorIndexOfImageUrl)) {
              _tmpImageUrl = null;
            } else {
              _tmpImageUrl = _cursor.getString(_cursorIndexOfImageUrl);
            }
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final int _tmpReviewCount;
            _tmpReviewCount = _cursor.getInt(_cursorIndexOfReviewCount);
            final long _tmpNextReviewTime;
            _tmpNextReviewTime = _cursor.getLong(_cursorIndexOfNextReviewTime);
            _item = new MistakeQuestion(_tmpId,_tmpExamMode,_tmpSubject,_tmpQuestionContent,_tmpAnswer,_tmpUserAnswer,_tmpAnalysis,_tmpImageUrl,_tmpCreatedAt,_tmpReviewCount,_tmpNextReviewTime);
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

  @Override
  public Flow<List<MistakeQuestion>> getMistakesForReview(final String examMode, final long time) {
    final String _sql = "SELECT * FROM mistake_questions WHERE examMode = ? AND nextReviewTime <= ? ORDER BY nextReviewTime ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindString(_argIndex, examMode);
    _argIndex = 2;
    _statement.bindLong(_argIndex, time);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"mistake_questions"}, new Callable<List<MistakeQuestion>>() {
      @Override
      @NonNull
      public List<MistakeQuestion> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfExamMode = CursorUtil.getColumnIndexOrThrow(_cursor, "examMode");
          final int _cursorIndexOfSubject = CursorUtil.getColumnIndexOrThrow(_cursor, "subject");
          final int _cursorIndexOfQuestionContent = CursorUtil.getColumnIndexOrThrow(_cursor, "questionContent");
          final int _cursorIndexOfAnswer = CursorUtil.getColumnIndexOrThrow(_cursor, "answer");
          final int _cursorIndexOfUserAnswer = CursorUtil.getColumnIndexOrThrow(_cursor, "userAnswer");
          final int _cursorIndexOfAnalysis = CursorUtil.getColumnIndexOrThrow(_cursor, "analysis");
          final int _cursorIndexOfImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrl");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfReviewCount = CursorUtil.getColumnIndexOrThrow(_cursor, "reviewCount");
          final int _cursorIndexOfNextReviewTime = CursorUtil.getColumnIndexOrThrow(_cursor, "nextReviewTime");
          final List<MistakeQuestion> _result = new ArrayList<MistakeQuestion>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final MistakeQuestion _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpExamMode;
            _tmpExamMode = _cursor.getString(_cursorIndexOfExamMode);
            final String _tmpSubject;
            _tmpSubject = _cursor.getString(_cursorIndexOfSubject);
            final String _tmpQuestionContent;
            _tmpQuestionContent = _cursor.getString(_cursorIndexOfQuestionContent);
            final String _tmpAnswer;
            _tmpAnswer = _cursor.getString(_cursorIndexOfAnswer);
            final String _tmpUserAnswer;
            if (_cursor.isNull(_cursorIndexOfUserAnswer)) {
              _tmpUserAnswer = null;
            } else {
              _tmpUserAnswer = _cursor.getString(_cursorIndexOfUserAnswer);
            }
            final String _tmpAnalysis;
            if (_cursor.isNull(_cursorIndexOfAnalysis)) {
              _tmpAnalysis = null;
            } else {
              _tmpAnalysis = _cursor.getString(_cursorIndexOfAnalysis);
            }
            final String _tmpImageUrl;
            if (_cursor.isNull(_cursorIndexOfImageUrl)) {
              _tmpImageUrl = null;
            } else {
              _tmpImageUrl = _cursor.getString(_cursorIndexOfImageUrl);
            }
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final int _tmpReviewCount;
            _tmpReviewCount = _cursor.getInt(_cursorIndexOfReviewCount);
            final long _tmpNextReviewTime;
            _tmpNextReviewTime = _cursor.getLong(_cursorIndexOfNextReviewTime);
            _item = new MistakeQuestion(_tmpId,_tmpExamMode,_tmpSubject,_tmpQuestionContent,_tmpAnswer,_tmpUserAnswer,_tmpAnalysis,_tmpImageUrl,_tmpCreatedAt,_tmpReviewCount,_tmpNextReviewTime);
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

  @Override
  public Object getMistakeById(final long id,
      final Continuation<? super MistakeQuestion> $completion) {
    final String _sql = "SELECT * FROM mistake_questions WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<MistakeQuestion>() {
      @Override
      @Nullable
      public MistakeQuestion call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfExamMode = CursorUtil.getColumnIndexOrThrow(_cursor, "examMode");
          final int _cursorIndexOfSubject = CursorUtil.getColumnIndexOrThrow(_cursor, "subject");
          final int _cursorIndexOfQuestionContent = CursorUtil.getColumnIndexOrThrow(_cursor, "questionContent");
          final int _cursorIndexOfAnswer = CursorUtil.getColumnIndexOrThrow(_cursor, "answer");
          final int _cursorIndexOfUserAnswer = CursorUtil.getColumnIndexOrThrow(_cursor, "userAnswer");
          final int _cursorIndexOfAnalysis = CursorUtil.getColumnIndexOrThrow(_cursor, "analysis");
          final int _cursorIndexOfImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrl");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfReviewCount = CursorUtil.getColumnIndexOrThrow(_cursor, "reviewCount");
          final int _cursorIndexOfNextReviewTime = CursorUtil.getColumnIndexOrThrow(_cursor, "nextReviewTime");
          final MistakeQuestion _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpExamMode;
            _tmpExamMode = _cursor.getString(_cursorIndexOfExamMode);
            final String _tmpSubject;
            _tmpSubject = _cursor.getString(_cursorIndexOfSubject);
            final String _tmpQuestionContent;
            _tmpQuestionContent = _cursor.getString(_cursorIndexOfQuestionContent);
            final String _tmpAnswer;
            _tmpAnswer = _cursor.getString(_cursorIndexOfAnswer);
            final String _tmpUserAnswer;
            if (_cursor.isNull(_cursorIndexOfUserAnswer)) {
              _tmpUserAnswer = null;
            } else {
              _tmpUserAnswer = _cursor.getString(_cursorIndexOfUserAnswer);
            }
            final String _tmpAnalysis;
            if (_cursor.isNull(_cursorIndexOfAnalysis)) {
              _tmpAnalysis = null;
            } else {
              _tmpAnalysis = _cursor.getString(_cursorIndexOfAnalysis);
            }
            final String _tmpImageUrl;
            if (_cursor.isNull(_cursorIndexOfImageUrl)) {
              _tmpImageUrl = null;
            } else {
              _tmpImageUrl = _cursor.getString(_cursorIndexOfImageUrl);
            }
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final int _tmpReviewCount;
            _tmpReviewCount = _cursor.getInt(_cursorIndexOfReviewCount);
            final long _tmpNextReviewTime;
            _tmpNextReviewTime = _cursor.getLong(_cursorIndexOfNextReviewTime);
            _result = new MistakeQuestion(_tmpId,_tmpExamMode,_tmpSubject,_tmpQuestionContent,_tmpAnswer,_tmpUserAnswer,_tmpAnalysis,_tmpImageUrl,_tmpCreatedAt,_tmpReviewCount,_tmpNextReviewTime);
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
  public Flow<List<String>> getSubjects(final String examMode) {
    final String _sql = "SELECT DISTINCT subject FROM mistake_questions WHERE examMode = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, examMode);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"mistake_questions"}, new Callable<List<String>>() {
      @Override
      @NonNull
      public List<String> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final List<String> _result = new ArrayList<String>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final String _item;
            _item = _cursor.getString(0);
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

  @Override
  public Flow<Integer> getMistakeCount(final String examMode) {
    final String _sql = "SELECT COUNT(*) FROM mistake_questions WHERE examMode = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, examMode);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"mistake_questions"}, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final int _tmp;
            _tmp = _cursor.getInt(0);
            _result = _tmp;
          } else {
            _result = 0;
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
