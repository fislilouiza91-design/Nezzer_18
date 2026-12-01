package com.taobao.android.trade.template.db;

import ah0.a;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import aq0.a0;
import com.aliexpress.service.utils.concurrent.FixedSizeBlockingDeque;
import com.lazada.msg.ui.component.translationpanel.i;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.lang.reflect.Field;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class EntrySchema {
    private static final String FULL_TEXT_INDEX_SUFFIX = "_fulltext";
    private static final String[] SQLITE_TYPES = {"TEXT", "INTEGER", "INTEGER", "INTEGER", "INTEGER", "REAL", "REAL", "NONE"};
    private static final String TAG = "EntrySchema";
    public static final int TYPE_BLOB = 7;
    public static final int TYPE_BOOLEAN = 1;
    public static final int TYPE_DOUBLE = 6;
    public static final int TYPE_FLOAT = 5;
    public static final int TYPE_INT = 3;
    public static final int TYPE_LONG = 4;
    public static final int TYPE_SHORT = 2;
    public static final int TYPE_STRING = 0;
    private final ColumnInfo[] mColumnInfo;
    private final boolean mHasFullTextIndex;
    private final String[] mProjection;
    private final String mTableName;

    public static final class ColumnInfo {
        private static final String ID_KEY = "_id";
        public final String defaultValue;
        public final Field field;
        public final boolean fullText;
        public final boolean indexed;
        public final String name;
        public final int projectionIndex;
        public final int type;

        public ColumnInfo(String str, int i12, boolean z12, boolean z13, String str2, Field field, int i13) {
            this.name = str.toLowerCase();
            this.type = i12;
            this.indexed = z12;
            this.fullText = z13;
            this.defaultValue = str2;
            this.field = field;
            this.projectionIndex = i13;
            field.setAccessible(true);
        }

        public boolean isId() {
            return "_id".equals(this.name);
        }
    }

    public EntrySchema(Class<? extends Entry> cls) {
        ColumnInfo[] columnInfo = parseColumnInfo(cls);
        this.mTableName = parseTableName(cls);
        this.mColumnInfo = columnInfo;
        boolean z12 = false;
        String[] strArr = new String[0];
        if (columnInfo != null) {
            strArr = new String[columnInfo.length];
            boolean z13 = false;
            for (int i12 = 0; i12 != columnInfo.length; i12++) {
                ColumnInfo columnInfo2 = columnInfo[i12];
                strArr[i12] = columnInfo2.name;
                if (columnInfo2.fullText) {
                    z13 = true;
                }
            }
            z12 = z13;
        }
        this.mProjection = strArr;
        this.mHasFullTextIndex = z12;
    }

    private void logExecSql(SQLiteDatabase sQLiteDatabase, String str) {
        sQLiteDatabase.execSQL(str);
    }

    private ColumnInfo[] parseColumnInfo(Class<?> cls) {
        ArrayList<ColumnInfo> arrayList = new ArrayList<>();
        while (cls != null) {
            parseColumnInfo(cls, arrayList);
            cls = cls.getSuperclass();
        }
        ColumnInfo[] columnInfoArr = new ColumnInfo[arrayList.size()];
        arrayList.toArray(columnInfoArr);
        return columnInfoArr;
    }

    private String parseTableName(Class<?> cls) {
        Entry.Table table = (Entry.Table) cls.getAnnotation(Entry.Table.class);
        if (table == null) {
            return null;
        }
        return table.value();
    }

    private void setIfNotNull(Field field, Object obj, Object obj2) throws IllegalAccessException {
        if (obj2 != null) {
            field.set(obj, obj2);
        }
    }

    public void createTables(SQLiteDatabase sQLiteDatabase) {
        String str = this.mTableName;
        Utils.assertTrue(str != null);
        StringBuilder sb2 = new StringBuilder("CREATE TABLE ");
        sb2.append(str);
        sb2.append(" (_id INTEGER PRIMARY KEY AUTOINCREMENT");
        for (ColumnInfo columnInfo : this.mColumnInfo) {
            if (!columnInfo.isId()) {
                sb2.append(',');
                sb2.append(columnInfo.name);
                sb2.append(' ');
                sb2.append(SQLITE_TYPES[columnInfo.type]);
                if (!TextUtils.isEmpty(columnInfo.defaultValue)) {
                    sb2.append(" DEFAULT ");
                    sb2.append(columnInfo.defaultValue);
                }
            }
        }
        sb2.append(");");
        logExecSql(sQLiteDatabase, sb2.toString());
        sb2.setLength(0);
        for (ColumnInfo columnInfo2 : this.mColumnInfo) {
            if (columnInfo2.indexed) {
                a.a("CREATE INDEX ", str, "_index_", sb2);
                i.b(sb2, columnInfo2.name, " ON ", str, " (");
                logExecSql(sQLiteDatabase, a0.b(sb2, columnInfo2.name, ");"));
                sb2.setLength(0);
            }
        }
        if (this.mHasFullTextIndex) {
            String str2 = str + FULL_TEXT_INDEX_SUFFIX;
            sb2.append("CREATE VIRTUAL TABLE ");
            sb2.append(str2);
            sb2.append(" USING FTS3 (_id INTEGER PRIMARY KEY");
            for (ColumnInfo columnInfo3 : this.mColumnInfo) {
                if (columnInfo3.fullText) {
                    String str3 = columnInfo3.name;
                    sb2.append(',');
                    sb2.append(str3);
                    sb2.append(AVFSCacheConstants.TEXT_TYPE);
                }
            }
            sb2.append(");");
            logExecSql(sQLiteDatabase, sb2.toString());
            sb2.setLength(0);
            StringBuilder sb3 = new StringBuilder("INSERT OR REPLACE INTO ");
            sb3.append(str2);
            sb3.append(" (_id");
            for (ColumnInfo columnInfo4 : this.mColumnInfo) {
                if (columnInfo4.fullText) {
                    sb3.append(',');
                    sb3.append(columnInfo4.name);
                }
            }
            sb3.append(") VALUES (new._id");
            for (ColumnInfo columnInfo5 : this.mColumnInfo) {
                if (columnInfo5.fullText) {
                    sb3.append(",new.");
                    sb3.append(columnInfo5.name);
                }
            }
            sb3.append(");");
            String string = sb3.toString();
            sb2.append("CREATE TRIGGER ");
            sb2.append(str);
            i.b(sb2, "_insert_trigger AFTER INSERT ON ", str, " FOR EACH ROW BEGIN ", string);
            sb2.append("END;");
            logExecSql(sQLiteDatabase, sb2.toString());
            sb2.setLength(0);
            sb2.append("CREATE TRIGGER ");
            sb2.append(str);
            sb2.append("_update_trigger AFTER UPDATE ON ");
            logExecSql(sQLiteDatabase, android.taobao.windvane.jsbridge.a.a(sb2, str, " FOR EACH ROW BEGIN ", string, "END;"));
            sb2.setLength(0);
            sb2.append("CREATE TRIGGER ");
            sb2.append(str);
            sb2.append("_delete_trigger AFTER DELETE ON ");
            logExecSql(sQLiteDatabase, android.taobao.windvane.jsbridge.a.a(sb2, str, " FOR EACH ROW BEGIN DELETE FROM ", str2, " WHERE _id = old._id; END;"));
            sb2.setLength(0);
        }
    }

    public <T extends Entry> T cursorToObject(Cursor cursor, T t7) {
        try {
            for (ColumnInfo columnInfo : this.mColumnInfo) {
                int i12 = columnInfo.projectionIndex;
                Field field = columnInfo.field;
                Object string = null;
                switch (columnInfo.type) {
                    case 0:
                        if (!cursor.isNull(i12)) {
                            string = cursor.getString(i12);
                        }
                        field.set(t7, string);
                        break;
                    case 1:
                        short s12 = cursor.getShort(i12);
                        boolean z12 = true;
                        if (s12 != 1) {
                            z12 = false;
                        }
                        field.setBoolean(t7, z12);
                        break;
                    case 2:
                        field.setShort(t7, cursor.getShort(i12));
                        break;
                    case 3:
                        field.setInt(t7, cursor.getInt(i12));
                        break;
                    case 4:
                        field.setLong(t7, cursor.getLong(i12));
                        break;
                    case 5:
                        field.setFloat(t7, cursor.getFloat(i12));
                        break;
                    case 6:
                        field.setDouble(t7, cursor.getDouble(i12));
                        break;
                    case 7:
                        if (!cursor.isNull(i12)) {
                            string = cursor.getBlob(i12);
                        }
                        field.set(t7, string);
                        break;
                }
            }
            return t7;
        } catch (IllegalAccessException e12) {
            throw new RuntimeException(e12);
        }
    }

    public void deleteAll(SQLiteDatabase sQLiteDatabase) {
        logExecSql(sQLiteDatabase, a0.b(new StringBuilder("DELETE FROM "), this.mTableName, FixedSizeBlockingDeque.SEPERATOR_1));
    }

    public boolean deleteWithId(SQLiteDatabase sQLiteDatabase, long j12) {
        return sQLiteDatabase.delete(this.mTableName, "_id=?", new String[]{Long.toString(j12)}) == 1;
    }

    public void dropTables(SQLiteDatabase sQLiteDatabase) {
        String str = this.mTableName;
        StringBuilder sb2 = new StringBuilder("DROP TABLE IF EXISTS ");
        sb2.append(str);
        sb2.append(';');
        logExecSql(sQLiteDatabase, sb2.toString());
        sb2.setLength(0);
        if (this.mHasFullTextIndex) {
            sb2.append("DROP TABLE IF EXISTS ");
            sb2.append(str);
            sb2.append(FULL_TEXT_INDEX_SUFFIX);
            sb2.append(';');
            logExecSql(sQLiteDatabase, sb2.toString());
        }
    }

    public ColumnInfo getColumn(String str) {
        int columnIndex = getColumnIndex(str);
        if (columnIndex < 0) {
            return null;
        }
        return this.mColumnInfo[columnIndex];
    }

    public int getColumnIndex(String str) {
        for (ColumnInfo columnInfo : this.mColumnInfo) {
            if (columnInfo.name.equals(str)) {
                return columnInfo.projectionIndex;
            }
        }
        return -1;
    }

    public ColumnInfo[] getColumnInfo() {
        return this.mColumnInfo;
    }

    public String[] getProjection() {
        return this.mProjection;
    }

    public String getTableName() {
        return this.mTableName;
    }

    public long insertOrReplace(SQLiteDatabase sQLiteDatabase, Entry entry) {
        ContentValues contentValues = new ContentValues();
        objectToValues(entry, contentValues);
        if (entry.id == 0) {
            contentValues.remove("_id");
        }
        long jReplace = sQLiteDatabase.replace(this.mTableName, "_id", contentValues);
        entry.id = jReplace;
        return jReplace;
    }

    public void objectToValues(Entry entry, ContentValues contentValues) {
        try {
            for (ColumnInfo columnInfo : this.mColumnInfo) {
                String str = columnInfo.name;
                Field field = columnInfo.field;
                switch (columnInfo.type) {
                    case 0:
                        contentValues.put(str, (String) field.get(entry));
                        break;
                    case 1:
                        contentValues.put(str, Boolean.valueOf(field.getBoolean(entry)));
                        break;
                    case 2:
                        contentValues.put(str, Short.valueOf(field.getShort(entry)));
                        break;
                    case 3:
                        contentValues.put(str, Integer.valueOf(field.getInt(entry)));
                        break;
                    case 4:
                        contentValues.put(str, Long.valueOf(field.getLong(entry)));
                        break;
                    case 5:
                        contentValues.put(str, Float.valueOf(field.getFloat(entry)));
                        break;
                    case 6:
                        contentValues.put(str, Double.valueOf(field.getDouble(entry)));
                        break;
                    case 7:
                        contentValues.put(str, (byte[]) field.get(entry));
                        break;
                }
            }
        } catch (IllegalAccessException e12) {
            throw new RuntimeException(e12);
        }
    }

    public Cursor queryAll(SQLiteDatabase sQLiteDatabase) {
        return sQLiteDatabase.query(this.mTableName, this.mProjection, null, null, null, null, null);
    }

    public boolean queryWithId(SQLiteDatabase sQLiteDatabase, long j12, Entry entry) {
        boolean z12;
        Cursor cursorQuery = sQLiteDatabase.query(this.mTableName, this.mProjection, "_id=?", new String[]{Long.toString(j12)}, null, null, null);
        if (cursorQuery.moveToFirst()) {
            cursorToObject(cursorQuery, entry);
            z12 = true;
        } else {
            z12 = false;
        }
        cursorQuery.close();
        return z12;
    }

    public String toDebugString(Entry entry) {
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("ID=");
            sb2.append(entry.id);
            for (ColumnInfo columnInfo : this.mColumnInfo) {
                String str = columnInfo.name;
                Object obj = columnInfo.field.get(entry);
                sb2.append(" ");
                sb2.append(str);
                sb2.append("=");
                sb2.append(obj == null ? "null" : obj.toString());
            }
            return sb2.toString();
        } catch (IllegalAccessException e12) {
            throw new RuntimeException(e12);
        }
    }

    public <T extends Entry> T valuesToObject(ContentValues contentValues, T t7) {
        try {
            for (ColumnInfo columnInfo : this.mColumnInfo) {
                String str = columnInfo.name;
                Field field = columnInfo.field;
                switch (columnInfo.type) {
                    case 0:
                        setIfNotNull(field, t7, contentValues.getAsString(str));
                        break;
                    case 1:
                        setIfNotNull(field, t7, contentValues.getAsBoolean(str));
                        break;
                    case 2:
                        setIfNotNull(field, t7, contentValues.getAsShort(str));
                        break;
                    case 3:
                        setIfNotNull(field, t7, contentValues.getAsInteger(str));
                        break;
                    case 4:
                        setIfNotNull(field, t7, contentValues.getAsLong(str));
                        break;
                    case 5:
                        setIfNotNull(field, t7, contentValues.getAsFloat(str));
                        break;
                    case 6:
                        setIfNotNull(field, t7, contentValues.getAsDouble(str));
                        break;
                    case 7:
                        setIfNotNull(field, t7, contentValues.getAsByteArray(str));
                        break;
                }
            }
            return t7;
        } catch (IllegalAccessException e12) {
            throw new RuntimeException(e12);
        }
    }

    private void parseColumnInfo(Class<?> cls, ArrayList<ColumnInfo> arrayList) {
        int i12;
        Field[] declaredFields = cls.getDeclaredFields();
        for (int i13 = 0; i13 != declaredFields.length; i13++) {
            Field field = declaredFields[i13];
            Entry.Column column = (Entry.Column) field.getAnnotation(Entry.Column.class);
            if (column != null) {
                Class<?> type = field.getType();
                if (type == String.class) {
                    i12 = 0;
                } else if (type == Boolean.TYPE) {
                    i12 = 1;
                } else if (type == Short.TYPE) {
                    i12 = 2;
                } else if (type == Integer.TYPE) {
                    i12 = 3;
                } else if (type == Long.TYPE) {
                    i12 = 4;
                } else if (type == Float.TYPE) {
                    i12 = 5;
                } else if (type == Double.TYPE) {
                    i12 = 6;
                } else {
                    if (type != byte[].class) {
                        throw new IllegalArgumentException("Unsupported field type for column: ".concat(type.getName()));
                    }
                    i12 = 7;
                }
                arrayList.add(new ColumnInfo(column.value(), i12, column.indexed(), column.fullText(), column.defaultValue(), field, arrayList.size()));
            }
        }
    }

    public String toDebugString(Entry entry, String... strArr) {
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("ID=");
            sb2.append(entry.id);
            for (String str : strArr) {
                Object obj = getColumn(str).field.get(entry);
                sb2.append(" ");
                sb2.append(str);
                sb2.append("=");
                sb2.append(obj == null ? "null" : obj.toString());
            }
            return sb2.toString();
        } catch (IllegalAccessException e12) {
            throw new RuntimeException(e12);
        }
    }
}
