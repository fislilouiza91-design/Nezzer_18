package kz1;

import android.database.sqlite.SQLiteStatement;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e implements c {
    public final SQLiteStatement a;

    public e(SQLiteStatement sQLiteStatement) {
        this.a = sQLiteStatement;
    }

    public final void a(int i, long j) {
        this.a.bindLong(i, j);
    }

    public final void b(int i, String str) {
        this.a.bindString(i, str);
    }

    public final void c() {
        this.a.clearBindings();
    }
}
