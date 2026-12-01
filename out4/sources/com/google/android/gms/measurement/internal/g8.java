package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@VisibleForTesting
public final class g8 extends v3 {
    public final f8 c;
    public zzej d;
    public volatile Boolean e;
    public final s7 f;
    public final y8 g;
    public final ArrayList h;
    public final u7 i;

    public g8(x4 x4Var) {
        super(x4Var);
        this.h = new ArrayList();
        this.g = new y8(x4Var.n);
        this.c = new f8(this);
        this.f = new s7(this, x4Var);
        this.i = new u7(this, x4Var);
    }

    public static void t(g8 g8Var, ComponentName componentName) {
        g8Var.g();
        if (g8Var.d != null) {
            g8Var.d = null;
            p3 p3Var = g8Var.a.i;
            x4.k(p3Var);
            p3Var.n.b(componentName, "Disconnected from device MeasurementService");
            g8Var.g();
            g8Var.u();
        }
    }

    @Override // com.google.android.gms.measurement.internal.v3
    public final boolean j() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:188:0x02cc A[Catch: all -> 0x0142, TRY_ENTER, TryCatch #12 {all -> 0x0142, blocks: (B:67:0x0137, B:69:0x013c, B:188:0x02cc, B:190:0x02d2, B:191:0x02d5, B:85:0x0168, B:86:0x016b, B:84:0x0164, B:96:0x0181, B:98:0x0195, B:105:0x01ad, B:106:0x01b1, B:107:0x01b4, B:103:0x01a7, B:109:0x01b7, B:113:0x01cb, B:125:0x01ea, B:126:0x01ee, B:127:0x01f1, B:123:0x01e4, B:130:0x01f6, B:133:0x0206, B:140:0x0230, B:142:0x024c, B:143:0x0258), top: B:269:0x0137 }] */
    /* JADX WARN: Code duplicated, block: B:193:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:195:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:202:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:204:0x0302  */
    /* JADX WARN: Code duplicated, block: B:211:0x031f  */
    /* JADX WARN: Code duplicated, block: B:213:0x0324  */
    /* JADX WARN: Code duplicated, block: B:219:0x0335  */
    /* JADX WARN: Code duplicated, block: B:221:0x033a  */
    /* JADX WARN: Code duplicated, block: B:320:0x0329 A[SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @VisibleForTesting
    @WorkerThread
    public final void k(zzej zzejVar, AbstractSafeParcelable abstractSafeParcelable, zzq zzqVar) throws Throwable {
        ArrayList arrayList;
        SQLiteDatabase sQLiteDatabaseK;
        SQLiteDatabase sQLiteDatabase;
        Cursor cursor;
        Cursor cursor2;
        Cursor cursor3;
        Cursor cursorQuery;
        long j;
        String str;
        String[] strArr;
        zzac zzacVarCreateFromParcel;
        zzlk zzlkVarCreateFromParcel;
        int size;
        g();
        h();
        x4 x4Var = this.a;
        x4Var.getClass();
        x4Var.getClass();
        int i = 0;
        int i2 = 100;
        int i3 = 0;
        for (int i4 = 100; i3 < 1001 && i2 == i4; i4 = 100) {
            ArrayList arrayList2 = new ArrayList();
            j3 j3VarP = x4Var.p();
            j3VarP.g();
            if (j3VarP.d) {
                arrayList = null;
            } else {
                ArrayList arrayList3 = new ArrayList();
                x4 x4Var2 = j3VarP.a;
                if (x4Var2.a.getDatabasePath("google_app_measurement_local.db").exists()) {
                    int i5 = 5;
                    int i6 = 0;
                    int i7 = 5;
                    while (true) {
                        if (i6 < i5) {
                            try {
                                sQLiteDatabaseK = j3VarP.k();
                                if (sQLiteDatabaseK == null) {
                                    try {
                                        try {
                                            j3VarP.d = true;
                                        } catch (Throwable th) {
                                            th = th;
                                            sQLiteDatabaseK = sQLiteDatabaseK;
                                            cursor3 = null;
                                            if (cursor3 != null) {
                                                cursor3.close();
                                            }
                                            if (sQLiteDatabaseK != null) {
                                                sQLiteDatabaseK.close();
                                            }
                                            throw th;
                                        }
                                    } catch (SQLiteDatabaseLockedException unused) {
                                        i6 = i6;
                                        cursor = null;
                                        try {
                                            SystemClock.sleep(i7);
                                            i7 += 20;
                                            if (cursor != null) {
                                                cursor.close();
                                            }
                                            if (sQLiteDatabaseK != null) {
                                                sQLiteDatabaseK.close();
                                            }
                                            i6++;
                                            i = 0;
                                            i5 = 5;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            cursor3 = cursor;
                                            if (cursor3 != null) {
                                                cursor3.close();
                                            }
                                            if (sQLiteDatabaseK != null) {
                                                sQLiteDatabaseK.close();
                                            }
                                            throw th;
                                        }
                                    } catch (SQLiteFullException e) {
                                        e = e;
                                        i6 = i6;
                                        cursor2 = null;
                                        try {
                                            p3 p3Var = x4Var2.i;
                                            x4.k(p3Var);
                                            p3Var.f.b(e, "Error reading entries from local database");
                                            j3VarP.d = true;
                                            if (cursor2 != null) {
                                                cursor2.close();
                                            }
                                            if (sQLiteDatabaseK != null) {
                                                sQLiteDatabaseK.close();
                                            }
                                            i7 = i7;
                                            i6++;
                                            i = 0;
                                            i5 = 5;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            cursor3 = cursor2;
                                            if (cursor3 != null) {
                                                cursor3.close();
                                            }
                                            if (sQLiteDatabaseK != null) {
                                                sQLiteDatabaseK.close();
                                            }
                                            throw th;
                                        }
                                    } catch (SQLiteException e2) {
                                        e = e2;
                                        i6 = i6;
                                        sQLiteDatabase = sQLiteDatabaseK;
                                        cursor = null;
                                        if (sQLiteDatabase != null) {
                                            sQLiteDatabase.endTransaction();
                                        }
                                        p3 p3Var2 = x4Var2.i;
                                        x4.k(p3Var2);
                                        p3Var2.f.b(e, "Error reading entries from local database");
                                        j3VarP.d = true;
                                        if (cursor != null) {
                                            cursor.close();
                                        }
                                        if (sQLiteDatabase != null) {
                                            sQLiteDatabase.close();
                                        }
                                        i7 = i7;
                                        i7 = i7;
                                        i6++;
                                        i = 0;
                                        i5 = 5;
                                    }
                                } else {
                                    sQLiteDatabaseK.beginTransaction();
                                    try {
                                        cursorQuery = sQLiteDatabaseK.query("messages", new String[]{"rowid"}, "type=?", new String[]{"3"}, null, null, "rowid desc", "1");
                                        try {
                                            long j2 = -1;
                                            if (cursorQuery.moveToFirst()) {
                                                j = cursorQuery.getLong(i);
                                                cursorQuery.close();
                                            } else {
                                                try {
                                                    cursorQuery.close();
                                                    j = -1;
                                                } catch (SQLiteDatabaseLockedException unused2) {
                                                    i6 = i6;
                                                    sQLiteDatabaseK = sQLiteDatabaseK;
                                                    cursor = null;
                                                    SystemClock.sleep(i7);
                                                    i7 += 20;
                                                    if (cursor != null) {
                                                        cursor.close();
                                                    }
                                                    if (sQLiteDatabaseK != null) {
                                                        sQLiteDatabaseK.close();
                                                    }
                                                    i6++;
                                                    i = 0;
                                                    i5 = 5;
                                                } catch (SQLiteFullException e3) {
                                                    e = e3;
                                                    i6 = i6;
                                                    sQLiteDatabaseK = sQLiteDatabaseK;
                                                    cursor2 = null;
                                                    p3 p3Var3 = x4Var2.i;
                                                    x4.k(p3Var3);
                                                    p3Var3.f.b(e, "Error reading entries from local database");
                                                    j3VarP.d = true;
                                                    if (cursor2 != null) {
                                                        cursor2.close();
                                                    }
                                                    if (sQLiteDatabaseK != null) {
                                                        sQLiteDatabaseK.close();
                                                    }
                                                    i7 = i7;
                                                    i6++;
                                                    i = 0;
                                                    i5 = 5;
                                                } catch (SQLiteException e4) {
                                                    e = e4;
                                                    i6 = i6;
                                                    sQLiteDatabaseK = sQLiteDatabaseK;
                                                    sQLiteDatabase = sQLiteDatabaseK;
                                                    cursor = null;
                                                    if (sQLiteDatabase != null && sQLiteDatabase.inTransaction()) {
                                                        sQLiteDatabase.endTransaction();
                                                    }
                                                    p3 p3Var4 = x4Var2.i;
                                                    x4.k(p3Var4);
                                                    p3Var4.f.b(e, "Error reading entries from local database");
                                                    j3VarP.d = true;
                                                    if (cursor != null) {
                                                        cursor.close();
                                                    }
                                                    if (sQLiteDatabase != null) {
                                                        sQLiteDatabase.close();
                                                    }
                                                    i7 = i7;
                                                    i7 = i7;
                                                    i6++;
                                                    i = 0;
                                                    i5 = 5;
                                                }
                                            }
                                            if (j != -1) {
                                                try {
                                                    str = "rowid<?";
                                                    strArr = new String[]{String.valueOf(j)};
                                                } catch (SQLiteDatabaseLockedException unused3) {
                                                    i6 = i6;
                                                    cursor = null;
                                                    SystemClock.sleep(i7);
                                                    i7 += 20;
                                                    if (cursor != null) {
                                                        cursor.close();
                                                    }
                                                    if (sQLiteDatabaseK != null) {
                                                        sQLiteDatabaseK.close();
                                                    }
                                                    i6++;
                                                    i = 0;
                                                    i5 = 5;
                                                } catch (SQLiteFullException e5) {
                                                    e = e5;
                                                    i6 = i6;
                                                    cursor2 = null;
                                                    p3 p3Var5 = x4Var2.i;
                                                    x4.k(p3Var5);
                                                    p3Var5.f.b(e, "Error reading entries from local database");
                                                    j3VarP.d = true;
                                                    if (cursor2 != null) {
                                                        cursor2.close();
                                                    }
                                                    if (sQLiteDatabaseK != null) {
                                                        sQLiteDatabaseK.close();
                                                    }
                                                    i7 = i7;
                                                    i6++;
                                                    i = 0;
                                                    i5 = 5;
                                                } catch (SQLiteException e6) {
                                                    e = e6;
                                                    i6 = i6;
                                                    sQLiteDatabase = sQLiteDatabaseK;
                                                    cursor = null;
                                                    if (sQLiteDatabase != null) {
                                                        sQLiteDatabase.endTransaction();
                                                    }
                                                    p3 p3Var6 = x4Var2.i;
                                                    x4.k(p3Var6);
                                                    p3Var6.f.b(e, "Error reading entries from local database");
                                                    j3VarP.d = true;
                                                    if (cursor != null) {
                                                        cursor.close();
                                                    }
                                                    if (sQLiteDatabase != null) {
                                                        sQLiteDatabase.close();
                                                    }
                                                    i7 = i7;
                                                    i7 = i7;
                                                    i6++;
                                                    i = 0;
                                                    i5 = 5;
                                                }
                                            } else {
                                                str = null;
                                                strArr = null;
                                            }
                                            try {
                                                try {
                                                    Cursor cursorQuery2 = sQLiteDatabaseK.query("messages", new String[]{"rowid", "type", "entry"}, str, strArr, null, null, "rowid asc", Integer.toString(100));
                                                    sQLiteDatabase = sQLiteDatabaseK;
                                                    while (cursorQuery2.moveToNext()) {
                                                        try {
                                                            try {
                                                                j2 = cursorQuery2.getLong(0);
                                                                int i8 = cursorQuery2.getInt(1);
                                                                i6 = i6;
                                                                try {
                                                                    byte[] blob = cursorQuery2.getBlob(2);
                                                                    if (i8 == 0) {
                                                                        Parcel parcelObtain = Parcel.obtain();
                                                                        try {
                                                                            cursor = cursorQuery2;
                                                                            try {
                                                                                try {
                                                                                    parcelObtain.unmarshall(blob, 0, blob.length);
                                                                                    parcelObtain.setDataPosition(0);
                                                                                    zzau zzauVarCreateFromParcel = zzau.CREATOR.createFromParcel(parcelObtain);
                                                                                    try {
                                                                                        try {
                                                                                            parcelObtain.recycle();
                                                                                            if (zzauVarCreateFromParcel != null) {
                                                                                                arrayList3.add(zzauVarCreateFromParcel);
                                                                                            }
                                                                                        } catch (Throwable th4) {
                                                                                            th = th4;
                                                                                            sQLiteDatabaseK = sQLiteDatabase;
                                                                                            cursor3 = cursor;
                                                                                            if (cursor3 != null) {
                                                                                                cursor3.close();
                                                                                            }
                                                                                            if (sQLiteDatabaseK != null) {
                                                                                                sQLiteDatabaseK.close();
                                                                                            }
                                                                                            throw th;
                                                                                        }
                                                                                    } catch (SQLiteDatabaseLockedException unused4) {
                                                                                        sQLiteDatabaseK = sQLiteDatabase;
                                                                                        i7 = i7;
                                                                                        SystemClock.sleep(i7);
                                                                                        i7 += 20;
                                                                                        if (cursor != null) {
                                                                                            cursor.close();
                                                                                        }
                                                                                        if (sQLiteDatabaseK != null) {
                                                                                            sQLiteDatabaseK.close();
                                                                                        }
                                                                                        i6++;
                                                                                        i = 0;
                                                                                        i5 = 5;
                                                                                    } catch (SQLiteFullException e7) {
                                                                                        e = e7;
                                                                                        sQLiteDatabaseK = sQLiteDatabase;
                                                                                        i7 = i7;
                                                                                        cursor2 = cursor;
                                                                                        p3 p3Var7 = x4Var2.i;
                                                                                        x4.k(p3Var7);
                                                                                        p3Var7.f.b(e, "Error reading entries from local database");
                                                                                        j3VarP.d = true;
                                                                                        if (cursor2 != null) {
                                                                                            cursor2.close();
                                                                                        }
                                                                                        if (sQLiteDatabaseK != null) {
                                                                                            sQLiteDatabaseK.close();
                                                                                        }
                                                                                        i7 = i7;
                                                                                        i6++;
                                                                                        i = 0;
                                                                                        i5 = 5;
                                                                                    } catch (SQLiteException e8) {
                                                                                        e = e8;
                                                                                        if (sQLiteDatabase != null) {
                                                                                            sQLiteDatabase.endTransaction();
                                                                                        }
                                                                                        p3 p3Var8 = x4Var2.i;
                                                                                        x4.k(p3Var8);
                                                                                        p3Var8.f.b(e, "Error reading entries from local database");
                                                                                        j3VarP.d = true;
                                                                                        if (cursor != null) {
                                                                                            cursor.close();
                                                                                        }
                                                                                        if (sQLiteDatabase != null) {
                                                                                            sQLiteDatabase.close();
                                                                                        }
                                                                                        i7 = i7;
                                                                                        i7 = i7;
                                                                                        i6++;
                                                                                        i = 0;
                                                                                        i5 = 5;
                                                                                    }
                                                                                } catch (Throwable th5) {
                                                                                    th = th5;
                                                                                    parcelObtain.recycle();
                                                                                    throw th;
                                                                                }
                                                                            } catch (SafeParcelReader.ParseException unused5) {
                                                                                p3 p3Var9 = x4Var2.i;
                                                                                x4.k(p3Var9);
                                                                                p3Var9.f.a("Failed to load event from local database");
                                                                                parcelObtain.recycle();
                                                                            }
                                                                        } catch (SafeParcelReader.ParseException unused6) {
                                                                            cursor = cursorQuery2;
                                                                        } catch (Throwable th6) {
                                                                            th = th6;
                                                                        }
                                                                    } else {
                                                                        cursor = cursorQuery2;
                                                                        if (i8 == 1) {
                                                                            Parcel parcelObtain2 = Parcel.obtain();
                                                                            try {
                                                                                try {
                                                                                    parcelObtain2.unmarshall(blob, 0, blob.length);
                                                                                    parcelObtain2.setDataPosition(0);
                                                                                    zzlkVarCreateFromParcel = zzlk.CREATOR.createFromParcel(parcelObtain2);
                                                                                    parcelObtain2.recycle();
                                                                                } catch (SafeParcelReader.ParseException unused7) {
                                                                                    p3 p3Var10 = x4Var2.i;
                                                                                    x4.k(p3Var10);
                                                                                    p3Var10.f.a("Failed to load user property from local database");
                                                                                    parcelObtain2.recycle();
                                                                                    zzlkVarCreateFromParcel = null;
                                                                                }
                                                                                if (zzlkVarCreateFromParcel != null) {
                                                                                    arrayList3.add(zzlkVarCreateFromParcel);
                                                                                }
                                                                            } catch (Throwable th7) {
                                                                                parcelObtain2.recycle();
                                                                                throw th7;
                                                                            }
                                                                        } else if (i8 == 2) {
                                                                            Parcel parcelObtain3 = Parcel.obtain();
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        parcelObtain3.unmarshall(blob, 0, blob.length);
                                                                                        parcelObtain3.setDataPosition(0);
                                                                                        zzacVarCreateFromParcel = zzac.CREATOR.createFromParcel(parcelObtain3);
                                                                                        try {
                                                                                            parcelObtain3.recycle();
                                                                                            if (zzacVarCreateFromParcel != null) {
                                                                                                arrayList3.add(zzacVarCreateFromParcel);
                                                                                            }
                                                                                        } catch (SQLiteDatabaseLockedException unused8) {
                                                                                            sQLiteDatabaseK = sQLiteDatabase;
                                                                                            i7 = i7;
                                                                                            SystemClock.sleep(i7);
                                                                                            i7 += 20;
                                                                                            if (cursor != null) {
                                                                                                cursor.close();
                                                                                            }
                                                                                            if (sQLiteDatabaseK != null) {
                                                                                                sQLiteDatabaseK.close();
                                                                                            }
                                                                                            i6++;
                                                                                            i = 0;
                                                                                            i5 = 5;
                                                                                        } catch (SQLiteFullException e9) {
                                                                                            e = e9;
                                                                                            sQLiteDatabaseK = sQLiteDatabase;
                                                                                            i7 = i7;
                                                                                            cursor2 = cursor;
                                                                                            p3 p3Var11 = x4Var2.i;
                                                                                            x4.k(p3Var11);
                                                                                            p3Var11.f.b(e, "Error reading entries from local database");
                                                                                            j3VarP.d = true;
                                                                                            if (cursor2 != null) {
                                                                                                cursor2.close();
                                                                                            }
                                                                                            if (sQLiteDatabaseK != null) {
                                                                                                sQLiteDatabaseK.close();
                                                                                            }
                                                                                            i7 = i7;
                                                                                            i6++;
                                                                                            i = 0;
                                                                                            i5 = 5;
                                                                                        } catch (SQLiteException e10) {
                                                                                            e = e10;
                                                                                            if (sQLiteDatabase != null) {
                                                                                                sQLiteDatabase.endTransaction();
                                                                                            }
                                                                                            p3 p3Var12 = x4Var2.i;
                                                                                            x4.k(p3Var12);
                                                                                            p3Var12.f.b(e, "Error reading entries from local database");
                                                                                            j3VarP.d = true;
                                                                                            if (cursor != null) {
                                                                                                cursor.close();
                                                                                            }
                                                                                            if (sQLiteDatabase != null) {
                                                                                                sQLiteDatabase.close();
                                                                                            }
                                                                                            i7 = i7;
                                                                                            i7 = i7;
                                                                                            i6++;
                                                                                            i = 0;
                                                                                            i5 = 5;
                                                                                        }
                                                                                    } catch (Throwable th8) {
                                                                                        th = th8;
                                                                                        parcelObtain3.recycle();
                                                                                        throw th;
                                                                                    }
                                                                                } catch (SafeParcelReader.ParseException unused9) {
                                                                                    p3 p3Var13 = x4Var2.i;
                                                                                    x4.k(p3Var13);
                                                                                    p3Var13.f.a("Failed to load conditional user property from local database");
                                                                                    parcelObtain3.recycle();
                                                                                    zzacVarCreateFromParcel = null;
                                                                                }
                                                                            } catch (SafeParcelReader.ParseException unused10) {
                                                                            } catch (Throwable th9) {
                                                                                th = th9;
                                                                            }
                                                                        } else if (i8 == 3) {
                                                                            p3 p3Var14 = x4Var2.i;
                                                                            x4.k(p3Var14);
                                                                            p3Var14.i.a("Skipping app launch break");
                                                                        } else {
                                                                            p3 p3Var15 = x4Var2.i;
                                                                            x4.k(p3Var15);
                                                                            p3Var15.f.a("Unknown record type in local database");
                                                                        }
                                                                        i6 = i6;
                                                                        cursorQuery2 = cursor;
                                                                    }
                                                                    i6 = i6;
                                                                    cursorQuery2 = cursor;
                                                                } catch (SQLiteDatabaseLockedException unused11) {
                                                                    cursor = cursorQuery2;
                                                                } catch (SQLiteFullException e11) {
                                                                    e = e11;
                                                                    cursor = cursorQuery2;
                                                                } catch (SQLiteException e12) {
                                                                    e = e12;
                                                                    cursor = cursorQuery2;
                                                                }
                                                            } catch (Throwable th10) {
                                                                th = th10;
                                                                cursor = cursorQuery2;
                                                            }
                                                        } catch (SQLiteDatabaseLockedException unused12) {
                                                            cursor = cursorQuery2;
                                                            i6 = i6;
                                                        } catch (SQLiteFullException e13) {
                                                            e = e13;
                                                            cursor = cursorQuery2;
                                                            i6 = i6;
                                                        } catch (SQLiteException e14) {
                                                            e = e14;
                                                            cursor = cursorQuery2;
                                                            i6 = i6;
                                                        }
                                                    }
                                                    Cursor cursor4 = cursorQuery2;
                                                    if (sQLiteDatabase.delete("messages", "rowid <= ?", new String[]{Long.toString(j2)}) < arrayList3.size()) {
                                                        p3 p3Var16 = x4Var2.i;
                                                        x4.k(p3Var16);
                                                        p3Var16.f.a("Fewer entries removed from local database than expected");
                                                    }
                                                    sQLiteDatabase.setTransactionSuccessful();
                                                    sQLiteDatabase.endTransaction();
                                                    cursor4.close();
                                                    sQLiteDatabase.close();
                                                } catch (Throwable th11) {
                                                    th = th11;
                                                    sQLiteDatabaseK = sQLiteDatabaseK;
                                                    cursor3 = null;
                                                    if (cursor3 != null) {
                                                        cursor3.close();
                                                    }
                                                    if (sQLiteDatabaseK != null) {
                                                        sQLiteDatabaseK.close();
                                                    }
                                                    throw th;
                                                }
                                            } catch (SQLiteDatabaseLockedException unused13) {
                                                i6 = i6;
                                                sQLiteDatabaseK = sQLiteDatabaseK;
                                                cursor = null;
                                                SystemClock.sleep(i7);
                                                i7 += 20;
                                                if (cursor != null) {
                                                    cursor.close();
                                                }
                                                if (sQLiteDatabaseK != null) {
                                                    sQLiteDatabaseK.close();
                                                }
                                                i6++;
                                                i = 0;
                                                i5 = 5;
                                            } catch (SQLiteFullException e15) {
                                                e = e15;
                                                i6 = i6;
                                                sQLiteDatabaseK = sQLiteDatabaseK;
                                                cursor2 = null;
                                                p3 p3Var17 = x4Var2.i;
                                                x4.k(p3Var17);
                                                p3Var17.f.b(e, "Error reading entries from local database");
                                                j3VarP.d = true;
                                                if (cursor2 != null) {
                                                    cursor2.close();
                                                }
                                                if (sQLiteDatabaseK != null) {
                                                    sQLiteDatabaseK.close();
                                                }
                                                i7 = i7;
                                                i6++;
                                                i = 0;
                                                i5 = 5;
                                            } catch (SQLiteException e16) {
                                                e = e16;
                                                i6 = i6;
                                                sQLiteDatabaseK = sQLiteDatabaseK;
                                                sQLiteDatabase = sQLiteDatabaseK;
                                                cursor = null;
                                                if (sQLiteDatabase != null) {
                                                    sQLiteDatabase.endTransaction();
                                                }
                                                p3 p3Var18 = x4Var2.i;
                                                x4.k(p3Var18);
                                                p3Var18.f.b(e, "Error reading entries from local database");
                                                j3VarP.d = true;
                                                if (cursor != null) {
                                                    cursor.close();
                                                }
                                                if (sQLiteDatabase != null) {
                                                    sQLiteDatabase.close();
                                                }
                                                i7 = i7;
                                                i7 = i7;
                                                i6++;
                                                i = 0;
                                                i5 = 5;
                                            }
                                        } catch (Throwable th12) {
                                            th = th12;
                                            if (cursorQuery != null) {
                                                try {
                                                    cursorQuery.close();
                                                } catch (SQLiteDatabaseLockedException unused14) {
                                                    cursor = null;
                                                    SystemClock.sleep(i7);
                                                    i7 += 20;
                                                    if (cursor != null) {
                                                        cursor.close();
                                                    }
                                                    if (sQLiteDatabaseK != null) {
                                                        sQLiteDatabaseK.close();
                                                    }
                                                    i6++;
                                                    i = 0;
                                                    i5 = 5;
                                                } catch (SQLiteFullException e17) {
                                                    e = e17;
                                                    cursor2 = null;
                                                    p3 p3Var19 = x4Var2.i;
                                                    x4.k(p3Var19);
                                                    p3Var19.f.b(e, "Error reading entries from local database");
                                                    j3VarP.d = true;
                                                    if (cursor2 != null) {
                                                        cursor2.close();
                                                    }
                                                    if (sQLiteDatabaseK != null) {
                                                        sQLiteDatabaseK.close();
                                                    }
                                                    i7 = i7;
                                                    i6++;
                                                    i = 0;
                                                    i5 = 5;
                                                } catch (SQLiteException e18) {
                                                    e = e18;
                                                    sQLiteDatabase = sQLiteDatabaseK;
                                                    cursor = null;
                                                    if (sQLiteDatabase != null) {
                                                        sQLiteDatabase.endTransaction();
                                                    }
                                                    p3 p3Var110 = x4Var2.i;
                                                    x4.k(p3Var110);
                                                    p3Var110.f.b(e, "Error reading entries from local database");
                                                    j3VarP.d = true;
                                                    if (cursor != null) {
                                                        cursor.close();
                                                    }
                                                    if (sQLiteDatabase != null) {
                                                        sQLiteDatabase.close();
                                                    }
                                                    i7 = i7;
                                                    i7 = i7;
                                                    i6++;
                                                    i = 0;
                                                    i5 = 5;
                                                } catch (Throwable th13) {
                                                    th = th13;
                                                    cursor3 = null;
                                                    if (cursor3 != null) {
                                                        cursor3.close();
                                                    }
                                                    if (sQLiteDatabaseK != null) {
                                                        sQLiteDatabaseK.close();
                                                    }
                                                    throw th;
                                                }
                                            }
                                            throw th;
                                        }
                                    } catch (Throwable th14) {
                                        th = th14;
                                        cursorQuery = null;
                                    }
                                }
                            } catch (SQLiteDatabaseLockedException unused15) {
                                i6 = i6;
                                sQLiteDatabaseK = null;
                            } catch (SQLiteFullException e19) {
                                e = e19;
                                i6 = i6;
                                sQLiteDatabaseK = null;
                            } catch (SQLiteException e20) {
                                e = e20;
                                i6 = i6;
                                sQLiteDatabase = null;
                            } catch (Throwable th15) {
                                th = th15;
                                sQLiteDatabaseK = null;
                            }
                        } else {
                            p3 p3Var20 = x4Var2.i;
                            x4.k(p3Var20);
                            p3Var20.i.a("Failed to read events from database in reasonable time");
                        }
                        arrayList = null;
                        i6++;
                        i = 0;
                        i5 = 5;
                    }
                }
                arrayList = arrayList3;
            }
            if (arrayList != null) {
                arrayList2.addAll(arrayList);
                size = arrayList.size();
            } else {
                size = 0;
            }
            if (abstractSafeParcelable != null && size < 100) {
                arrayList2.add(abstractSafeParcelable);
            }
            int size2 = arrayList2.size();
            for (int i9 = 0; i9 < size2; i9++) {
                AbstractSafeParcelable abstractSafeParcelable2 = (AbstractSafeParcelable) arrayList2.get(i9);
                boolean z = abstractSafeParcelable2 instanceof zzau;
                p3 p3Var21 = x4Var.i;
                if (z) {
                    try {
                        zzejVar.zzk((zzau) abstractSafeParcelable2, zzqVar);
                    } catch (RemoteException e21) {
                        x4.k(p3Var21);
                        p3Var21.f.b(e21, "Failed to send event to the service");
                    }
                } else if (abstractSafeParcelable2 instanceof zzlk) {
                    try {
                        zzejVar.zzt((zzlk) abstractSafeParcelable2, zzqVar);
                    } catch (RemoteException e22) {
                        x4.k(p3Var21);
                        p3Var21.f.b(e22, "Failed to send user property to the service");
                    }
                } else if (abstractSafeParcelable2 instanceof zzac) {
                    try {
                        zzejVar.zzn((zzac) abstractSafeParcelable2, zzqVar);
                    } catch (RemoteException e23) {
                        x4.k(p3Var21);
                        p3Var21.f.b(e23, "Failed to send conditional user property to the service");
                    }
                } else {
                    x4.k(p3Var21);
                    p3Var21.f.a("Discarding data. Unrecognized parcel type.");
                }
            }
            i3++;
            i2 = size;
            i = 0;
        }
    }

    @WorkerThread
    public final void l(zzac zzacVar) {
        boolean zN;
        g();
        h();
        x4 x4Var = this.a;
        x4Var.getClass();
        j3 j3VarP = x4Var.p();
        x4 x4Var2 = j3VarP.a;
        x4.i(x4Var2.l);
        byte[] bArrW = s9.W(zzacVar);
        if (bArrW.length > 131072) {
            p3 p3Var = x4Var2.i;
            x4.k(p3Var);
            p3Var.g.a("Conditional user property too long for local database. Sending directly to service");
            zN = false;
        } else {
            zN = j3VarP.n(2, bArrW);
        }
        s(new w7(this, p(true), zN, new zzac(zzacVar)));
    }

    @WorkerThread
    public final boolean m() {
        g();
        h();
        return this.d != null;
    }

    @WorkerThread
    public final boolean n() {
        g();
        h();
        if (!o()) {
            return true;
        }
        s9 s9Var = this.a.l;
        x4.i(s9Var);
        return s9Var.h0() >= ((Integer) g3.g0.a(null)).intValue();
    }

    @WorkerThread
    public final boolean o() {
        g();
        h();
        if (this.e == null) {
            g();
            h();
            d4 d4Var = this.a.h;
            x4.i(d4Var);
            d4Var.g();
            boolean z = false;
            Boolean boolValueOf = !d4Var.k().contains("use_service") ? null : Boolean.valueOf(d4Var.k().getBoolean("use_service", false));
            boolean z2 = true;
            if (boolValueOf == null || !boolValueOf.booleanValue()) {
                this.a.getClass();
                h3 h3VarO = this.a.o();
                h3VarO.h();
                if (h3VarO.k == 1) {
                    z = true;
                } else {
                    p3 p3Var = this.a.i;
                    x4.k(p3Var);
                    p3Var.n.a("Checking service availability");
                    s9 s9Var = this.a.l;
                    x4.i(s9Var);
                    int iB = com.google.android.gms.common.i.b.b(12451000, s9Var.a.a);
                    if (iB == 0) {
                        p3 p3Var2 = this.a.i;
                        x4.k(p3Var2);
                        p3Var2.n.a("Service available");
                    } else if (iB != 1) {
                        if (iB == 2) {
                            p3 p3Var3 = this.a.i;
                            x4.k(p3Var3);
                            p3Var3.m.a("Service container out of date");
                            s9 s9Var2 = this.a.l;
                            x4.i(s9Var2);
                            if (s9Var2.h0() >= 17443) {
                                z = boolValueOf == null;
                            }
                        } else if (iB == 3) {
                            p3 p3Var4 = this.a.i;
                            x4.k(p3Var4);
                            p3Var4.i.a("Service disabled");
                        } else if (iB == 9) {
                            p3 p3Var5 = this.a.i;
                            x4.k(p3Var5);
                            p3Var5.i.a("Service invalid");
                        } else if (iB != 18) {
                            p3 p3Var6 = this.a.i;
                            x4.k(p3Var6);
                            p3Var6.i.b(Integer.valueOf(iB), "Unexpected service status");
                        } else {
                            p3 p3Var7 = this.a.i;
                            x4.k(p3Var7);
                            p3Var7.i.a("Service updating");
                        }
                        z2 = false;
                    } else {
                        p3 p3Var8 = this.a.i;
                        x4.k(p3Var8);
                        p3Var8.n.a("Service missing");
                    }
                    z = true;
                }
                if (!z && this.a.g.s()) {
                    p3 p3Var9 = this.a.i;
                    x4.k(p3Var9);
                    p3Var9.f.a("No way to upload. Consider using the full version of Analytics");
                } else if (z2) {
                    d4 d4Var2 = this.a.h;
                    x4.i(d4Var2);
                    d4Var2.g();
                    SharedPreferences.Editor editorEdit = d4Var2.k().edit();
                    editorEdit.putBoolean("use_service", z);
                    editorEdit.apply();
                }
                z2 = z;
            }
            this.e = Boolean.valueOf(z2);
        }
        return this.e.booleanValue();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r8v0 com.google.android.gms.measurement.internal.zzq, still in use, count: 3, list:
          (r8v0 com.google.android.gms.measurement.internal.zzq) from 0x020f: MOVE (r22v0 com.google.android.gms.measurement.internal.zzq) = (r8v0 com.google.android.gms.measurement.internal.zzq) (LINE:528)
          (r8v0 com.google.android.gms.measurement.internal.zzq) from 0x01c3: MOVE (r22v1 com.google.android.gms.measurement.internal.zzq) = (r8v0 com.google.android.gms.measurement.internal.zzq) (LINE:452)
          (r8v0 com.google.android.gms.measurement.internal.zzq) from 0x0192: MOVE (r22v7 com.google.android.gms.measurement.internal.zzq) = (r8v0 com.google.android.gms.measurement.internal.zzq) (LINE:403)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:59)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:463)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:97)
        */
    @androidx.annotation.WorkerThread
    public final com.google.android.gms.measurement.internal.zzq p(boolean r43) {
        /*
            Method dump skipped, instruction units count: 879
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.g8.p(boolean):com.google.android.gms.measurement.internal.zzq");
    }

    @WorkerThread
    public final void q() {
        g();
        x4 x4Var = this.a;
        p3 p3Var = x4Var.i;
        x4.k(p3Var);
        ArrayList arrayList = this.h;
        p3Var.n.b(Integer.valueOf(arrayList.size()), "Processing queued up service tasks");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            try {
                ((Runnable) it.next()).run();
            } catch (RuntimeException e) {
                p3 p3Var2 = x4Var.i;
                x4.k(p3Var2);
                p3Var2.f.b(e, "Task exception while flushing queue");
            }
        }
        arrayList.clear();
        this.i.a();
    }

    @WorkerThread
    public final void r() {
        g();
        y8 y8Var = this.g;
        y8Var.a.getClass();
        y8Var.b = SystemClock.elapsedRealtime();
        this.a.getClass();
        this.f.c(((Long) g3.K.a(null)).longValue());
    }

    @WorkerThread
    public final void s(Runnable runnable) throws IllegalStateException {
        g();
        if (m()) {
            runnable.run();
            return;
        }
        ArrayList arrayList = this.h;
        long size = arrayList.size();
        x4 x4Var = this.a;
        x4Var.getClass();
        if (size >= 1000) {
            p3 p3Var = x4Var.i;
            x4.k(p3Var);
            p3Var.f.a("Discarding data. Max runnable queue size reached");
        } else {
            arrayList.add(runnable);
            this.i.c(60000L);
            u();
        }
    }

    @WorkerThread
    public final void u() {
        g();
        h();
        if (m()) {
            return;
        }
        if (o()) {
            this.c.a();
            return;
        }
        if (this.a.g.s()) {
            return;
        }
        this.a.getClass();
        List<ResolveInfo> listQueryIntentServices = this.a.a.getPackageManager().queryIntentServices(new Intent().setClassName(this.a.a, "com.google.android.gms.measurement.AppMeasurementService"), 65536);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
            p3 p3Var = this.a.i;
            x4.k(p3Var);
            p3Var.f.a("Unable to use remote or local measurement implementation. Please register the AppMeasurementService service in the app manifest");
            return;
        }
        Intent intent = new Intent("com.google.android.gms.measurement.START");
        intent.setComponent(new ComponentName(this.a.a, "com.google.android.gms.measurement.AppMeasurementService"));
        f8 f8Var = this.c;
        f8Var.c.g();
        Context context = f8Var.c.a.a;
        com.google.android.gms.common.stats.b bVarB = com.google.android.gms.common.stats.b.b();
        synchronized (f8Var) {
            try {
                if (f8Var.a) {
                    p3 p3Var2 = f8Var.c.a.i;
                    x4.k(p3Var2);
                    p3Var2.n.a("Connection attempt already in progress");
                } else {
                    p3 p3Var3 = f8Var.c.a.i;
                    x4.k(p3Var3);
                    p3Var3.n.a("Using local app measurement service");
                    f8Var.a = true;
                    bVarB.a(context, intent, f8Var.c.c, 129);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @WorkerThread
    public final void v() {
        g();
        h();
        f8 f8Var = this.c;
        if (f8Var.b != null && (f8Var.b.isConnected() || f8Var.b.isConnecting())) {
            f8Var.b.disconnect();
        }
        f8Var.b = null;
        try {
            com.google.android.gms.common.stats.b.b().c(this.a.a, this.c);
        } catch (IllegalArgumentException | IllegalStateException unused) {
        }
        this.d = null;
    }

    @WorkerThread
    public final void w(AtomicReference atomicReference) {
        g();
        h();
        s(new q7(this, atomicReference, p(false)));
    }
}
