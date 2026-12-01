package x51;

import android.content.ContentValues;
import android.content.ContextWrapper;
import android.database.Cursor;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.service.utils.l;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f72829a;

    public static class a extends ContextWrapper {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public c f72830a;

        @Override // android.content.ContextWrapper, android.content.Context
        public final File getDatabasePath(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1954251231")) {
                return (File) iSurgeon.surgeon$dispatch("1954251231", new Object[]{this, str});
            }
            File file = new File(this.f72830a.g());
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(file, str);
            if (file2.exists()) {
                return file2;
            }
            try {
                file2.createNewFile();
                return file2;
            } catch (IOException e12) {
                l.d("DatabaseContext", e12, new Object[0]);
                return null;
            }
        }

        @Override // android.content.ContextWrapper, android.content.Context
        public final SQLiteDatabase openOrCreateDatabase(String str, int i12, SQLiteDatabase.CursorFactory cursorFactory) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1865669799") ? (SQLiteDatabase) iSurgeon.surgeon$dispatch("-1865669799", new Object[]{this, str, Integer.valueOf(i12), cursorFactory}) : SQLiteDatabase.openOrCreateDatabase(getDatabasePath(str), (SQLiteDatabase.CursorFactory) null);
        }

        @Override // android.content.ContextWrapper, android.content.Context
        public final SQLiteDatabase openOrCreateDatabase(String str, int i12, SQLiteDatabase.CursorFactory cursorFactory, DatabaseErrorHandler databaseErrorHandler) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-959847947") ? (SQLiteDatabase) iSurgeon.surgeon$dispatch("-959847947", new Object[]{this, str, Integer.valueOf(i12), cursorFactory, databaseErrorHandler}) : SQLiteDatabase.openOrCreateDatabase(getDatabasePath(str), (SQLiteDatabase.CursorFactory) null);
        }
    }

    public static class b extends SQLiteOpenHelper {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static b f72831a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final HashMap f72832b = new HashMap();

        public static synchronized b f(ContextWrapper contextWrapper) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "505522171")) {
                return (b) iSurgeon.surgeon$dispatch("505522171", new Object[]{contextWrapper});
            }
            if (f72831a == null) {
                f72831a = new b(contextWrapper, "cache.db", null, 1);
            }
            return f72831a;
        }

        public static synchronized b h(ContextWrapper contextWrapper, String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "134254705")) {
                return (b) iSurgeon.surgeon$dispatch("134254705", new Object[]{contextWrapper, str});
            }
            if (!TextUtils.isEmpty(str) && !"GLOBAL".equals(str)) {
                HashMap map = f72832b;
                if (map.containsKey(str)) {
                    return (b) map.get(str);
                }
                b bVar = new b(contextWrapper, str + "_cache.db", null, 1);
                map.put(str, bVar);
                return bVar;
            }
            return f(contextWrapper);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onCreate(SQLiteDatabase sQLiteDatabase) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "680110041")) {
                iSurgeon.surgeon$dispatch("680110041", new Object[]{this, sQLiteDatabase});
            } else {
                sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS cache (_group VARCHAR, key VARCHAR, value TEXT, last_modified long, last_accessed long, PRIMARY KEY ( _group, key))");
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onOpen(SQLiteDatabase sQLiteDatabase) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-426050677")) {
                iSurgeon.surgeon$dispatch("-426050677", new Object[]{this, sQLiteDatabase});
            } else {
                super.onOpen(sQLiteDatabase);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i12, int i13) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-432066325")) {
                iSurgeon.surgeon$dispatch("-432066325", new Object[]{this, sQLiteDatabase, Integer.valueOf(i12), Integer.valueOf(i13)});
            }
        }
    }

    public final x51.b.C1058b a(String str, String str2) throws Throwable {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-879327621")) {
            return (x51.b.C1058b) iSurgeon.surgeon$dispatch("-879327621", new Object[]{this, str, str2});
        }
        Cursor cursor = null;
        try {
            Cursor cursorRawQuery = this.f72829a.getReadableDatabase().rawQuery("SELECT * FROM cache WHERE _group = ? AND key = ?", new String[]{str, str2});
            try {
                if (!cursorRawQuery.moveToFirst()) {
                    cursorRawQuery.close();
                    return null;
                }
                x51.b.C1058b c1058b = new x51.b.C1058b();
                c1058b.f72819a = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("_group"));
                c1058b.f72820b = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("key"));
                c1058b.f72821c = cursorRawQuery.getBlob(cursorRawQuery.getColumnIndex("value"));
                c1058b.f72822d = cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("last_modified"));
                cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("last_accessed"));
                cursorRawQuery.close();
                return c1058b;
            } catch (Throwable th2) {
                th = th2;
                cursor = cursorRawQuery;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final void b(long j12, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1344272763")) {
            iSurgeon.surgeon$dispatch("1344272763", new Object[]{this, str, Long.valueOf(j12)});
        } else if (j12 > 0) {
            this.f72829a.getWritableDatabase().delete(ManifestProperty.FetchType.CACHE, "_group=? AND last_modified<?", new String[]{str, String.valueOf(System.currentTimeMillis() - (j12 * 1000))});
        }
    }

    public final void c(ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "524983724")) {
            iSurgeon.surgeon$dispatch("524983724", new Object[]{this, arrayList});
            return;
        }
        if (arrayList.size() == 0) {
            return;
        }
        SQLiteDatabase writableDatabase = this.f72829a.getWritableDatabase();
        try {
            writableDatabase.beginTransaction();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                x51.b.C1058b c1058b = (x51.b.C1058b) it.next();
                ContentValues contentValues = new ContentValues();
                String str = c1058b.f72819a;
                if (str == null) {
                    str = "default";
                }
                contentValues.put("_group", str);
                contentValues.put("key", c1058b.f72820b);
                contentValues.put("value", c1058b.f72821c);
                long jCurrentTimeMillis = c1058b.f72822d;
                if (jCurrentTimeMillis <= 0) {
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
                contentValues.put("last_modified", Long.valueOf(jCurrentTimeMillis));
                writableDatabase.replace(ManifestProperty.FetchType.CACHE, null, contentValues);
            }
            writableDatabase.setTransactionSuccessful();
        } finally {
            writableDatabase.endTransaction();
        }
    }

    public final void d(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1324616016")) {
            iSurgeon.surgeon$dispatch("-1324616016", new Object[]{this, str, str2});
        } else {
            this.f72829a.getWritableDatabase().delete(ManifestProperty.FetchType.CACHE, "_group=? AND key=?", new String[]{str, str2});
        }
    }
}
