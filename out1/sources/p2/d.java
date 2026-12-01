package p2;

import android.database.sqlite.SQLiteProgram;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class d implements o2.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SQLiteProgram f15230a;

    public d(SQLiteProgram sQLiteProgram) {
        this.f15230a = sQLiteProgram;
    }

    @Override // o2.d
    public final void M(int i10, String str) {
        this.f15230a.bindString(i10, str);
    }

    @Override // o2.d
    public final void T(int i10, long j10) {
        this.f15230a.bindLong(i10, j10);
    }

    @Override // o2.d
    public final void W(int i10, byte[] bArr) {
        this.f15230a.bindBlob(i10, bArr);
    }

    @Override // o2.d
    public final void b0(int i10) {
        this.f15230a.bindNull(i10);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f15230a.close();
    }

    @Override // o2.d
    public final void p(int i10, double d10) {
        this.f15230a.bindDouble(i10, d10);
    }
}
