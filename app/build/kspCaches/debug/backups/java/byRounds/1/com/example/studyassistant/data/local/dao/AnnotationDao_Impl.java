package com.example.studyassistant.data.local.dao;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.example.studyassistant.data.local.entity.PdfAnnotation;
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
public final class AnnotationDao_Impl implements AnnotationDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<PdfAnnotation> __insertionAdapterOfPdfAnnotation;

  private final EntityDeletionOrUpdateAdapter<PdfAnnotation> __deletionAdapterOfPdfAnnotation;

  private final SharedSQLiteStatement __preparedStmtOfDeleteByResource;

  private final SharedSQLiteStatement __preparedStmtOfDeleteByPage;

  public AnnotationDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfPdfAnnotation = new EntityInsertionAdapter<PdfAnnotation>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `pdf_annotations` (`id`,`resourceUri`,`pageIndex`,`pathData`,`color`,`strokeWidth`,`annotationType`,`createdAt`) VALUES (nullif(?, 0),?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final PdfAnnotation entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getResourceUri());
        statement.bindLong(3, entity.getPageIndex());
        statement.bindString(4, entity.getPathData());
        statement.bindLong(5, entity.getColor());
        statement.bindDouble(6, entity.getStrokeWidth());
        statement.bindLong(7, entity.getAnnotationType());
        statement.bindLong(8, entity.getCreatedAt());
      }
    };
    this.__deletionAdapterOfPdfAnnotation = new EntityDeletionOrUpdateAdapter<PdfAnnotation>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `pdf_annotations` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final PdfAnnotation entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__preparedStmtOfDeleteByResource = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM pdf_annotations WHERE resourceUri = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteByPage = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM pdf_annotations WHERE resourceUri = ? AND pageIndex = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insert(final PdfAnnotation annotation,
      final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfPdfAnnotation.insertAndReturnId(annotation);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object delete(final PdfAnnotation annotation,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfPdfAnnotation.handle(annotation);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteByResource(final String resourceUri,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteByResource.acquire();
        int _argIndex = 1;
        _stmt.bindString(_argIndex, resourceUri);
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
          __preparedStmtOfDeleteByResource.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteByPage(final String resourceUri, final int pageIndex,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteByPage.acquire();
        int _argIndex = 1;
        _stmt.bindString(_argIndex, resourceUri);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, pageIndex);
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
          __preparedStmtOfDeleteByPage.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<PdfAnnotation>> getAnnotations(final String resourceUri, final int pageIndex) {
    final String _sql = "SELECT * FROM pdf_annotations WHERE resourceUri = ? AND pageIndex = ? ORDER BY createdAt ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindString(_argIndex, resourceUri);
    _argIndex = 2;
    _statement.bindLong(_argIndex, pageIndex);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"pdf_annotations"}, new Callable<List<PdfAnnotation>>() {
      @Override
      @NonNull
      public List<PdfAnnotation> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfResourceUri = CursorUtil.getColumnIndexOrThrow(_cursor, "resourceUri");
          final int _cursorIndexOfPageIndex = CursorUtil.getColumnIndexOrThrow(_cursor, "pageIndex");
          final int _cursorIndexOfPathData = CursorUtil.getColumnIndexOrThrow(_cursor, "pathData");
          final int _cursorIndexOfColor = CursorUtil.getColumnIndexOrThrow(_cursor, "color");
          final int _cursorIndexOfStrokeWidth = CursorUtil.getColumnIndexOrThrow(_cursor, "strokeWidth");
          final int _cursorIndexOfAnnotationType = CursorUtil.getColumnIndexOrThrow(_cursor, "annotationType");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final List<PdfAnnotation> _result = new ArrayList<PdfAnnotation>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final PdfAnnotation _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpResourceUri;
            _tmpResourceUri = _cursor.getString(_cursorIndexOfResourceUri);
            final int _tmpPageIndex;
            _tmpPageIndex = _cursor.getInt(_cursorIndexOfPageIndex);
            final String _tmpPathData;
            _tmpPathData = _cursor.getString(_cursorIndexOfPathData);
            final long _tmpColor;
            _tmpColor = _cursor.getLong(_cursorIndexOfColor);
            final float _tmpStrokeWidth;
            _tmpStrokeWidth = _cursor.getFloat(_cursorIndexOfStrokeWidth);
            final int _tmpAnnotationType;
            _tmpAnnotationType = _cursor.getInt(_cursorIndexOfAnnotationType);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item = new PdfAnnotation(_tmpId,_tmpResourceUri,_tmpPageIndex,_tmpPathData,_tmpColor,_tmpStrokeWidth,_tmpAnnotationType,_tmpCreatedAt);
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
  public Flow<List<PdfAnnotation>> getAllAnnotations(final String resourceUri) {
    final String _sql = "SELECT * FROM pdf_annotations WHERE resourceUri = ? ORDER BY pageIndex ASC, createdAt ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, resourceUri);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"pdf_annotations"}, new Callable<List<PdfAnnotation>>() {
      @Override
      @NonNull
      public List<PdfAnnotation> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfResourceUri = CursorUtil.getColumnIndexOrThrow(_cursor, "resourceUri");
          final int _cursorIndexOfPageIndex = CursorUtil.getColumnIndexOrThrow(_cursor, "pageIndex");
          final int _cursorIndexOfPathData = CursorUtil.getColumnIndexOrThrow(_cursor, "pathData");
          final int _cursorIndexOfColor = CursorUtil.getColumnIndexOrThrow(_cursor, "color");
          final int _cursorIndexOfStrokeWidth = CursorUtil.getColumnIndexOrThrow(_cursor, "strokeWidth");
          final int _cursorIndexOfAnnotationType = CursorUtil.getColumnIndexOrThrow(_cursor, "annotationType");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final List<PdfAnnotation> _result = new ArrayList<PdfAnnotation>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final PdfAnnotation _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpResourceUri;
            _tmpResourceUri = _cursor.getString(_cursorIndexOfResourceUri);
            final int _tmpPageIndex;
            _tmpPageIndex = _cursor.getInt(_cursorIndexOfPageIndex);
            final String _tmpPathData;
            _tmpPathData = _cursor.getString(_cursorIndexOfPathData);
            final long _tmpColor;
            _tmpColor = _cursor.getLong(_cursorIndexOfColor);
            final float _tmpStrokeWidth;
            _tmpStrokeWidth = _cursor.getFloat(_cursorIndexOfStrokeWidth);
            final int _tmpAnnotationType;
            _tmpAnnotationType = _cursor.getInt(_cursorIndexOfAnnotationType);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item = new PdfAnnotation(_tmpId,_tmpResourceUri,_tmpPageIndex,_tmpPathData,_tmpColor,_tmpStrokeWidth,_tmpAnnotationType,_tmpCreatedAt);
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
