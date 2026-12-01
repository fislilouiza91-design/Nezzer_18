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
    public char c;
    public long d;

    @GuardedBy("this")
    public String e;
    public final n3 f;
    public final n3 g;
    public final n3 h;
    public final n3 i;
    public final n3 j;
    public final n3 k;
    public final n3 l;
    public final n3 m;
    public final n3 n;

    public p3(x4 x4Var) {
        super(x4Var);
        this.c = (char) 0;
        this.d = -1L;
        this.f = new n3(this, 6, false, false);
        this.g = new n3(this, 6, true, false);
        this.h = new n3(this, 6, false, true);
        this.i = new n3(this, 5, false, false);
        this.j = new n3(this, 5, true, false);
        this.k = new n3(this, 5, false, true);
        this.l = new n3(this, 4, false, false);
        this.m = new n3(this, 3, false, false);
        this.n = new n3(this, 2, false, false);
    }

    public static o3 n(String str) {
        if (str == null) {
            return null;
        }
        return new o3(str);
    }

    public static String o(boolean z, String str, Object obj, Object obj2, Object obj3) {
        String strP = p(obj, z);
        String strP2 = p(obj2, z);
        String strP3 = p(obj3, z);
        StringBuilder sb = new StringBuilder();
        String str2 = "";
        if (str == null) {
            str = "";
        }
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
            str2 = ": ";
        }
        boolean zIsEmpty = TextUtils.isEmpty(strP);
        String str3 = AVFSCacheConstants.COMMA_SEP;
        if (!zIsEmpty) {
            sb.append(str2);
            sb.append(strP);
            str2 = AVFSCacheConstants.COMMA_SEP;
        }
        if (TextUtils.isEmpty(strP2)) {
            str3 = str2;
        } else {
            sb.append(str2);
            sb.append(strP2);
        }
        if (!TextUtils.isEmpty(strP3)) {
            sb.append(str3);
            sb.append(strP3);
        }
        return sb.toString();
    }

    @VisibleForTesting
    public static String p(Object obj, boolean z) {
        String className;
        if (obj == null) {
            return "";
        }
        if (obj instanceof Integer) {
            obj = Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Long) {
            if (!z) {
                return obj.toString();
            }
            Long l = (Long) obj;
            if (Math.abs(l.longValue()) < 100) {
                return obj.toString();
            }
            char cCharAt = obj.toString().charAt(0);
            String strValueOf = String.valueOf(Math.abs(l.longValue()));
            long jRound = Math.round(Math.pow(10.0d, strValueOf.length() - 1));
            long jRound2 = Math.round(Math.pow(10.0d, strValueOf.length()) - 1.0d);
            StringBuilder sb = new StringBuilder();
            String str = cCharAt == '-' ? "-" : "";
            sb.append(str);
            sb.append(jRound);
            sb.append("...");
            sb.append(str);
            sb.append(jRound2);
            return sb.toString();
        }
        if (obj instanceof Boolean) {
            return obj.toString();
        }
        if (!(obj instanceof Throwable)) {
            if (obj instanceof o3) {
                return ((o3) obj).a;
            }
            return z ? "-" : obj.toString();
        }
        Throwable th = (Throwable) obj;
        StringBuilder sb2 = new StringBuilder(z ? th.getClass().getName() : th.toString());
        String strQ = q(x4.class.getCanonicalName());
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            if (!stackTraceElement.isNativeMethod() && (className = stackTraceElement.getClassName()) != null && q(className).equals(strQ)) {
                sb2.append(": ");
                sb2.append(stackTraceElement);
                break;
            }
        }
        return sb2.toString();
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
        return ((Boolean) g3.s0.a(null)).booleanValue() ? "" : str;
    }

    @Override // com.google.android.gms.measurement.internal.q5
    public final boolean h() {
        return false;
    }

    public final n3 k() {
        return this.f;
    }

    public final n3 l() {
        return this.n;
    }

    public final n3 m() {
        return this.i;
    }

    @EnsuresNonNull({"logTagDoNotUseDirectly"})
    @VisibleForTesting
    public final String r() {
        String str;
        synchronized (this) {
            try {
                if (this.e == null) {
                    x4 x4Var = this.a;
                    String str2 = x4Var.d;
                    if (str2 != null) {
                        this.e = str2;
                    } else {
                        x4Var.g.a.getClass();
                        this.e = "FA";
                    }
                }
                com.google.android.gms.common.internal.g.i(this.e);
                str = this.e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    public final void s(int i, boolean z, boolean z2, String str, Object obj, Object obj2, Object obj3) {
        if (!z && Log.isLoggable(r(), i)) {
            o(false, str, obj, obj2, obj3);
            r();
        }
        if (z2 || i < 5) {
            return;
        }
        com.google.android.gms.common.internal.g.i(str);
        v4 v4Var = this.a.j;
        if (v4Var == null) {
            r();
        } else if (v4Var.b) {
            v4Var.o(new m3(this, i >= 9 ? 8 : i, str, obj, obj2, obj3));
        } else {
            r();
        }
    }
}
