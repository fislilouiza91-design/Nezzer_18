package com.google.android.gms.measurement.internal;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.internal.measurement.zzov;
import java.net.MalformedURLException;
import java.net.URL;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class d6 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d6(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Pair pair;
        NetworkInfo activeNetworkInfo;
        switch (this.a) {
            case 0:
                z6 z6Var = (z6) this.b;
                z6Var.g();
                x4 x4Var = z6Var.a;
                d4 d4Var = x4Var.h;
                x4.i(d4Var);
                boolean zB = d4Var.r.b();
                p3 p3Var = x4Var.i;
                if (!zB) {
                    d4 d4Var2 = x4Var.h;
                    x4.i(d4Var2);
                    long jA = d4Var2.s.a();
                    x4.i(d4Var2);
                    d4Var2.s.b(1 + jA);
                    boolean z = true;
                    if (jA < 5) {
                        v4 v4Var = x4Var.j;
                        x4.k(v4Var);
                        v4Var.g();
                        d7 d7Var = x4Var.r;
                        x4.k(d7Var);
                        x4.k(d7Var);
                        String strK = x4Var.o().k();
                        x4.i(d4Var2);
                        d4Var2.g();
                        zzov.zzc();
                        x4 x4Var2 = d4Var2.a;
                        URL url = null;
                        if (!x4Var2.g.o(null, g3.B0) || d4Var2.l().f(zzha.AD_STORAGE)) {
                            x4Var2.n.getClass();
                            long jElapsedRealtime = SystemClock.elapsedRealtime();
                            String str = d4Var2.g;
                            if (str == null || jElapsedRealtime >= d4Var2.i) {
                                d4Var2.i = x4Var2.g.l(strK, g3.b) + jElapsedRealtime;
                                try {
                                    xh1.a.C0142a c0142aA = xh1.a.a(x4Var2.a);
                                    d4Var2.g = "";
                                    String str2 = c0142aA.a;
                                    if (str2 != null) {
                                        d4Var2.g = str2;
                                    }
                                    d4Var2.h = c0142aA.b;
                                } catch (Exception e) {
                                    p3 p3Var2 = x4Var2.i;
                                    x4.k(p3Var2);
                                    p3Var2.m.b(e, "Unable to get advertising id");
                                    d4Var2.g = "";
                                }
                                pair = new Pair(d4Var2.g, Boolean.valueOf(d4Var2.h));
                            } else {
                                pair = new Pair(str, Boolean.valueOf(d4Var2.h));
                            }
                        } else {
                            pair = new Pair("", Boolean.FALSE);
                        }
                        Boolean boolN = x4Var.g.n("google_analytics_adid_collection_enabled");
                        if (boolN != null && !boolN.booleanValue()) {
                            z = false;
                        }
                        if (!z || ((Boolean) pair.second).booleanValue() || TextUtils.isEmpty((CharSequence) pair.first)) {
                            x4.k(p3Var);
                            p3Var.m.a("ADID unavailable to retrieve Deferred Deep Link. Skipping");
                        } else {
                            x4.k(d7Var);
                            d7Var.i();
                            x4 x4Var3 = d7Var.a;
                            ConnectivityManager connectivityManager = (ConnectivityManager) x4Var3.a.getSystemService("connectivity");
                            if (connectivityManager != null) {
                                try {
                                    activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                                } catch (SecurityException unused) {
                                    activeNetworkInfo = null;
                                }
                            } else {
                                activeNetworkInfo = null;
                            }
                            if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                                s9 s9Var = x4Var.l;
                                x4.i(s9Var);
                                x4Var.o().a.g.k();
                                String str3 = (String) pair.first;
                                long jA2 = d4Var2.s.a() - 1;
                                x4 x4Var4 = s9Var.a;
                                try {
                                    com.google.android.gms.common.internal.g.e(str3);
                                    com.google.android.gms.common.internal.g.e(strK);
                                    String strConcat = "https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version=" + ("v79000." + s9Var.h0()) + "&rdid=" + str3 + "&bundleid=" + strK + "&retry=" + jA2;
                                    if (strK.equals(x4Var4.g.h("debug.deferred.deeplink"))) {
                                        strConcat = strConcat.concat("&ddl_test=1");
                                    }
                                    url = new URL(strConcat);
                                } catch (IllegalArgumentException e2) {
                                    e = e2;
                                    p3 p3Var3 = x4Var4.i;
                                    x4.k(p3Var3);
                                    p3Var3.f.b(e.getMessage(), "Failed to create BOW URL for Deferred Deep Link. exception");
                                } catch (MalformedURLException e3) {
                                    e = e3;
                                    p3 p3Var4 = x4Var4.i;
                                    x4.k(p3Var4);
                                    p3Var4.f.b(e.getMessage(), "Failed to create BOW URL for Deferred Deep Link. exception");
                                }
                                if (url != null) {
                                    x4.k(d7Var);
                                    zq1.b bVar = new zq1.b();
                                    bVar.a = x4Var;
                                    d7Var.g();
                                    d7Var.i();
                                    v4 v4Var2 = x4Var3.j;
                                    x4.k(v4Var2);
                                    v4Var2.n(new c7(d7Var, strK, url, bVar));
                                }
                            } else {
                                x4.k(p3Var);
                                p3Var.i.a("Network is not available for Deferred Deep Link request. Skipping");
                            }
                        }
                    } else {
                        x4.k(p3Var);
                        p3Var.i.a("Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.");
                        x4.i(d4Var2);
                        d4Var2.r.a(true);
                    }
                } else {
                    x4.k(p3Var);
                    p3Var.m.a("Deferred Deep Link already retrieved. Not fetching again.");
                }
                break;
            default:
                try {
                    ((wj1.a) this.b).a.b();
                } catch (Exception unused2) {
                    return;
                }
                break;
        }
    }
}
