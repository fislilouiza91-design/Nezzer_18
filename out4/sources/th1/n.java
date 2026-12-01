package th1;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.google.android.datatransport.Priority;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import com.google.android.datatransport.runtime.time.Monotonic;
import com.google.android.datatransport.runtime.time.WallTime;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.android.tcrash.config.Constants;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Singleton;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Singleton
@WorkerThread
public final class n implements d, uh1.a, c {
    public static final kh1.b f = new kh1.b("proto");
    public final u a;
    public final vh1.a b;
    public final vh1.a c;
    public final e d;
    public final ev1.a<String> e;

    public interface a<T, U> {
        U apply(T t);
    }

    public static class b {
        public final String a;
        public final String b;

        public b(String str, String str2) {
            this.a = str;
            this.b = str2;
        }
    }

    @Inject
    public n(@WallTime vh1.a aVar, @Monotonic vh1.a aVar2, e eVar, u uVar, @Named(Constants.PACKAGE_NAME) ev1.a<String> aVar3) {
        this.a = uVar;
        this.b = aVar;
        this.c = aVar2;
        this.d = eVar;
        this.e = aVar3;
    }

    @VisibleForTesting
    public static <T> T A(Cursor cursor, a<Cursor, T> aVar) {
        try {
            return aVar.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    @Nullable
    public static Long r(SQLiteDatabase sQLiteDatabase, nh1.j jVar) {
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(jVar.a, String.valueOf(wh1.a.a(jVar.c))));
        byte[] bArr = jVar.b;
        if (bArr != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(bArr, 0));
        } else {
            sb.append(" and extras is null");
        }
        Cursor cursorQuery = sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null);
        try {
            return !cursorQuery.moveToNext() ? null : Long.valueOf(cursorQuery.getLong(0));
        } finally {
            cursorQuery.close();
        }
    }

    public static String z(Iterable<g> iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator<g> it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(it.next().b());
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    @Override // th1.d
    public final void H(Iterable<g> iterable) {
        if (iterable.iterator().hasNext()) {
            String str = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + z(iterable);
            SQLiteDatabase sQLiteDatabaseN = n();
            sQLiteDatabaseN.beginTransaction();
            try {
                sQLiteDatabaseN.compileStatement(str).execute();
                Cursor cursorRawQuery = sQLiteDatabaseN.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name", null);
                while (cursorRawQuery.moveToNext()) {
                    try {
                        k(cursorRawQuery.getInt(0), LogEventDropped.Reason.MAX_RETRIES_REACHED, cursorRawQuery.getString(1));
                    } catch (Throwable th) {
                        cursorRawQuery.close();
                        throw th;
                    }
                }
                cursorRawQuery.close();
                sQLiteDatabaseN.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
                sQLiteDatabaseN.setTransactionSuccessful();
                sQLiteDatabaseN.endTransaction();
            } catch (Throwable th2) {
                sQLiteDatabaseN.endTransaction();
                throw th2;
            }
        }
    }

    @Override // th1.d
    @Nullable
    public final th1.b N(nh1.j jVar, nh1.m mVar) {
        mVar.g();
        if (Log.isLoggable(qh1.a.b("SQLiteEventStore"), 3)) {
            new StringBuilder("Storing event with priority=").append(jVar.c);
        }
        long jLongValue = ((Long) s(new i(this, mVar, jVar))).longValue();
        if (jLongValue < 1) {
            return null;
        }
        return new th1.b(jLongValue, jVar, mVar);
    }

    @Override // th1.d
    public final Iterable R(nh1.j jVar) {
        return (Iterable) s(new lk.a(this, jVar));
    }

    @Override // th1.d
    public final int cleanUp() {
        long jC = this.b.c() - this.d.b();
        SQLiteDatabase sQLiteDatabaseN = n();
        sQLiteDatabaseN.beginTransaction();
        try {
            String[] strArr = {String.valueOf(jC)};
            Cursor cursorRawQuery = sQLiteDatabaseN.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
            while (cursorRawQuery.moveToNext()) {
                try {
                    k(cursorRawQuery.getInt(0), LogEventDropped.Reason.MESSAGE_TOO_OLD, cursorRawQuery.getString(1));
                } catch (Throwable th) {
                    cursorRawQuery.close();
                    throw th;
                }
            }
            cursorRawQuery.close();
            int iDelete = sQLiteDatabaseN.delete(ProtocolConst.KEY_EVENTS, "timestamp_ms < ?", strArr);
            sQLiteDatabaseN.setTransactionSuccessful();
            sQLiteDatabaseN.endTransaction();
            return iDelete;
        } catch (Throwable th2) {
            sQLiteDatabaseN.endTransaction();
            throw th2;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.a.close();
    }

    @Override // uh1.a
    public final <T> T f(uh1.a.InterfaceC0132a<T> interfaceC0132a) {
        SQLiteDatabase sQLiteDatabaseN = n();
        vh1.a aVar = this.c;
        long jC = aVar.c();
        while (true) {
            try {
                sQLiteDatabaseN.beginTransaction();
                try {
                    T tExecute = interfaceC0132a.execute();
                    sQLiteDatabaseN.setTransactionSuccessful();
                    return tExecute;
                } finally {
                    sQLiteDatabaseN.endTransaction();
                }
            } catch (SQLiteDatabaseLockedException e) {
                if (aVar.c() >= ((long) this.d.a()) + jC) {
                    throw new SynchronizationException("Timed out while trying to acquire the lock.", e);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    @Override // th1.d
    public final long g0(nh1.s sVar) {
        Cursor cursorRawQuery = n().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{sVar.b(), String.valueOf(wh1.a.a(sVar.d()))});
        try {
            return (cursorRawQuery.moveToNext() ? Long.valueOf(cursorRawQuery.getLong(0)) : 0L).longValue();
        } finally {
            cursorRawQuery.close();
        }
    }

    @Override // th1.c
    public final void h() {
        SQLiteDatabase sQLiteDatabaseN = n();
        sQLiteDatabaseN.beginTransaction();
        try {
            sQLiteDatabaseN.compileStatement("DELETE FROM log_event_dropped").execute();
            sQLiteDatabaseN.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + this.b.c()).execute();
            sQLiteDatabaseN.setTransactionSuccessful();
        } finally {
            sQLiteDatabaseN.endTransaction();
        }
    }

    @Override // th1.c
    public final ph1.a i() {
        int i = ph1.a.e;
        ph1.a.C0110a c0110a = new ph1.a.C0110a();
        c0110a.a = null;
        c0110a.b = new ArrayList();
        c0110a.c = null;
        c0110a.d = "";
        HashMap map = new HashMap();
        SQLiteDatabase sQLiteDatabaseN = n();
        sQLiteDatabaseN.beginTransaction();
        try {
            ph1.a aVar = (ph1.a) A(sQLiteDatabaseN.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new m(this, map, c0110a));
            sQLiteDatabaseN.setTransactionSuccessful();
            return aVar;
        } finally {
            sQLiteDatabaseN.endTransaction();
        }
    }

    @Override // th1.c
    public final void k(final long j, final LogEventDropped.Reason reason, final String str) {
        s(new a() { // from class: th1.k
            @Override // th1.n.a
            public final Object apply(Object obj) {
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                LogEventDropped.Reason reason2 = reason;
                String string = Integer.toString(reason2.getNumber());
                String str2 = str;
                boolean zBooleanValue = ((Boolean) n.A(sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str2, string}), new com.aliexpress.app.c(3))).booleanValue();
                long j2 = j;
                if (zBooleanValue) {
                    sQLiteDatabase.execSQL("UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + " + j2 + " WHERE log_source = ? AND reason = ?", new String[]{str2, Integer.toString(reason2.getNumber())});
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("log_source", str2);
                    contentValues.put("reason", Integer.valueOf(reason2.getNumber()));
                    contentValues.put("events_dropped_count", Long.valueOf(j2));
                    sQLiteDatabase.insert("log_event_dropped", null, contentValues);
                }
                return null;
            }
        });
    }

    @Override // th1.d
    public final void m(Iterable<g> iterable) {
        if (iterable.iterator().hasNext()) {
            n().compileStatement("DELETE FROM events WHERE _id in " + z(iterable)).execute();
        }
    }

    @VisibleForTesting
    public final SQLiteDatabase n() {
        u uVar = this.a;
        Objects.requireNonNull(uVar);
        vh1.a aVar = this.c;
        long jC = aVar.c();
        while (true) {
            try {
                return uVar.getWritableDatabase();
            } catch (SQLiteDatabaseLockedException e) {
                if (aVar.c() >= ((long) this.d.a()) + jC) {
                    throw new SynchronizationException("Timed out while trying to open db.", e);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    @Override // th1.d
    public final Iterable<nh1.s> q() {
        return (Iterable) s(new com.aliexpress.module.view.im.f());
    }

    @VisibleForTesting
    public final <T> T s(a<SQLiteDatabase, T> aVar) {
        SQLiteDatabase sQLiteDatabaseN = n();
        sQLiteDatabaseN.beginTransaction();
        try {
            T tApply = aVar.apply(sQLiteDatabaseN);
            sQLiteDatabaseN.setTransactionSuccessful();
            return tApply;
        } finally {
            sQLiteDatabaseN.endTransaction();
        }
    }

    @Override // th1.d
    public final void w(final long j, final nh1.j jVar) {
        s(new a() { // from class: th1.j
            @Override // th1.n.a
            public final Object apply(Object obj) {
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                ContentValues contentValues = new ContentValues();
                contentValues.put("next_request_ms", Long.valueOf(j));
                nh1.j jVar2 = jVar;
                Priority priority = jVar2.c;
                String strValueOf = String.valueOf(wh1.a.a(priority));
                String str = jVar2.a;
                if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{str, strValueOf}) < 1) {
                    contentValues.put("backend_name", str);
                    contentValues.put(RemoteMessageConst.Notification.PRIORITY, Integer.valueOf(wh1.a.a(priority)));
                    sQLiteDatabase.insert("transport_contexts", null, contentValues);
                }
                return null;
            }
        });
    }

    @Override // th1.d
    public final boolean x(nh1.j jVar) {
        Boolean bool;
        SQLiteDatabase sQLiteDatabaseN = n();
        sQLiteDatabaseN.beginTransaction();
        try {
            Long lR = r(sQLiteDatabaseN, jVar);
            if (lR == null) {
                bool = Boolean.FALSE;
            } else {
                Cursor cursorRawQuery = n().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lR.toString()});
                try {
                    Boolean boolValueOf = Boolean.valueOf(cursorRawQuery.moveToNext());
                    cursorRawQuery.close();
                    bool = boolValueOf;
                } catch (Throwable th) {
                    cursorRawQuery.close();
                    throw th;
                }
            }
            sQLiteDatabaseN.setTransactionSuccessful();
            sQLiteDatabaseN.endTransaction();
            return bool.booleanValue();
        } catch (Throwable th2) {
            sQLiteDatabaseN.endTransaction();
            throw th2;
        }
    }

    public final ArrayList y(SQLiteDatabase sQLiteDatabase, nh1.j jVar, int i) {
        ArrayList arrayList = new ArrayList();
        Long lR = r(sQLiteDatabase, jVar);
        if (lR == null) {
            return arrayList;
        }
        A(sQLiteDatabase.query(ProtocolConst.KEY_EVENTS, new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline"}, "context_id = ?", new String[]{lR.toString()}, null, null, null, String.valueOf(i)), new l(this, arrayList, jVar));
        return arrayList;
    }
}
