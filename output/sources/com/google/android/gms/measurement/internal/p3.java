package com.google.android.gms.measurement.internal;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.internal.measurement.zzpe;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class p3 extends q5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public char f44401c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f44402d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @GuardedBy("this")
    public String f44403e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final n3 f44404f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final n3 f44405g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final n3 f44406h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final n3 f44407i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final n3 f44408j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final n3 f44409k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final n3 f44410l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final n3 f44411m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final n3 f44412n;

    public p3(x4 x4Var) {
        super(x4Var);
        this.f44401c = (char) 0;
        this.f44402d = -1L;
        this.f44404f = new n3(this, 6, false, false);
        this.f44405g = new n3(this, 6, true, false);
        this.f44406h = new n3(this, 6, false, true);
        this.f44407i = new n3(this, 5, false, false);
        this.f44408j = new n3(this, 5, true, false);
        this.f44409k = new n3(this, 5, false, true);
        this.f44410l = new n3(this, 4, false, false);
        this.f44411m = new n3(this, 3, false, false);
        this.f44412n = new n3(this, 2, false, false);
    }

    public static o3 n(String str) {
        if (str == null) {
            return null;
        }
        return new o3(str);
    }

    public static String o(boolean z12, String str, Object obj, Object obj2, Object obj3) {
        String strP = p(obj, z12);
        String strP2 = p(obj2, z12);
        String strP3 = p(obj3, z12);
        StringBuilder sb2 = new StringBuilder();
        String str2 = "";
        if (str == null) {
            str = "";
        }
        if (!TextUtils.isEmpty(str)) {
            sb2.append(str);
            str2 = ": ";
        }
        boolean zIsEmpty = TextUtils.isEmpty(strP);
        String str3 = AVFSCacheConstants.COMMA_SEP;
        if (!zIsEmpty) {
            sb2.append(str2);
            sb2.append(strP);
            str2 = AVFSCacheConstants.COMMA_SEP;
        }
        if (TextUtils.isEmpty(strP2)) {
            str3 = str2;
        } else {
            sb2.append(str2);
            sb2.append(strP2);
        }
        if (!TextUtils.isEmpty(strP3)) {
            sb2.append(str3);
            sb2.append(strP3);
        }
        return sb2.toString();
    }

    @VisibleForTesting
    public static String p(Object obj, boolean z12) {
        String className;
        if (obj == null) {
            return "";
        }
        if (obj instanceof Integer) {
            obj = Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Long) {
            if (!z12) {
                return obj.toString();
            }
            Long l12 = (Long) obj;
            if (Math.abs(l12.longValue()) < 100) {
                return obj.toString();
            }
            char cCharAt = obj.toString().charAt(0);
            String strValueOf = String.valueOf(Math.abs(l12.longValue()));
            long jRound = Math.round(Math.pow(10.0d, strValueOf.length() - 1));
            long jRound2 = Math.round(Math.pow(10.0d, strValueOf.length()) - 1.0d);
            StringBuilder sb2 = new StringBuilder();
            String str = cCharAt == '-' ? "-" : "";
            sb2.append(str);
            sb2.append(jRound);
            sb2.append("...");
            sb2.append(str);
            sb2.append(jRound2);
            return sb2.toString();
        }
        if (obj instanceof Boolean) {
            return obj.toString();
        }
        if (!(obj instanceof Throwable)) {
            if (obj instanceof o3) {
                return ((o3) obj).f44373a;
            }
            return z12 ? "-" : obj.toString();
        }
        Throwable th2 = (Throwable) obj;
        StringBuilder sb3 = new StringBuilder(z12 ? th2.getClass().getName() : th2.toString());
        String strQ = q(x4.class.getCanonicalName());
        for (StackTraceElement stackTraceElement : th2.getStackTrace()) {
            if (!stackTraceElement.isNativeMethod() && (className = stackTraceElement.getClassName()) != null && q(className).equals(strQ)) {
                sb3.append(": ");
                sb3.append(stackTraceElement);
                break;
            }
        }
        return sb3.toString();
    }

    @VisibleForTesting
    public static String q(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf != -1) {
            return str.substring(0, iLastIndexOf);
        }
        zzpe.zzc();
        return ((Boolean) g3.f44099s0.a(null)).booleanValue() ? "" : str;
    }

    @Override // com.google.android.gms.measurement.internal.q5
    public final boolean h() {
        return false;
    }

    public final n3 k() {
        return this.f44404f;
    }

    public final n3 l() {
        return this.f44412n;
    }

    public final n3 m() {
        return this.f44407i;
    }

    @EnsuresNonNull({"logTagDoNotUseDirectly"})
    @VisibleForTesting
    public final String r() {
        String str;
        synchronized (this) {
            try {
                if (this.f44403e == null) {
                    x4 x4Var = this.f44415a;
                    String str2 = x4Var.f44625d;
                    if (str2 != null) {
                        this.f44403e = str2;
                    } else {
                        x4Var.f44628g.f44415a.getClass();
                        this.f44403e = "FA";
                    }
                }
                com.google.android.gms.common.internal.g.i(this.f44403e);
                str = this.f44403e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return str;
    }

    public final void s(int i12, boolean z12, boolean z13, String str, Object obj, Object obj2, Object obj3) {
        if (!z12 && Log.isLoggable(r(), i12)) {
            o(false, str, obj, obj2, obj3);
            r();
        }
        if (z13 || i12 < 5) {
            return;
        }
        com.google.android.gms.common.internal.g.i(str);
        v4 v4Var = this.f44415a.f44631j;
        if (v4Var == null) {
            r();
        } else if (v4Var.f44440b) {
            v4Var.o(new m3(this, i12 >= 9 ? 8 : i12, str, obj, obj2, obj3));
        } else {
            r();
        }
    }
}
