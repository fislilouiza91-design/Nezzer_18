package hh;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.io.File;
import java.io.FileFilter;
import ph.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SQLiteDatabase f13794a;

    public static class a implements FileFilter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f13795a;

        public a(String str) {
            this.f13795a = str;
        }

        @Override // java.io.FileFilter
        public final boolean accept(File file) {
            return file.getName().startsWith(this.f13795a);
        }
    }

    public static boolean h(File file) {
        boolean zDelete = file.delete() | new File(file.getPath() + "-journal").delete() | new File(file.getPath() + "-shm").delete() | new File(file.getPath() + "-wal").delete();
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            File[] fileArrListFiles = parentFile.listFiles(new a(file.getName() + "-mj"));
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    zDelete |= file2.delete();
                }
            }
        }
        return zDelete;
    }

    public final void f() {
        getWritableDatabase();
        synchronized (this) {
            SQLiteDatabase sQLiteDatabase = this.f13794a;
            if (sQLiteDatabase == null) {
                return;
            }
            try {
                sQLiteDatabase.close();
            } catch (Throwable unused) {
            }
            this.f13794a = null;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final synchronized SQLiteDatabase getWritableDatabase() {
        try {
            if (this.f13794a == null) {
                SQLiteDatabase writableDatabase = super.getWritableDatabase();
                this.f13794a = writableDatabase;
                boolean zIsDatabaseIntegrityOk = writableDatabase.isDatabaseIntegrityOk();
                e.f("SQLiteCheckHelper", "isDatabaseIntegrityOk", Boolean.valueOf(zIsDatabaseIntegrityOk));
                if (!zIsDatabaseIntegrityOk) {
                    e.i("SQLiteCheckHelper", "delete Database", Boolean.valueOf(h(new File(this.f13794a.getPath()))));
                }
                e.f("SQLiteCheckHelper", "WritableDatabase", this.f13794a);
            }
        } catch (Throwable th2) {
            e.m("TAG", "e", th2);
        }
        return this.f13794a;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        try {
            Cursor cursorRawQuery = sQLiteDatabase.rawQuery("PRAGMA journal_mode=DELETE", null);
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
        } catch (Throwable unused) {
        }
        super.onOpen(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
    }
}
