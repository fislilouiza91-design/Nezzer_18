package p2;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Build;
import android.util.Pair;
import androidx.annotation.RequiresApi;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements o2.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f65410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f65411b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o2.c.a f65412c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f65413d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f65414e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a f65415f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f65416g;

    public static class a extends SQLiteOpenHelper {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p2.a[] f65417a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final o2.c.a f65418b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f65419c;

        /* JADX INFO: renamed from: p2.b$a$a, reason: collision with other inner class name */
        public class C0842a implements DatabaseErrorHandler {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ o2.c.a f65420a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ p2.a[] f65421b;

            public C0842a(o2.c.a aVar, p2.a[] aVarArr) {
                this.f65420a = aVar;
                this.f65421b = aVarArr;
            }

            @Override // android.database.DatabaseErrorHandler
            public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
                p2.a aVarF = a.f(this.f65421b, sQLiteDatabase);
                this.f65420a.getClass();
                aVarF.f65407a.getPath();
                SQLiteDatabase sQLiteDatabase2 = aVarF.f65407a;
                if (!sQLiteDatabase2.isOpen()) {
                    o2.c.a.a(sQLiteDatabase2.getPath());
                    return;
                }
                List<Pair<String, String>> attachedDbs = null;
                try {
                    try {
                        attachedDbs = sQLiteDatabase2.getAttachedDbs();
                    } catch (SQLiteException unused) {
                    }
                    try {
                        aVarF.close();
                    } catch (IOException unused2) {
                    }
                } finally {
                    if (attachedDbs != null) {
                        Iterator<Pair<String, String>> it = attachedDbs.iterator();
                        while (it.hasNext()) {
                            o2.c.a.a((String) it.next().second);
                        }
                    } else {
                        o2.c.a.a(sQLiteDatabase2.getPath());
                    }
                }
            }
        }

        public a(Context context, String str, p2.a[] aVarArr, o2.c.a aVar) {
            super(context, str, null, aVar.f63644a, new C0842a(aVar, aVarArr));
            this.f65418b = aVar;
            this.f65417a = aVarArr;
        }

        public static p2.a f(p2.a[] aVarArr, SQLiteDatabase sQLiteDatabase) {
            p2.a aVar = aVarArr[0];
            if (aVar == null || aVar.f65407a != sQLiteDatabase) {
                aVarArr[0] = new p2.a(sQLiteDatabase);
            }
            return aVarArr[0];
        }

        @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
        public final synchronized void close() {
            super.close();
            this.f65417a[0] = null;
        }

        public final synchronized o2.b h() {
            this.f65419c = false;
            SQLiteDatabase writableDatabase = getWritableDatabase();
            if (!this.f65419c) {
                return f(this.f65417a, writableDatabase);
            }
            close();
            return h();
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onConfigure(SQLiteDatabase sQLiteDatabase) {
            f(this.f65417a, sQLiteDatabase);
            this.f65418b.getClass();
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onCreate(SQLiteDatabase sQLiteDatabase) {
            this.f65418b.b(f(this.f65417a, sQLiteDatabase));
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i12, int i13) {
            this.f65419c = true;
            this.f65418b.c(f(this.f65417a, sQLiteDatabase), i12, i13);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onOpen(SQLiteDatabase sQLiteDatabase) {
            if (this.f65419c) {
                return;
            }
            this.f65418b.d(f(this.f65417a, sQLiteDatabase));
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i12, int i13) {
            this.f65419c = true;
            this.f65418b.e(f(this.f65417a, sQLiteDatabase), i12, i13);
        }
    }

    public b(Context context, String str, o2.c.a aVar, boolean z12) {
        this.f65410a = context;
        this.f65411b = str;
        this.f65412c = aVar;
        this.f65413d = z12;
    }

    @Override // o2.c
    public final o2.b Y() {
        return f().h();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        f().close();
    }

    public final a f() {
        a aVar;
        synchronized (this.f65414e) {
            try {
                if (this.f65415f == null) {
                    p2.a[] aVarArr = new p2.a[1];
                    if (Build.VERSION.SDK_INT < 23 || this.f65411b == null || !this.f65413d) {
                        this.f65415f = new a(this.f65410a, this.f65411b, aVarArr, this.f65412c);
                    } else {
                        this.f65415f = new a(this.f65410a, new File(this.f65410a.getNoBackupFilesDir(), this.f65411b).getAbsolutePath(), aVarArr, this.f65412c);
                    }
                    this.f65415f.setWriteAheadLoggingEnabled(this.f65416g);
                }
                aVar = this.f65415f;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return aVar;
    }

    @Override // o2.c
    @RequiresApi(api = 16)
    public final void setWriteAheadLoggingEnabled(boolean z12) {
        synchronized (this.f65414e) {
            a aVar = this.f65415f;
            if (aVar != null) {
                aVar.setWriteAheadLoggingEnabled(z12);
            }
            this.f65416g = z12;
        }
    }
}
