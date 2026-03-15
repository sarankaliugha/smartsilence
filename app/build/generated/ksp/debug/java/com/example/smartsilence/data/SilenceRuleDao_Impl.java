package com.example.smartsilence.data;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.example.smartsilence.models.SilenceRule;
import com.example.smartsilence.models.TimetableEntry;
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

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class SilenceRuleDao_Impl implements SilenceRuleDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<SilenceRule> __insertionAdapterOfSilenceRule;

  private final EntityInsertionAdapter<TimetableEntry> __insertionAdapterOfTimetableEntry;

  private final EntityDeletionOrUpdateAdapter<SilenceRule> __deletionAdapterOfSilenceRule;

  private final EntityDeletionOrUpdateAdapter<TimetableEntry> __deletionAdapterOfTimetableEntry;

  private final EntityDeletionOrUpdateAdapter<SilenceRule> __updateAdapterOfSilenceRule;

  private final EntityDeletionOrUpdateAdapter<TimetableEntry> __updateAdapterOfTimetableEntry;

  public SilenceRuleDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfSilenceRule = new EntityInsertionAdapter<SilenceRule>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `silence_rules` (`id`,`ruleName`,`locationName`,`latitude`,`longitude`,`radius`,`startHour`,`startMinute`,`endHour`,`endMinute`,`days`,`ringerMode`,`isActive`,`description`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final SilenceRule entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getRuleName());
        statement.bindString(3, entity.getLocationName());
        statement.bindDouble(4, entity.getLatitude());
        statement.bindDouble(5, entity.getLongitude());
        statement.bindDouble(6, entity.getRadius());
        statement.bindLong(7, entity.getStartHour());
        statement.bindLong(8, entity.getStartMinute());
        statement.bindLong(9, entity.getEndHour());
        statement.bindLong(10, entity.getEndMinute());
        statement.bindString(11, entity.getDays());
        statement.bindLong(12, entity.getRingerMode());
        final int _tmp = entity.isActive() ? 1 : 0;
        statement.bindLong(13, _tmp);
        statement.bindString(14, entity.getDescription());
      }
    };
    this.__insertionAdapterOfTimetableEntry = new EntityInsertionAdapter<TimetableEntry>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `timetable_entries` (`id`,`ruleId`,`entryName`,`startHour`,`startMinute`,`endHour`,`endMinute`,`ringerMode`) VALUES (nullif(?, 0),?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final TimetableEntry entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getRuleId());
        statement.bindString(3, entity.getEntryName());
        statement.bindLong(4, entity.getStartHour());
        statement.bindLong(5, entity.getStartMinute());
        statement.bindLong(6, entity.getEndHour());
        statement.bindLong(7, entity.getEndMinute());
        statement.bindLong(8, entity.getRingerMode());
      }
    };
    this.__deletionAdapterOfSilenceRule = new EntityDeletionOrUpdateAdapter<SilenceRule>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `silence_rules` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final SilenceRule entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__deletionAdapterOfTimetableEntry = new EntityDeletionOrUpdateAdapter<TimetableEntry>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `timetable_entries` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final TimetableEntry entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfSilenceRule = new EntityDeletionOrUpdateAdapter<SilenceRule>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `silence_rules` SET `id` = ?,`ruleName` = ?,`locationName` = ?,`latitude` = ?,`longitude` = ?,`radius` = ?,`startHour` = ?,`startMinute` = ?,`endHour` = ?,`endMinute` = ?,`days` = ?,`ringerMode` = ?,`isActive` = ?,`description` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final SilenceRule entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getRuleName());
        statement.bindString(3, entity.getLocationName());
        statement.bindDouble(4, entity.getLatitude());
        statement.bindDouble(5, entity.getLongitude());
        statement.bindDouble(6, entity.getRadius());
        statement.bindLong(7, entity.getStartHour());
        statement.bindLong(8, entity.getStartMinute());
        statement.bindLong(9, entity.getEndHour());
        statement.bindLong(10, entity.getEndMinute());
        statement.bindString(11, entity.getDays());
        statement.bindLong(12, entity.getRingerMode());
        final int _tmp = entity.isActive() ? 1 : 0;
        statement.bindLong(13, _tmp);
        statement.bindString(14, entity.getDescription());
        statement.bindLong(15, entity.getId());
      }
    };
    this.__updateAdapterOfTimetableEntry = new EntityDeletionOrUpdateAdapter<TimetableEntry>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `timetable_entries` SET `id` = ?,`ruleId` = ?,`entryName` = ?,`startHour` = ?,`startMinute` = ?,`endHour` = ?,`endMinute` = ?,`ringerMode` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final TimetableEntry entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getRuleId());
        statement.bindString(3, entity.getEntryName());
        statement.bindLong(4, entity.getStartHour());
        statement.bindLong(5, entity.getStartMinute());
        statement.bindLong(6, entity.getEndHour());
        statement.bindLong(7, entity.getEndMinute());
        statement.bindLong(8, entity.getRingerMode());
        statement.bindLong(9, entity.getId());
      }
    };
  }

  @Override
  public Object insertRule(final SilenceRule rule, final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfSilenceRule.insertAndReturnId(rule);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertTimetableEntry(final TimetableEntry entry,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfTimetableEntry.insert(entry);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteRule(final SilenceRule rule, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfSilenceRule.handle(rule);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteTimetableEntry(final TimetableEntry entry,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfTimetableEntry.handle(entry);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateRule(final SilenceRule rule, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfSilenceRule.handle(rule);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateTimetableEntry(final TimetableEntry entry,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfTimetableEntry.handle(entry);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public LiveData<List<SilenceRule>> getAllRules() {
    final String _sql = "SELECT * FROM silence_rules ORDER BY id DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"silence_rules"}, false, new Callable<List<SilenceRule>>() {
      @Override
      @Nullable
      public List<SilenceRule> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfRuleName = CursorUtil.getColumnIndexOrThrow(_cursor, "ruleName");
          final int _cursorIndexOfLocationName = CursorUtil.getColumnIndexOrThrow(_cursor, "locationName");
          final int _cursorIndexOfLatitude = CursorUtil.getColumnIndexOrThrow(_cursor, "latitude");
          final int _cursorIndexOfLongitude = CursorUtil.getColumnIndexOrThrow(_cursor, "longitude");
          final int _cursorIndexOfRadius = CursorUtil.getColumnIndexOrThrow(_cursor, "radius");
          final int _cursorIndexOfStartHour = CursorUtil.getColumnIndexOrThrow(_cursor, "startHour");
          final int _cursorIndexOfStartMinute = CursorUtil.getColumnIndexOrThrow(_cursor, "startMinute");
          final int _cursorIndexOfEndHour = CursorUtil.getColumnIndexOrThrow(_cursor, "endHour");
          final int _cursorIndexOfEndMinute = CursorUtil.getColumnIndexOrThrow(_cursor, "endMinute");
          final int _cursorIndexOfDays = CursorUtil.getColumnIndexOrThrow(_cursor, "days");
          final int _cursorIndexOfRingerMode = CursorUtil.getColumnIndexOrThrow(_cursor, "ringerMode");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final List<SilenceRule> _result = new ArrayList<SilenceRule>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final SilenceRule _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpRuleName;
            _tmpRuleName = _cursor.getString(_cursorIndexOfRuleName);
            final String _tmpLocationName;
            _tmpLocationName = _cursor.getString(_cursorIndexOfLocationName);
            final double _tmpLatitude;
            _tmpLatitude = _cursor.getDouble(_cursorIndexOfLatitude);
            final double _tmpLongitude;
            _tmpLongitude = _cursor.getDouble(_cursorIndexOfLongitude);
            final float _tmpRadius;
            _tmpRadius = _cursor.getFloat(_cursorIndexOfRadius);
            final int _tmpStartHour;
            _tmpStartHour = _cursor.getInt(_cursorIndexOfStartHour);
            final int _tmpStartMinute;
            _tmpStartMinute = _cursor.getInt(_cursorIndexOfStartMinute);
            final int _tmpEndHour;
            _tmpEndHour = _cursor.getInt(_cursorIndexOfEndHour);
            final int _tmpEndMinute;
            _tmpEndMinute = _cursor.getInt(_cursorIndexOfEndMinute);
            final String _tmpDays;
            _tmpDays = _cursor.getString(_cursorIndexOfDays);
            final int _tmpRingerMode;
            _tmpRingerMode = _cursor.getInt(_cursorIndexOfRingerMode);
            final boolean _tmpIsActive;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp != 0;
            final String _tmpDescription;
            _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            _item = new SilenceRule(_tmpId,_tmpRuleName,_tmpLocationName,_tmpLatitude,_tmpLongitude,_tmpRadius,_tmpStartHour,_tmpStartMinute,_tmpEndHour,_tmpEndMinute,_tmpDays,_tmpRingerMode,_tmpIsActive,_tmpDescription);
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
  public LiveData<List<SilenceRule>> getActiveRules() {
    final String _sql = "SELECT * FROM silence_rules WHERE isActive = 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"silence_rules"}, false, new Callable<List<SilenceRule>>() {
      @Override
      @Nullable
      public List<SilenceRule> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfRuleName = CursorUtil.getColumnIndexOrThrow(_cursor, "ruleName");
          final int _cursorIndexOfLocationName = CursorUtil.getColumnIndexOrThrow(_cursor, "locationName");
          final int _cursorIndexOfLatitude = CursorUtil.getColumnIndexOrThrow(_cursor, "latitude");
          final int _cursorIndexOfLongitude = CursorUtil.getColumnIndexOrThrow(_cursor, "longitude");
          final int _cursorIndexOfRadius = CursorUtil.getColumnIndexOrThrow(_cursor, "radius");
          final int _cursorIndexOfStartHour = CursorUtil.getColumnIndexOrThrow(_cursor, "startHour");
          final int _cursorIndexOfStartMinute = CursorUtil.getColumnIndexOrThrow(_cursor, "startMinute");
          final int _cursorIndexOfEndHour = CursorUtil.getColumnIndexOrThrow(_cursor, "endHour");
          final int _cursorIndexOfEndMinute = CursorUtil.getColumnIndexOrThrow(_cursor, "endMinute");
          final int _cursorIndexOfDays = CursorUtil.getColumnIndexOrThrow(_cursor, "days");
          final int _cursorIndexOfRingerMode = CursorUtil.getColumnIndexOrThrow(_cursor, "ringerMode");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final List<SilenceRule> _result = new ArrayList<SilenceRule>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final SilenceRule _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpRuleName;
            _tmpRuleName = _cursor.getString(_cursorIndexOfRuleName);
            final String _tmpLocationName;
            _tmpLocationName = _cursor.getString(_cursorIndexOfLocationName);
            final double _tmpLatitude;
            _tmpLatitude = _cursor.getDouble(_cursorIndexOfLatitude);
            final double _tmpLongitude;
            _tmpLongitude = _cursor.getDouble(_cursorIndexOfLongitude);
            final float _tmpRadius;
            _tmpRadius = _cursor.getFloat(_cursorIndexOfRadius);
            final int _tmpStartHour;
            _tmpStartHour = _cursor.getInt(_cursorIndexOfStartHour);
            final int _tmpStartMinute;
            _tmpStartMinute = _cursor.getInt(_cursorIndexOfStartMinute);
            final int _tmpEndHour;
            _tmpEndHour = _cursor.getInt(_cursorIndexOfEndHour);
            final int _tmpEndMinute;
            _tmpEndMinute = _cursor.getInt(_cursorIndexOfEndMinute);
            final String _tmpDays;
            _tmpDays = _cursor.getString(_cursorIndexOfDays);
            final int _tmpRingerMode;
            _tmpRingerMode = _cursor.getInt(_cursorIndexOfRingerMode);
            final boolean _tmpIsActive;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp != 0;
            final String _tmpDescription;
            _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            _item = new SilenceRule(_tmpId,_tmpRuleName,_tmpLocationName,_tmpLatitude,_tmpLongitude,_tmpRadius,_tmpStartHour,_tmpStartMinute,_tmpEndHour,_tmpEndMinute,_tmpDays,_tmpRingerMode,_tmpIsActive,_tmpDescription);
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
  public Object getRuleById(final int id, final Continuation<? super SilenceRule> $completion) {
    final String _sql = "SELECT * FROM silence_rules WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<SilenceRule>() {
      @Override
      @Nullable
      public SilenceRule call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfRuleName = CursorUtil.getColumnIndexOrThrow(_cursor, "ruleName");
          final int _cursorIndexOfLocationName = CursorUtil.getColumnIndexOrThrow(_cursor, "locationName");
          final int _cursorIndexOfLatitude = CursorUtil.getColumnIndexOrThrow(_cursor, "latitude");
          final int _cursorIndexOfLongitude = CursorUtil.getColumnIndexOrThrow(_cursor, "longitude");
          final int _cursorIndexOfRadius = CursorUtil.getColumnIndexOrThrow(_cursor, "radius");
          final int _cursorIndexOfStartHour = CursorUtil.getColumnIndexOrThrow(_cursor, "startHour");
          final int _cursorIndexOfStartMinute = CursorUtil.getColumnIndexOrThrow(_cursor, "startMinute");
          final int _cursorIndexOfEndHour = CursorUtil.getColumnIndexOrThrow(_cursor, "endHour");
          final int _cursorIndexOfEndMinute = CursorUtil.getColumnIndexOrThrow(_cursor, "endMinute");
          final int _cursorIndexOfDays = CursorUtil.getColumnIndexOrThrow(_cursor, "days");
          final int _cursorIndexOfRingerMode = CursorUtil.getColumnIndexOrThrow(_cursor, "ringerMode");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final SilenceRule _result;
          if (_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpRuleName;
            _tmpRuleName = _cursor.getString(_cursorIndexOfRuleName);
            final String _tmpLocationName;
            _tmpLocationName = _cursor.getString(_cursorIndexOfLocationName);
            final double _tmpLatitude;
            _tmpLatitude = _cursor.getDouble(_cursorIndexOfLatitude);
            final double _tmpLongitude;
            _tmpLongitude = _cursor.getDouble(_cursorIndexOfLongitude);
            final float _tmpRadius;
            _tmpRadius = _cursor.getFloat(_cursorIndexOfRadius);
            final int _tmpStartHour;
            _tmpStartHour = _cursor.getInt(_cursorIndexOfStartHour);
            final int _tmpStartMinute;
            _tmpStartMinute = _cursor.getInt(_cursorIndexOfStartMinute);
            final int _tmpEndHour;
            _tmpEndHour = _cursor.getInt(_cursorIndexOfEndHour);
            final int _tmpEndMinute;
            _tmpEndMinute = _cursor.getInt(_cursorIndexOfEndMinute);
            final String _tmpDays;
            _tmpDays = _cursor.getString(_cursorIndexOfDays);
            final int _tmpRingerMode;
            _tmpRingerMode = _cursor.getInt(_cursorIndexOfRingerMode);
            final boolean _tmpIsActive;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp != 0;
            final String _tmpDescription;
            _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            _result = new SilenceRule(_tmpId,_tmpRuleName,_tmpLocationName,_tmpLatitude,_tmpLongitude,_tmpRadius,_tmpStartHour,_tmpStartMinute,_tmpEndHour,_tmpEndMinute,_tmpDays,_tmpRingerMode,_tmpIsActive,_tmpDescription);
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
  public Object getActiveRulesSync(final Continuation<? super List<SilenceRule>> $completion) {
    final String _sql = "SELECT * FROM silence_rules WHERE isActive = 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<SilenceRule>>() {
      @Override
      @NonNull
      public List<SilenceRule> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfRuleName = CursorUtil.getColumnIndexOrThrow(_cursor, "ruleName");
          final int _cursorIndexOfLocationName = CursorUtil.getColumnIndexOrThrow(_cursor, "locationName");
          final int _cursorIndexOfLatitude = CursorUtil.getColumnIndexOrThrow(_cursor, "latitude");
          final int _cursorIndexOfLongitude = CursorUtil.getColumnIndexOrThrow(_cursor, "longitude");
          final int _cursorIndexOfRadius = CursorUtil.getColumnIndexOrThrow(_cursor, "radius");
          final int _cursorIndexOfStartHour = CursorUtil.getColumnIndexOrThrow(_cursor, "startHour");
          final int _cursorIndexOfStartMinute = CursorUtil.getColumnIndexOrThrow(_cursor, "startMinute");
          final int _cursorIndexOfEndHour = CursorUtil.getColumnIndexOrThrow(_cursor, "endHour");
          final int _cursorIndexOfEndMinute = CursorUtil.getColumnIndexOrThrow(_cursor, "endMinute");
          final int _cursorIndexOfDays = CursorUtil.getColumnIndexOrThrow(_cursor, "days");
          final int _cursorIndexOfRingerMode = CursorUtil.getColumnIndexOrThrow(_cursor, "ringerMode");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final List<SilenceRule> _result = new ArrayList<SilenceRule>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final SilenceRule _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpRuleName;
            _tmpRuleName = _cursor.getString(_cursorIndexOfRuleName);
            final String _tmpLocationName;
            _tmpLocationName = _cursor.getString(_cursorIndexOfLocationName);
            final double _tmpLatitude;
            _tmpLatitude = _cursor.getDouble(_cursorIndexOfLatitude);
            final double _tmpLongitude;
            _tmpLongitude = _cursor.getDouble(_cursorIndexOfLongitude);
            final float _tmpRadius;
            _tmpRadius = _cursor.getFloat(_cursorIndexOfRadius);
            final int _tmpStartHour;
            _tmpStartHour = _cursor.getInt(_cursorIndexOfStartHour);
            final int _tmpStartMinute;
            _tmpStartMinute = _cursor.getInt(_cursorIndexOfStartMinute);
            final int _tmpEndHour;
            _tmpEndHour = _cursor.getInt(_cursorIndexOfEndHour);
            final int _tmpEndMinute;
            _tmpEndMinute = _cursor.getInt(_cursorIndexOfEndMinute);
            final String _tmpDays;
            _tmpDays = _cursor.getString(_cursorIndexOfDays);
            final int _tmpRingerMode;
            _tmpRingerMode = _cursor.getInt(_cursorIndexOfRingerMode);
            final boolean _tmpIsActive;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp != 0;
            final String _tmpDescription;
            _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            _item = new SilenceRule(_tmpId,_tmpRuleName,_tmpLocationName,_tmpLatitude,_tmpLongitude,_tmpRadius,_tmpStartHour,_tmpStartMinute,_tmpEndHour,_tmpEndMinute,_tmpDays,_tmpRingerMode,_tmpIsActive,_tmpDescription);
            _result.add(_item);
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
  public LiveData<List<TimetableEntry>> getTimetableForRule(final int ruleId) {
    final String _sql = "SELECT * FROM timetable_entries WHERE ruleId = ? ORDER BY startHour, startMinute";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, ruleId);
    return __db.getInvalidationTracker().createLiveData(new String[] {"timetable_entries"}, false, new Callable<List<TimetableEntry>>() {
      @Override
      @Nullable
      public List<TimetableEntry> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfRuleId = CursorUtil.getColumnIndexOrThrow(_cursor, "ruleId");
          final int _cursorIndexOfEntryName = CursorUtil.getColumnIndexOrThrow(_cursor, "entryName");
          final int _cursorIndexOfStartHour = CursorUtil.getColumnIndexOrThrow(_cursor, "startHour");
          final int _cursorIndexOfStartMinute = CursorUtil.getColumnIndexOrThrow(_cursor, "startMinute");
          final int _cursorIndexOfEndHour = CursorUtil.getColumnIndexOrThrow(_cursor, "endHour");
          final int _cursorIndexOfEndMinute = CursorUtil.getColumnIndexOrThrow(_cursor, "endMinute");
          final int _cursorIndexOfRingerMode = CursorUtil.getColumnIndexOrThrow(_cursor, "ringerMode");
          final List<TimetableEntry> _result = new ArrayList<TimetableEntry>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final TimetableEntry _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final int _tmpRuleId;
            _tmpRuleId = _cursor.getInt(_cursorIndexOfRuleId);
            final String _tmpEntryName;
            _tmpEntryName = _cursor.getString(_cursorIndexOfEntryName);
            final int _tmpStartHour;
            _tmpStartHour = _cursor.getInt(_cursorIndexOfStartHour);
            final int _tmpStartMinute;
            _tmpStartMinute = _cursor.getInt(_cursorIndexOfStartMinute);
            final int _tmpEndHour;
            _tmpEndHour = _cursor.getInt(_cursorIndexOfEndHour);
            final int _tmpEndMinute;
            _tmpEndMinute = _cursor.getInt(_cursorIndexOfEndMinute);
            final int _tmpRingerMode;
            _tmpRingerMode = _cursor.getInt(_cursorIndexOfRingerMode);
            _item = new TimetableEntry(_tmpId,_tmpRuleId,_tmpEntryName,_tmpStartHour,_tmpStartMinute,_tmpEndHour,_tmpEndMinute,_tmpRingerMode);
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
  public Object getTimetableForRuleSync(final int ruleId,
      final Continuation<? super List<TimetableEntry>> $completion) {
    final String _sql = "SELECT * FROM timetable_entries WHERE ruleId = ? ORDER BY startHour, startMinute";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, ruleId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<TimetableEntry>>() {
      @Override
      @NonNull
      public List<TimetableEntry> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfRuleId = CursorUtil.getColumnIndexOrThrow(_cursor, "ruleId");
          final int _cursorIndexOfEntryName = CursorUtil.getColumnIndexOrThrow(_cursor, "entryName");
          final int _cursorIndexOfStartHour = CursorUtil.getColumnIndexOrThrow(_cursor, "startHour");
          final int _cursorIndexOfStartMinute = CursorUtil.getColumnIndexOrThrow(_cursor, "startMinute");
          final int _cursorIndexOfEndHour = CursorUtil.getColumnIndexOrThrow(_cursor, "endHour");
          final int _cursorIndexOfEndMinute = CursorUtil.getColumnIndexOrThrow(_cursor, "endMinute");
          final int _cursorIndexOfRingerMode = CursorUtil.getColumnIndexOrThrow(_cursor, "ringerMode");
          final List<TimetableEntry> _result = new ArrayList<TimetableEntry>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final TimetableEntry _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final int _tmpRuleId;
            _tmpRuleId = _cursor.getInt(_cursorIndexOfRuleId);
            final String _tmpEntryName;
            _tmpEntryName = _cursor.getString(_cursorIndexOfEntryName);
            final int _tmpStartHour;
            _tmpStartHour = _cursor.getInt(_cursorIndexOfStartHour);
            final int _tmpStartMinute;
            _tmpStartMinute = _cursor.getInt(_cursorIndexOfStartMinute);
            final int _tmpEndHour;
            _tmpEndHour = _cursor.getInt(_cursorIndexOfEndHour);
            final int _tmpEndMinute;
            _tmpEndMinute = _cursor.getInt(_cursorIndexOfEndMinute);
            final int _tmpRingerMode;
            _tmpRingerMode = _cursor.getInt(_cursorIndexOfRingerMode);
            _item = new TimetableEntry(_tmpId,_tmpRuleId,_tmpEntryName,_tmpStartHour,_tmpStartMinute,_tmpEndHour,_tmpEndMinute,_tmpRingerMode);
            _result.add(_item);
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
