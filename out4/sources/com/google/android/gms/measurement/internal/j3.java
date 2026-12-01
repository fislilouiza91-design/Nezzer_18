package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.os.SystemClock;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j3 extends v3 {
    public final i3 c;
    public boolean d;

    public j3(x4 x4Var) {
        super(x4Var);
        this.c = new i3(this, this.a.a);
    }

    @Override // com.google.android.gms.measurement.internal.v3
    public final boolean j() {
        return false;
    }

    @VisibleForTesting
    @WorkerThread
    public final SQLiteDatabase k() throws SQLiteException {
        if (this.d) {
            return null;
        }
        SQLiteDatabase writableDatabase = this.c.getWritableDatabase();
        if (writableDatabase != null) {
            return writableDatabase;
        }
        this.d = true;
        return null;
    }

    @WorkerThread
    public final void l() {
        int iDelete;
        x4 x4Var = this.a;
        g();
        try {
            SQLiteDatabase sQLiteDatabaseK = k();
            if (sQLiteDatabaseK == null || (iDelete = sQLiteDatabaseK.delete("messages", null, null)) <= 0) {
                return;
            }
            p3 p3Var = x4Var.i;
            x4.k(p3Var);
            p3Var.n.b(Integer.valueOf(iDelete), "Reset local analytics data. records");
        } catch (SQLiteException e) {
            p3 p3Var2 = x4Var.i;
            x4.k(p3Var2);
            p3Var2.f.b(e, "Error resetting local analytics data. error");
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0072 A[PHI: r4
      0x0072: PHI (r4v4 int) = (r4v1 int), (r4v2 int), (r4v1 int) binds: [B:34:0x0082, B:31:0x0070, B:28:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
    @WorkerThread
    public final void m() {
        g();
        if (this.d) {
            return;
        }
        x4 x4Var = this.a;
        if (x4Var.a.getDatabasePath("google_app_measurement_local.db").exists()) {
            int i = 5;
            for (int i2 = 0; i2 < 5; i2++) {
                SQLiteDatabase sQLiteDatabase = null;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabaseK = k();
                        if (sQLiteDatabaseK == null) {
                            this.d = true;
                            return;
                        }
                        sQLiteDatabaseK.beginTransaction();
                        sQLiteDatabaseK.delete("messages", "type == ?", new String[]{Integer.toString(3)});
                        sQLiteDatabaseK.setTransactionSuccessful();
                        sQLiteDatabaseK.endTransaction();
                        sQLiteDatabaseK.close();
                        return;
                    } catch (SQLiteException e) {
                        if (0 != 0) {
                            try {
                                if (sQLiteDatabase.inTransaction()) {
                                    sQLiteDatabase.endTransaction();
                                }
                            } catch (Throwable th) {
                                if (0 != 0) {
                                    sQLiteDatabase.close();
                                }
                                throw th;
                            }
                        }
                        p3 p3Var = x4Var.i;
                        x4.k(p3Var);
                        p3Var.f.b(e, "Error deleting app launch break from local database");
                        this.d = true;
                        if (0 != 0) {
                            sQLiteDatabase.close();
                        }
                    }
                } catch (SQLiteDatabaseLockedException unused) {
                    SystemClock.sleep(i);
                    i += 20;
                    if (0 != 0) {
                        sQLiteDatabase.close();
                    }
                } catch (SQLiteFullException e2) {
                    p3 p3Var2 = x4Var.i;
                    x4.k(p3Var2);
                    p3Var2.f.b(e2, "Error deleting app launch break from local database");
                    this.d = true;
                    if (0 != 0) {
                        sQLiteDatabase.close();
                    }
                }
            }
            p3 p3Var3 = x4Var.i;
            x4.k(p3Var3);
            p3Var3.i.a("Error deleting app launch break from local database in reasonable time");
        }
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0102 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:0x0155 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:0x0155 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:0x0155 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x0108 A[Catch: all -> 0x010c, TryCatch #5 {all -> 0x010c, blocks: (B:69:0x0102, B:71:0x0108, B:74:0x010e, B:90:0x0140), top: B:106:0x0102 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x011d  */
    /* JADX WARN: Code duplicated, block: B:78:0x0122 A[PHI: r10
      0x0122: PHI (r10v3 android.database.sqlite.SQLiteDatabase) = (r10v2 android.database.sqlite.SQLiteDatabase), (r10v4 android.database.sqlite.SQLiteDatabase) binds: [B:77:0x0120, B:93:0x0152] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:85:0x0133  */
    /* JADX WARN: Code duplicated, block: B:87:0x0138  */
    /* JADX WARN: Code duplicated, block: B:92:0x014f  */
    /* JADX WARN: Code duplicated, block: B:97:0x015d  */
    /* JADX WARN: Code duplicated, block: B:99:0x0162  */
    @WorkerThread
    public final boolean n(int i, byte[] bArr) {
        SQLiteDatabase sQLiteDatabaseK;
        Cursor cursorRawQuery;
        boolean z;
        g();
        boolean z2 = false;
        z2 = false;
        if (!this.d) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("type", Integer.valueOf(i));
            contentValues.put("entry", bArr);
            x4 x4Var = this.a;
            x4Var.getClass();
            int i2 = 5;
            int i3 = 0;
            int i4 = 5;
            while (true) {
                p3 p3Var = x4Var.i;
                if (i3 >= i2) {
                    x4.k(p3Var);
                    p3Var.n.a("Failed to write entry to local database");
                    return false;
                }
                Cursor cursor = null;
                cursor = null;
                cursor = null;
                sQLiteDatabase = null;
                SQLiteDatabase sQLiteDatabase = null;
                try {
                    sQLiteDatabaseK = k();
                    if (sQLiteDatabaseK == null) {
                        this.d = true;
                    } else {
                        try {
                            sQLiteDatabaseK.beginTransaction();
                            cursorRawQuery = sQLiteDatabaseK.rawQuery("select count(1) from messages", null);
                            long j = 0;
                            if (cursorRawQuery != null) {
                                try {
                                    try {
                                        if (cursorRawQuery.moveToFirst()) {
                                            j = cursorRawQuery.getLong(z2 ? 1 : 0);
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        cursor = cursorRawQuery;
                                        if (cursor != null) {
                                            cursor.close();
                                        }
                                        if (sQLiteDatabaseK != null) {
                                            sQLiteDatabaseK.close();
                                        }
                                        throw th;
                                    }
                                } catch (SQLiteDatabaseLockedException unused) {
                                    cursor = cursorRawQuery;
                                    try {
                                        SystemClock.sleep(i4);
                                        i4 += 20;
                                        if (cursor != null) {
                                            cursor.close();
                                        }
                                        if (sQLiteDatabaseK != null) {
                                            sQLiteDatabaseK.close();
                                        }
                                        i3++;
                                        z2 = false;
                                        i2 = 5;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        if (cursor != null) {
                                            cursor.close();
                                        }
                                        if (sQLiteDatabaseK != null) {
                                            sQLiteDatabaseK.close();
                                        }
                                        throw th;
                                    }
                                } catch (SQLiteFullException e) {
                                    e = e;
                                    sQLiteDatabase = sQLiteDatabaseK;
                                    x4.k(p3Var);
                                    p3Var.f.b(e, "Error writing entry; local database full");
                                    this.d = true;
                                    if (cursorRawQuery != null) {
                                        cursorRawQuery.close();
                                    }
                                    if (sQLiteDatabase != null) {
                                        sQLiteDatabase.close();
                                    }
                                    i3++;
                                    z2 = false;
                                    i2 = 5;
                                } catch (SQLiteException e2) {
                                    e = e2;
                                    sQLiteDatabase = sQLiteDatabaseK;
                                    if (sQLiteDatabase != null) {
                                        try {
                                            if (sQLiteDatabase.inTransaction()) {
                                                sQLiteDatabase.endTransaction();
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            sQLiteDatabaseK = sQLiteDatabase;
                                            cursor = cursorRawQuery;
                                            if (cursor != null) {
                                                cursor.close();
                                            }
                                            if (sQLiteDatabaseK != null) {
                                                sQLiteDatabaseK.close();
                                            }
                                            throw th;
                                        }
                                    }
                                    x4.k(p3Var);
                                    p3Var.f.b(e, "Error writing entry to local database");
                                    this.d = true;
                                    if (cursorRawQuery != null) {
                                        cursorRawQuery.close();
                                    }
                                    if (sQLiteDatabase != null) {
                                        sQLiteDatabase.close();
                                    }
                                    i3++;
                                    z2 = false;
                                    i2 = 5;
                                }
                            }
                            if (j >= 100000) {
                                x4.k(p3Var);
                                try {
                                    try {
                                        p3Var.f.a("Data loss, local db full");
                                        long j2 = 100001 - j;
                                        long jDelete = sQLiteDatabaseK.delete("messages", "rowid in (select rowid from messages order by rowid asc limit ?)", new String[]{Long.toString(j2)});
                                        if (jDelete != j2) {
                                            x4.k(p3Var);
                                            z = true;
                                            try {
                                                p3Var.f.d("Different delete count than expected in local db. expected, received, difference", Long.valueOf(j2), Long.valueOf(jDelete), Long.valueOf(j2 - jDelete));
                                            } catch (SQLiteFullException e3) {
                                                e = e3;
                                                sQLiteDatabase = sQLiteDatabaseK;
                                                x4.k(p3Var);
                                                p3Var.f.b(e, "Error writing entry; local database full");
                                                this.d = true;
                                                if (cursorRawQuery != null) {
                                                    cursorRawQuery.close();
                                                }
                                                if (sQLiteDatabase != null) {
                                                    sQLiteDatabase.close();
                                                }
                                                i3++;
                                                z2 = false;
                                                i2 = 5;
                                            } catch (SQLiteException e4) {
                                                e = e4;
                                                sQLiteDatabase = sQLiteDatabaseK;
                                                if (sQLiteDatabase != null) {
                                                    if (sQLiteDatabase.inTransaction()) {
                                                        sQLiteDatabase.endTransaction();
                                                    }
                                                }
                                                x4.k(p3Var);
                                                p3Var.f.b(e, "Error writing entry to local database");
                                                this.d = true;
                                                if (cursorRawQuery != null) {
                                                    cursorRawQuery.close();
                                                }
                                                if (sQLiteDatabase != null) {
                                                    sQLiteDatabase.close();
                                                }
                                                i3++;
                                                z2 = false;
                                                i2 = 5;
                                            }
                                        } else {
                                            z = true;
                                        }
                                    } catch (SQLiteDatabaseLockedException unused2) {
                                        cursor = cursorRawQuery;
                                        SystemClock.sleep(i4);
                                        i4 += 20;
                                        if (cursor != null) {
                                            cursor.close();
                                        }
                                        if (sQLiteDatabaseK != null) {
                                            sQLiteDatabaseK.close();
                                        }
                                        i3++;
                                        z2 = false;
                                        i2 = 5;
                                    }
                                } catch (SQLiteFullException e5) {
                                    e = e5;
                                } catch (SQLiteException e6) {
                                    e = e6;
                                }
                            } else {
                                z = true;
                            }
                            sQLiteDatabaseK.insertOrThrow("messages", null, contentValues);
                            sQLiteDatabaseK.setTransactionSuccessful();
                            sQLiteDatabaseK.endTransaction();
                            if (cursorRawQuery != null) {
                                cursorRawQuery.close();
                            }
                            sQLiteDatabaseK.close();
                            return z;
                        } catch (SQLiteDatabaseLockedException unused3) {
                        } catch (SQLiteFullException e7) {
                            e = e7;
                            cursorRawQuery = null;
                        } catch (SQLiteException e8) {
                            e = e8;
                            cursorRawQuery = null;
                        }
                    }
                } catch (SQLiteDatabaseLockedException unused4) {
                    sQLiteDatabaseK = null;
                } catch (SQLiteFullException e9) {
                    e = e9;
                    cursorRawQuery = null;
                } catch (SQLiteException e10) {
                    e = e10;
                    cursorRawQuery = null;
                } catch (Throwable th4) {
                    th = th4;
                    sQLiteDatabaseK = null;
                    if (cursor != null) {
                        cursor.close();
                    }
                    if (sQLiteDatabaseK != null) {
                        sQLiteDatabaseK.close();
                    }
                    throw th;
                }
                i3++;
                z2 = false;
                i2 = 5;
            }
        }
        return z2;
    }
}
