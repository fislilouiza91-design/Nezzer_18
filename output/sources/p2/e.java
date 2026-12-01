package p2;

import android.database.sqlite.SQLiteStatement;
import o2.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e extends d implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SQLiteStatement f65423b;

    public e(SQLiteStatement sQLiteStatement) {
        super(sQLiteStatement);
        this.f65423b = sQLiteStatement;
    }

    @Override // o2.f
    public final long L() {
        return this.f65423b.executeInsert();
    }

    @Override // o2.f
    public final int o() {
        return this.f65423b.executeUpdateDelete();
    }
}
