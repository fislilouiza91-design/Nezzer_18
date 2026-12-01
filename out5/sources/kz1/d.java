package kz1;

import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d implements a {
    public final SQLiteDatabase a;

    public d(SQLiteDatabase sQLiteDatabase) {
        this.a = sQLiteDatabase;
    }

    @Override // kz1.a
    public final void a() {
        this.a.beginTransaction();
    }

    @Override // kz1.a
    public final void b(String str) throws SQLException {
        this.a.execSQL(str);
    }

    @Override // kz1.a
    public final void e() {
        this.a.setTransactionSuccessful();
    }

    @Override // kz1.a
    public final void g() {
        this.a.endTransaction();
    }

    @Override // kz1.a
    public final e j(String str) {
        return new e(this.a.compileStatement(str));
    }

    @Override // kz1.a
    public final SQLiteDatabase k() {
        return this.a;
    }

    @Override // kz1.a
    public final void l(String str, Object[] objArr) throws SQLException {
        this.a.execSQL(str, objArr);
    }

    @Override // kz1.a
    public final boolean m() {
        return this.a.isDbLockedByCurrentThread();
    }

    @Override // kz1.a
    public final Cursor n(String str, String[] strArr) {
        return this.a.rawQuery(str, strArr);
    }
}
