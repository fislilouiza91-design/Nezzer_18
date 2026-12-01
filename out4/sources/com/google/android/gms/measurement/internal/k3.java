package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k3 {
    public static final AtomicReference b = new AtomicReference();
    public static final AtomicReference c = new AtomicReference();
    public static final AtomicReference d = new AtomicReference();
    public final z5 a;

    public k3(z5 z5Var) {
        this.a = z5Var;
    }

    public static final String g(String str, String[] strArr, String[] strArr2, AtomicReference atomicReference) {
        String str2;
        com.google.android.gms.common.internal.g.i(atomicReference);
        com.google.android.gms.common.internal.g.b(strArr.length == strArr2.length);
        for (int i = 0; i < strArr.length; i++) {
            Object obj = strArr[i];
            if (str == obj || str.equals(obj)) {
                synchronized (atomicReference) {
                    try {
                        String[] strArr3 = (String[]) atomicReference.get();
                        if (strArr3 == null) {
                            strArr3 = new String[strArr2.length];
                            atomicReference.set(strArr3);
                        }
                        str2 = strArr3[i];
                        if (str2 == null) {
                            str2 = strArr2[i] + "(" + strArr[i] + ")";
                            strArr3[i] = str2;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str2;
            }
        }
        return str;
    }

    public final String a(Object[] objArr) {
        if (objArr == null) {
            return "[]";
        }
        StringBuilder sbA = m0.b.a("[");
        for (Object obj : objArr) {
            String strB = obj instanceof Bundle ? b((Bundle) obj) : String.valueOf(obj);
            if (strB != null) {
                if (sbA.length() != 1) {
                    sbA.append(AVFSCacheConstants.COMMA_SEP);
                }
                sbA.append(strB);
            }
        }
        sbA.append("]");
        return sbA.toString();
    }

    public final String b(Bundle bundle) {
        String strA;
        if (bundle == null) {
            return null;
        }
        if (!this.a.a()) {
            return bundle.toString();
        }
        StringBuilder sbA = m0.b.a("Bundle[{");
        for (String str : bundle.keySet()) {
            if (sbA.length() != 8) {
                sbA.append(AVFSCacheConstants.COMMA_SEP);
            }
            sbA.append(e(str));
            sbA.append("=");
            Object obj = bundle.get(str);
            if (obj instanceof Bundle) {
                strA = a(new Object[]{obj});
            } else if (obj instanceof Object[]) {
                strA = a((Object[]) obj);
            } else {
                strA = obj instanceof ArrayList ? a(((ArrayList) obj).toArray()) : String.valueOf(obj);
            }
            sbA.append(strA);
        }
        sbA.append("}]");
        return sbA.toString();
    }

    public final String c(zzau zzauVar) {
        String string;
        z5 z5Var = this.a;
        if (!z5Var.a()) {
            return zzauVar.toString();
        }
        StringBuilder sb = new StringBuilder("origin=");
        sb.append(zzauVar.zzc);
        sb.append(",name=");
        sb.append(d(zzauVar.zza));
        sb.append(",params=");
        zzas zzasVar = zzauVar.zzb;
        if (zzasVar == null) {
            string = null;
        } else {
            string = !z5Var.a() ? zzasVar.toString() : b(zzasVar.zzc());
        }
        sb.append(string);
        return sb.toString();
    }

    public final String d(String str) {
        if (str == null) {
            return null;
        }
        return !this.a.a() ? str : g(str, v5.c, v5.a, b);
    }

    public final String e(String str) {
        if (str == null) {
            return null;
        }
        return !this.a.a() ? str : g(str, w5.b, w5.a, c);
    }

    public final String f(String str) {
        if (str == null) {
            return null;
        }
        if (this.a.a()) {
            return str.startsWith("_exp_") ? android.taobao.windvane.extra.uc.i.b("experiment_id(", str, ")") : g(str, d.c, d.b, d);
        }
        return str;
    }
}
