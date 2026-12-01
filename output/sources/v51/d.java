package v51;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import com.taobao.message.orm_common.constant.ConfigModelKey;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class d implements c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f71241a;

    public class a extends SQLiteOpenHelper {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f71242a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f71243b;

        public final void f(String str) {
            SQLiteDatabase writableDatabase;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-49855115")) {
                iSurgeon.surgeon$dispatch("-49855115", new Object[]{this, str});
                return;
            }
            synchronized (this.f71242a) {
                try {
                    try {
                        writableDatabase = getWritableDatabase();
                        try {
                            writableDatabase.delete(this.f71243b, "key=?", new String[]{str});
                            writableDatabase.close();
                        } catch (Throwable th2) {
                            th = th2;
                            if (writableDatabase != null) {
                                writableDatabase.close();
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    writableDatabase = null;
                }
            }
        }

        public final b h(String str) {
            Throwable th2;
            Exception exc;
            Cursor cursorQuery;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1431916600")) {
                return (b) iSurgeon.surgeon$dispatch("-1431916600", new Object[]{this, str});
            }
            synchronized (this.f71242a) {
                Cursor cursor = null;
                try {
                    try {
                        cursorQuery = getReadableDatabase().query(this.f71243b, new String[]{"value", ConfigModelKey.CACHETIME}, "key=?", new String[]{str}, null, null, null);
                        try {
                            try {
                                if (!cursorQuery.moveToFirst()) {
                                    cursorQuery.close();
                                    return null;
                                }
                                String string = cursorQuery.getString(0);
                                long j12 = cursorQuery.getLong(1);
                                b bVar = new b(str, string);
                                bVar.f71238a = j12;
                                cursorQuery.close();
                                return bVar;
                            } catch (Exception e12) {
                                exc = e12;
                                l.d("SQLiteHelper", exc, new Object[0]);
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                                return null;
                            }
                        } catch (Throwable th3) {
                            th2 = th3;
                            cursor = cursorQuery;
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                } catch (Exception e13) {
                    exc = e13;
                    cursorQuery = null;
                } catch (Throwable th5) {
                    th2 = th5;
                }
                th2 = th3;
                cursor = cursorQuery;
                if (cursor == null) {
                    throw th2;
                }
                cursor.close();
                throw th2;
            }
        }

        /* JADX WARN: Code duplicated, block: B:40:0x0084 A[Catch: all -> 0x006e, TryCatch #4 {all -> 0x006e, blocks: (B:8:0x001f, B:22:0x0069, B:23:0x006c, B:28:0x0072, B:37:0x0080, B:40:0x0084, B:41:0x0087), top: B:47:0x001f }] */
        /* JADX WARN: Multi-variable type inference failed */
        public final ArrayList<b> i() {
            Cursor cursorRawQuery;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-937677177")) {
                return (ArrayList) iSurgeon.surgeon$dispatch("-937677177", new Object[]{this});
            }
            synchronized (this.f71242a) {
                try {
                    ArrayList<b> arrayList = new ArrayList<>();
                    di1.a aVar = 0;
                    try {
                        try {
                            cursorRawQuery = getReadableDatabase().rawQuery("select key,value,cacheTime from " + this.f71243b, null);
                            if (cursorRawQuery != null) {
                                try {
                                    if (cursorRawQuery.moveToFirst()) {
                                        while (!cursorRawQuery.isAfterLast()) {
                                            String string = cursorRawQuery.getString(0);
                                            String string2 = cursorRawQuery.getString(1);
                                            long j12 = cursorRawQuery.getLong(2);
                                            b bVar = new b(string, string2);
                                            bVar.f71238a = j12;
                                            arrayList.add(bVar);
                                            cursorRawQuery.moveToNext();
                                        }
                                        cursorRawQuery.close();
                                        return arrayList;
                                    }
                                } catch (Exception e12) {
                                    e = e12;
                                    e.printStackTrace();
                                    if (cursorRawQuery != null) {
                                    }
                                    return null;
                                }
                            }
                            if (cursorRawQuery != null) {
                                cursorRawQuery.close();
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            aVar = "select key,value,cacheTime from ";
                            if (aVar != 0) {
                                aVar.close();
                            }
                            throw th;
                        }
                    } catch (Exception e13) {
                        e = e13;
                        cursorRawQuery = null;
                    } catch (Throwable th3) {
                        th = th3;
                        if (aVar != 0) {
                            aVar.close();
                        }
                        throw th;
                    }
                    return null;
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }

        public final void k(String str, String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "647590029")) {
                iSurgeon.surgeon$dispatch("647590029", new Object[]{this, str, str2});
                return;
            }
            synchronized (this.f71242a) {
                SQLiteDatabase sQLiteDatabase = null;
                try {
                    try {
                        SQLiteDatabase writableDatabase = getWritableDatabase();
                        try {
                            ContentValues contentValues = new ContentValues();
                            contentValues.put("key", str);
                            contentValues.put("value", str2);
                            contentValues.put(ConfigModelKey.CACHETIME, Long.valueOf(System.currentTimeMillis()));
                            writableDatabase.insert(this.f71243b, null, contentValues);
                            writableDatabase.close();
                        } catch (Throwable th2) {
                            th = th2;
                            sQLiteDatabase = writableDatabase;
                            if (sQLiteDatabase != null) {
                                sQLiteDatabase.close();
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }

        public final void n(String str, String str2) {
            SQLiteDatabase writableDatabase;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1043122845")) {
                iSurgeon.surgeon$dispatch("1043122845", new Object[]{this, str, str2});
                return;
            }
            synchronized (this.f71242a) {
                try {
                    try {
                        writableDatabase = getWritableDatabase();
                        try {
                            ContentValues contentValues = new ContentValues();
                            contentValues.put("value", str2);
                            contentValues.put(ConfigModelKey.CACHETIME, Long.valueOf(System.currentTimeMillis()));
                            writableDatabase.update(this.f71243b, contentValues, "key=?", new String[]{str});
                            writableDatabase.close();
                        } catch (Throwable th2) {
                            th = th2;
                            if (writableDatabase != null) {
                                writableDatabase.close();
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        writableDatabase = null;
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onCreate(SQLiteDatabase sQLiteDatabase) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "990333484")) {
                iSurgeon.surgeon$dispatch("990333484", new Object[]{this, sQLiteDatabase});
                return;
            }
            sQLiteDatabase.execSQL("create table if not exists " + this.f71243b + "(key varchar(128) primary key,value varchar(4096),cacheTime long)");
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i12, int i13) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1335096904")) {
                iSurgeon.surgeon$dispatch("-1335096904", new Object[]{this, sQLiteDatabase, Integer.valueOf(i12), Integer.valueOf(i13)});
            }
        }
    }

    @Override // v51.c
    public final ArrayList<b> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1762768725") ? (ArrayList) iSurgeon.surgeon$dispatch("1762768725", new Object[]{this}) : this.f71241a.i();
    }

    @Override // v51.c
    public final void close() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1335677578")) {
            iSurgeon.surgeon$dispatch("-1335677578", new Object[]{this});
        } else {
            this.f71241a.close();
        }
    }

    @Override // v51.c
    public final String put(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1555135533")) {
            return (String) iSurgeon.surgeon$dispatch("1555135533", new Object[]{this, str, str2});
        }
        a aVar = this.f71241a;
        b bVarH = aVar.h(str);
        if (bVarH != null) {
            aVar.n(str, str2);
            return bVarH.f71240c;
        }
        aVar.k(str, str2);
        return null;
    }

    @Override // v51.c
    public final String remove(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1463525502")) {
            return (String) iSurgeon.surgeon$dispatch("1463525502", new Object[]{this, str});
        }
        a aVar = this.f71241a;
        b bVarH = aVar.h(str);
        if (bVarH == null) {
            return null;
        }
        aVar.f(str);
        return bVarH.f71240c;
    }
}
