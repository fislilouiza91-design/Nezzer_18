package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.google.android.gms.internal.measurement.zzc;
import com.google.android.gms.internal.measurement.zzd;
import com.google.android.gms.internal.measurement.zzek;
import com.google.android.gms.internal.measurement.zzel;
import com.google.android.gms.internal.measurement.zzem;
import com.google.android.gms.internal.measurement.zzes;
import com.google.android.gms.internal.measurement.zzet;
import com.google.android.gms.internal.measurement.zzfb;
import com.google.android.gms.internal.measurement.zzfc;
import com.google.android.gms.internal.measurement.zzfe;
import com.google.android.gms.internal.measurement.zzff;
import com.google.android.gms.internal.measurement.zzfj;
import com.google.android.gms.internal.measurement.zzgr;
import com.google.android.gms.internal.measurement.zzgt;
import com.google.android.gms.internal.measurement.zzll;
import com.google.android.gms.internal.measurement.zzn;
import com.google.android.gms.internal.measurement.zzt;
import com.google.android.gms.internal.measurement.zzu;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.taobao.analysis.v3.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class q4 extends c9 implements e {
    public final androidx.collection.a d;

    @VisibleForTesting
    public final androidx.collection.a e;

    @VisibleForTesting
    public final androidx.collection.a f;

    @VisibleForTesting
    public final androidx.collection.a g;
    public final androidx.collection.a h;
    public final androidx.collection.a i;

    @VisibleForTesting
    public final n4 j;
    public final o4 k;
    public final androidx.collection.a l;
    public final androidx.collection.a m;
    public final androidx.collection.a n;

    public q4(m9 m9Var) {
        super(m9Var);
        this.d = new androidx.collection.a();
        this.e = new androidx.collection.a();
        this.f = new androidx.collection.a();
        this.g = new androidx.collection.a();
        this.h = new androidx.collection.a();
        this.l = new androidx.collection.a();
        this.m = new androidx.collection.a();
        this.n = new androidx.collection.a();
        this.i = new androidx.collection.a();
        this.j = new n4(this);
        this.k = new o4(this);
    }

    public static final androidx.collection.a o(zzff zzffVar) {
        androidx.collection.a aVar = new androidx.collection.a();
        if (zzffVar != null) {
            for (zzfj zzfjVar : zzffVar.zzp()) {
                aVar.put(zzfjVar.zzb(), zzfjVar.zzc());
            }
        }
        return aVar;
    }

    @Override // com.google.android.gms.measurement.internal.e
    @WorkerThread
    public final String e(String str, String str2) {
        g();
        m(str);
        Map map = (Map) this.d.get(str);
        if (map != null) {
            return (String) map.get(str2);
        }
        return null;
    }

    @WorkerThread
    public final zzff k(String str, byte[] bArr) {
        x4 x4Var = this.a;
        if (bArr == null) {
            return zzff.zzg();
        }
        try {
            zzff zzffVar = (zzff) ((zzfe) o9.A(zzff.zze(), bArr)).zzaD();
            p3 p3Var = x4Var.i;
            x4.k(p3Var);
            p3Var.n.c(zzffVar.zzu() ? Long.valueOf(zzffVar.zzc()) : null, zzffVar.zzt() ? zzffVar.zzh() : null, "Parsed config. version, gmp_app_id");
            return zzffVar;
        } catch (zzll e) {
            p3 p3Var2 = x4Var.i;
            x4.k(p3Var2);
            p3Var2.i.c(p3.n(str), e, "Unable to merge remote config. appId");
            return zzff.zzg();
        } catch (RuntimeException e2) {
            p3 p3Var3 = x4Var.i;
            x4.k(p3Var3);
            p3Var3.i.c(p3.n(str), e2, "Unable to merge remote config. appId");
            return zzff.zzg();
        }
    }

    public final void l(String str, zzfe zzfeVar) {
        HashSet hashSet = new HashSet();
        androidx.collection.a aVar = new androidx.collection.a();
        androidx.collection.a aVar2 = new androidx.collection.a();
        androidx.collection.a aVar3 = new androidx.collection.a();
        Iterator it = zzfeVar.zzg().iterator();
        while (it.hasNext()) {
            hashSet.add(((zzfb) it.next()).zzb());
        }
        for (int i = 0; i < zzfeVar.zza(); i++) {
            zzfc zzfcVar = (zzfc) zzfeVar.zzb(i).zzbB();
            boolean zIsEmpty = zzfcVar.zzc().isEmpty();
            x4 x4Var = this.a;
            if (zIsEmpty) {
                p3 p3Var = x4Var.i;
                x4.k(p3Var);
                p3Var.i.a("EventConfig contained null event name");
            } else {
                String strZzc = zzfcVar.zzc();
                String strA = t0.a(zzfcVar.zzc(), v5.a, v5.c);
                if (!TextUtils.isEmpty(strA)) {
                    zzfcVar.zzb(strA);
                    zzfeVar.zzd(i, zzfcVar);
                }
                if (zzfcVar.zzf() && zzfcVar.zzd()) {
                    aVar.put(strZzc, Boolean.TRUE);
                }
                if (zzfcVar.zzg() && zzfcVar.zze()) {
                    aVar2.put(zzfcVar.zzc(), Boolean.TRUE);
                }
                if (zzfcVar.zzh()) {
                    if (zzfcVar.zza() < 2 || zzfcVar.zza() > 65535) {
                        p3 p3Var2 = x4Var.i;
                        x4.k(p3Var2);
                        p3Var2.i.c(zzfcVar.zzc(), Integer.valueOf(zzfcVar.zza()), "Invalid sampling rate. Event name, sample rate");
                    } else {
                        aVar3.put(zzfcVar.zzc(), Integer.valueOf(zzfcVar.zza()));
                    }
                }
            }
        }
        this.e.put(str, hashSet);
        this.f.put(str, aVar);
        this.g.put(str, aVar2);
        this.i.put(str, aVar3);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:37:0x0110  */
    /* JADX WARN: Code duplicated, block: B:44:? A[SYNTHETIC] */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0084: MOVE (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]) (LINE:133), block:B:22:0x0084 */
    @WorkerThread
    public final void m(String str) {
        Throwable th;
        Cursor cursorQuery;
        Cursor cursor;
        g gVar;
        androidx.collection.a aVar;
        androidx.collection.a aVar2;
        androidx.collection.a aVar3;
        androidx.collection.a aVar4;
        h();
        g();
        com.google.android.gms.common.internal.g.e(str);
        androidx.collection.a aVar5 = this.h;
        if (aVar5.get(str) == null) {
            j jVar = this.b.c;
            m9.I(jVar);
            x4 x4Var = jVar.a;
            com.google.android.gms.common.internal.g.e(str);
            jVar.g();
            jVar.h();
            Cursor cursor2 = null;
            try {
                try {
                    cursorQuery = jVar.y().query("apps", new String[]{"remote_config", "config_last_modified_time", "e_tag"}, "app_id=?", new String[]{str}, null, null, null);
                    try {
                        if (cursorQuery.moveToFirst()) {
                            byte[] blob = cursorQuery.getBlob(0);
                            String string = cursorQuery.getString(1);
                            String string2 = cursorQuery.getString(2);
                            if (cursorQuery.moveToNext()) {
                                p3 p3Var = x4Var.i;
                                x4.k(p3Var);
                                p3Var.f.b(p3.n(str), "Got multiple records for app config, expected one. appId");
                            }
                            if (blob != null) {
                                gVar = new g(blob, string, string2);
                                cursorQuery.close();
                            }
                            aVar = this.n;
                            aVar2 = this.m;
                            aVar3 = this.l;
                            aVar4 = this.d;
                            if (gVar != null) {
                                zzfe zzfeVar = (zzfe) k(str, gVar.a).zzbB();
                                l(str, zzfeVar);
                                aVar4.put(str, o((zzff) zzfeVar.zzaD()));
                                aVar5.put(str, (zzff) zzfeVar.zzaD());
                                n(str, (zzff) zzfeVar.zzaD());
                                aVar3.put(str, zzfeVar.zze());
                                aVar2.put(str, gVar.b);
                                aVar.put(str, gVar.c);
                                return;
                            }
                            aVar4.put(str, null);
                            this.f.put(str, null);
                            this.e.put(str, null);
                            this.g.put(str, null);
                            aVar5.put(str, null);
                            aVar3.put(str, null);
                            aVar2.put(str, null);
                            aVar.put(str, null);
                            this.i.put(str, null);
                        }
                    } catch (SQLiteException e) {
                        e = e;
                        p3 p3Var2 = x4Var.i;
                        x4.k(p3Var2);
                        p3Var2.f.c(p3.n(str), e, "Error querying remote config. appId");
                        if (cursorQuery != null) {
                        }
                        gVar = null;
                        aVar = this.n;
                        aVar2 = this.m;
                        aVar3 = this.l;
                        aVar4 = this.d;
                        if (gVar != null) {
                            zzfe zzfeVar2 = (zzfe) k(str, gVar.a).zzbB();
                            l(str, zzfeVar2);
                            aVar4.put(str, o((zzff) zzfeVar2.zzaD()));
                            aVar5.put(str, (zzff) zzfeVar2.zzaD());
                            n(str, (zzff) zzfeVar2.zzaD());
                            aVar3.put(str, zzfeVar2.zze());
                            aVar2.put(str, gVar.b);
                            aVar.put(str, gVar.c);
                            return;
                        }
                        aVar4.put(str, null);
                        this.f.put(str, null);
                        this.e.put(str, null);
                        this.g.put(str, null);
                        aVar5.put(str, null);
                        aVar3.put(str, null);
                        aVar2.put(str, null);
                        aVar.put(str, null);
                        this.i.put(str, null);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor2 = cursor;
                    if (cursor2 != null) {
                        throw th;
                    }
                    cursor2.close();
                    throw th;
                }
            } catch (SQLiteException e2) {
                e = e2;
                cursorQuery = null;
            } catch (Throwable th3) {
                th = th3;
                if (cursor2 != null) {
                    throw th;
                }
                cursor2.close();
                throw th;
            }
            cursorQuery.close();
            gVar = null;
            aVar = this.n;
            aVar2 = this.m;
            aVar3 = this.l;
            aVar4 = this.d;
            if (gVar != null) {
                zzfe zzfeVar3 = (zzfe) k(str, gVar.a).zzbB();
                l(str, zzfeVar3);
                aVar4.put(str, o((zzff) zzfeVar3.zzaD()));
                aVar5.put(str, (zzff) zzfeVar3.zzaD());
                n(str, (zzff) zzfeVar3.zzaD());
                aVar3.put(str, zzfeVar3.zze());
                aVar2.put(str, gVar.b);
                aVar.put(str, gVar.c);
                return;
            }
            aVar4.put(str, null);
            this.f.put(str, null);
            this.e.put(str, null);
            this.g.put(str, null);
            aVar5.put(str, null);
            aVar3.put(str, null);
            aVar2.put(str, null);
            aVar.put(str, null);
            this.i.put(str, null);
        }
    }

    @WorkerThread
    public final void n(final String str, zzff zzffVar) {
        int iZza = zzffVar.zza();
        n4 n4Var = this.j;
        if (iZza == 0) {
            n4Var.remove(str);
            return;
        }
        x4 x4Var = this.a;
        p3 p3Var = x4Var.i;
        p3 p3Var2 = x4Var.i;
        x4.k(p3Var);
        p3Var.n.b(Integer.valueOf(zzffVar.zza()), "EES programs found");
        zzgt zzgtVar = (zzgt) zzffVar.zzo().get(0);
        try {
            zzc zzcVar = new zzc();
            zzcVar.zzd("internal.remoteConfig", new Callable() { // from class: com.google.android.gms.measurement.internal.k4
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return new zzn("internal.remoteConfig", new p4(this.a, str));
                }
            });
            zzcVar.zzd("internal.appMetadata", new Callable() { // from class: com.google.android.gms.measurement.internal.l4
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    final q4 q4Var = this.a;
                    final String str2 = str;
                    return new zzu("internal.appMetadata", new Callable() { // from class: com.google.android.gms.measurement.internal.j4
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            q4 q4Var2 = q4Var;
                            j jVar = q4Var2.b.c;
                            m9.I(jVar);
                            String str3 = str2;
                            t5 t5VarZ = jVar.z(str3);
                            HashMap mapA = android.taobao.windvane.jsbridge.c.a("platform", "android", "package_name", str3);
                            q4Var2.a.g.k();
                            mapA.put("gmp_version", 79000L);
                            if (t5VarZ != null) {
                                String strL = t5VarZ.L();
                                if (strL != null) {
                                    mapA.put("app_version", strL);
                                }
                                mapA.put("app_version_int", Long.valueOf(t5VarZ.F()));
                                mapA.put("dynamite_version", Long.valueOf(t5VarZ.G()));
                            }
                            return mapA;
                        }
                    });
                }
            });
            zzcVar.zzd("internal.logger", new Callable() { // from class: com.google.android.gms.measurement.internal.m4
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return new zzt(this.a.k);
                }
            });
            zzcVar.zzc(zzgtVar);
            n4Var.put(str, zzcVar);
            x4.k(p3Var2);
            p3Var2.n.c(str, Integer.valueOf(zzgtVar.zza().zza()), "EES program loaded for appId, activities");
            for (zzgr zzgrVar : zzgtVar.zza().zzd()) {
                x4.k(p3Var2);
                p3Var2.n.b(zzgrVar.zzb(), "EES program activity");
            }
        } catch (zzd unused) {
            x4.k(p3Var2);
            p3Var2.f.b(str, "Failed to load EES program. appId");
        }
    }

    @WorkerThread
    public final int p(String str, String str2) {
        Integer num;
        g();
        m(str);
        Map map = (Map) this.i.get(str);
        if (map == null || (num = (Integer) map.get(str2)) == null) {
            return 1;
        }
        return num.intValue();
    }

    @WorkerThread
    public final zzff q(String str) {
        h();
        g();
        com.google.android.gms.common.internal.g.e(str);
        m(str);
        return (zzff) this.h.get(str);
    }

    @WorkerThread
    public final boolean r(String str) {
        g();
        zzff zzffVarQ = q(str);
        if (zzffVarQ == null) {
            return false;
        }
        return zzffVarQ.zzs();
    }

    @WorkerThread
    public final boolean s(String str, String str2) {
        Boolean bool;
        g();
        m(str);
        if ("ecommerce_purchase".equals(str2) || FirebaseAnalytics.Event.PURCHASE.equals(str2) || FirebaseAnalytics.Event.REFUND.equals(str2)) {
            return true;
        }
        Map map = (Map) this.g.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    @WorkerThread
    public final boolean t(String str, String str2) {
        Boolean bool;
        g();
        m(str);
        if ("1".equals(e(str, "measurement.upload.blacklist_internal")) && s9.R(str2)) {
            return true;
        }
        if ("1".equals(e(str, "measurement.upload.blacklist_public")) && s9.S(str2)) {
            return true;
        }
        Map map = (Map) this.f.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    @WorkerThread
    public final void u(String str, String str2, String str3, byte[] bArr) throws Throwable {
        SQLiteDatabase sQLiteDatabase;
        x4 x4Var;
        byte[] bArrZzbx;
        Iterator it;
        int i;
        boolean z;
        h();
        g();
        com.google.android.gms.common.internal.g.e(str);
        zzfe zzfeVar = (zzfe) k(str, bArr).zzbB();
        l(str, zzfeVar);
        n(str, (zzff) zzfeVar.zzaD());
        androidx.collection.a aVar = this.h;
        aVar.put(str, (zzff) zzfeVar.zzaD());
        this.l.put(str, zzfeVar.zze());
        this.m.put(str, str2);
        this.n.put(str, str3);
        this.d.put(str, o((zzff) zzfeVar.zzaD()));
        m9 m9Var = this.b;
        j jVar = m9Var.c;
        m9.I(jVar);
        ArrayList<com.google.android.gms.internal.measurement.zzei> arrayList = new ArrayList(zzfeVar.zzf());
        int i2 = 0;
        while (i2 < arrayList.size()) {
            com.google.android.gms.internal.measurement.zzeh zzehVar = (com.google.android.gms.internal.measurement.zzeh) ((com.google.android.gms.internal.measurement.zzei) arrayList.get(i2)).zzbB();
            if (zzehVar.zza() != 0) {
                int i3 = 0;
                while (i3 < zzehVar.zza()) {
                    com.google.android.gms.internal.measurement.zzej zzejVar = (com.google.android.gms.internal.measurement.zzej) zzehVar.zze(i3).zzbB();
                    androidx.collection.a aVar2 = aVar;
                    com.google.android.gms.internal.measurement.zzej zzejVar2 = (com.google.android.gms.internal.measurement.zzej) zzejVar.clone();
                    m9 m9Var2 = m9Var;
                    String strA = t0.a(zzejVar.zze(), v5.a, v5.c);
                    if (strA != null) {
                        zzejVar2.zzb(strA);
                        z = true;
                    } else {
                        z = false;
                    }
                    int i4 = 0;
                    while (i4 < zzejVar.zza()) {
                        zzem zzemVarZzd = zzejVar.zzd(i4);
                        boolean z2 = z;
                        com.google.android.gms.internal.measurement.zzej zzejVar3 = zzejVar;
                        String strA2 = t0.a(zzemVarZzd.zze(), w5.a, w5.b);
                        if (strA2 != null) {
                            zzel zzelVar = (zzel) zzemVarZzd.zzbB();
                            zzelVar.zza(strA2);
                            zzejVar2.zzc(i4, (zzem) zzelVar.zzaD());
                            z = true;
                        } else {
                            z = z2;
                        }
                        i4++;
                        zzejVar = zzejVar3;
                    }
                    if (z) {
                        zzehVar.zzc(i3, zzejVar2);
                        arrayList.set(i2, (com.google.android.gms.internal.measurement.zzei) zzehVar.zzaD());
                    }
                    i3++;
                    m9Var = m9Var2;
                    aVar = aVar2;
                }
            }
            androidx.collection.a aVar3 = aVar;
            m9 m9Var3 = m9Var;
            if (zzehVar.zzb() != 0) {
                for (int i5 = 0; i5 < zzehVar.zzb(); i5++) {
                    zzet zzetVarZzf = zzehVar.zzf(i5);
                    String strA3 = t0.a(zzetVarZzf.zze(), d.b, d.c);
                    if (strA3 != null) {
                        zzes zzesVar = (zzes) zzetVarZzf.zzbB();
                        zzesVar.zza(strA3);
                        zzehVar.zzd(i5, zzesVar);
                        arrayList.set(i2, (com.google.android.gms.internal.measurement.zzei) zzehVar.zzaD());
                    }
                }
            }
            i2++;
            zzfeVar = zzfeVar;
            m9Var = m9Var3;
            aVar = aVar3;
        }
        zzfe zzfeVar2 = zzfeVar;
        androidx.collection.a aVar4 = aVar;
        m9 m9Var4 = m9Var;
        jVar.h();
        jVar.g();
        com.google.android.gms.common.internal.g.e(str);
        SQLiteDatabase sQLiteDatabaseY = jVar.y();
        sQLiteDatabaseY.beginTransaction();
        try {
            jVar.h();
            jVar.g();
            com.google.android.gms.common.internal.g.e(str);
            SQLiteDatabase sQLiteDatabaseY2 = jVar.y();
            sQLiteDatabaseY2.delete("property_filters", "app_id=?", new String[]{str});
            sQLiteDatabaseY2.delete("event_filters", "app_id=?", new String[]{str});
            Iterator it2 = arrayList.iterator();
            while (true) {
                boolean zHasNext = it2.hasNext();
                x4Var = jVar.a;
                if (!zHasNext) {
                    break;
                }
                com.google.android.gms.internal.measurement.zzei zzeiVar = (com.google.android.gms.internal.measurement.zzei) it2.next();
                jVar.h();
                jVar.g();
                com.google.android.gms.common.internal.g.e(str);
                com.google.android.gms.common.internal.g.i(zzeiVar);
                if (zzeiVar.zzk()) {
                    int iZza = zzeiVar.zza();
                    Iterator it3 = zzeiVar.zzg().iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            if (!((zzek) it3.next()).zzp()) {
                                p3 p3Var = x4Var.i;
                                x4.k(p3Var);
                                p3Var.i.c(p3.n(str), Integer.valueOf(iZza), "Event filter with no ID. Audience definition ignored. appId, audienceId");
                                break;
                            }
                        } else {
                            Iterator it4 = zzeiVar.zzh().iterator();
                            while (true) {
                                if (!it4.hasNext()) {
                                    Iterator it5 = zzeiVar.zzg().iterator();
                                    while (true) {
                                        boolean zHasNext2 = it5.hasNext();
                                        com.google.android.gms.internal.measurement.zzei zzeiVar2 = zzeiVar;
                                        String str4 = "filter_id";
                                        sQLiteDatabase = sQLiteDatabaseY;
                                        it = it2;
                                        String str5 = HiAnalyticsConstant.BI_KEY_APP_ID;
                                        if (!zHasNext2) {
                                            i = iZza;
                                            Iterator it6 = zzeiVar2.zzh().iterator();
                                            while (it6.hasNext()) {
                                                zzet zzetVar = (zzet) it6.next();
                                                jVar.h();
                                                jVar.g();
                                                com.google.android.gms.common.internal.g.e(str);
                                                com.google.android.gms.common.internal.g.i(zzetVar);
                                                if (zzetVar.zze().isEmpty()) {
                                                    p3 p3Var2 = x4Var.i;
                                                    x4.k(p3Var2);
                                                    p3Var2.i.d("Property filter had no property name. Audience definition ignored. appId, audienceId, filterId", p3.n(str), Integer.valueOf(i), String.valueOf(zzetVar.zzj() ? Integer.valueOf(zzetVar.zza()) : null));
                                                } else {
                                                    byte[] bArrZzbx2 = zzetVar.zzbx();
                                                    Iterator it7 = it6;
                                                    ContentValues contentValues = new ContentValues();
                                                    contentValues.put(str5, str);
                                                    String str6 = str5;
                                                    contentValues.put("audience_id", Integer.valueOf(i));
                                                    contentValues.put(str4, zzetVar.zzj() ? Integer.valueOf(zzetVar.zza()) : null);
                                                    String str7 = str4;
                                                    contentValues.put("property_name", zzetVar.zze());
                                                    contentValues.put("session_scoped", zzetVar.zzk() ? Boolean.valueOf(zzetVar.zzi()) : null);
                                                    contentValues.put("data", bArrZzbx2);
                                                    try {
                                                        if (jVar.y().insertWithOnConflict("property_filters", null, contentValues, 5) == -1) {
                                                            p3 p3Var3 = x4Var.i;
                                                            x4.k(p3Var3);
                                                            p3Var3.f.b(p3.n(str), "Failed to insert property filter (got -1). appId");
                                                        } else {
                                                            it6 = it7;
                                                            str5 = str6;
                                                            str4 = str7;
                                                        }
                                                    } catch (SQLiteException e) {
                                                        p3 p3Var4 = x4Var.i;
                                                        x4.k(p3Var4);
                                                        p3Var4.f.c(p3.n(str), e, "Error storing property filter. appId");
                                                    }
                                                }
                                            }
                                            break;
                                        }
                                        try {
                                            zzek zzekVar = (zzek) it5.next();
                                            jVar.h();
                                            jVar.g();
                                            com.google.android.gms.common.internal.g.e(str);
                                            com.google.android.gms.common.internal.g.i(zzekVar);
                                            if (zzekVar.zzg().isEmpty()) {
                                                p3 p3Var5 = x4Var.i;
                                                x4.k(p3Var5);
                                                p3Var5.i.d("Event filter had no event name. Audience definition ignored. appId, audienceId, filterId", p3.n(str), Integer.valueOf(iZza), String.valueOf(zzekVar.zzp() ? Integer.valueOf(zzekVar.zzb()) : null));
                                                i = iZza;
                                            } else {
                                                i = iZza;
                                                byte[] bArrZzbx3 = zzekVar.zzbx();
                                                Iterator it8 = it5;
                                                ContentValues contentValues2 = new ContentValues();
                                                contentValues2.put(HiAnalyticsConstant.BI_KEY_APP_ID, str);
                                                contentValues2.put("audience_id", Integer.valueOf(i));
                                                contentValues2.put("filter_id", zzekVar.zzp() ? Integer.valueOf(zzekVar.zzb()) : null);
                                                contentValues2.put("event_name", zzekVar.zzg());
                                                contentValues2.put("session_scoped", zzekVar.zzq() ? Boolean.valueOf(zzekVar.zzn()) : null);
                                                contentValues2.put("data", bArrZzbx3);
                                                try {
                                                    if (jVar.y().insertWithOnConflict("event_filters", null, contentValues2, 5) == -1) {
                                                        p3 p3Var6 = x4Var.i;
                                                        x4.k(p3Var6);
                                                        p3Var6.f.b(p3.n(str), "Failed to insert event filter (got -1). appId");
                                                    }
                                                    zzeiVar = zzeiVar2;
                                                    sQLiteDatabaseY = sQLiteDatabase;
                                                    it2 = it;
                                                    iZza = i;
                                                    it5 = it8;
                                                } catch (SQLiteException e2) {
                                                    p3 p3Var7 = x4Var.i;
                                                    x4.k(p3Var7);
                                                    p3Var7.f.c(p3.n(str), e2, "Error storing event filter. appId");
                                                }
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                        }
                                        jVar.h();
                                        jVar.g();
                                        com.google.android.gms.common.internal.g.e(str);
                                        SQLiteDatabase sQLiteDatabaseY3 = jVar.y();
                                        sQLiteDatabaseY3.delete("property_filters", "app_id=? and audience_id=?", new String[]{str, String.valueOf(i)});
                                        sQLiteDatabaseY3.delete("event_filters", "app_id=? and audience_id=?", new String[]{str, String.valueOf(i)});
                                        break;
                                    }
                                    sQLiteDatabaseY = sQLiteDatabase;
                                    it2 = it;
                                    break;
                                }
                                if (!((zzet) it4.next()).zzj()) {
                                    p3 p3Var8 = x4Var.i;
                                    x4.k(p3Var8);
                                    p3Var8.i.c(p3.n(str), Integer.valueOf(iZza), "Property filter with no ID. Audience definition ignored. appId, audienceId");
                                    break;
                                }
                            }
                        }
                    }
                } else {
                    p3 p3Var9 = x4Var.i;
                    x4.k(p3Var9);
                    p3Var9.i.b(p3.n(str), "Audience with no ID. appId");
                }
                th = th;
                sQLiteDatabase.endTransaction();
                throw th;
            }
            sQLiteDatabase = sQLiteDatabaseY;
            ArrayList arrayList2 = new ArrayList();
            for (com.google.android.gms.internal.measurement.zzei zzeiVar3 : arrayList) {
                arrayList2.add(zzeiVar3.zzk() ? Integer.valueOf(zzeiVar3.zza()) : null);
            }
            com.google.android.gms.common.internal.g.e(str);
            jVar.h();
            jVar.g();
            SQLiteDatabase sQLiteDatabaseY4 = jVar.y();
            try {
                long jT = jVar.t("select count(1) from audience_filter_values where app_id=?", new String[]{str});
                int iMax = Math.max(0, Math.min(2000, x4Var.g.j(str, g3.G)));
                if (jT > iMax) {
                    ArrayList arrayList3 = new ArrayList();
                    int i6 = 0;
                    while (true) {
                        if (i6 >= arrayList2.size()) {
                            sQLiteDatabaseY4.delete("audience_filter_values", "audience_id in (select audience_id from audience_filter_values where app_id=? and audience_id not in " + ("(" + TextUtils.join(Constants.Symbol.COMMA, arrayList3) + ")") + " order by rowid desc limit -1 offset ?)", new String[]{str, Integer.toString(iMax)});
                            break;
                        }
                        Integer num = (Integer) arrayList2.get(i6);
                        if (num == null) {
                            break;
                        }
                        arrayList3.add(Integer.toString(num.intValue()));
                        i6++;
                    }
                }
            } catch (SQLiteException e3) {
                p3 p3Var10 = x4Var.i;
                x4.k(p3Var10);
                p3Var10.f.c(p3.n(str), e3, "Database error querying filters. appId");
            }
            sQLiteDatabase.setTransactionSuccessful();
            sQLiteDatabase.endTransaction();
            try {
                zzfeVar2.zzc();
                bArrZzbx = ((zzff) zzfeVar2.zzaD()).zzbx();
            } catch (RuntimeException e4) {
                p3 p3Var11 = this.a.i;
                x4.k(p3Var11);
                p3Var11.i.c(p3.n(str), e4, "Unable to serialize reduced-size config. Storing full config instead. appId");
                bArrZzbx = bArr;
            }
            j jVar2 = m9Var4.c;
            m9.I(jVar2);
            x4 x4Var2 = jVar2.a;
            com.google.android.gms.common.internal.g.e(str);
            jVar2.g();
            jVar2.h();
            ContentValues contentValues3 = new ContentValues();
            contentValues3.put("remote_config", bArrZzbx);
            contentValues3.put("config_last_modified_time", str2);
            contentValues3.put("e_tag", str3);
            try {
                if (jVar2.y().update("apps", contentValues3, "app_id = ?", new String[]{str}) == 0) {
                    p3 p3Var12 = x4Var2.i;
                    x4.k(p3Var12);
                    p3Var12.f.b(p3.n(str), "Failed to update remote config (got 0). appId");
                }
            } catch (SQLiteException e5) {
                p3 p3Var13 = x4Var2.i;
                x4.k(p3Var13);
                p3Var13.f.c(p3.n(str), e5, "Error storing remote config. appId");
            }
            aVar4.put(str, (zzff) zzfeVar2.zzaD());
        } catch (Throwable th2) {
            th = th2;
            sQLiteDatabase = sQLiteDatabaseY;
        }
    }

    @Override // com.google.android.gms.measurement.internal.c9
    public final void j() {
    }
}
