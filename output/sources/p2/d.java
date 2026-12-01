package p2;

import android.database.sqlite.SQLiteProgram;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class d implements o2.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SQLiteProgram f65422a;

    public d(SQLiteProgram sQLiteProgram) {
        this.f65422a = sQLiteProgram;
    }

    @Override // o2.d
    public final void M(int i12, String str) {
        this.f65422a.bindString(i12, str);
    }

    @Override // o2.d
    public final void T(int i12, long j12) {
        this.f65422a.bindLong(i12, j12);
    }

    @Override // o2.d
    public final void W(int i12, byte[] bArr) {
        this.f65422a.bindBlob(i12, bArr);
    }

    @Override // o2.d
    public final void b0(int i12) {
        this.f65422a.bindNull(i12);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f65422a.close();
    }

    @Override // o2.d
    public final void p(int i12, double d12) {
        this.f65422a.bindDouble(i12, d12);
    }
}
