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
    public final Context f15218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f15219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o2.c.a f15220c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f15221d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f15222e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a f15223f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f15224g;

    public static class a extends SQLiteOpenHelper {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p2.a[] f15225a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final o2.c.a f15226b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f15227c;

        /* JADX INFO: renamed from: p2.b$a$a, reason: collision with other inner class name */
        public class C0176a implements DatabaseErrorHandler {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ o2.c.a f15228a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ p2.a[] f15229b;

            public C0176a(o2.c.a aVar, p2.a[] aVarArr) {
                this.f15228a = aVar;
                this.f15229b = aVarArr;
            }

            @Override // android.database.DatabaseErrorHandler
            public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
                p2.a aVarF = a.f(this.f15229b, sQLiteDatabase);
                this.f15228a.getClass();
                aVarF.f15215a.getPath();
                SQLiteDatabase sQLiteDatabase2 = aVarF.f15215a;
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
            super(context, str, null, aVar.f14958a, new C0176a(aVar, aVarArr));
            this.f15226b = aVar;
            this.f15225a = aVarArr;
        }

        public static p2.a f(p2.a[] aVarArr, SQLiteDatabase sQLiteDatabase) {
            p2.a aVar = aVarArr[0];
            if (aVar == null || aVar.f15215a != sQLiteDatabase) {
                aVarArr[0] = new p2.a(sQLiteDatabase);
            }
            return aVarArr[0];
        }

        @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
        public final synchronized void close() {
            super.close();
            this.f15225a[0] = null;
        }

        public final synchronized o2.b h() {
            this.f15227c = false;
            SQLiteDatabase writableDatabase = getWritableDatabase();
            if (!this.f15227c) {
                return f(this.f15225a, writableDatabase);
            }
            close();
            return h();
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onConfigure(SQLiteDatabase sQLiteDatabase) {
            f(this.f15225a, sQLiteDatabase);
            this.f15226b.getClass();
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onCreate(SQLiteDatabase sQLiteDatabase) {
            this.f15226b.b(f(this.f15225a, sQLiteDatabase));
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
            this.f15227c = true;
            this.f15226b.c(f(this.f15225a, sQLiteDatabase), i10, i11);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onOpen(SQLiteDatabase sQLiteDatabase) {
            if (this.f15227c) {
                return;
            }
            this.f15226b.d(f(this.f15225a, sQLiteDatabase));
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
            this.f15227c = true;
            this.f15226b.e(f(this.f15225a, sQLiteDatabase), i10, i11);
        }
    }

    public b(Context context, String str, o2.c.a aVar, boolean z10) {
        this.f15218a = context;
        this.f15219b = str;
        this.f15220c = aVar;
        this.f15221d = z10;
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
        synchronized (this.f15222e) {
            try {
                if (this.f15223f == null) {
                    p2.a[] aVarArr = new p2.a[1];
                    if (Build.VERSION.SDK_INT < 23 || this.f15219b == null || !this.f15221d) {
                        this.f15223f = new a(this.f15218a, this.f15219b, aVarArr, this.f15220c);
                    } else {
                        this.f15223f = new a(this.f15218a, new File(this.f15218a.getNoBackupFilesDir(), this.f15219b).getAbsolutePath(), aVarArr, this.f15220c);
                    }
                    this.f15223f.setWriteAheadLoggingEnabled(this.f15224g);
                }
                aVar = this.f15223f;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return aVar;
    }

    @Override // o2.c
    @RequiresApi(api = 16)
    public final void setWriteAheadLoggingEnabled(boolean z10) {
        synchronized (this.f15222e) {
            a aVar = this.f15223f;
            if (aVar != null) {
                aVar.setWriteAheadLoggingEnabled(z10);
            }
            this.f15224g = z10;
        }
    }
}
