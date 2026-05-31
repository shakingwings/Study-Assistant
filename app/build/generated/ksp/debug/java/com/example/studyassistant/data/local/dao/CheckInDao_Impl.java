package com.example.studyassistant.data.local.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.example.studyassistant.data.local.entity.CheckIn;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Integer;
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
public final class CheckInDao_Impl implements CheckInDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<CheckIn> __insertionAdapterOfCheckIn;

  private final SharedSQLiteStatement __preparedStmtOfMarkAsSupplement;

  public CheckInDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfCheckIn = new EntityInsertionAdapter<CheckIn>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `check_in_records` (`id`,`examMode`,`date`,`isCheckedIn`,`checkInTime`,`consecutiveDays`,`isSupplement`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final CheckIn entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getExamMode());
        statement.bindString(3, entity.getDate());
        final int _tmp = entity.isCheckedIn() ? 1 : 0;
        statement.bindLong(4, _tmp);
        statement.bindLong(5, entity.getCheckInTime());
        statement.bindLong(6, entity.getConsecutiveDays());
        final int _tmp_1 = entity.isSupplement() ? 1 : 0;
        statement.bindLong(7, _tmp_1);
      }
    };
    this.__preparedStmtOfMarkAsSupplement = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE check_in_records SET isSupplement = 1 WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insertCheckIn(final CheckIn checkIn, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfCheckIn.insert(checkIn);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object markAsSupplement(final long id, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfMarkAsSupplement.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, id);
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
          __preparedStmtOfMarkAsSupplement.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object getCheckInByDate(final String examMode, final String date,
      final Continuation<? super CheckIn> $completion) {
    final String _sql = "SELECT * FROM check_in_records WHERE examMode = ? AND date = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindString(_argIndex, examMode);
    _argIndex = 2;
    _statement.bindString(_argIndex, date);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<CheckIn>() {
      @Override
      @Nullable
      public CheckIn call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfExamMode = CursorUtil.getColumnIndexOrThrow(_cursor, "examMode");
          final int _cursorIndexOfDate = CursorUtil.getColumnIndexOrThrow(_cursor, "date");
          final int _cursorIndexOfIsCheckedIn = CursorUtil.getColumnIndexOrThrow(_cursor, "isCheckedIn");
          final int _cursorIndexOfCheckInTime = CursorUtil.getColumnIndexOrThrow(_cursor, "checkInTime");
          final int _cursorIndexOfConsecutiveDays = CursorUtil.getColumnIndexOrThrow(_cursor, "consecutiveDays");
          final int _cursorIndexOfIsSupplement = CursorUtil.getColumnIndexOrThrow(_cursor, "isSupplement");
          final CheckIn _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpExamMode;
            _tmpExamMode = _cursor.getString(_cursorIndexOfExamMode);
            final String _tmpDate;
            _tmpDate = _cursor.getString(_cursorIndexOfDate);
            final boolean _tmpIsCheckedIn;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsCheckedIn);
            _tmpIsCheckedIn = _tmp != 0;
            final long _tmpCheckInTime;
            _tmpCheckInTime = _cursor.getLong(_cursorIndexOfCheckInTime);
            final int _tmpConsecutiveDays;
            _tmpConsecutiveDays = _cursor.getInt(_cursorIndexOfConsecutiveDays);
            final boolean _tmpIsSupplement;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsSupplement);
            _tmpIsSupplement = _tmp_1 != 0;
            _result = new CheckIn(_tmpId,_tmpExamMode,_tmpDate,_tmpIsCheckedIn,_tmpCheckInTime,_tmpConsecutiveDays,_tmpIsSupplement);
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
  public Flow<CheckIn> getCheckInByDateFlow(final String examMode, final String date) {
    final String _sql = "SELECT * FROM check_in_records WHERE examMode = ? AND date = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindString(_argIndex, examMode);
    _argIndex = 2;
    _statement.bindString(_argIndex, date);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"check_in_records"}, new Callable<CheckIn>() {
      @Override
      @Nullable
      public CheckIn call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfExamMode = CursorUtil.getColumnIndexOrThrow(_cursor, "examMode");
          final int _cursorIndexOfDate = CursorUtil.getColumnIndexOrThrow(_cursor, "date");
          final int _cursorIndexOfIsCheckedIn = CursorUtil.getColumnIndexOrThrow(_cursor, "isCheckedIn");
          final int _cursorIndexOfCheckInTime = CursorUtil.getColumnIndexOrThrow(_cursor, "checkInTime");
          final int _cursorIndexOfConsecutiveDays = CursorUtil.getColumnIndexOrThrow(_cursor, "consecutiveDays");
          final int _cursorIndexOfIsSupplement = CursorUtil.getColumnIndexOrThrow(_cursor, "isSupplement");
          final CheckIn _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpExamMode;
            _tmpExamMode = _cursor.getString(_cursorIndexOfExamMode);
            final String _tmpDate;
            _tmpDate = _cursor.getString(_cursorIndexOfDate);
            final boolean _tmpIsCheckedIn;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsCheckedIn);
            _tmpIsCheckedIn = _tmp != 0;
            final long _tmpCheckInTime;
            _tmpCheckInTime = _cursor.getLong(_cursorIndexOfCheckInTime);
            final int _tmpConsecutiveDays;
            _tmpConsecutiveDays = _cursor.getInt(_cursorIndexOfConsecutiveDays);
            final boolean _tmpIsSupplement;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsSupplement);
            _tmpIsSupplement = _tmp_1 != 0;
            _result = new CheckIn(_tmpId,_tmpExamMode,_tmpDate,_tmpIsCheckedIn,_tmpCheckInTime,_tmpConsecutiveDays,_tmpIsSupplement);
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
  public Flow<List<CheckIn>> getAllCheckIns(final String examMode) {
    final String _sql = "SELECT * FROM check_in_records WHERE examMode = ? ORDER BY date DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, examMode);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"check_in_records"}, new Callable<List<CheckIn>>() {
      @Override
      @NonNull
      public List<CheckIn> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfExamMode = CursorUtil.getColumnIndexOrThrow(_cursor, "examMode");
          final int _cursorIndexOfDate = CursorUtil.getColumnIndexOrThrow(_cursor, "date");
          final int _cursorIndexOfIsCheckedIn = CursorUtil.getColumnIndexOrThrow(_cursor, "isCheckedIn");
          final int _cursorIndexOfCheckInTime = CursorUtil.getColumnIndexOrThrow(_cursor, "checkInTime");
          final int _cursorIndexOfConsecutiveDays = CursorUtil.getColumnIndexOrThrow(_cursor, "consecutiveDays");
          final int _cursorIndexOfIsSupplement = CursorUtil.getColumnIndexOrThrow(_cursor, "isSupplement");
          final List<CheckIn> _result = new ArrayList<CheckIn>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final CheckIn _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpExamMode;
            _tmpExamMode = _cursor.getString(_cursorIndexOfExamMode);
            final String _tmpDate;
            _tmpDate = _cursor.getString(_cursorIndexOfDate);
            final boolean _tmpIsCheckedIn;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsCheckedIn);
            _tmpIsCheckedIn = _tmp != 0;
            final long _tmpCheckInTime;
            _tmpCheckInTime = _cursor.getLong(_cursorIndexOfCheckInTime);
            final int _tmpConsecutiveDays;
            _tmpConsecutiveDays = _cursor.getInt(_cursorIndexOfConsecutiveDays);
            final boolean _tmpIsSupplement;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsSupplement);
            _tmpIsSupplement = _tmp_1 != 0;
            _item = new CheckIn(_tmpId,_tmpExamMode,_tmpDate,_tmpIsCheckedIn,_tmpCheckInTime,_tmpConsecutiveDays,_tmpIsSupplement);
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
  public Flow<List<CheckIn>> getCheckInsByDateRange(final String examMode, final String startDate,
      final String endDate) {
    final String _sql = "SELECT * FROM check_in_records WHERE examMode = ? AND date BETWEEN ? AND ? ORDER BY date ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 3);
    int _argIndex = 1;
    _statement.bindString(_argIndex, examMode);
    _argIndex = 2;
    _statement.bindString(_argIndex, startDate);
    _argIndex = 3;
    _statement.bindString(_argIndex, endDate);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"check_in_records"}, new Callable<List<CheckIn>>() {
      @Override
      @NonNull
      public List<CheckIn> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfExamMode = CursorUtil.getColumnIndexOrThrow(_cursor, "examMode");
          final int _cursorIndexOfDate = CursorUtil.getColumnIndexOrThrow(_cursor, "date");
          final int _cursorIndexOfIsCheckedIn = CursorUtil.getColumnIndexOrThrow(_cursor, "isCheckedIn");
          final int _cursorIndexOfCheckInTime = CursorUtil.getColumnIndexOrThrow(_cursor, "checkInTime");
          final int _cursorIndexOfConsecutiveDays = CursorUtil.getColumnIndexOrThrow(_cursor, "consecutiveDays");
          final int _cursorIndexOfIsSupplement = CursorUtil.getColumnIndexOrThrow(_cursor, "isSupplement");
          final List<CheckIn> _result = new ArrayList<CheckIn>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final CheckIn _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpExamMode;
            _tmpExamMode = _cursor.getString(_cursorIndexOfExamMode);
            final String _tmpDate;
            _tmpDate = _cursor.getString(_cursorIndexOfDate);
            final boolean _tmpIsCheckedIn;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsCheckedIn);
            _tmpIsCheckedIn = _tmp != 0;
            final long _tmpCheckInTime;
            _tmpCheckInTime = _cursor.getLong(_cursorIndexOfCheckInTime);
            final int _tmpConsecutiveDays;
            _tmpConsecutiveDays = _cursor.getInt(_cursorIndexOfConsecutiveDays);
            final boolean _tmpIsSupplement;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsSupplement);
            _tmpIsSupplement = _tmp_1 != 0;
            _item = new CheckIn(_tmpId,_tmpExamMode,_tmpDate,_tmpIsCheckedIn,_tmpCheckInTime,_tmpConsecutiveDays,_tmpIsSupplement);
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
  public Flow<Integer> getTotalCheckInDays(final String examMode) {
    final String _sql = "SELECT COUNT(*) FROM check_in_records WHERE examMode = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, examMode);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"check_in_records"}, new Callable<Integer>() {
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

  @Override
  public Flow<Integer> getMaxConsecutiveDays(final String examMode) {
    final String _sql = "SELECT MAX(consecutiveDays) FROM check_in_records WHERE examMode = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, examMode);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"check_in_records"}, new Callable<Integer>() {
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

  @Override
  public Flow<Integer> getCurrentConsecutiveDays(final String examMode) {
    final String _sql = "SELECT consecutiveDays FROM check_in_records WHERE examMode = ? ORDER BY date DESC LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, examMode);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"check_in_records"}, new Callable<Integer>() {
      @Override
      @Nullable
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            if (_cursor.isNull(0)) {
              _result = null;
            } else {
              _result = _cursor.getInt(0);
            }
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

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
