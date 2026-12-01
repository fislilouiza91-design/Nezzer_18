package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteException;
import android.os.Binder;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.BinderThread;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.internal.measurement.zzaa;
import com.google.android.gms.internal.measurement.zzc;
import com.google.android.gms.internal.measurement.zzd;
import com.google.android.gms.internal.measurement.zzff;
import com.google.android.gms.internal.measurement.zzfs;
import com.google.android.gms.internal.measurement.zzft;
import com.google.android.gms.internal.measurement.zzfx;
import com.google.firebase.messaging.Constants;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class zzgv extends zzei {
    public final m9 a;
    public Boolean b;
    public String c;

    public zzgv(m9 m9Var, String str) {
        com.google.android.gms.common.internal.g.i(m9Var);
        this.a = m9Var;
        this.c = null;
    }

    public final void a(zzau zzauVar, zzq zzqVar) {
        m9 m9Var = this.a;
        m9Var.e();
        m9Var.j(zzauVar, zzqVar);
    }

    @BinderThread
    public final void b(zzq zzqVar) {
        com.google.android.gms.common.internal.g.i(zzqVar);
        com.google.android.gms.common.internal.g.e(zzqVar.zza);
        c(zzqVar.zza, false);
        this.a.Q().G(zzqVar.zzb, zzqVar.zzq);
    }

    @BinderThread
    public final void c(String str, boolean z) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        m9 m9Var = this.a;
        if (zIsEmpty) {
            m9Var.d().f.a("Measurement Service called without app package");
            throw new SecurityException("Measurement Service called without app package");
        }
        if (z) {
            try {
                if (this.b == null) {
                    boolean z2 = true;
                    if (!"com.google.android.gms".equals(this.c)) {
                        if (!ei1.l.a(Binder.getCallingUid(), m9Var.l.a) && !com.google.android.gms.common.l.a(m9Var.l.a).b(Binder.getCallingUid())) {
                            z2 = false;
                        }
                    }
                    this.b = Boolean.valueOf(z2);
                }
                if (this.b.booleanValue()) {
                    return;
                }
            } catch (SecurityException e) {
                m9Var.d().f.b(p3.n(str), "Measurement Service called with invalid calling package. appId");
                throw e;
            }
        }
        if (this.c == null) {
            Context context = m9Var.l.a;
            int callingUid = Binder.getCallingUid();
            AtomicBoolean atomicBoolean = com.google.android.gms.common.k.a;
            if (ei1.l.b(context, callingUid, str)) {
                this.c = str;
            }
        }
        if (str.equals(this.c)) {
            return;
        }
        throw new SecurityException("Unknown calling package name '" + str + "'.");
    }

    @VisibleForTesting
    public final zzau zzb(zzau zzauVar, zzq zzqVar) {
        zzas zzasVar;
        if (Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN.equals(zzauVar.zza) && (zzasVar = zzauVar.zzb) != null && zzasVar.zza() != 0) {
            String strZzg = zzauVar.zzb.zzg("_cis");
            if ("referrer broadcast".equals(strZzg) || "referrer API".equals(strZzg)) {
                this.a.d().l.b(zzauVar.toString(), "Event has been filtered ");
                return new zzau("_cmpx", zzauVar.zzb, zzauVar.zzc, zzauVar.zzd);
            }
        }
        return zzauVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzej
    @BinderThread
    public final String zzd(zzq zzqVar) {
        b(zzqVar);
        m9 m9Var = this.a;
        try {
            return (String) m9Var.f().m(new i9(m9Var, zzqVar)).get(30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            p3 p3VarD = m9Var.d();
            p3VarD.f.c(p3.n(zzqVar.zza), e, "Failed to get app instance id. appId");
            return null;
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzej
    @BinderThread
    public final List zze(zzq zzqVar, boolean z) {
        b(zzqVar);
        String str = zzqVar.zza;
        com.google.android.gms.common.internal.g.i(str);
        m9 m9Var = this.a;
        try {
            List<q9> list = (List) m9Var.f().m(new m5(this, str)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (q9 q9Var : list) {
                if (z || !s9.R(q9Var.c)) {
                    arrayList.add(new zzlk(q9Var));
                }
            }
            return arrayList;
        } catch (InterruptedException e) {
            e = e;
            p3 p3VarD = m9Var.d();
            p3VarD.f.c(p3.n(zzqVar.zza), e, "Failed to get user properties. appId");
            return null;
        } catch (ExecutionException e2) {
            e = e2;
            p3 p3VarD2 = m9Var.d();
            p3VarD2.f.c(p3.n(zzqVar.zza), e, "Failed to get user properties. appId");
            return null;
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzej
    @BinderThread
    public final List zzf(String str, String str2, zzq zzqVar) {
        b(zzqVar);
        String str3 = zzqVar.zza;
        com.google.android.gms.common.internal.g.i(str3);
        m9 m9Var = this.a;
        try {
            return (List) m9Var.f().m(new d5(this, str3, str, str2)).get();
        } catch (InterruptedException | ExecutionException e) {
            m9Var.d().f.b(e, "Failed to get conditional user properties");
            return Collections.EMPTY_LIST;
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzej
    @BinderThread
    public final List zzg(String str, String str2, String str3) {
        c(str, true);
        m9 m9Var = this.a;
        try {
            return (List) m9Var.f().m(new e5(this, str, str2, str3)).get();
        } catch (InterruptedException | ExecutionException e) {
            m9Var.d().f.b(e, "Failed to get conditional user properties as");
            return Collections.EMPTY_LIST;
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzej
    @BinderThread
    public final List zzh(String str, String str2, boolean z, zzq zzqVar) {
        b(zzqVar);
        String str3 = zzqVar.zza;
        com.google.android.gms.common.internal.g.i(str3);
        m9 m9Var = this.a;
        try {
            List<q9> list = (List) m9Var.f().m(new b5(this, str3, str, str2)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (q9 q9Var : list) {
                if (z || !s9.R(q9Var.c)) {
                    arrayList.add(new zzlk(q9Var));
                }
            }
            return arrayList;
        } catch (InterruptedException e) {
            e = e;
            p3 p3VarD = m9Var.d();
            p3VarD.f.c(p3.n(zzqVar.zza), e, "Failed to query user properties. appId");
            return Collections.EMPTY_LIST;
        } catch (ExecutionException e2) {
            e = e2;
            p3 p3VarD2 = m9Var.d();
            p3VarD2.f.c(p3.n(zzqVar.zza), e, "Failed to query user properties. appId");
            return Collections.EMPTY_LIST;
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzej
    @BinderThread
    public final List zzi(String str, String str2, String str3, boolean z) {
        c(str, true);
        m9 m9Var = this.a;
        try {
            List<q9> list = (List) m9Var.f().m(new c5(this, str, str2, str3)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (q9 q9Var : list) {
                if (z || !s9.R(q9Var.c)) {
                    arrayList.add(new zzlk(q9Var));
                }
            }
            return arrayList;
        } catch (InterruptedException e) {
            e = e;
            p3 p3VarD = m9Var.d();
            p3VarD.f.c(p3.n(str), e, "Failed to get user properties as. appId");
            return Collections.EMPTY_LIST;
        } catch (ExecutionException e2) {
            e = e2;
            p3 p3VarD2 = m9Var.d();
            p3VarD2.f.c(p3.n(str), e, "Failed to get user properties as. appId");
            return Collections.EMPTY_LIST;
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzej
    @BinderThread
    public final void zzj(zzq zzqVar) {
        b(zzqVar);
        zzx(new n5(this, zzqVar));
    }

    @Override // com.google.android.gms.measurement.internal.zzej
    @BinderThread
    public final void zzk(zzau zzauVar, zzq zzqVar) {
        com.google.android.gms.common.internal.g.i(zzauVar);
        b(zzqVar);
        zzx(new i5(this, zzauVar, zzqVar));
    }

    @Override // com.google.android.gms.measurement.internal.zzej
    @BinderThread
    public final void zzl(zzau zzauVar, String str, String str2) {
        com.google.android.gms.common.internal.g.i(zzauVar);
        com.google.android.gms.common.internal.g.e(str);
        c(str, true);
        zzx(new j5(this, zzauVar, str));
    }

    @Override // com.google.android.gms.measurement.internal.zzej
    @BinderThread
    public final void zzm(zzq zzqVar) {
        com.google.android.gms.common.internal.g.e(zzqVar.zza);
        c(zzqVar.zza, false);
        zzx(new f5(this, zzqVar));
    }

    @Override // com.google.android.gms.measurement.internal.zzej
    @BinderThread
    public final void zzn(zzac zzacVar, zzq zzqVar) {
        com.google.android.gms.common.internal.g.i(zzacVar);
        com.google.android.gms.common.internal.g.i(zzacVar.zzc);
        b(zzqVar);
        zzac zzacVar2 = new zzac(zzacVar);
        zzacVar2.zza = zzqVar.zza;
        zzx(new z4(this, zzacVar2, zzqVar));
    }

    @Override // com.google.android.gms.measurement.internal.zzej
    @BinderThread
    public final void zzo(zzac zzacVar) {
        com.google.android.gms.common.internal.g.i(zzacVar);
        com.google.android.gms.common.internal.g.i(zzacVar.zzc);
        com.google.android.gms.common.internal.g.e(zzacVar.zza);
        c(zzacVar.zza, true);
        zzx(new a5(this, new zzac(zzacVar)));
    }

    @Override // com.google.android.gms.measurement.internal.zzej
    @BinderThread
    public final void zzp(zzq zzqVar) {
        com.google.android.gms.common.internal.g.e(zzqVar.zza);
        com.google.android.gms.common.internal.g.i(zzqVar.zzv);
        h5 h5Var = new h5(this, zzqVar);
        m9 m9Var = this.a;
        if (m9Var.f().q()) {
            h5Var.run();
        } else {
            m9Var.f().p(h5Var);
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzej
    @BinderThread
    public final void zzq(long j, String str, String str2, String str3) {
        zzx(new o5(this, str2, str3, str, j));
    }

    @Override // com.google.android.gms.measurement.internal.zzej
    @BinderThread
    public final void zzr(final Bundle bundle, zzq zzqVar) {
        b(zzqVar);
        final String str = zzqVar.zza;
        com.google.android.gms.common.internal.g.i(str);
        zzx(new Runnable() { // from class: com.google.android.gms.measurement.internal.y4
            @Override // java.lang.Runnable
            public final void run() {
                this.a.zzw(str, bundle);
            }
        });
    }

    @Override // com.google.android.gms.measurement.internal.zzej
    @BinderThread
    public final void zzs(zzq zzqVar) {
        b(zzqVar);
        zzx(new g5(this, zzqVar));
    }

    @Override // com.google.android.gms.measurement.internal.zzej
    @BinderThread
    public final void zzt(zzlk zzlkVar, zzq zzqVar) {
        com.google.android.gms.common.internal.g.i(zzlkVar);
        b(zzqVar);
        zzx(new l5(this, zzlkVar, zzqVar));
    }

    @Override // com.google.android.gms.measurement.internal.zzej
    @BinderThread
    public final byte[] zzu(zzau zzauVar, String str) {
        com.google.android.gms.common.internal.g.e(str);
        com.google.android.gms.common.internal.g.i(zzauVar);
        c(str, true);
        m9 m9Var = this.a;
        p3 p3VarD = m9Var.d();
        x4 x4Var = m9Var.l;
        p3VarD.m.b(x4Var.m.d(zzauVar.zza), "Log and bundle. event");
        ((ei1.c) m9Var.a()).getClass();
        long jNanoTime = System.nanoTime() / 1000000;
        v4 v4VarF = m9Var.f();
        k5 k5Var = new k5(this, zzauVar, str);
        v4VarF.i();
        t4 t4Var = new t4(v4VarF, k5Var, true);
        if (Thread.currentThread() == v4VarF.c) {
            t4Var.run();
        } else {
            v4VarF.r(t4Var);
        }
        try {
            byte[] bArr = (byte[]) t4Var.get();
            if (bArr == null) {
                m9Var.d().f.b(p3.n(str), "Log and bundle returned null. appId");
                bArr = new byte[0];
            }
            ((ei1.c) m9Var.a()).getClass();
            m9Var.d().m.d("Log and bundle processed. event, size, time_ms", x4Var.m.d(zzauVar.zza), Integer.valueOf(bArr.length), Long.valueOf((System.nanoTime() / 1000000) - jNanoTime));
            return bArr;
        } catch (InterruptedException e) {
            e = e;
            p3 p3VarD2 = m9Var.d();
            p3VarD2.f.d("Failed to log and bundle. appId, event, error", p3.n(str), x4Var.m.d(zzauVar.zza), e);
            return null;
        } catch (ExecutionException e2) {
            e = e2;
            p3 p3VarD3 = m9Var.d();
            p3VarD3.f.d("Failed to log and bundle. appId, event, error", p3.n(str), x4Var.m.d(zzauVar.zza), e);
            return null;
        }
    }

    public final void zzv(zzau zzauVar, zzq zzqVar) {
        zzff zzffVar;
        m9 m9Var = this.a;
        q4 q4Var = m9Var.a;
        o9 o9Var = m9Var.g;
        m9.I(q4Var);
        String str = zzqVar.zza;
        if (TextUtils.isEmpty(str) || (zzffVar = (zzff) q4Var.h.get(str)) == null || zzffVar.zza() == 0) {
            a(zzauVar, zzqVar);
            return;
        }
        m9Var.d().n.b(zzqVar.zza, "EES config found for");
        q4 q4Var2 = m9Var.a;
        m9.I(q4Var2);
        String str2 = zzqVar.zza;
        zzc zzcVar = TextUtils.isEmpty(str2) ? null : (zzc) q4Var2.j.get(str2);
        if (zzcVar == null) {
            m9Var.d().n.b(zzqVar.zza, "EES not loaded for");
            a(zzauVar, zzqVar);
            return;
        }
        try {
            m9.I(o9Var);
            HashMap mapF = o9.F(zzauVar.zzb.zzc(), true);
            String strA = t0.a(zzauVar.zza, v5.c, v5.a);
            if (strA == null) {
                strA = zzauVar.zza;
            }
            if (zzcVar.zze(new zzaa(strA, zzauVar.zzd, mapF))) {
                if (zzcVar.zzg()) {
                    m9Var.d().n.b(zzauVar.zza, "EES edited event");
                    m9.I(o9Var);
                    a(o9.y(zzcVar.zza().zzb()), zzqVar);
                } else {
                    a(zzauVar, zzqVar);
                }
                if (zzcVar.zzf()) {
                    for (zzaa zzaaVar : zzcVar.zza().zzc()) {
                        m9Var.d().n.b(zzaaVar.zzd(), "EES logging created event");
                        m9.I(o9Var);
                        a(o9.y(zzaaVar), zzqVar);
                    }
                    return;
                }
                return;
            }
        } catch (zzd unused) {
            m9Var.d().f.c(zzqVar.zzb, zzauVar.zza, "EES error. appId, eventName");
        }
        m9Var.d().n.b(zzauVar.zza, "EES was not applied to event");
        a(zzauVar, zzqVar);
    }

    public final void zzw(String str, Bundle bundle) {
        zzas zzasVar;
        j jVar = this.a.c;
        m9.I(jVar);
        jVar.g();
        jVar.h();
        com.google.android.gms.common.internal.g.e(str);
        com.google.android.gms.common.internal.g.e("dep");
        TextUtils.isEmpty("");
        x4 x4Var = jVar.a;
        if (bundle == null || bundle.isEmpty()) {
            zzasVar = new zzas(new Bundle());
        } else {
            Bundle bundle2 = new Bundle(bundle);
            Iterator<String> it = bundle2.keySet().iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next == null) {
                    p3 p3Var = x4Var.i;
                    x4.k(p3Var);
                    p3Var.f.a("Param name can't be null");
                    it.remove();
                } else {
                    s9 s9Var = x4Var.l;
                    x4.i(s9Var);
                    Object objK = s9Var.k(bundle2.get(next), next);
                    if (objK == null) {
                        p3 p3Var2 = x4Var.i;
                        x4.k(p3Var2);
                        p3Var2.i.b(x4Var.m.e(next), "Param value can't be null");
                        it.remove();
                    } else {
                        s9 s9Var2 = x4Var.l;
                        x4.i(s9Var2);
                        s9Var2.x(next, bundle2, objK);
                    }
                }
            }
            zzasVar = new zzas(bundle2);
        }
        o9 o9Var = jVar.b.g;
        m9.I(o9Var);
        zzfs zzfsVarZze = zzft.zze();
        zzfsVarZze.zzl(0L);
        for (String str2 : zzasVar.zza.keySet()) {
            com.google.android.gms.internal.measurement.zzfw zzfwVarZze = zzfx.zze();
            zzfwVarZze.zzj(str2);
            Object objZzf = zzasVar.zzf(str2);
            com.google.android.gms.common.internal.g.i(objZzf);
            o9Var.G(zzfwVarZze, objZzf);
            zzfsVarZze.zze(zzfwVarZze);
        }
        byte[] bArrZzbx = ((zzft) zzfsVarZze.zzaD()).zzbx();
        p3 p3Var3 = x4Var.i;
        p3 p3Var4 = x4Var.i;
        x4.k(p3Var3);
        p3Var3.n.c(x4Var.m.d(str), Integer.valueOf(bArrZzbx.length), "Saving default event parameters, appId, data size");
        ContentValues contentValues = new ContentValues();
        contentValues.put(HiAnalyticsConstant.BI_KEY_APP_ID, str);
        contentValues.put("parameters", bArrZzbx);
        try {
            if (jVar.y().insertWithOnConflict("default_event_params", null, contentValues, 5) == -1) {
                x4.k(p3Var4);
                p3Var4.f.b(p3.n(str), "Failed to insert default event parameters (got -1). appId");
            }
        } catch (SQLiteException e) {
            x4.k(p3Var4);
            p3Var4.f.c(p3.n(str), e, "Error storing default event parameters. appId");
        }
    }

    @VisibleForTesting
    public final void zzx(Runnable runnable) {
        com.google.android.gms.common.internal.g.i(runnable);
        m9 m9Var = this.a;
        if (m9Var.f().q()) {
            runnable.run();
        } else {
            m9Var.f().o(runnable);
        }
    }
}
