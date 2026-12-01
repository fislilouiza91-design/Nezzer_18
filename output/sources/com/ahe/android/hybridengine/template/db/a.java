package com.ahe.android.hybridengine.template.db;

import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.reflect.Field;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f7426c = {"TEXT", "INTEGER", "INTEGER", "INTEGER", "INTEGER", "REAL", "REAL", "NONE"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0094a[] f7428b;

    /* JADX INFO: renamed from: com.ahe.android.hybridengine.template.db.a$a, reason: collision with other inner class name */
    public static final class C0094a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f7429a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f7430b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f7431c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f7432d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f7433e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f7434f;

        public C0094a(String str, int i12, boolean z12, boolean z13, String str2, boolean z14, Field field) {
            this.f7429a = str.toLowerCase();
            this.f7430b = i12;
            this.f7431c = z12;
            this.f7432d = z13;
            this.f7433e = str2;
            this.f7434f = z14;
            field.setAccessible(true);
        }

        public final boolean a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1038542107") ? ((Boolean) iSurgeon.surgeon$dispatch("-1038542107", new Object[]{this})).booleanValue() : "_id".equals(this.f7429a);
        }
    }

    public a() {
        C0094a[] c0094aArr;
        int i12;
        String strValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1542075864")) {
            c0094aArr = (C0094a[]) iSurgeon.surgeon$dispatch("1542075864", new Object[]{this, AHEFileDataBaseEntry.class});
        } else {
            ArrayList arrayList = new ArrayList();
            for (Class superclass = AHEFileDataBaseEntry.class; superclass != null; superclass = superclass.getSuperclass()) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "2028043974")) {
                    iSurgeon2.surgeon$dispatch("2028043974", new Object[]{this, superclass, arrayList});
                } else {
                    Field[] declaredFields = superclass.getDeclaredFields();
                    for (int i13 = 0; i13 != declaredFields.length; i13++) {
                        Field field = declaredFields[i13];
                        AHEDataBaseEntry.Column column = (AHEDataBaseEntry.Column) field.getAnnotation(AHEDataBaseEntry.Column.class);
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
                            arrayList.size();
                            arrayList.add(new C0094a(column.value(), i12, column.indexed(), column.primaryKey(), column.defaultValue(), column.notNull(), field));
                        }
                    }
                }
            }
            c0094aArr = new C0094a[arrayList.size()];
            arrayList.toArray(c0094aArr);
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1176016695")) {
            strValue = (String) iSurgeon3.surgeon$dispatch("1176016695", new Object[]{this, AHEFileDataBaseEntry.class});
        } else {
            AHEDataBaseEntry.Table table = (AHEDataBaseEntry.Table) AHEFileDataBaseEntry.class.getAnnotation(AHEDataBaseEntry.Table.class);
            strValue = table == null ? null : table.value();
        }
        this.f7427a = strValue;
        this.f7428b = c0094aArr;
        if (c0094aArr != null) {
            String[] strArr = new String[c0094aArr.length];
            for (int i14 = 0; i14 != c0094aArr.length; i14++) {
                strArr[i14] = c0094aArr[i14].f7429a;
            }
        }
    }

    public final void a(SQLiteDatabase sQLiteDatabase) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "199441106")) {
            iSurgeon.surgeon$dispatch("199441106", new Object[]{this, sQLiteDatabase});
            return;
        }
        String str = this.f7427a;
        if (TextUtils.isEmpty(str)) {
            b5.b.c("AEHybridX", "DataBase", "没有用注解定义表名");
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sbA = androidx.appcompat.view.a.a("CREATE TABLE IF NOT EXISTS ", str, " (_id INTEGER");
        C0094a[] c0094aArr = this.f7428b;
        for (C0094a c0094a : c0094aArr) {
            if (!c0094a.a()) {
                sbA.append(',');
                String str2 = c0094a.f7429a;
                sbA.append(str2);
                sbA.append(' ');
                sbA.append(f7426c[c0094a.f7430b]);
                String str3 = c0094a.f7433e;
                if (!TextUtils.isEmpty(str3)) {
                    sbA.append(" DEFAULT ");
                    sbA.append(str3);
                } else if (c0094a.f7434f) {
                    sbA.append(" NOT NULL");
                }
                if (c0094a.f7432d) {
                    sb2.append(str2);
                    sb2.append(",");
                }
            }
        }
        if (sb2.length() > 0) {
            sb2.deleteCharAt(sb2.length() - 1);
            sbA.append(", PRIMARY KEY(");
            sbA.append(sb2.toString());
            sbA.append(")");
        }
        sbA.append(");");
        d(sQLiteDatabase, sbA.toString());
        sbA.setLength(0);
        ah0.a.a("CREATE INDEX index_template ON ", str, "(", sbA);
        for (C0094a c0094a2 : c0094aArr) {
            if (c0094a2.f7431c) {
                sbA.append(c0094a2.f7429a);
                sbA.append(",");
            }
        }
        sbA.deleteCharAt(sbA.length() - 1);
        sbA.append(");");
        d(sQLiteDatabase, sbA.toString());
        sbA.setLength(0);
    }

    public final void b(SQLiteDatabase sQLiteDatabase) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1877387903")) {
            iSurgeon.surgeon$dispatch("1877387903", new Object[]{this, sQLiteDatabase});
            return;
        }
        StringBuilder sb2 = new StringBuilder("DROP TABLE IF EXISTS ");
        sb2.append(this.f7427a);
        sb2.append(';');
        d(sQLiteDatabase, sb2.toString());
        sb2.setLength(0);
    }

    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1310074135") ? (String) iSurgeon.surgeon$dispatch("-1310074135", new Object[]{this}) : this.f7427a;
    }

    public final void d(SQLiteDatabase sQLiteDatabase, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1299108028")) {
            iSurgeon.surgeon$dispatch("-1299108028", new Object[]{this, sQLiteDatabase, str});
        } else {
            sQLiteDatabase.execSQL(str);
        }
    }
}
