package p2;

import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import android.os.CancellationSignal;
import androidx.annotation.RequiresApi;
import androidx.work.impl.WorkDatabaseMigrations;
import java.io.IOException;
import o2.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements o2.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f65406b = new String[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SQLiteDatabase f65407a;

    /* JADX INFO: renamed from: p2.a$a, reason: collision with other inner class name */
    public class C0841a implements SQLiteDatabase.CursorFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ o2.e f65408a;

        public C0841a(o2.e eVar) {
            this.f65408a = eVar;
        }

        @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
        public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
            this.f65408a.h(new d(sQLiteQuery));
            return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
        }
    }

    public class b implements SQLiteDatabase.CursorFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ o2.e f65409a;

        public b(o2.e eVar) {
            this.f65409a = eVar;
        }

        @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
        public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
            this.f65409a.h(new d(sQLiteQuery));
            return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
        }
    }

    public a(SQLiteDatabase sQLiteDatabase) {
        this.f65407a = sQLiteDatabase;
    }

    @Override // o2.b
    @RequiresApi(api = 16)
    public final Cursor I(o2.e eVar, CancellationSignal cancellationSignal) {
        String strF = eVar.f();
        String[] strArr = f65406b;
        return this.f65407a.rawQueryWithFactory(new b(eVar), strF, strArr, null, cancellationSignal);
    }

    @Override // o2.b
    public final void U(Object[] objArr) throws SQLException {
        this.f65407a.execSQL(WorkDatabaseMigrations.INSERT_PREFERENCE, objArr);
    }

    @Override // o2.b
    public final void a() {
        this.f65407a.beginTransaction();
    }

    @Override // o2.b
    public final void b(String str) throws SQLException {
        this.f65407a.execSQL(str);
    }

    @Override // o2.b
    public final boolean c0() {
        return this.f65407a.inTransaction();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f65407a.close();
    }

    @Override // o2.b
    public final void e() {
        this.f65407a.setTransactionSuccessful();
    }

    @Override // o2.b
    @RequiresApi(api = 16)
    public final boolean e0() {
        return this.f65407a.isWriteAheadLoggingEnabled();
    }

    @Override // o2.b
    public final void g() {
        this.f65407a.endTransaction();
    }

    @Override // o2.b
    public final boolean isOpen() {
        return this.f65407a.isOpen();
    }

    @Override // o2.b
    public final f j(String str) {
        return new e(this.f65407a.compileStatement(str));
    }

    @Override // o2.b
    public final Cursor l(o2.e eVar) {
        return this.f65407a.rawQueryWithFactory(new C0841a(eVar), eVar.f(), f65406b, null);
    }

    @Override // o2.b
    public final Cursor query(String str) {
        return l(new o2.a(str, null));
    }

    @Override // o2.b
    public final void t() {
        this.f65407a.beginTransactionNonExclusive();
    }
}
