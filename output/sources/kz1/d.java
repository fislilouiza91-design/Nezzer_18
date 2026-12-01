package kz1;

import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SQLiteDatabase f60404a;

    public d(SQLiteDatabase sQLiteDatabase) {
        this.f60404a = sQLiteDatabase;
    }

    @Override // kz1.a
    public final void a() {
        this.f60404a.beginTransaction();
    }

    @Override // kz1.a
    public final void b(String str) throws SQLException {
        this.f60404a.execSQL(str);
    }

    @Override // kz1.a
    public final void e() {
        this.f60404a.setTransactionSuccessful();
    }

    @Override // kz1.a
    public final void g() {
        this.f60404a.endTransaction();
    }

    @Override // kz1.a
    public final e j(String str) {
        return new e(this.f60404a.compileStatement(str));
    }

    @Override // kz1.a
    public final SQLiteDatabase k() {
        return this.f60404a;
    }

    @Override // kz1.a
    public final void l(String str, Object[] objArr) throws SQLException {
        this.f60404a.execSQL(str, objArr);
    }

    @Override // kz1.a
    public final boolean m() {
        return this.f60404a.isDbLockedByCurrentThread();
    }

    @Override // kz1.a
    public final Cursor n(String str, String[] strArr) {
        return this.f60404a.rawQuery(str, strArr);
    }
}
