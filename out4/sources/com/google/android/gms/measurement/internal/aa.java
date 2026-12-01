package com.google.android.gms.measurement.internal;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.internal.measurement.zzfs;
import com.google.android.gms.internal.measurement.zzft;
import com.google.android.gms.internal.measurement.zzfx;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class aa {
    public zzft a;
    public Long b;
    public long c;
    public final /* synthetic */ b d;

    public /* synthetic */ aa(b bVar) {
        this.d = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:76:0x01c2  */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x00e7: MOVE (r11 I:??[OBJECT, ARRAY]) = (r13 I:??[OBJECT, ARRAY]) (LINE:232), block:B:41:0x00e7 */
    public final zzft a(zzft zzftVar, String str) {
        long j;
        Cursor cursorRawQuery;
        Cursor cursor;
        Pair pairCreate;
        Object obj;
        String strZzh = zzftVar.zzh();
        List listZzi = zzftVar.zzi();
        b bVar = this.d;
        bVar.b.P();
        Long l = (Long) o9.m(zzftVar, "_eid");
        if (l != null) {
            boolean zEquals = strZzh.equals("_ep");
            x4 x4Var = bVar.a;
            m9 m9Var = bVar.b;
            if (zEquals) {
                m9Var.P();
                String str2 = (String) o9.m(zzftVar, "_en");
                Cursor cursor2 = null;
                if (TextUtils.isEmpty(str2)) {
                    p3 p3Var = x4Var.i;
                    x4.k(p3Var);
                    p3Var.g.b(l, "Extra parameter without an event name. eventId");
                    return null;
                }
                if (this.a == null || this.b == null || l.longValue() != this.b.longValue()) {
                    j jVar = m9Var.c;
                    m9.I(jVar);
                    x4 x4Var2 = jVar.a;
                    jVar.g();
                    jVar.h();
                    try {
                        try {
                            cursorRawQuery = jVar.y().rawQuery("select main_event, children_to_process from main_event_params where app_id=? and event_id=?", new String[]{str, l.toString()});
                            try {
                                if (cursorRawQuery.moveToFirst()) {
                                    j = 0;
                                    try {
                                        try {
                                            pairCreate = Pair.create((zzft) ((zzfs) o9.A(zzft.zze(), cursorRawQuery.getBlob(0))).zzaD(), Long.valueOf(cursorRawQuery.getLong(1)));
                                            cursorRawQuery.close();
                                        } catch (SQLiteException e) {
                                            e = e;
                                            p3 p3Var2 = x4Var2.i;
                                            x4.k(p3Var2);
                                            p3Var2.f.b(e, "Error selecting main event");
                                            if (cursorRawQuery != null) {
                                                cursorRawQuery.close();
                                            }
                                            pairCreate = null;
                                        }
                                    } catch (IOException e2) {
                                        p3 p3Var3 = x4Var2.i;
                                        x4.k(p3Var3);
                                        p3Var3.f.d("Failed to merge main event. appId, eventId", p3.n(str), l, e2);
                                        cursorRawQuery.close();
                                        pairCreate = null;
                                    }
                                } else {
                                    p3 p3Var4 = x4Var2.i;
                                    x4.k(p3Var4);
                                    p3Var4.n.a("Main event not found");
                                    cursorRawQuery.close();
                                    pairCreate = null;
                                    j = 0;
                                }
                            } catch (SQLiteException e3) {
                                e = e3;
                                j = 0;
                            }
                        } catch (Throwable th) {
                            th = th;
                            cursor2 = cursor;
                            if (cursor2 != null) {
                                cursor2.close();
                            }
                            throw th;
                        }
                    } catch (SQLiteException e4) {
                        e = e4;
                        j = 0;
                        cursorRawQuery = null;
                    } catch (Throwable th2) {
                        th = th2;
                        if (cursor2 != null) {
                            cursor2.close();
                        }
                        throw th;
                    }
                    if (pairCreate == null || (obj = pairCreate.first) == null) {
                        p3 p3Var5 = x4Var.i;
                        x4.k(p3Var5);
                        p3Var5.g.c(str2, l, "Extra parameter without existing main event. eventName, eventId");
                        return null;
                    }
                    this.a = (zzft) obj;
                    this.c = ((Long) pairCreate.second).longValue();
                    m9Var.P();
                    this.b = (Long) o9.m(this.a, "_eid");
                } else {
                    j = 0;
                }
                long j2 = this.c - 1;
                this.c = j2;
                if (j2 <= j) {
                    j jVar2 = m9Var.c;
                    m9.I(jVar2);
                    jVar2.g();
                    x4 x4Var3 = jVar2.a;
                    p3 p3Var6 = x4Var3.i;
                    x4.k(p3Var6);
                    p3Var6.n.b(str, "Clearing complex main event info. appId");
                    try {
                        jVar2.y().execSQL("delete from main_event_params where app_id=?", new String[]{str});
                    } catch (SQLiteException e5) {
                        p3 p3Var7 = x4Var3.i;
                        x4.k(p3Var7);
                        p3Var7.f.b(e5, "Error clearing complex main event");
                    }
                } else {
                    j jVar3 = m9Var.c;
                    m9.I(jVar3);
                    jVar3.o(str, l, this.c, this.a);
                }
                ArrayList arrayList = new ArrayList();
                for (zzfx zzfxVar : this.a.zzi()) {
                    m9Var.P();
                    if (o9.l(zzftVar, zzfxVar.zzg()) == null) {
                        arrayList.add(zzfxVar);
                    }
                }
                if (arrayList.isEmpty()) {
                    p3 p3Var8 = x4Var.i;
                    x4.k(p3Var8);
                    p3Var8.g.b(str2, "No unique parameters in main event. eventName");
                } else {
                    arrayList.addAll(listZzi);
                    listZzi = arrayList;
                }
                strZzh = str2;
            } else {
                this.b = l;
                this.a = zzftVar;
                m9Var.P();
                Serializable serializableM = o9.m(zzftVar, "_epc");
                long jLongValue = ((Long) (serializableM != null ? serializableM : 0L)).longValue();
                this.c = jLongValue;
                if (jLongValue <= 0) {
                    p3 p3Var9 = x4Var.i;
                    x4.k(p3Var9);
                    p3Var9.g.b(strZzh, "Complex event with zero extra param count. eventName");
                } else {
                    j jVar4 = m9Var.c;
                    m9.I(jVar4);
                    jVar4.o(str, l, this.c, zzftVar);
                }
            }
        }
        zzfs zzfsVar = (zzfs) zzftVar.zzbB();
        zzfsVar.zzi(strZzh);
        zzfsVar.zzg();
        zzfsVar.zzd(listZzi);
        return (zzft) zzfsVar.zzaD();
    }
}
