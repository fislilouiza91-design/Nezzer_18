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
import com.alibaba.analytics.core.model.Log;
import com.alibaba.global.verifysdk.widget.CodeInputView;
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
    public final d f13789b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f13790c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap<String, Boolean> f13788a = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap<Class<?>, List<Field>> f13791d = new HashMap<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap<Field, String> f13792e = new HashMap<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap<Class<?>, String> f13793f = new HashMap<>();

    public a(Context context) {
        d dVar = new d(context, "ut.db", null, 2, d.f13797f);
        dVar.f13798a = new AtomicInteger();
        dVar.f13800c = dVar.new b();
        this.f13789b = dVar;
        this.f13790c = "ut.db";
    }

    public final SQLiteDatabase a(Class<? extends b> cls, String str) {
        Cursor cursorRawQuery;
        boolean z10;
        char c10;
        a aVar = this;
        SQLiteDatabase writableDatabase = aVar.f13789b.getWritableDatabase();
        Boolean bool = Boolean.TRUE;
        HashMap<String, Boolean> map = aVar.f13788a;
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
                z10 = cursorRawQuery == null;
                for (int i10 = 0; i10 < listH.size(); i10++) {
                    Field field = listH.get(i10);
                    if (!"_id".equalsIgnoreCase(aVar.i(field)) && (z10 || (cursorRawQuery != null && cursorRawQuery.getColumnIndex(aVar.i(field)) == -1))) {
                        arrayList.add(field);
                    }
                }
                c10 = 1;
                d.f(cursorRawQuery);
            } else {
                c10 = 1;
                z10 = false;
            }
            Class<?> cls2 = Long.TYPE;
            Class<?> cls3 = Integer.TYPE;
            if (z10) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("CREATE TABLE IF NOT EXISTS " + str + " (_id INTEGER PRIMARY KEY AUTOINCREMENT ,");
                if (arrayList.size() > 0) {
                    for (int i11 = 0; i11 < arrayList.size(); i11++) {
                        if (i11 != 0) {
                            sb2.append(",");
                        }
                        Class<?> type = ((Field) arrayList.get(i11)).getType();
                        sb2.append(" ");
                        sb2.append(aVar.i((Field) arrayList.get(i11)));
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
                objArr[c10] = string;
                e.f("DBMgr", objArr);
                try {
                    writableDatabase.execSQL(string);
                } catch (Exception e10) {
                    Object[] objArr2 = new Object[2];
                    objArr2[0] = "create db error";
                    objArr2[c10] = e10;
                    e.m("DBMgr", objArr2);
                }
            } else {
                char c11 = 0;
                if (arrayList.size() > 0) {
                    String strB2 = i.b("ALTER TABLE ", str, " ADD COLUMN ");
                    StringBuilder sb3 = new StringBuilder();
                    int i12 = 0;
                    while (i12 < arrayList.size()) {
                        sb3.append(strB2);
                        sb3.append(aVar.i((Field) arrayList.get(i12)));
                        sb3.append(" ");
                        Class<?> type2 = ((Field) arrayList.get(i12)).getType();
                        sb3.append((type2 == cls2 || type2 == cls3 || type2 == Long.class) ? "INTEGER" : "TEXT");
                        String string2 = sb3.toString();
                        try {
                            writableDatabase.execSQL(string2);
                        } catch (Exception e11) {
                            Object[] objArr3 = new Object[2];
                            objArr3[c11] = "update db error...";
                            objArr3[c10] = e11;
                            e.m("DBMgr", objArr3);
                        }
                        sb3.delete(0, string2.length());
                        Object[] objArr4 = new Object[3];
                        objArr4[0] = null;
                        objArr4[c10] = "excute sql:";
                        objArr4[2] = string2;
                        e.f("DBMgr", objArr4);
                        i12++;
                        aVar = this;
                        c11 = 0;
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
            SQLiteDatabase writableDatabase = this.f13789b.getWritableDatabase();
            if (writableDatabase != null) {
                writableDatabase.delete(str, null, null);
                this.f13789b.h(writableDatabase);
            }
        } catch (Exception e10) {
            e.h("delete db data", e10, new Object[0]);
        }
    }

    public final synchronized int d(Class<? extends b> cls) {
        d dVar;
        int i10 = 0;
        synchronized (this) {
            String strJ = j(cls);
            SQLiteDatabase sQLiteDatabaseA = a(cls, strJ);
            if (sQLiteDatabaseA != null) {
                Cursor cursorRawQuery = null;
                try {
                    cursorRawQuery = sQLiteDatabaseA.rawQuery("SELECT count(*) FROM " + strJ, null);
                    if (cursorRawQuery != null) {
                        cursorRawQuery.moveToFirst();
                        i10 = cursorRawQuery.getInt(0);
                    }
                    this.f13789b.getClass();
                    d.f(cursorRawQuery);
                    dVar = this.f13789b;
                } catch (Throwable th2) {
                    try {
                        if (e.f15322a) {
                            e.i("DBMgr", th2.toString());
                        }
                        this.f13789b.getClass();
                        d.f(cursorRawQuery);
                        dVar = this.f13789b;
                    } catch (Throwable th3) {
                        this.f13789b.getClass();
                        d.f(cursorRawQuery);
                        this.f13789b.h(sQLiteDatabaseA);
                        throw th3;
                    }
                }
                dVar.h(sQLiteDatabaseA);
            } else {
                e.f("DBMgr", "[count] db is null. tableName", strJ);
            }
        }
        return i10;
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
            dVar = this.f13789b;
        } catch (Throwable th2) {
            try {
                e.l("DBMgr", th2, new Object[0]);
                dVar = this.f13789b;
            } catch (Throwable th3) {
                this.f13789b.h(sQLiteDatabaseA);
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
            for (int i10 = 0; i10 < list.size(); i10++) {
                if (arrayList.size() > 0) {
                    stringBuffer.append(" OR ");
                }
                stringBuffer.append("_id=?");
                arrayList.add(String.valueOf(list.get(i10)._id));
                if (arrayList.size() == 20) {
                    String[] strArr = new String[arrayList.size()];
                    arrayList.toArray(strArr);
                    long jDelete = sQLiteDatabaseA.delete(strJ, stringBuffer.toString(), strArr);
                    if (jDelete == arrayList.size()) {
                        e.f("DBMgr", "delete success. DbName", this.f13790c, "tableName", strJ, "whereArgs size", Integer.valueOf(arrayList.size()), "ret size", Long.valueOf(jDelete));
                    } else {
                        e.f("DBMgr", "delete fail. DbName", this.f13790c, "tableName", strJ, "whereArgs size", Integer.valueOf(arrayList.size()), "ret size", Long.valueOf(jDelete));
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
                    e.f("DBMgr", "delete success. DbName", this.f13790c, "tableName", strJ, "whereArgs size", Integer.valueOf(arrayList.size()), "ret size", Long.valueOf(jDelete2));
                } else {
                    e.f("DBMgr", "delete fail. DbName", this.f13790c, "tableName", strJ, "whereArgs size", Integer.valueOf(arrayList.size()), "ret size", Long.valueOf(jDelete2));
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
            dVar = this.f13789b;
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
                dVar = this.f13789b;
            } catch (Throwable th3) {
                try {
                    sQLiteDatabaseA.setTransactionSuccessful();
                } catch (Throwable unused5) {
                }
                try {
                    sQLiteDatabaseA.endTransaction();
                } catch (Throwable unused6) {
                }
                this.f13789b.h(sQLiteDatabaseA);
                throw th3;
            }
        }
        dVar.h(sQLiteDatabaseA);
        return list.size();
    }

    public final synchronized List<? extends b> g(Class<? extends b> cls, String str, String str2, int i10) {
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
        sb2.append(TextUtils.isEmpty(str) ? CodeInputView.EMPTY_TEXT : " WHERE " + str);
        sb2.append(TextUtils.isEmpty(str2) ? CodeInputView.EMPTY_TEXT : " ORDER BY " + str2);
        sb2.append(i10 <= 0 ? CodeInputView.EMPTY_TEXT : " LIMIT " + i10);
        String string = sb2.toString();
        e.f("DBMgr", "sql", string);
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = sQLiteDatabaseA.rawQuery(string, null);
            ArrayList arrayList = new ArrayList();
            try {
                List<Field> listH = h(cls);
                while (cursorRawQuery != null && cursorRawQuery.moveToNext()) {
                    b bVarNewInstance = cls.newInstance();
                    for (int i11 = 0; i11 < listH.size(); i11++) {
                        Field field = listH.get(i11);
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
                            } catch (Exception e10) {
                                try {
                                    if ((e10 instanceof IllegalArgumentException) && (objValueOf instanceof String)) {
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
                this.f13789b.getClass();
                d.f(cursorRawQuery);
                this.f13789b.h(sQLiteDatabaseA);
                list = arrayList;
            } catch (Throwable th2) {
                th = th2;
                list2 = arrayList;
                try {
                    e.m("DBMgr", "[get]", th);
                    this.f13789b.getClass();
                    d.f(cursorRawQuery);
                    this.f13789b.h(sQLiteDatabaseA);
                    list = list2;
                } catch (Throwable th3) {
                    this.f13789b.getClass();
                    d.f(cursorRawQuery);
                    this.f13789b.h(sQLiteDatabaseA);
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
        HashMap<Class<?>, List<Field>> map = this.f13791d;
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
        HashMap<Field, String> map = this.f13792e;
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
        HashMap<Class<?>, String> map = this.f13793f;
        if (map.containsKey(cls)) {
            return map.get(cls);
        }
        TableName tableName = (TableName) cls.getAnnotation(TableName.class);
        String strReplace = (tableName == null || TextUtils.isEmpty(tableName.value())) ? cls.getName().replace(".", "_") : tableName.value();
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
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                b bVar = (b) arrayList.get(i10);
                for (int i11 = 0; i11 < listH.size(); i11++) {
                    Field field = listH.get(i11);
                    String strI = i(field);
                    try {
                        try {
                            Object obj = field.get(bVar);
                            if (obj != null) {
                                contentValues.put(strI, obj + CodeInputView.EMPTY_TEXT);
                            } else {
                                contentValues.put(strI, CodeInputView.EMPTY_TEXT);
                            }
                        } catch (Exception e10) {
                            e.m("DBMgr", "get field failed", e10);
                        }
                    } catch (Exception unused) {
                        try {
                            sQLiteDatabaseA.endTransaction();
                        } catch (Exception unused2) {
                        }
                        dVar = this.f13789b;
                        dVar.h(sQLiteDatabaseA);
                    }
                }
                long j10 = bVar._id;
                if (j10 == -1) {
                    contentValues.remove("_id");
                    long jInsert = sQLiteDatabaseA.insert(strJ, null, contentValues);
                    if (jInsert != -1) {
                        bVar._id = jInsert;
                    }
                } else {
                    sQLiteDatabaseA.update(strJ, contentValues, "_id=?", new String[]{String.valueOf(j10)});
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
            dVar = this.f13789b;
        } catch (Throwable unused5) {
            sQLiteDatabaseA.setTransactionSuccessful();
            sQLiteDatabaseA.endTransaction();
            dVar = this.f13789b;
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
                    for (int i10 = 0; i10 < arrayList.size(); i10++) {
                        ContentValues contentValues = new ContentValues();
                        for (int i11 = 0; i11 < listH.size(); i11++) {
                            Field field = listH.get(i11);
                            try {
                                field.setAccessible(true);
                                contentValues.put(i(field), field.get(arrayList.get(i10)) + CodeInputView.EMPTY_TEXT);
                            } catch (Exception e10) {
                                e10.printStackTrace();
                            }
                        }
                        sQLiteDatabaseA.update(strJ, contentValues, "_id=?", new String[]{((b) arrayList.get(i10))._id + CodeInputView.EMPTY_TEXT});
                    }
                    try {
                        sQLiteDatabaseA.setTransactionSuccessful();
                    } catch (Exception unused) {
                    }
                    try {
                        sQLiteDatabaseA.endTransaction();
                    } catch (Exception unused2) {
                    }
                    dVar = this.f13789b;
                } catch (Exception unused3) {
                    sQLiteDatabaseA.setTransactionSuccessful();
                    try {
                        sQLiteDatabaseA.endTransaction();
                    } catch (Exception unused4) {
                    }
                    dVar = this.f13789b;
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
                this.f13789b.h(sQLiteDatabaseA);
                throw th2;
            }
        } catch (Exception unused7) {
            sQLiteDatabaseA.endTransaction();
            dVar = this.f13789b;
        }
        dVar.h(sQLiteDatabaseA);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized void m(ArrayList arrayList) {
        d dVar;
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
                    for (int i10 = 0; i10 < arrayList.size(); i10++) {
                        ContentValues contentValues = new ContentValues();
                        for (int i11 = 0; i11 < listH.size(); i11++) {
                            Field field = listH.get(i11);
                            String strI = i(field);
                            if (strI != null && strI.equalsIgnoreCase(Log.FIELD_NAME_PRIORITY)) {
                                try {
                                    field.setAccessible(true);
                                    contentValues.put(strI, field.get(arrayList.get(i10)) + CodeInputView.EMPTY_TEXT);
                                    sQLiteDatabaseA.update(strJ, contentValues, "_id=?", new String[]{((b) arrayList.get(i10))._id + CodeInputView.EMPTY_TEXT});
                                    break;
                                } catch (Exception e10) {
                                    e10.printStackTrace();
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
                    dVar = this.f13789b;
                } catch (Exception unused3) {
                    try {
                        sQLiteDatabaseA.endTransaction();
                    } catch (Exception unused4) {
                    }
                    dVar = this.f13789b;
                }
            } catch (Exception unused5) {
                sQLiteDatabaseA.setTransactionSuccessful();
                sQLiteDatabaseA.endTransaction();
                dVar = this.f13789b;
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
            this.f13789b.h(sQLiteDatabaseA);
            throw th2;
        }
    }
}
