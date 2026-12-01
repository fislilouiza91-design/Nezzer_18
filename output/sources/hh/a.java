package hh;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.taobao.windvane.extra.uc.i;
import android.text.TextUtils;
import com.alibaba.analytics.core.db.annotation.Column;
import com.alibaba.analytics.core.db.annotation.Ingore;
import com.alibaba.analytics.core.db.annotation.TableName;
import com.taobao.alivfsadapter.MonitorCacheEvent;
import com.taobao.ju.track.impl.TrackImpl;
import com.taobao.ju.track.param.BaseParamBuilder;
import hh.d.b;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import ph.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f54991b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f54992c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap<String, Boolean> f54990a = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap<Class<?>, List<Field>> f54993d = new HashMap<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap<Field, String> f54994e = new HashMap<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap<Class<?>, String> f54995f = new HashMap<>();

    public a(Context context) {
        d dVar = new d(context, "ut.db", null, 2, d.f54999f);
        dVar.f55000a = new AtomicInteger();
        dVar.f55002c = dVar.new b();
        this.f54991b = dVar;
        this.f54992c = "ut.db";
    }

    public final SQLiteDatabase a(Class<? extends b> cls, String str) {
        Cursor cursorRawQuery;
        boolean z12;
        char c12;
        a aVar = this;
        SQLiteDatabase writableDatabase = aVar.f54991b.getWritableDatabase();
        Boolean bool = Boolean.TRUE;
        HashMap<String, Boolean> map = aVar.f54990a;
        if (map.get(str) == null || !map.get(str).booleanValue()) {
            bool = Boolean.FALSE;
        }
        if (cls != null && !bool.booleanValue() && writableDatabase != null) {
            List<Field> listH = h(cls);
            ArrayList arrayList = new ArrayList();
            String strB = i.b(" SELECT * FROM ", str, " LIMIT 0");
            if (listH != null) {
                try {
                    cursorRawQuery = writableDatabase.rawQuery(strB, null);
                } catch (Exception unused) {
                    e.f("DBMgr", "has not create table", str);
                    cursorRawQuery = null;
                }
                z12 = cursorRawQuery == null;
                for (int i12 = 0; i12 < listH.size(); i12++) {
                    Field field = listH.get(i12);
                    if (!"_id".equalsIgnoreCase(aVar.i(field)) && (z12 || (cursorRawQuery != null && cursorRawQuery.getColumnIndex(aVar.i(field)) == -1))) {
                        arrayList.add(field);
                    }
                }
                c12 = 1;
                d.f(cursorRawQuery);
            } else {
                c12 = 1;
                z12 = false;
            }
            Class<?> cls2 = Long.TYPE;
            Class<?> cls3 = Integer.TYPE;
            if (z12) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("CREATE TABLE IF NOT EXISTS " + str + " (_id INTEGER PRIMARY KEY AUTOINCREMENT ,");
                if (arrayList.size() > 0) {
                    for (int i13 = 0; i13 < arrayList.size(); i13++) {
                        if (i13 != 0) {
                            sb2.append(",");
                        }
                        Class<?> type = ((Field) arrayList.get(i13)).getType();
                        sb2.append(" ");
                        sb2.append(aVar.i((Field) arrayList.get(i13)));
                        sb2.append(" ");
                        sb2.append((type == cls2 || type == cls3 || type == Long.class) ? "INTEGER" : "TEXT");
                        sb2.append(" ");
                        sb2.append((type == cls2 || type == cls3 || type == Long.class) ? "default 0" : "default \"\"");
                    }
                }
                sb2.append(" );");
                String string = sb2.toString();
                Object[] objArr = new Object[2];
                objArr[0] = "excute sql:";
                objArr[c12] = string;
                e.f("DBMgr", objArr);
                try {
                    writableDatabase.execSQL(string);
                } catch (Exception e12) {
                    Object[] objArr2 = new Object[2];
                    objArr2[0] = "create db error";
                    objArr2[c12] = e12;
                    e.m("DBMgr", objArr2);
                }
            } else {
                char c13 = 0;
                if (arrayList.size() > 0) {
                    String strB2 = i.b("ALTER TABLE ", str, " ADD COLUMN ");
                    StringBuilder sb3 = new StringBuilder();
                    int i14 = 0;
                    while (i14 < arrayList.size()) {
                        sb3.append(strB2);
                        sb3.append(aVar.i((Field) arrayList.get(i14)));
                        sb3.append(" ");
                        Class<?> type2 = ((Field) arrayList.get(i14)).getType();
                        sb3.append((type2 == cls2 || type2 == cls3 || type2 == Long.class) ? "INTEGER" : "TEXT");
                        String string2 = sb3.toString();
                        try {
                            writableDatabase.execSQL(string2);
                        } catch (Exception e13) {
                            Object[] objArr3 = new Object[2];
                            objArr3[c13] = "update db error...";
                            objArr3[c12] = e13;
                            e.m("DBMgr", objArr3);
                        }
                        sb3.delete(0, string2.length());
                        Object[] objArr4 = new Object[3];
                        objArr4[0] = null;
                        objArr4[c12] = "excute sql:";
                        objArr4[2] = string2;
                        e.f("DBMgr", objArr4);
                        i14++;
                        aVar = this;
                        c13 = 0;
                    }
                }
            }
            map.put(str, Boolean.TRUE);
        }
        return writableDatabase;
    }

    public final synchronized void b(Class<? extends b> cls) {
        c(j(cls));
    }

    public final synchronized void c(String str) {
        if (str == null) {
            return;
        }
        try {
            SQLiteDatabase writableDatabase = this.f54991b.getWritableDatabase();
            if (writableDatabase != null) {
                writableDatabase.delete(str, null, null);
                this.f54991b.h(writableDatabase);
            }
        } catch (Exception e12) {
            e.h("delete db data", e12, new Object[0]);
        }
    }

    public final synchronized int d(Class<? extends b> cls) {
        d dVar;
        int i12 = 0;
        synchronized (this) {
            String strJ = j(cls);
            SQLiteDatabase sQLiteDatabaseA = a(cls, strJ);
            if (sQLiteDatabaseA != null) {
                Cursor cursorRawQuery = null;
                try {
                    cursorRawQuery = sQLiteDatabaseA.rawQuery("SELECT count(*) FROM " + strJ, null);
                    if (cursorRawQuery != null) {
                        cursorRawQuery.moveToFirst();
                        i12 = cursorRawQuery.getInt(0);
                    }
                    this.f54991b.getClass();
                    d.f(cursorRawQuery);
                    dVar = this.f54991b;
                } catch (Throwable th2) {
                    try {
                        if (e.f65685a) {
                            e.i("DBMgr", th2.toString());
                        }
                        this.f54991b.getClass();
                        d.f(cursorRawQuery);
                        dVar = this.f54991b;
                    } catch (Throwable th3) {
                        this.f54991b.getClass();
                        d.f(cursorRawQuery);
                        this.f54991b.h(sQLiteDatabaseA);
                        throw th3;
                    }
                }
                dVar.h(sQLiteDatabaseA);
            } else {
                e.f("DBMgr", "[count] db is null. tableName", strJ);
            }
        }
        return i12;
    }

    public final synchronized int e(Class<? extends b> cls, String str, String[] strArr) {
        d dVar;
        SQLiteDatabase sQLiteDatabaseA = a(cls, j(cls));
        int iDelete = 0;
        if (sQLiteDatabaseA == null) {
            return 0;
        }
        try {
            iDelete = sQLiteDatabaseA.delete(j(cls), str, strArr);
            dVar = this.f54991b;
        } catch (Throwable th2) {
            try {
                e.l("DBMgr", th2, new Object[0]);
                dVar = this.f54991b;
            } catch (Throwable th3) {
                this.f54991b.h(sQLiteDatabaseA);
                throw th3;
            }
        }
        dVar.h(sQLiteDatabaseA);
        return iDelete;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized int f(List<? extends b> list) {
        d dVar;
        if (list.size() == 0) {
            return 0;
        }
        String strJ = j(list.get(0).getClass());
        SQLiteDatabase sQLiteDatabaseA = a(list.get(0).getClass(), strJ);
        if (sQLiteDatabaseA == null) {
            e.f("DBMgr", "[delete] db is null. tableName", strJ);
            return 0;
        }
        try {
            sQLiteDatabaseA.beginTransaction();
            StringBuffer stringBuffer = new StringBuffer();
            ArrayList arrayList = new ArrayList();
            for (int i12 = 0; i12 < list.size(); i12++) {
                if (arrayList.size() > 0) {
                    stringBuffer.append(" OR ");
                }
                stringBuffer.append("_id=?");
                arrayList.add(String.valueOf(list.get(i12)._id));
                if (arrayList.size() == 20) {
                    String[] strArr = new String[arrayList.size()];
                    arrayList.toArray(strArr);
                    long jDelete = sQLiteDatabaseA.delete(strJ, stringBuffer.toString(), strArr);
                    if (jDelete == arrayList.size()) {
                        e.f("DBMgr", "delete success. DbName", this.f54992c, "tableName", strJ, "whereArgs size", Integer.valueOf(arrayList.size()), "ret size", Long.valueOf(jDelete));
                    } else {
                        e.f("DBMgr", "delete fail. DbName", this.f54992c, "tableName", strJ, "whereArgs size", Integer.valueOf(arrayList.size()), "ret size", Long.valueOf(jDelete));
                    }
                    stringBuffer.delete(0, stringBuffer.length());
                    arrayList.clear();
                }
            }
            if (arrayList.size() > 0) {
                String[] strArr2 = new String[arrayList.size()];
                arrayList.toArray(strArr2);
                long jDelete2 = sQLiteDatabaseA.delete(strJ, stringBuffer.toString(), strArr2);
                if (jDelete2 == arrayList.size()) {
                    e.f("DBMgr", "delete success. DbName", this.f54992c, "tableName", strJ, "whereArgs size", Integer.valueOf(arrayList.size()), "ret size", Long.valueOf(jDelete2));
                } else {
                    e.f("DBMgr", "delete fail. DbName", this.f54992c, "tableName", strJ, "whereArgs size", Integer.valueOf(arrayList.size()), "ret size", Long.valueOf(jDelete2));
                }
            }
            try {
                sQLiteDatabaseA.setTransactionSuccessful();
            } catch (Throwable unused) {
            }
            try {
                sQLiteDatabaseA.endTransaction();
            } catch (Throwable unused2) {
            }
            dVar = this.f54991b;
        } catch (Throwable th2) {
            try {
                e.m("DBMgr", "db delete error", th2);
                try {
                    sQLiteDatabaseA.setTransactionSuccessful();
                } catch (Throwable unused3) {
                }
                try {
                    sQLiteDatabaseA.endTransaction();
                } catch (Throwable unused4) {
                }
                dVar = this.f54991b;
            } catch (Throwable th3) {
                try {
                    sQLiteDatabaseA.setTransactionSuccessful();
                } catch (Throwable unused5) {
                }
                try {
                    sQLiteDatabaseA.endTransaction();
                } catch (Throwable unused6) {
                }
                this.f54991b.h(sQLiteDatabaseA);
                throw th3;
            }
        }
        dVar.h(sQLiteDatabaseA);
        return list.size();
    }

    public final synchronized List<? extends b> g(Class<? extends b> cls, String str, String str2, int i12) {
        List<? extends b> list;
        Object objValueOf;
        List<? extends b> list2 = Collections.EMPTY_LIST;
        if (cls == null) {
            return list2;
        }
        String strJ = j(cls);
        SQLiteDatabase sQLiteDatabaseA = a(cls, strJ);
        if (sQLiteDatabaseA == null) {
            e.f("DBMgr", "[find] db is null. tableName", strJ);
            return list2;
        }
        StringBuilder sb2 = new StringBuilder("SELECT * FROM ");
        sb2.append(strJ);
        sb2.append(TextUtils.isEmpty(str) ? "" : " WHERE " + str);
        sb2.append(TextUtils.isEmpty(str2) ? "" : " ORDER BY " + str2);
        sb2.append(i12 <= 0 ? "" : " LIMIT " + i12);
        String string = sb2.toString();
        e.f("DBMgr", MonitorCacheEvent.CACHE_SQL, string);
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = sQLiteDatabaseA.rawQuery(string, null);
            ArrayList arrayList = new ArrayList();
            try {
                List<Field> listH = h(cls);
                while (cursorRawQuery != null && cursorRawQuery.moveToNext()) {
                    b bVarNewInstance = cls.newInstance();
                    for (int i13 = 0; i13 < listH.size(); i13++) {
                        Field field = listH.get(i13);
                        Class<?> type = field.getType();
                        String strI = i(field);
                        int columnIndex = cursorRawQuery.getColumnIndex(strI);
                        if (columnIndex != -1) {
                            if (type == Long.class || type == Long.TYPE) {
                                objValueOf = Long.valueOf(cursorRawQuery.getLong(columnIndex));
                            } else if (type == Integer.class || type == Integer.TYPE) {
                                objValueOf = Integer.valueOf(cursorRawQuery.getInt(columnIndex));
                            } else {
                                objValueOf = (type == Double.TYPE || type == Double.class) ? Double.valueOf(cursorRawQuery.getDouble(columnIndex)) : cursorRawQuery.getString(columnIndex);
                            }
                            try {
                                field.set(bVarNewInstance, objValueOf);
                            } catch (Exception e12) {
                                try {
                                    if ((e12 instanceof IllegalArgumentException) && (objValueOf instanceof String)) {
                                        field.set(bVarNewInstance, Boolean.valueOf((String) objValueOf));
                                    }
                                } catch (Throwable unused) {
                                }
                            }
                        } else {
                            e.m("DBMgr", "can not get field", strI);
                        }
                    }
                    arrayList.add(bVarNewInstance);
                }
                this.f54991b.getClass();
                d.f(cursorRawQuery);
                this.f54991b.h(sQLiteDatabaseA);
                list = arrayList;
            } catch (Throwable th2) {
                th = th2;
                list2 = arrayList;
                try {
                    e.m("DBMgr", "[get]", th);
                    this.f54991b.getClass();
                    d.f(cursorRawQuery);
                    this.f54991b.h(sQLiteDatabaseA);
                    list = list2;
                } catch (Throwable th3) {
                    this.f54991b.getClass();
                    d.f(cursorRawQuery);
                    this.f54991b.h(sQLiteDatabaseA);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            th = th4;
        }
        return list;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final List<Field> h(Class cls) {
        List<Field> list;
        HashMap<Class<?>, List<Field>> map = this.f54993d;
        if (map.containsKey(cls)) {
            return map.get(cls);
        }
        List<Field> list2 = Collections.EMPTY_LIST;
        if (cls != null) {
            list = list2;
            ArrayList arrayList = new ArrayList();
            for (Field field : cls.getDeclaredFields()) {
                if (field.getAnnotation(Ingore.class) == null && !field.isSynthetic()) {
                    field.setAccessible(true);
                    arrayList.add(field);
                }
            }
            if (cls.getSuperclass() != null && cls.getSuperclass() != Object.class) {
                arrayList.addAll(h(cls.getSuperclass()));
            }
            map.put((Class<?>) cls, arrayList);
            list = arrayList;
        }
        list = list2;
        return list;
    }

    public final String i(Field field) {
        HashMap<Field, String> map = this.f54994e;
        if (map.containsKey(field)) {
            return map.get(field);
        }
        Column column = (Column) field.getAnnotation(Column.class);
        String name = (column == null || TextUtils.isEmpty(column.value())) ? field.getName() : column.value();
        map.put(field, name);
        return name;
    }

    public final String j(Class<?> cls) {
        if (cls == null) {
            e.i("DBMgr", "cls is null");
            return null;
        }
        HashMap<Class<?>, String> map = this.f54995f;
        if (map.containsKey(cls)) {
            return map.get(cls);
        }
        TableName tableName = (TableName) cls.getAnnotation(TableName.class);
        String strReplace = (tableName == null || TextUtils.isEmpty(tableName.value())) ? cls.getName().replace(TrackImpl.PARAM_INTERNAL_SPM_SPLIT, BaseParamBuilder.DIVIDER) : tableName.value();
        map.put(cls, strReplace);
        return strReplace;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized void k(ArrayList arrayList) {
        d dVar;
        if (arrayList.size() == 0) {
            return;
        }
        String strJ = j(((b) arrayList.get(0)).getClass());
        SQLiteDatabase sQLiteDatabaseA = a(((b) arrayList.get(0)).getClass(), strJ);
        if (sQLiteDatabaseA == null) {
            e.m("DBMgr", "[insert]can not get available db. tableName", strJ);
            return;
        }
        e.f("DBMgr", "entities.size", Integer.valueOf(arrayList.size()));
        try {
            List<Field> listH = h(((b) arrayList.get(0)).getClass());
            ContentValues contentValues = new ContentValues();
            sQLiteDatabaseA.beginTransaction();
            for (int i12 = 0; i12 < arrayList.size(); i12++) {
                b bVar = (b) arrayList.get(i12);
                for (int i13 = 0; i13 < listH.size(); i13++) {
                    Field field = listH.get(i13);
                    String strI = i(field);
                    try {
                        try {
                            Object obj = field.get(bVar);
                            if (obj != null) {
                                contentValues.put(strI, obj + "");
                            } else {
                                contentValues.put(strI, "");
                            }
                        } catch (Exception e12) {
                            e.m("DBMgr", "get field failed", e12);
                        }
                    } catch (Exception unused) {
                        try {
                            sQLiteDatabaseA.endTransaction();
                        } catch (Exception unused2) {
                        }
                        dVar = this.f54991b;
                        dVar.h(sQLiteDatabaseA);
                    }
                }
                long j12 = bVar._id;
                if (j12 == -1) {
                    contentValues.remove("_id");
                    long jInsert = sQLiteDatabaseA.insert(strJ, null, contentValues);
                    if (jInsert != -1) {
                        bVar._id = jInsert;
                    }
                } else {
                    sQLiteDatabaseA.update(strJ, contentValues, "_id=?", new String[]{String.valueOf(j12)});
                }
                contentValues.clear();
            }
            try {
                sQLiteDatabaseA.setTransactionSuccessful();
            } catch (Exception unused3) {
            }
            try {
                sQLiteDatabaseA.endTransaction();
            } catch (Exception unused4) {
            }
            dVar = this.f54991b;
        } catch (Throwable unused5) {
            sQLiteDatabaseA.setTransactionSuccessful();
            sQLiteDatabaseA.endTransaction();
            dVar = this.f54991b;
            dVar.h(sQLiteDatabaseA);
        }
        dVar.h(sQLiteDatabaseA);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized void l(ArrayList arrayList) {
        d dVar;
        if (arrayList.size() == 0) {
            return;
        }
        String strJ = j(((b) arrayList.get(0)).getClass());
        SQLiteDatabase sQLiteDatabaseA = a(((b) arrayList.get(0)).getClass(), strJ);
        if (sQLiteDatabaseA == null) {
            e.f("DBMgr", "[update] db is null. tableName", strJ);
            return;
        }
        try {
            try {
                try {
                    sQLiteDatabaseA.beginTransaction();
                    List<Field> listH = h(((b) arrayList.get(0)).getClass());
                    for (int i12 = 0; i12 < arrayList.size(); i12++) {
                        ContentValues contentValues = new ContentValues();
                        for (int i13 = 0; i13 < listH.size(); i13++) {
                            Field field = listH.get(i13);
                            try {
                                field.setAccessible(true);
                                contentValues.put(i(field), field.get(arrayList.get(i12)) + "");
                            } catch (Exception e12) {
                                e12.printStackTrace();
                            }
                        }
                        sQLiteDatabaseA.update(strJ, contentValues, "_id=?", new String[]{((b) arrayList.get(i12))._id + ""});
                    }
                    try {
                        sQLiteDatabaseA.setTransactionSuccessful();
                    } catch (Exception unused) {
                    }
                    try {
                        sQLiteDatabaseA.endTransaction();
                    } catch (Exception unused2) {
                    }
                    dVar = this.f54991b;
                } catch (Exception unused3) {
                    sQLiteDatabaseA.setTransactionSuccessful();
                    try {
                        sQLiteDatabaseA.endTransaction();
                    } catch (Exception unused4) {
                    }
                    dVar = this.f54991b;
                    dVar.h(sQLiteDatabaseA);
                }
            } catch (Throwable th2) {
                try {
                    sQLiteDatabaseA.setTransactionSuccessful();
                } catch (Exception unused5) {
                }
                try {
                    sQLiteDatabaseA.endTransaction();
                } catch (Exception unused6) {
                }
                this.f54991b.h(sQLiteDatabaseA);
                throw th2;
            }
        } catch (Exception unused7) {
            sQLiteDatabaseA.endTransaction();
            dVar = this.f54991b;
        }
        dVar.h(sQLiteDatabaseA);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized void m(ArrayList arrayList) {
        d dVar;
        try {
            if (arrayList.size() == 0) {
                return;
            }
            String strJ = j(((b) arrayList.get(0)).getClass());
            SQLiteDatabase sQLiteDatabaseA = a(((b) arrayList.get(0)).getClass(), strJ);
            if (sQLiteDatabaseA == null) {
                e.f("DBMgr", "[updateLogPriority] db is null. tableName", strJ);
                return;
            }
            try {
                try {
                    try {
                        sQLiteDatabaseA.beginTransaction();
                        List<Field> listH = h(((b) arrayList.get(0)).getClass());
                        for (int i12 = 0; i12 < arrayList.size(); i12++) {
                            ContentValues contentValues = new ContentValues();
                            for (int i13 = 0; i13 < listH.size(); i13++) {
                                Field field = listH.get(i13);
                                String strI = i(field);
                                if (strI != null && strI.equalsIgnoreCase("priority")) {
                                    try {
                                        field.setAccessible(true);
                                        contentValues.put(strI, field.get(arrayList.get(i12)) + "");
                                        sQLiteDatabaseA.update(strJ, contentValues, "_id=?", new String[]{((b) arrayList.get(i12))._id + ""});
                                        break;
                                    } catch (Exception e12) {
                                        e12.printStackTrace();
                                    }
                                }
                            }
                        }
                        try {
                            sQLiteDatabaseA.setTransactionSuccessful();
                        } catch (Exception unused) {
                        }
                        try {
                            sQLiteDatabaseA.endTransaction();
                        } catch (Exception unused2) {
                        }
                        dVar = this.f54991b;
                    } catch (Exception unused3) {
                        try {
                            sQLiteDatabaseA.endTransaction();
                        } catch (Exception unused4) {
                        }
                        dVar = this.f54991b;
                    }
                } catch (Exception unused5) {
                    sQLiteDatabaseA.setTransactionSuccessful();
                    sQLiteDatabaseA.endTransaction();
                    dVar = this.f54991b;
                    dVar.h(sQLiteDatabaseA);
                }
                dVar.h(sQLiteDatabaseA);
            } catch (Throwable th2) {
                try {
                    sQLiteDatabaseA.setTransactionSuccessful();
                } catch (Exception unused6) {
                }
                try {
                    sQLiteDatabaseA.endTransaction();
                } catch (Exception unused7) {
                }
                this.f54991b.h(sQLiteDatabaseA);
                throw th2;
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }
}
