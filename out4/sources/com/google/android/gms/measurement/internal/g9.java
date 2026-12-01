package com.google.android.gms.measurement.internal;

import android.database.sqlite.SQLiteException;
import android.os.SystemClock;
import com.taobao.downloader.util.DownloadErrorCode;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g9 implements r3 {
    public final /* synthetic */ m9 a;

    public g9(m9 m9Var, String str) {
        this.a = m9Var;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x006f A[Catch: all -> 0x00a5, TRY_LEAVE, TryCatch #3 {all -> 0x00a5, blocks: (B:15:0x0065, B:16:0x0069, B:18:0x006f, B:19:0x0075, B:20:0x0090, B:23:0x009d, B:24:0x00a4, B:28:0x00a8, B:29:0x00b6, B:31:0x00b8, B:33:0x00bc, B:36:0x00c3, B:37:0x00c4), top: B:65:0x0065, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00ed A[Catch: all -> 0x0012, SQLiteException -> 0x00eb, TryCatch #4 {SQLiteException -> 0x00eb, blocks: (B:14:0x0029, B:38:0x00cc, B:40:0x00e1, B:42:0x00e7, B:46:0x00f4, B:45:0x00ed, B:47:0x00f8, B:48:0x0100), top: B:66:0x0029, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x012d A[Catch: all -> 0x0012, PHI: r9
      0x012d: PHI (r9v19 int) = (r9v2 int), (r9v0 int) binds: [B:13:0x0027, B:11:0x0023] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {all -> 0x0012, blocks: (B:4:0x000f, B:7:0x0015, B:50:0x012d, B:55:0x016c, B:54:0x0158, B:14:0x0029, B:38:0x00cc, B:40:0x00e1, B:42:0x00e7, B:46:0x00f4, B:45:0x00ed, B:47:0x00f8, B:48:0x0100, B:49:0x0101), top: B:64:0x000f, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0154  */
    /* JADX WARN: Code duplicated, block: B:54:0x0158 A[Catch: all -> 0x0012, TryCatch #2 {all -> 0x0012, blocks: (B:4:0x000f, B:7:0x0015, B:50:0x012d, B:55:0x016c, B:54:0x0158, B:14:0x0029, B:38:0x00cc, B:40:0x00e1, B:42:0x00e7, B:46:0x00f4, B:45:0x00ed, B:47:0x00f8, B:48:0x0100, B:49:0x0101), top: B:64:0x000f, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0029 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x009d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x009c A[SYNTHETIC] */
    @Override // com.google.android.gms.measurement.internal.r3
    public final void a(String str, int i, IOException iOException, byte[] bArr, Map map) {
        u3 u3Var;
        j jVar;
        long jLongValue;
        m9 m9Var = this.a;
        m9Var.f().g();
        m9Var.g();
        if (bArr == null) {
            try {
                bArr = new byte[0];
            } catch (Throwable th) {
                m9Var.t = false;
                m9Var.B();
                throw th;
            }
        }
        ArrayList<Long> arrayList = m9Var.x;
        com.google.android.gms.common.internal.g.i(arrayList);
        m9Var.x = null;
        if (i == 200) {
            if (iOException == null) {
                try {
                    a4 a4Var = m9Var.i.g;
                    ((ei1.c) m9Var.a()).getClass();
                    a4Var.b(System.currentTimeMillis());
                    m9Var.i.h.b(0L);
                    m9Var.D();
                    m9Var.d().n.c(Integer.valueOf(i), Integer.valueOf(bArr.length), "Successful upload. Got network response. code, size");
                    j jVar2 = m9Var.c;
                    m9.I(jVar2);
                    jVar2.K();
                    try {
                        for (Long l : arrayList) {
                            try {
                                jVar = m9Var.c;
                                m9.I(jVar);
                                jLongValue = l.longValue();
                                jVar.g();
                                jVar.h();
                                try {
                                    if (jVar.y().delete("queue", "rowid=?", new String[]{String.valueOf(jLongValue)}) == 1) {
                                        throw new SQLiteException("Deleted fewer rows from queue than expected");
                                    }
                                } catch (SQLiteException e) {
                                    p3 p3Var = jVar.a.i;
                                    x4.k(p3Var);
                                    p3Var.f.b(e, "Failed to delete a bundle in a queue table");
                                    throw e;
                                }
                            } catch (SQLiteException e2) {
                                ArrayList arrayList2 = m9Var.y;
                                if (arrayList2 == null || !arrayList2.contains(l)) {
                                    throw e2;
                                }
                            }
                        }
                        j jVar3 = m9Var.c;
                        m9.I(jVar3);
                        jVar3.l();
                        j jVar4 = m9Var.c;
                        m9.I(jVar4);
                        jVar4.L();
                        m9Var.y = null;
                        u3Var = m9Var.b;
                        m9.I(u3Var);
                        if (u3Var.k() || !m9Var.F()) {
                            m9Var.z = -1L;
                            m9Var.D();
                        } else {
                            m9Var.u();
                        }
                        m9Var.o = 0L;
                    } catch (Throwable th2) {
                        j jVar5 = m9Var.c;
                        m9.I(jVar5);
                        jVar5.L();
                        throw th2;
                    }
                } catch (SQLiteException e3) {
                    m9Var.d().f.b(e3, "Database error while trying to delete uploaded bundles");
                    ((ei1.c) m9Var.a()).getClass();
                    m9Var.o = SystemClock.elapsedRealtime();
                    m9Var.d().n.b(Long.valueOf(m9Var.o), "Disable upload, time");
                }
            } else {
                m9Var.d().n.c(Integer.valueOf(i), iOException, "Network upload failed. Will retry later. code, error");
                a4 a4Var2 = m9Var.i.h;
                ((ei1.c) m9Var.a()).getClass();
                a4Var2.b(System.currentTimeMillis());
                if (i != 503 || i == 429) {
                    a4 a4Var3 = m9Var.i.f;
                    ((ei1.c) m9Var.a()).getClass();
                    a4Var3.b(System.currentTimeMillis());
                }
                j jVar6 = m9Var.c;
                m9.I(jVar6);
                jVar6.M(arrayList);
                m9Var.D();
            }
        } else if (i == 204) {
            i = DownloadErrorCode.GET_STATUS;
            if (iOException == null) {
                a4 a4Var4 = m9Var.i.g;
                ((ei1.c) m9Var.a()).getClass();
                a4Var4.b(System.currentTimeMillis());
                m9Var.i.h.b(0L);
                m9Var.D();
                m9Var.d().n.c(Integer.valueOf(i), Integer.valueOf(bArr.length), "Successful upload. Got network response. code, size");
                j jVar7 = m9Var.c;
                m9.I(jVar7);
                jVar7.K();
                while (r9.hasNext()) {
                    jVar = m9Var.c;
                    m9.I(jVar);
                    jLongValue = l.longValue();
                    jVar.g();
                    jVar.h();
                    if (jVar.y().delete("queue", "rowid=?", new String[]{String.valueOf(jLongValue)}) == 1) {
                        throw new SQLiteException("Deleted fewer rows from queue than expected");
                    }
                }
                j jVar8 = m9Var.c;
                m9.I(jVar8);
                jVar8.l();
                j jVar9 = m9Var.c;
                m9.I(jVar9);
                jVar9.L();
                m9Var.y = null;
                u3Var = m9Var.b;
                m9.I(u3Var);
                if (u3Var.k()) {
                    m9Var.z = -1L;
                    m9Var.D();
                } else {
                    m9Var.z = -1L;
                    m9Var.D();
                }
                m9Var.o = 0L;
            } else {
                m9Var.d().n.c(Integer.valueOf(i), iOException, "Network upload failed. Will retry later. code, error");
                a4 a4Var5 = m9Var.i.h;
                ((ei1.c) m9Var.a()).getClass();
                a4Var5.b(System.currentTimeMillis());
                if (i != 503) {
                    a4 a4Var6 = m9Var.i.f;
                    ((ei1.c) m9Var.a()).getClass();
                    a4Var6.b(System.currentTimeMillis());
                } else {
                    a4 a4Var7 = m9Var.i.f;
                    ((ei1.c) m9Var.a()).getClass();
                    a4Var7.b(System.currentTimeMillis());
                }
                j jVar10 = m9Var.c;
                m9.I(jVar10);
                jVar10.M(arrayList);
                m9Var.D();
            }
        } else {
            m9Var.d().n.c(Integer.valueOf(i), iOException, "Network upload failed. Will retry later. code, error");
            a4 a4Var8 = m9Var.i.h;
            ((ei1.c) m9Var.a()).getClass();
            a4Var8.b(System.currentTimeMillis());
            if (i != 503) {
                a4 a4Var9 = m9Var.i.f;
                ((ei1.c) m9Var.a()).getClass();
                a4Var9.b(System.currentTimeMillis());
            } else {
                a4 a4Var10 = m9Var.i.f;
                ((ei1.c) m9Var.a()).getClass();
                a4Var10.b(System.currentTimeMillis());
            }
            j jVar11 = m9Var.c;
            m9.I(jVar11);
            jVar11.M(arrayList);
            m9Var.D();
        }
        m9Var.t = false;
        m9Var.B();
    }
}
