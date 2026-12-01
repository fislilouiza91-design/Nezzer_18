package com.google.android.gms.measurement.internal;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.GuardedBy;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.facebook.AuthenticationTokenClaims;
import com.google.android.gms.internal.measurement.zzos;
import com.google.android.gms.internal.measurement.zzph;
import com.google.android.gms.internal.measurement.zzqu;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class z6 extends v3 {

    @VisibleForTesting
    public y6 c;
    public x5 d;
    public final CopyOnWriteArraySet e;
    public boolean f;
    public final AtomicReference g;
    public final Object h;

    @GuardedBy("consentLock")
    public u5 i;
    public final AtomicLong j;
    public long k;
    public final y9 l;

    @VisibleForTesting
    public boolean m;
    public final p6 n;

    public z6(x4 x4Var) {
        super(x4Var);
        this.e = new CopyOnWriteArraySet();
        this.h = new Object();
        this.m = true;
        this.n = new p6(this);
        this.g = new AtomicReference();
        this.i = u5.c;
        this.k = -1L;
        this.j = new AtomicLong(0L);
        this.l = new y9(x4Var);
    }

    public static /* bridge */ /* synthetic */ void A(z6 z6Var, u5 u5Var, u5 u5Var2) {
        boolean z;
        zzha[] zzhaVarArr = {zzha.ANALYTICS_STORAGE, zzha.AD_STORAGE};
        int i = 0;
        while (true) {
            if (i >= 2) {
                z = false;
                break;
            }
            zzha zzhaVar = zzhaVarArr[i];
            if (!u5Var2.f(zzhaVar) && u5Var.f(zzhaVar)) {
                z = true;
                break;
            }
            i++;
        }
        boolean zG = u5Var.g(u5Var2, zzha.ANALYTICS_STORAGE, zzha.AD_STORAGE);
        if (z || zG) {
            z6Var.a.o().m();
        }
    }

    public static void B(z6 z6Var, u5 u5Var, long j, boolean z, boolean z2) {
        z6Var.g();
        z6Var.h();
        x4 x4Var = z6Var.a;
        d4 d4Var = x4Var.h;
        x4.i(d4Var);
        u5 u5VarL = d4Var.l();
        long j2 = z6Var.k;
        int i = u5Var.b;
        p3 p3Var = x4Var.i;
        if (j <= j2 && u5VarL.b <= i) {
            x4.k(p3Var);
            p3Var.l.b(u5Var, "Dropped out-of-date consent setting, proposed settings");
            return;
        }
        d4 d4Var2 = x4Var.h;
        x4.i(d4Var2);
        d4Var2.g();
        if (!d4Var2.o(i)) {
            x4.k(p3Var);
            p3Var.l.b(Integer.valueOf(i), "Lower precedence consent source ignored, proposed source");
            return;
        }
        SharedPreferences.Editor editorEdit = d4Var2.k().edit();
        editorEdit.putString("consent_settings", u5Var.e());
        editorEdit.putInt("consent_source", i);
        editorEdit.apply();
        z6Var.k = j;
        g8 g8VarS = x4Var.s();
        g8VarS.g();
        g8VarS.h();
        if (z) {
            x4 x4Var2 = g8VarS.a;
            x4Var2.getClass();
            x4Var2.p().l();
        }
        if (g8VarS.n()) {
            g8VarS.s(new com.alibaba.analytics.i(g8VarS, g8VarS.p(false)));
        }
        if (z2) {
            x4Var.s().w(new AtomicReference());
        }
    }

    @WorkerThread
    public final void C() {
        g();
        h();
        x4 x4Var = this.a;
        if (x4Var.h()) {
            f3 f3Var = g3.Z;
            f fVar = x4Var.g;
            if (fVar.o(null, f3Var)) {
                fVar.a.getClass();
                Boolean boolN = fVar.n("google_analytics_deferred_deep_link_enabled");
                if (boolN != null && boolN.booleanValue()) {
                    p3 p3Var = x4Var.i;
                    x4.k(p3Var);
                    p3Var.m.a("Deferred Deep Link feature enabled.");
                    v4 v4Var = x4Var.j;
                    x4.k(v4Var);
                    v4Var.o(new d6(this, 0));
                }
            }
            g8 g8VarS = x4Var.s();
            g8VarS.g();
            g8VarS.h();
            zzq zzqVarP = g8VarS.p(true);
            g8VarS.a.p().n(3, new byte[0]);
            g8VarS.s(new com.aidc.netdetect.b(g8VarS, zzqVarP, 1));
            this.m = false;
            d4 d4Var = x4Var.h;
            x4.i(d4Var);
            d4Var.g();
            String string = d4Var.k().getString("previous_os_version", null);
            d4Var.a.n().i();
            String str = Build.VERSION.RELEASE;
            if (!TextUtils.isEmpty(str) && !str.equals(string)) {
                SharedPreferences.Editor editorEdit = d4Var.k().edit();
                editorEdit.putString("previous_os_version", str);
                editorEdit.apply();
            }
            if (TextUtils.isEmpty(string)) {
                return;
            }
            x4Var.n().i();
            if (string.equals(str)) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("_po", string);
            n(bundle, "auto", "_ou");
        }
    }

    @Override // com.google.android.gms.measurement.internal.v3
    public final boolean j() {
        return false;
    }

    public final void k(Bundle bundle, String str, String str2) {
        x4 x4Var = this.a;
        x4Var.n.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.google.android.gms.common.internal.g.e(str);
        Bundle bundle2 = new Bundle();
        bundle2.putString(AuthenticationTokenClaims.JSON_KEY_NAME, str);
        bundle2.putLong("creation_timestamp", jCurrentTimeMillis);
        if (str2 != null) {
            bundle2.putString("expired_event_name", str2);
            bundle2.putBundle("expired_event_params", bundle);
        }
        v4 v4Var = x4Var.j;
        x4.k(v4Var);
        v4Var.o(new k6(this, bundle2));
    }

    public final void l() {
        x4 x4Var = this.a;
        if (!(x4Var.a.getApplicationContext() instanceof Application) || this.c == null) {
            return;
        }
        ((Application) x4Var.a.getApplicationContext()).unregisterActivityLifecycleCallbacks(this.c);
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x00ea, code lost:
    
        if (r6 > 100) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x011c, code lost:
    
        if (r7 > 100) goto L71;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m(java.lang.String r13, java.lang.String r14, android.os.Bundle r15, boolean r16, boolean r17, long r18) {
        /*
            Method dump skipped, instruction units count: 473
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.z6.m(java.lang.String, java.lang.String, android.os.Bundle, boolean, boolean, long):void");
    }

    @WorkerThread
    public final void n(Bundle bundle, String str, String str2) {
        g();
        this.a.n.getClass();
        o(str, str2, bundle, System.currentTimeMillis());
    }

    @WorkerThread
    public final void o(String str, String str2, Bundle bundle, long j) {
        g();
        p(str, str2, j, bundle, true, this.d == null || s9.R(str2), true);
    }

    @WorkerThread
    public final void p(String str, String str2, long j, Bundle bundle, boolean z, boolean z2, boolean z3) {
        ei1.c cVar;
        boolean z4;
        long j2;
        boolean zB;
        z6 z6Var;
        String str3;
        long j3;
        long j4;
        s9 s9Var;
        boolean zN;
        Bundle[] bundleArr;
        String str4 = str;
        com.google.android.gms.common.internal.g.e(str4);
        com.google.android.gms.common.internal.g.i(bundle);
        g();
        h();
        x4 x4Var = this.a;
        boolean zG = x4Var.g();
        p3 p3Var = x4Var.i;
        if (!zG) {
            x4.k(p3Var);
            p3Var.m.a("Event not sent since app measurement is disabled");
            return;
        }
        List list = x4Var.o().i;
        if (list != null && !list.contains(str2)) {
            x4.k(p3Var);
            p3Var.m.c(str2, str4, "Dropping non-safelisted event. event name, origin");
            return;
        }
        if (!this.f) {
            this.f = true;
            try {
                boolean z5 = x4Var.e;
                Context context = x4Var.a;
                try {
                    (!z5 ? Class.forName("com.google.android.gms.tagmanager.TagManagerService", true, context.getClassLoader()) : Class.forName("com.google.android.gms.tagmanager.TagManagerService")).getDeclaredMethod("initialize", Context.class).invoke(null, context);
                } catch (Exception e) {
                    x4.k(p3Var);
                    p3Var.i.b(e, "Failed to invoke Tag Manager's initialize() method");
                }
            } catch (ClassNotFoundException unused) {
                x4.k(p3Var);
                p3Var.l.a("Tag Manager is not found and thus will not be used");
            }
        }
        boolean zEquals = Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN.equals(str2);
        ei1.c cVar2 = x4Var.n;
        if (zEquals && bundle.containsKey("gclid")) {
            String string = bundle.getString("gclid");
            cVar2.getClass();
            cVar = cVar2;
            w("auto", System.currentTimeMillis(), string, "_lgclid");
        } else {
            cVar = cVar2;
        }
        d4 d4Var = x4Var.h;
        s9 s9Var2 = x4Var.l;
        if (z && !s9.h[0].equals(str2)) {
            x4.i(s9Var2);
            x4.i(d4Var);
            s9Var2.t(bundle, d4Var.w.a());
        }
        k3 k3Var = x4Var.m;
        p6 p6Var = this.n;
        if (!z3 && !"_iap".equals(str2)) {
            x4.i(s9Var2);
            int i = 2;
            if (s9Var2.M("event", str2)) {
                if (s9Var2.J("event", v5.a, v5.b, str2)) {
                    s9Var2.a.getClass();
                    if (s9Var2.H(40, "event", str2)) {
                        i = 0;
                    }
                } else {
                    i = 13;
                }
            }
            if (i != 0) {
                x4.k(p3Var);
                p3Var.h.b(k3Var.d(str2), "Invalid public event name. Event will not be logged (FE)");
                x4.i(s9Var2);
                String strM = s9.m(40, str2, true);
                int length = str2 != null ? str2.length() : 0;
                x4.i(s9Var2);
                s9.w(p6Var, null, i, "_ev", strM, length);
                return;
            }
        }
        l7 l7Var = x4Var.o;
        x4.j(l7Var);
        f7 f7VarM = l7Var.m(false);
        if (f7VarM != null && !bundle.containsKey("_sc")) {
            f7VarM.d = true;
        }
        s9.s(f7VarM, bundle, z && !z3);
        boolean zEquals2 = "am".equals(str4);
        boolean zR = s9.R(str2);
        if (!z || this.d == null || zR) {
            z4 = zEquals2;
        } else {
            if (!zEquals2) {
                x4.k(p3Var);
                p3Var.m.c(k3Var.d(str2), k3Var.b(bundle), "Passing event to registered event handler (FE)");
                com.google.android.gms.common.internal.g.i(this.d);
                ((v9) this.d).a(str4, str2, bundle, j);
                return;
            }
            z4 = true;
        }
        if (x4Var.h()) {
            x4.i(s9Var2);
            int iD0 = s9Var2.d0(str2);
            if (iD0 != 0) {
                x4.k(p3Var);
                p3Var.h.b(k3Var.d(str2), "Invalid event name. Event will not be logged (FE)");
                x4.i(s9Var2);
                String strM2 = s9.m(40, str2, true);
                int length2 = str2 != null ? str2.length() : 0;
                x4.i(s9Var2);
                s9.w(p6Var, null, iD0, "_ev", strM2, length2);
                return;
            }
            List listUnmodifiableList = Collections.unmodifiableList(Arrays.asList("_o", "_sn", "_sc", "_si"));
            x4.i(s9Var2);
            Bundle bundleM0 = s9Var2.m0(str2, bundle, listUnmodifiableList, z3);
            com.google.android.gms.common.internal.g.i(bundleM0);
            x4.j(l7Var);
            f7 f7VarM2 = l7Var.m(false);
            x8 x8Var = x4Var.k;
            boolean z6 = z4;
            if (f7VarM2 == null || !"_ae".equals(str2)) {
                j2 = 0;
            } else {
                x4.j(x8Var);
                v8 v8Var = x8Var.f;
                v8Var.d.a.n.getClass();
                j2 = 0;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long j5 = jElapsedRealtime - v8Var.b;
                v8Var.b = jElapsedRealtime;
                if (j5 > 0) {
                    x4.i(s9Var2);
                    s9Var2.q(bundleM0, j5);
                }
            }
            zzos.zzc();
            f3 f3Var = g3.e0;
            f fVar = x4Var.g;
            if (fVar.o(null, f3Var)) {
                if (!"auto".equals(str4) && "_ssr".equals(str2)) {
                    x4.i(s9Var2);
                    String string2 = bundleM0.getString("_ffr");
                    int i2 = ei1.k.a;
                    if (string2 == null || string2.trim().isEmpty()) {
                        string2 = null;
                    } else if (string2 != null) {
                        string2 = string2.trim();
                    }
                    x4 x4Var2 = s9Var2.a;
                    d4 d4Var2 = x4Var2.h;
                    x4.i(d4Var2);
                    String strA = d4Var2.t.a();
                    if (string2 == strA || (string2 != null && string2.equals(strA))) {
                        p3 p3Var2 = x4Var2.i;
                        x4.k(p3Var2);
                        p3Var2.m.a("Not logging duplicate session_start_with_rollout event");
                        return;
                    } else {
                        d4 d4Var3 = x4Var2.h;
                        x4.i(d4Var3);
                        d4Var3.t.b(string2);
                    }
                } else if ("_ae".equals(str2)) {
                    x4.i(s9Var2);
                    d4 d4Var4 = s9Var2.a.h;
                    x4.i(d4Var4);
                    String strA2 = d4Var4.t.a();
                    if (!TextUtils.isEmpty(strA2)) {
                        bundleM0.putString("_ffr", strA2);
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(bundleM0);
            if (fVar.o(null, g3.z0)) {
                x4.j(x8Var);
                x8Var.g();
                zB = x8Var.d;
            } else {
                x4.i(d4Var);
                zB = d4Var.q.b();
            }
            x4.i(d4Var);
            if (d4Var.n.a() > j2) {
                x4.i(d4Var);
                if (d4Var.n(j) && zB) {
                    x4.k(p3Var);
                    p3Var.n.a("Current session is expired, remove the session number, ID, and engagement time");
                    cVar.getClass();
                    str3 = "_ae";
                    j4 = j;
                    w("auto", System.currentTimeMillis(), null, "_sid");
                    cVar.getClass();
                    w("auto", System.currentTimeMillis(), null, "_sno");
                    cVar.getClass();
                    w("auto", System.currentTimeMillis(), null, "_se");
                    z6Var = this;
                    x4.i(d4Var);
                    j3 = j2;
                    d4Var.o.b(j3);
                } else {
                    z6Var = this;
                    str3 = "_ae";
                    j3 = j2;
                    j4 = j;
                }
            } else {
                z6Var = this;
                str3 = "_ae";
                j3 = j2;
                j4 = j;
            }
            if (bundleM0.getLong(FirebaseAnalytics.Param.EXTEND_SESSION, j3) == 1) {
                x4.k(p3Var);
                p3Var.n.a("EXTEND_SESSION param attached: initiate a new session or extend the current active session");
                x4.j(x8Var);
                x8Var.e.b(j4, true);
            }
            ArrayList arrayList2 = new ArrayList(bundleM0.keySet());
            Collections.sort(arrayList2);
            int size = arrayList2.size();
            for (int i3 = 0; i3 < size; i3++) {
                String str5 = (String) arrayList2.get(i3);
                if (str5 != null) {
                    x4.i(s9Var2);
                    Object obj = bundleM0.get(str5);
                    if (obj instanceof Bundle) {
                        bundleArr = new Bundle[]{(Bundle) obj};
                    } else if (obj instanceof Parcelable[]) {
                        Parcelable[] parcelableArr = (Parcelable[]) obj;
                        bundleArr = (Bundle[]) Arrays.copyOf(parcelableArr, parcelableArr.length, Bundle[].class);
                    } else if (obj instanceof ArrayList) {
                        ArrayList arrayList3 = (ArrayList) obj;
                        bundleArr = (Bundle[]) arrayList3.toArray(new Bundle[arrayList3.size()]);
                    } else {
                        bundleArr = null;
                    }
                    if (bundleArr != null) {
                        bundleM0.putParcelableArray(str5, bundleArr);
                    }
                }
            }
            int i4 = 0;
            while (i4 < arrayList.size()) {
                Bundle bundleL0 = (Bundle) arrayList.get(i4);
                String str6 = i4 != 0 ? "_ep" : str2;
                bundleL0.putString("_o", str4);
                if (z2) {
                    x4.i(s9Var2);
                    s9Var = s9Var2;
                    bundleL0 = s9Var.l0(bundleL0);
                } else {
                    s9Var = s9Var2;
                }
                String str7 = str4;
                Bundle bundle2 = bundleL0;
                zzau zzauVar = new zzau(str6, new zzas(bundleL0), str7, j4);
                g8 g8VarS = x4Var.s();
                g8VarS.getClass();
                g8VarS.g();
                g8VarS.h();
                x4 x4Var3 = g8VarS.a;
                x4Var3.getClass();
                j3 j3VarP = x4Var3.p();
                j3VarP.getClass();
                Parcel parcelObtain = Parcel.obtain();
                s.a(zzauVar, parcelObtain, 0);
                byte[] bArrMarshall = parcelObtain.marshall();
                parcelObtain.recycle();
                if (bArrMarshall.length > 131072) {
                    p3 p3Var3 = j3VarP.a.i;
                    x4.k(p3Var3);
                    p3Var3.g.a("Event is too long for local database. Sending event directly to service");
                    zN = false;
                } else {
                    zN = j3VarP.n(0, bArrMarshall);
                }
                g8VarS.s(new v7(g8VarS, g8VarS.p(true), zN, zzauVar));
                if (!z6) {
                    Iterator it = z6Var.e.iterator();
                    while (it.hasNext()) {
                        ((y5) it.next()).onEvent(str, str2, new Bundle(bundle2), j);
                    }
                }
                i4++;
                str4 = str;
                j4 = j;
                s9Var2 = s9Var;
            }
            x4.j(l7Var);
            if (l7Var.m(false) == null || !str3.equals(str2)) {
                return;
            }
            x4.j(x8Var);
            cVar.getClass();
            x8Var.f.a(SystemClock.elapsedRealtime(), true, true);
        }
    }

    public final void q(long j, boolean z) {
        g();
        h();
        x4 x4Var = this.a;
        p3 p3Var = x4Var.i;
        x4.k(p3Var);
        p3Var.m.a("Resetting analytics data (FE)");
        x8 x8Var = x4Var.k;
        x4.j(x8Var);
        x8Var.g();
        v8 v8Var = x8Var.f;
        v8Var.c.a();
        v8Var.a = 0L;
        v8Var.b = 0L;
        zzqu.zzc();
        f3 f3Var = g3.k0;
        f fVar = x4Var.g;
        if (fVar.o(null, f3Var)) {
            x4Var.o().m();
        }
        boolean zG = x4Var.g();
        d4 d4Var = x4Var.h;
        x4.i(d4Var);
        d4Var.e.b(j);
        x4 x4Var2 = d4Var.a;
        d4 d4Var2 = x4Var2.h;
        x4.i(d4Var2);
        if (!TextUtils.isEmpty(d4Var2.t.a())) {
            d4Var.t.b(null);
        }
        zzph.zzc();
        f3 f3Var2 = g3.f0;
        f fVar2 = x4Var2.g;
        if (fVar2.o(null, f3Var2)) {
            d4Var.n.b(0L);
        }
        d4Var.o.b(0L);
        if (!fVar2.q()) {
            d4Var.m(!zG);
        }
        d4Var.u.b(null);
        d4Var.v.b(0L);
        d4Var.w.b(null);
        if (z) {
            g8 g8VarS = x4Var.s();
            g8VarS.g();
            g8VarS.h();
            zzq zzqVarP = g8VarS.p(false);
            x4 x4Var3 = g8VarS.a;
            x4Var3.getClass();
            x4Var3.p().l();
            g8VarS.s(new p7(g8VarS, zzqVarP));
        }
        zzph.zzc();
        if (fVar.o(null, f3Var2)) {
            x4.j(x8Var);
            x8Var.e.a();
        }
        this.m = !zG;
    }

    public final void r(Bundle bundle, long j) {
        Bundle bundle2 = new Bundle(bundle);
        boolean zIsEmpty = TextUtils.isEmpty(bundle2.getString(HiAnalyticsConstant.BI_KEY_APP_ID));
        x4 x4Var = this.a;
        if (!zIsEmpty) {
            p3 p3Var = x4Var.i;
            x4.k(p3Var);
            p3Var.i.a("Package name should be null when calling setConditionalUserProperty");
        }
        bundle2.remove(HiAnalyticsConstant.BI_KEY_APP_ID);
        s5.a(bundle2, HiAnalyticsConstant.BI_KEY_APP_ID, String.class, null);
        s5.a(bundle2, FirebaseAnalytics.Param.ORIGIN, String.class, null);
        s5.a(bundle2, AuthenticationTokenClaims.JSON_KEY_NAME, String.class, null);
        s5.a(bundle2, "value", Object.class, null);
        s5.a(bundle2, "trigger_event_name", String.class, null);
        s5.a(bundle2, "trigger_timeout", Long.class, 0L);
        s5.a(bundle2, "timed_out_event_name", String.class, null);
        s5.a(bundle2, "timed_out_event_params", Bundle.class, null);
        s5.a(bundle2, "triggered_event_name", String.class, null);
        s5.a(bundle2, "triggered_event_params", Bundle.class, null);
        s5.a(bundle2, "time_to_live", Long.class, 0L);
        s5.a(bundle2, "expired_event_name", String.class, null);
        s5.a(bundle2, "expired_event_params", Bundle.class, null);
        com.google.android.gms.common.internal.g.e(bundle2.getString(AuthenticationTokenClaims.JSON_KEY_NAME));
        com.google.android.gms.common.internal.g.e(bundle2.getString(FirebaseAnalytics.Param.ORIGIN));
        com.google.android.gms.common.internal.g.i(bundle2.get("value"));
        bundle2.putLong("creation_timestamp", j);
        String string = bundle2.getString(AuthenticationTokenClaims.JSON_KEY_NAME);
        Object obj = bundle2.get("value");
        s9 s9Var = x4Var.l;
        x4.i(s9Var);
        int iG0 = s9Var.g0(string);
        k3 k3Var = x4Var.m;
        p3 p3Var2 = x4Var.i;
        if (iG0 != 0) {
            x4.k(p3Var2);
            p3Var2.f.b(k3Var.f(string), "Invalid conditional user property name");
            return;
        }
        s9 s9Var2 = x4Var.l;
        x4.i(s9Var2);
        if (s9Var2.c0(obj, string) != 0) {
            x4.k(p3Var2);
            p3Var2.f.c(k3Var.f(string), obj, "Invalid conditional user property value");
            return;
        }
        x4.i(s9Var2);
        Object objL = s9Var2.l(obj, string);
        if (objL == null) {
            x4.k(p3Var2);
            p3Var2.f.c(k3Var.f(string), obj, "Unable to normalize conditional user property value");
            return;
        }
        s5.b(bundle2, objL);
        long j2 = bundle2.getLong("trigger_timeout");
        if (!TextUtils.isEmpty(bundle2.getString("trigger_event_name")) && (j2 > 15552000000L || j2 < 1)) {
            x4.k(p3Var2);
            p3Var2.f.c(k3Var.f(string), Long.valueOf(j2), "Invalid conditional user property timeout");
            return;
        }
        long j3 = bundle2.getLong("time_to_live");
        if (j3 <= 15552000000L && j3 >= 1) {
            v4 v4Var = x4Var.j;
            x4.k(v4Var);
            v4Var.o(new j6(this, bundle2, 0));
        } else {
            x4.k(p3Var2);
            p3Var2.f.c(k3Var.f(string), Long.valueOf(j3), "Invalid conditional user property time to live");
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:48:0x00d1
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1478)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    public final void s(com.google.android.gms.measurement.internal.u5 r13, long r14) {
        /*
            Method dump skipped, instruction units count: 211
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.z6.s(com.google.android.gms.measurement.internal.u5, long):void");
    }

    public final void t(Bundle bundle, int i, long j) {
        Object obj;
        String string;
        h();
        u5 u5Var = u5.c;
        zzha[] zzhaVarArrValues = zzha.values();
        int length = zzhaVarArrValues.length;
        int i2 = 0;
        while (true) {
            obj = null;
            if (i2 >= length) {
                break;
            }
            zzha zzhaVar = zzhaVarArrValues[i2];
            if (bundle.containsKey(zzhaVar.zzd) && (string = bundle.getString(zzhaVar.zzd)) != null) {
                if (string.equals("granted")) {
                    obj = Boolean.TRUE;
                } else if (string.equals("denied")) {
                    obj = Boolean.FALSE;
                }
                if (obj == null) {
                    obj = string;
                    break;
                }
            }
            i2++;
        }
        if (obj != null) {
            x4 x4Var = this.a;
            p3 p3Var = x4Var.i;
            x4.k(p3Var);
            p3Var.k.b(obj, "Ignoring invalid consent setting");
            p3 p3Var2 = x4Var.i;
            x4.k(p3Var2);
            p3Var2.k.a("Valid consent values are 'granted', 'denied'");
        }
        s(u5.a(i, bundle), j);
    }

    @WorkerThread
    public final void u(u5 u5Var) {
        g();
        boolean z = (u5Var.f(zzha.ANALYTICS_STORAGE) && u5Var.f(zzha.AD_STORAGE)) || this.a.s().n();
        x4 x4Var = this.a;
        v4 v4Var = x4Var.j;
        x4.k(v4Var);
        v4Var.g();
        if (z != x4Var.D) {
            x4 x4Var2 = this.a;
            v4 v4Var2 = x4Var2.j;
            x4.k(v4Var2);
            v4Var2.g();
            x4Var2.D = z;
            d4 d4Var = this.a.h;
            x4.i(d4Var);
            d4Var.g();
            Boolean boolValueOf = d4Var.k().contains("measurement_enabled_from_api") ? Boolean.valueOf(d4Var.k().getBoolean("measurement_enabled_from_api", true)) : null;
            if (!z || boolValueOf == null || boolValueOf.booleanValue()) {
                x(Boolean.valueOf(z), false);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0020  */
    public final void v(String str, String str2, Object obj, boolean z, long j) {
        int iG0;
        int length;
        x4 x4Var = this.a;
        if (z) {
            s9 s9Var = x4Var.l;
            x4.i(s9Var);
            iG0 = s9Var.g0(str2);
        } else {
            s9 s9Var2 = x4Var.l;
            x4.i(s9Var2);
            if (!s9Var2.M("user property", str2)) {
                iG0 = 6;
            } else if (s9Var2.J("user property", d.b, null, str2)) {
                s9Var2.a.getClass();
                if (s9Var2.H(24, "user property", str2)) {
                    iG0 = 0;
                } else {
                    iG0 = 6;
                }
            } else {
                iG0 = 15;
            }
        }
        p6 p6Var = this.n;
        if (iG0 != 0) {
            x4.i(x4Var.l);
            String strM = s9.m(24, str2, true);
            length = str2 != null ? str2.length() : 0;
            x4.i(x4Var.l);
            s9.w(p6Var, null, iG0, "_ev", strM, length);
            return;
        }
        String str3 = str == null ? "app" : str;
        if (obj == null) {
            String str4 = str3;
            v4 v4Var = x4Var.j;
            x4.k(v4Var);
            v4Var.o(new h6(this, str4, str2, (Object) null, j));
            return;
        }
        s9 s9Var3 = x4Var.l;
        x4.i(s9Var3);
        int iC0 = s9Var3.c0(obj, str2);
        s9 s9Var4 = x4Var.l;
        if (iC0 != 0) {
            x4.i(s9Var4);
            String strM2 = s9.m(24, str2, true);
            length = ((obj instanceof String) || (obj instanceof CharSequence)) ? obj.toString().length() : 0;
            x4.i(s9Var4);
            s9.w(p6Var, null, iC0, "_ev", strM2, length);
            return;
        }
        x4.i(s9Var4);
        Object objL = s9Var4.l(obj, str2);
        if (objL != null) {
            v4 v4Var2 = x4Var.j;
            x4.k(v4Var2);
            v4Var2.o(new h6(this, str3, str2, objL, j));
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0052 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0054  */
    /* JADX WARN: Code duplicated, block: B:19:0x0062  */
    @WorkerThread
    public final void w(String str, long j, Object obj, String str2) {
        Object obj2;
        String str3;
        boolean zN;
        com.google.android.gms.common.internal.g.e(str);
        com.google.android.gms.common.internal.g.e(str2);
        g();
        h();
        boolean zEquals = FirebaseAnalytics.UserProperty.ALLOW_AD_PERSONALIZATION_SIGNALS.equals(str2);
        x4 x4Var = this.a;
        if (zEquals) {
            if (obj instanceof String) {
                String str4 = (String) obj;
                if (!TextUtils.isEmpty(str4)) {
                    long j2 = true != "false".equals(str4.toLowerCase(Locale.ENGLISH)) ? 0L : 1L;
                    obj = Long.valueOf(j2);
                    d4 d4Var = x4Var.h;
                    x4.i(d4Var);
                    d4Var.l.b(j2 == 1 ? "true" : "false");
                } else if (obj == null) {
                    d4 d4Var2 = x4Var.h;
                    x4.i(d4Var2);
                    d4Var2.l.b("unset");
                } else {
                    obj2 = obj;
                    str3 = str2;
                }
            } else if (obj == null) {
                d4 d4Var3 = x4Var.h;
                x4.i(d4Var3);
                d4Var3.l.b("unset");
            } else {
                obj2 = obj;
                str3 = str2;
            }
            obj2 = obj;
            str3 = "_npa";
        } else {
            obj2 = obj;
            str3 = str2;
        }
        if (!x4Var.g()) {
            p3 p3Var = x4Var.i;
            x4.k(p3Var);
            p3Var.n.a("User property not set since app measurement is disabled");
            return;
        }
        if (x4Var.h()) {
            zzlk zzlkVar = new zzlk(str3, j, obj2, str);
            g8 g8VarS = x4Var.s();
            g8VarS.g();
            g8VarS.h();
            x4 x4Var2 = g8VarS.a;
            x4Var2.getClass();
            j3 j3VarP = x4Var2.p();
            j3VarP.getClass();
            Parcel parcelObtain = Parcel.obtain();
            p9.a(zzlkVar, parcelObtain);
            byte[] bArrMarshall = parcelObtain.marshall();
            parcelObtain.recycle();
            if (bArrMarshall.length > 131072) {
                p3 p3Var2 = j3VarP.a.i;
                x4.k(p3Var2);
                p3Var2.g.a("User property too long for local database. Sending directly to service");
                zN = false;
            } else {
                zN = j3VarP.n(1, bArrMarshall);
            }
            g8VarS.s(new o7(g8VarS, g8VarS.p(true), zN, zzlkVar));
        }
    }

    @WorkerThread
    public final void x(Boolean bool, boolean z) {
        g();
        h();
        x4 x4Var = this.a;
        p3 p3Var = x4Var.i;
        x4.k(p3Var);
        p3Var.m.b(bool, "Setting app measurement enabled (FE)");
        d4 d4Var = x4Var.h;
        x4.i(d4Var);
        d4Var.g();
        SharedPreferences.Editor editorEdit = d4Var.k().edit();
        if (bool != null) {
            editorEdit.putBoolean("measurement_enabled", bool.booleanValue());
        } else {
            editorEdit.remove("measurement_enabled");
        }
        editorEdit.apply();
        if (z) {
            d4 d4Var2 = x4Var.h;
            x4.i(d4Var2);
            d4Var2.g();
            SharedPreferences.Editor editorEdit2 = d4Var2.k().edit();
            if (bool != null) {
                editorEdit2.putBoolean("measurement_enabled_from_api", bool.booleanValue());
            } else {
                editorEdit2.remove("measurement_enabled_from_api");
            }
            editorEdit2.apply();
        }
        v4 v4Var = x4Var.j;
        x4.k(v4Var);
        v4Var.g();
        if (x4Var.D || !(bool == null || bool.booleanValue())) {
            y();
        }
    }

    @WorkerThread
    public final void y() {
        g();
        x4 x4Var = this.a;
        d4 d4Var = x4Var.h;
        x4.i(d4Var);
        String strA = d4Var.l.a();
        if (strA != null) {
            boolean zEquals = "unset".equals(strA);
            ei1.c cVar = x4Var.n;
            if (zEquals) {
                cVar.getClass();
                w("app", System.currentTimeMillis(), null, "_npa");
            } else {
                Long lValueOf = Long.valueOf(true != "true".equals(strA) ? 0L : 1L);
                cVar.getClass();
                w("app", System.currentTimeMillis(), lValueOf, "_npa");
            }
        }
        boolean zG = x4Var.g();
        p3 p3Var = x4Var.i;
        if (!zG || !this.m) {
            x4.k(p3Var);
            p3Var.m.a("Updating Scion state (FE)");
            g8 g8VarS = x4Var.s();
            g8VarS.g();
            g8VarS.h();
            g8VarS.s(new com.aidc.netdetect.j(g8VarS, g8VarS.p(true), 1));
            return;
        }
        x4.k(p3Var);
        p3Var.m.a("Recording app launch after enabling measurement for the first time (FE)");
        C();
        zzph.zzc();
        if (x4Var.g.o(null, g3.f0)) {
            x8 x8Var = x4Var.k;
            x4.j(x8Var);
            x8Var.e.a();
        }
        v4 v4Var = x4Var.j;
        x4.k(v4Var);
        v4Var.o(new e6(this));
    }

    public final String z() {
        return (String) this.g.get();
    }
}
