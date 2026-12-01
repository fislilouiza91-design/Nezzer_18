package hh;

import android.database.Cursor;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.p004work.WorkRequest;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicInteger;
import ph.e;
import ph.o;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f13796e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f13797f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AtomicInteger f13798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SQLiteDatabase f13799b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f13800c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ScheduledFuture f13801d;

    public static class a implements DatabaseErrorHandler {
        @Override // android.database.DatabaseErrorHandler
        public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
            e.m("SqliteHelper", "DatabaseErrorHandler onCorruption");
            d.f13796e = true;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            SQLiteDatabase sQLiteDatabase;
            synchronized (d.this) {
                try {
                    if (d.this.f13798a.get() == 0 && (sQLiteDatabase = d.this.f13799b) != null) {
                        sQLiteDatabase.close();
                        d.this.f13799b = null;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public static void f(Cursor cursor) {
        if (cursor != null) {
            try {
                cursor.close();
            } catch (Throwable unused) {
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final synchronized SQLiteDatabase getWritableDatabase() {
        try {
            if (this.f13799b == null) {
                if (f13796e) {
                    return null;
                }
                this.f13799b = super.getWritableDatabase();
            }
            this.f13798a.incrementAndGet();
        } catch (Throwable th2) {
            e.m("TAG", "e", th2);
        }
        return this.f13799b;
    }

    public final synchronized void h(SQLiteDatabase sQLiteDatabase) {
        try {
            if (this.f13798a.decrementAndGet() == 0) {
                ScheduledFuture scheduledFuture = this.f13801d;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                o oVarB = o.b();
                b bVar = this.f13800c;
                oVarB.getClass();
                this.f13801d = o.c(null, bVar, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        try {
            f(sQLiteDatabase.rawQuery("PRAGMA journal_mode=DELETE", null));
        } catch (Throwable unused) {
        }
        super.onOpen(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
    }
}
