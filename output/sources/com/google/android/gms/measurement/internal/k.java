package com.google.android.gms.measurement.internal;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.io.File;
import java.util.Collections;
import java.util.HashSet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k {
    /* JADX WARN: Code duplicated, block: B:50:0x00de  */
    /* JADX WARN: Code duplicated, block: B:68:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r3v2 */
    @WorkerThread
    public static void a(p3 p3Var, SQLiteDatabase sQLiteDatabase, String str, String str2, String str3, String[] strArr) throws Throwable {
        Throwable th2;
        Cursor cursorQuery;
        if (p3Var == null) {
            throw new IllegalArgumentException("Monitor must not be null");
        }
        ?? r6 = 0;
        try {
            try {
                cursorQuery = sQLiteDatabase.query("SQLITE_MASTER", new String[]{"name"}, "name=?", new String[]{str}, null, null, null);
                try {
                    boolean zMoveToFirst = cursorQuery.moveToFirst();
                    cursorQuery.close();
                    if (!zMoveToFirst) {
                        sQLiteDatabase.execSQL(str2);
                    }
                } catch (SQLiteException e12) {
                    e = e12;
                    p3Var.f44407i.c(str, e, "Error querying for table");
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                }
            } catch (Throwable th3) {
                th2 = th3;
                r6 = str2;
                if (r6 != 0) {
                    throw th2;
                }
                r6.close();
                throw th2;
            }
        } catch (SQLiteException e13) {
            e = e13;
            cursorQuery = null;
        } catch (Throwable th4) {
            th2 = th4;
            if (r6 != 0) {
                throw th2;
            }
            r6.close();
            throw th2;
        }
        try {
            HashSet hashSet = new HashSet();
            Cursor cursorRawQuery = sQLiteDatabase.rawQuery("SELECT * FROM " + str + " LIMIT 0", null);
            try {
                Collections.addAll(hashSet, cursorRawQuery.getColumnNames());
                cursorRawQuery.close();
                for (String str4 : str3.split(",")) {
                    if (!hashSet.remove(str4)) {
                        throw new SQLiteException("Table " + str + " is missing required column: " + str4);
                    }
                }
                if (strArr != null) {
                    for (int i12 = 0; i12 < strArr.length; i12 += 2) {
                        if (!hashSet.remove(strArr[i12])) {
                            sQLiteDatabase.execSQL(strArr[i12 + 1]);
                        }
                    }
                }
                if (hashSet.isEmpty()) {
                    return;
                }
                p3Var.f44407i.c(str, TextUtils.join(AVFSCacheConstants.COMMA_SEP, hashSet), "Table has extra columns. table, columns");
            } catch (Throwable th5) {
                cursorRawQuery.close();
                throw th5;
            }
        } catch (SQLiteException e14) {
            p3Var.f44404f.b(str, "Failed to verify columns on table that was just created");
            throw e14;
        }
    }

    public static void b(p3 p3Var, SQLiteDatabase sQLiteDatabase) {
        if (p3Var == null) {
            throw new IllegalArgumentException("Monitor must not be null");
        }
        File file = new File(sQLiteDatabase.getPath());
        boolean readable = file.setReadable(false, false);
        n3 n3Var = p3Var.f44407i;
        if (!readable) {
            n3Var.a("Failed to turn off database read permission");
        }
        if (!file.setWritable(false, false)) {
            n3Var.a("Failed to turn off database write permission");
        }
        if (!file.setReadable(true, true)) {
            n3Var.a("Failed to turn on database read permission for owner");
        }
        if (file.setWritable(true, true)) {
            return;
        }
        n3Var.a("Failed to turn on database write permission for owner");
    }
}
