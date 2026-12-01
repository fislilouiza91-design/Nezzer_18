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
    public static final String[] f5323c = {"TEXT", "INTEGER", "INTEGER", "INTEGER", "INTEGER", "REAL", "REAL", "NONE"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0054a[] f5325b;

    /* JADX INFO: renamed from: com.ahe.android.hybridengine.template.db.a$a, reason: collision with other inner class name */
    public static final class C0054a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f5326a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f5327b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f5328c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f5329d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f5330e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f5331f;

        public C0054a(String str, int i10, boolean z10, boolean z11, String str2, boolean z12, Field field) {
            this.f5326a = str.toLowerCase();
            this.f5327b = i10;
            this.f5328c = z10;
            this.f5329d = z11;
            this.f5330e = str2;
            this.f5331f = z12;
            field.setAccessible(true);
        }

        public final boolean a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1038542107") ? ((Boolean) iSurgeon.surgeon$dispatch("-1038542107", new Object[]{this})).booleanValue() : "_id".equals(this.f5326a);
        }
    }

    public a() {
        C0054a[] c0054aArr;
        int i10;
        String strValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1542075864")) {
            c0054aArr = (C0054a[]) iSurgeon.surgeon$dispatch("1542075864", new Object[]{this, AHEFileDataBaseEntry.class});
        } else {
            ArrayList arrayList = new ArrayList();
            for (Class superclass = AHEFileDataBaseEntry.class; superclass != null; superclass = superclass.getSuperclass()) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "2028043974")) {
                    iSurgeon2.surgeon$dispatch("2028043974", new Object[]{this, superclass, arrayList});
                } else {
                    Field[] declaredFields = superclass.getDeclaredFields();
                    for (int i11 = 0; i11 != declaredFields.length; i11++) {
                        Field field = declaredFields[i11];
                        AHEDataBaseEntry.Column column = (AHEDataBaseEntry.Column) field.getAnnotation(AHEDataBaseEntry.Column.class);
                        if (column != null) {
                            Class<?> type = field.getType();
                            if (type == String.class) {
                                i10 = 0;
                            } else if (type == Boolean.TYPE) {
                                i10 = 1;
                            } else if (type == Short.TYPE) {
                                i10 = 2;
                            } else if (type == Integer.TYPE) {
                                i10 = 3;
                            } else if (type == Long.TYPE) {
                                i10 = 4;
                            } else if (type == Float.TYPE) {
                                i10 = 5;
                            } else if (type == Double.TYPE) {
                                i10 = 6;
                            } else {
                                if (type != byte[].class) {
                                    throw new IllegalArgumentException("Unsupported field type for column: ".concat(type.getName()));
                                }
                                i10 = 7;
                            }
                            arrayList.size();
                            arrayList.add(new C0054a(column.value(), i10, column.indexed(), column.primaryKey(), column.defaultValue(), column.notNull(), field));
                        }
                    }
                }
            }
            c0054aArr = new C0054a[arrayList.size()];
            arrayList.toArray(c0054aArr);
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1176016695")) {
            strValue = (String) iSurgeon3.surgeon$dispatch("1176016695", new Object[]{this, AHEFileDataBaseEntry.class});
        } else {
            AHEDataBaseEntry.Table table = (AHEDataBaseEntry.Table) AHEFileDataBaseEntry.class.getAnnotation(AHEDataBaseEntry.Table.class);
            strValue = table == null ? null : table.value();
        }
        this.f5324a = strValue;
        this.f5325b = c0054aArr;
        if (c0054aArr != null) {
            String[] strArr = new String[c0054aArr.length];
            for (int i12 = 0; i12 != c0054aArr.length; i12++) {
                strArr[i12] = c0054aArr[i12].f5326a;
            }
        }
    }

    public final void a(SQLiteDatabase sQLiteDatabase) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "199441106")) {
            iSurgeon.surgeon$dispatch("199441106", new Object[]{this, sQLiteDatabase});
            return;
        }
        String str = this.f5324a;
        if (TextUtils.isEmpty(str)) {
            b5.b.c("AEHybridX", "DataBase", "没有用注解定义表名");
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sbA = androidx.appcompat.view.a.a("CREATE TABLE IF NOT EXISTS ", str, " (_id INTEGER");
        C0054a[] c0054aArr = this.f5325b;
        for (C0054a c0054a : c0054aArr) {
            if (!c0054a.a()) {
                sbA.append(',');
                String str2 = c0054a.f5326a;
                sbA.append(str2);
                sbA.append(' ');
                sbA.append(f5323c[c0054a.f5327b]);
                String str3 = c0054a.f5330e;
                if (!TextUtils.isEmpty(str3)) {
                    sbA.append(" DEFAULT ");
                    sbA.append(str3);
                } else if (c0054a.f5331f) {
                    sbA.append(" NOT NULL");
                }
                if (c0054a.f5329d) {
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
        for (C0054a c0054a2 : c0054aArr) {
            if (c0054a2.f5328c) {
                sbA.append(c0054a2.f5326a);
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
        sb2.append(this.f5324a);
        sb2.append(';');
        d(sQLiteDatabase, sb2.toString());
        sb2.setLength(0);
    }

    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1310074135") ? (String) iSurgeon.surgeon$dispatch("-1310074135", new Object[]{this}) : this.f5324a;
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
