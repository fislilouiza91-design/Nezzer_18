package kz1;

import android.database.sqlite.SQLiteStatement;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SQLiteStatement f60405a;

    public e(SQLiteStatement sQLiteStatement) {
        this.f60405a = sQLiteStatement;
    }

    public final void a(int i12, long j12) {
        this.f60405a.bindLong(i12, j12);
    }

    public final void b(int i12, String str) {
        this.f60405a.bindString(i12, str);
    }

    public final void c() {
        this.f60405a.clearBindings();
    }
}
