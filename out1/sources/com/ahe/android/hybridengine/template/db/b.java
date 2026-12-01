package com.ahe.android.hybridengine.template.db;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteStatement;
import android.taobao.windvane.extra.uc.i;
import android.taobao.windvane.jsbridge.WVPluginManager;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.ahe.android.hybridengine.monitor.AHEAppMonitor;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import o5.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f5332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f5333c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String[] f5334d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f5335a;

    public final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C0055b f5336a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public SQLiteDatabase f5337b;

        public a(Context context) {
            this.f5337b = null;
            C0055b c0055b = b.this.new C0055b(context);
            this.f5336a = c0055b;
            try {
                this.f5337b = c0055b.getWritableDatabase();
            } catch (Throwable th2) {
                b.a(b.this, th2);
            }
        }

        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1658923402")) {
                iSurgeon.surgeon$dispatch("1658923402", new Object[]{this});
            }
        }

        public final SQLiteDatabase b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1467222221")) {
                return (SQLiteDatabase) iSurgeon.surgeon$dispatch("-1467222221", new Object[]{this});
            }
            if (this.f5337b == null) {
                try {
                    this.f5337b = this.f5336a.getReadableDatabase();
                } catch (Throwable th2) {
                    b.a(b.this, th2);
                }
            }
            return this.f5337b;
        }

        public final SQLiteDatabase c() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-257307933")) {
                return (SQLiteDatabase) iSurgeon.surgeon$dispatch("-257307933", new Object[]{this});
            }
            if (this.f5337b == null) {
                try {
                    this.f5337b = this.f5336a.getWritableDatabase();
                } catch (Throwable th2) {
                    b.a(b.this, th2);
                }
            }
            return this.f5337b;
        }
    }

    /* JADX INFO: renamed from: com.ahe.android.hybridengine.template.db.b$b, reason: collision with other inner class name */
    public final class C0055b extends SQLiteOpenHelper {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public C0055b(Context context) {
            super(context, "ae_hybrid", (SQLiteDatabase.CursorFactory) null, 1);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onCreate(SQLiteDatabase sQLiteDatabase) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2000778260")) {
                iSurgeon.surgeon$dispatch("-2000778260", new Object[]{this, sQLiteDatabase});
                return;
            }
            long jNanoTime = System.nanoTime();
            AHEFileDataBaseEntry.SCHEMA.a(sQLiteDatabase);
            b.b(b.this, System.nanoTime() - jNanoTime);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1858572296")) {
                iSurgeon.surgeon$dispatch("-1858572296", new Object[]{this, sQLiteDatabase, Integer.valueOf(i10), Integer.valueOf(i11)});
            } else {
                AHEFileDataBaseEntry.SCHEMA.b(sQLiteDatabase);
                onCreate(sQLiteDatabase);
            }
        }
    }

    static {
        String strC = AHEFileDataBaseEntry.SCHEMA.c();
        f5332b = strC;
        f5333c = i.b("insert or replace into ", strC, "(biz_type,name,version,main_path,style_files,url) values(?,?,?,?,?,?)");
        f5334d = new String[]{"biz_type", WVPluginManager.KEY_NAME, "version", "main_path", "style_files", "url"};
    }

    public static void a(b bVar, Throwable th2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-296375946")) {
            iSurgeon.surgeon$dispatch("-296375946", new Object[]{bVar, "AEHybridX_db", "DB_Open", 60011, th2});
        } else {
            bVar.j("AEHybridX_db", "DB_Open", null, 60011, th2);
        }
    }

    public static void b(b bVar, long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "180951606")) {
            iSurgeon.surgeon$dispatch("180951606", new Object[]{bVar, "DB_Create", Long.valueOf(j10)});
        } else {
            AHEAppMonitor.l(2, "AEHybridX_db", "DB", "DB_Create", null, AHEAppMonitor.c(j10), j10);
        }
    }

    public final void c(@NonNull SQLiteStatement sQLiteStatement, int i10, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1927396865")) {
            iSurgeon.surgeon$dispatch("-1927396865", new Object[]{this, sQLiteStatement, Integer.valueOf(i10), str});
        } else if (str == null) {
            sQLiteStatement.bindNull(i10);
        } else {
            sQLiteStatement.bindString(i10, str);
        }
    }

    public final void d(AHETemplateItem aHETemplateItem, String str) {
        a aVar = this.f5335a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-743050604")) {
            iSurgeon.surgeon$dispatch("-743050604", new Object[]{this, str, aHETemplateItem});
            return;
        }
        if (TextUtils.isEmpty(str) || !r5.b.b(aHETemplateItem)) {
            return;
        }
        try {
            String[] strArr = {str, aHETemplateItem.name, String.valueOf(aHETemplateItem.version)};
            SQLiteDatabase sQLiteDatabaseC = aVar.c();
            if (sQLiteDatabaseC != null) {
                sQLiteDatabaseC.delete(f5332b, "biz_type=? AND name=? AND version=?", strArr);
                aVar.a();
            }
        } catch (Throwable th2) {
            j(str, "DB_Delete", aHETemplateItem, 60013, th2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00a3  */
    public final void e(@NonNull SQLiteStatement sQLiteStatement, @NonNull String str, @NonNull AHETemplateItem aHETemplateItem) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "440851985")) {
            ((Boolean) iSurgeon.surgeon$dispatch("440851985", new Object[]{this, sQLiteStatement, str, aHETemplateItem})).getClass();
            return;
        }
        c(sQLiteStatement, 1, str);
        c(sQLiteStatement, 2, aHETemplateItem.name);
        sQLiteStatement.bindLong(3, aHETemplateItem.version);
        c(sQLiteStatement, 4, aHETemplateItem.packageInfo.f15033a);
        HashMap map = aHETemplateItem.packageInfo.f15034b;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-495299663")) {
            string = (String) iSurgeon2.surgeon$dispatch("-495299663", new Object[]{this, map});
        } else if (map == null || map.isEmpty()) {
            string = null;
        } else {
            StringBuilder sb2 = new StringBuilder();
            for (Map.Entry entry : map.entrySet()) {
                sb2.append((String) entry.getKey());
                sb2.append(',');
                sb2.append((String) entry.getValue());
                sb2.append(',');
            }
            if (sb2.length() > 0) {
                sb2.deleteCharAt(sb2.length() - 1);
                string = sb2.toString();
            } else {
                string = null;
            }
        }
        c(sQLiteStatement, 5, string);
        c(sQLiteStatement, 6, aHETemplateItem.templateUrl);
        sQLiteStatement.executeInsert();
    }

    public final LinkedList f(AHETemplateItem aHETemplateItem, String str) {
        String[] strArrSplit;
        int length;
        a aVar = this.f5335a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1677569689")) {
            return (LinkedList) iSurgeon.surgeon$dispatch("-1677569689", new Object[]{this, str, aHETemplateItem});
        }
        LinkedList linkedList = new LinkedList();
        String[] strArr = {str, aHETemplateItem.name};
        Cursor cursor = null;
        try {
            SQLiteDatabase sQLiteDatabaseB = aVar.b();
            if (sQLiteDatabaseB == null) {
                i(str, "DB_Query", aHETemplateItem, 60015, "SQLiteDatabase = null");
                aVar.a();
                return linkedList;
            }
            Cursor cursorQuery = sQLiteDatabaseB.query(f5332b, f5334d, "biz_type=? AND name=?", strArr, null, null, "version desc");
            if (cursorQuery != null) {
                while (cursorQuery.moveToNext()) {
                    AHETemplateItem aHETemplateItem2 = new AHETemplateItem();
                    aHETemplateItem2.packageInfo = new h();
                    aHETemplateItem2.name = aHETemplateItem.name;
                    aHETemplateItem2.version = cursorQuery.getLong(2);
                    aHETemplateItem2.packageInfo.f15033a = cursorQuery.getString(3);
                    String string = cursorQuery.getString(4);
                    if (!TextUtils.isEmpty(string) && (length = (strArrSplit = string.split(",")).length) > 1 && length % 2 == 0) {
                        aHETemplateItem2.packageInfo.f15034b = new HashMap();
                        for (int i10 = 0; i10 < length; i10 += 2) {
                            aHETemplateItem2.packageInfo.f15034b.put(strArrSplit[i10], strArrSplit[i10 + 1]);
                        }
                    }
                    aHETemplateItem2.templateUrl = cursorQuery.getString(5);
                    linkedList.addFirst(aHETemplateItem2);
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            aVar.a();
            return linkedList;
        } catch (Throwable th2) {
            try {
                j(str, "DB_Query", aHETemplateItem, 60015, th2);
                return linkedList;
            } finally {
                if (0 != 0) {
                    cursor.close();
                }
                aVar.a();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0124 A[DONT_GENERATE] */
    public final Map<String, LinkedList<AHETemplateItem>> g(String str, String[] strArr) {
        HashMap map;
        Throwable th2;
        String[] strArrSplit;
        int length;
        a aVar = this.f5335a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1052760203")) {
            return (Map) iSurgeon.surgeon$dispatch("-1052760203", new Object[]{this, str, strArr});
        }
        String[] strArr2 = new String[strArr.length + 1];
        strArr2[0] = str;
        StringBuilder sb2 = new StringBuilder("biz_type=? AND name in (");
        int i10 = 0;
        while (i10 < strArr.length) {
            int i11 = i10 + 1;
            strArr2[i11] = strArr[i10];
            if (i10 != strArr.length - 1) {
                sb2.append("?,");
            } else {
                sb2.append(WVUtils.URL_DATA_CHAR);
            }
            i10 = i11;
        }
        sb2.append(")");
        HashMap map2 = new HashMap();
        Cursor cursor = null;
        try {
            SQLiteDatabase sQLiteDatabaseB = aVar.b();
            if (sQLiteDatabaseB == null) {
                try {
                    i(str, "DB_Query", null, 60015, "SQLiteDatabase = null");
                    aVar.a();
                    return map2;
                } catch (Throwable th3) {
                    th2 = th3;
                    map = map2;
                    try {
                        HashMap map3 = map;
                        j(str, "DB_Query", null, 60015, th2);
                        return map3;
                    } finally {
                        if (cursor != null) {
                            cursor.close();
                        }
                        aVar.a();
                    }
                }
            }
            map = map2;
            try {
                Cursor cursorQuery = sQLiteDatabaseB.query(f5332b, f5334d, sb2.toString(), strArr2, null, null, "name asc, version desc");
                if (cursorQuery != null) {
                    while (cursorQuery.moveToNext()) {
                        try {
                            String string = cursorQuery.getString(1);
                            LinkedList linkedList = (LinkedList) map.get(string);
                            if (linkedList == null) {
                                linkedList = new LinkedList();
                                map.put(string, linkedList);
                            }
                            AHETemplateItem aHETemplateItem = new AHETemplateItem();
                            aHETemplateItem.packageInfo = new h();
                            aHETemplateItem.name = cursorQuery.getString(1);
                            aHETemplateItem.version = cursorQuery.getLong(2);
                            aHETemplateItem.packageInfo.f15033a = cursorQuery.getString(3);
                            String string2 = cursorQuery.getString(4);
                            if (!TextUtils.isEmpty(string2) && (length = (strArrSplit = string2.split(",")).length) > 1 && length % 2 == 0) {
                                aHETemplateItem.packageInfo.f15034b = new HashMap();
                                for (int i12 = 0; i12 < length; i12 += 2) {
                                    aHETemplateItem.packageInfo.f15034b.put(strArrSplit[i12], strArrSplit[i12 + 1]);
                                }
                            }
                            aHETemplateItem.templateUrl = cursorQuery.getString(5);
                            linkedList.addFirst(aHETemplateItem);
                        } catch (Throwable th4) {
                            th = th4;
                            cursor = cursorQuery;
                            th2 = th;
                            HashMap map4 = map;
                            j(str, "DB_Query", null, 60015, th2);
                            return map4;
                        }
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                aVar.a();
                return map;
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (Throwable th6) {
            th = th6;
            map = map2;
        }
    }

    public final void h(AHETemplateItem aHETemplateItem, String str) {
        h hVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "24193710")) {
            iSurgeon.surgeon$dispatch("24193710", new Object[]{this, str, aHETemplateItem});
            return;
        }
        if (TextUtils.isEmpty(str) || aHETemplateItem == null || (hVar = aHETemplateItem.packageInfo) == null || TextUtils.isEmpty(hVar.f15033a)) {
            return;
        }
        a aVar = this.f5335a;
        SQLiteDatabase sQLiteDatabaseC = aVar.c();
        if (sQLiteDatabaseC == null || !sQLiteDatabaseC.isOpen()) {
            i(str, "DB_Store", aHETemplateItem, 60014, "SQLiteDatabase = null");
        } else {
            try {
                e(sQLiteDatabaseC.compileStatement(f5333c), str, aHETemplateItem);
            } catch (Throwable th2) {
                j(str, "DB_Store", aHETemplateItem, 60014, th2);
            }
        }
        aVar.a();
    }

    public final void i(String str, String str2, AHETemplateItem aHETemplateItem, int i10, String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1445104831")) {
            iSurgeon.surgeon$dispatch("-1445104831", new Object[]{this, str, str2, aHETemplateItem, Integer.valueOf(i10), str3});
            return;
        }
        com.ahe.android.hybridengine.h hVar = new com.ahe.android.hybridengine.h(str);
        hVar.f5155b = aHETemplateItem;
        com.ahe.android.hybridengine.h.a aVar = new com.ahe.android.hybridengine.h.a("DB", str2, i10);
        aVar.f5163e = str3;
        ArrayList arrayList = new ArrayList();
        hVar.f5156c = arrayList;
        arrayList.add(aVar);
        AHEAppMonitor.h(hVar);
    }

    public final void j(String str, String str2, AHETemplateItem aHETemplateItem, int i10, Throwable th2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1748688098")) {
            iSurgeon.surgeon$dispatch("-1748688098", new Object[]{this, str, str2, aHETemplateItem, Integer.valueOf(i10), th2});
        } else {
            i(str, str2, aHETemplateItem, i10, n4.a.a(th2));
        }
    }
}
