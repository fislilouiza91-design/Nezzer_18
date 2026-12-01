package com.google.android.play.core.splitinstall.internal;

import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.concurrent.Callable;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class zzbx extends RuntimeException {
    private zzbx(Exception exc) {
        super("TunnelExceptions should always be unwrapped to deal with the checked exception underneath, this message should never be seen if TunnelException is used properly.", exc);
    }

    public static Object zzc(Callable callable) {
        callable.getClass();
        try {
            return callable.call();
        } catch (RuntimeException e12) {
            throw e12;
        } catch (Exception e13) {
            throw new zzbx(e13);
        }
    }

    @Override // java.lang.Throwable
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final synchronized Exception getCause() {
        Throwable cause;
        cause = super.getCause();
        cause.getClass();
        return (Exception) cause;
    }

    public final Exception zzb(Class cls) {
        int iIndexOf;
        String strA;
        int i12 = 0;
        Class[] clsArr = {cls};
        for (int i13 = 0; i13 <= 0; i13++) {
            Class cls2 = clsArr[i13];
            if (RuntimeException.class.isAssignableFrom(cls2)) {
                Object[] objArr = new Object[2];
                objArr[0] = "getCause";
                objArr[1] = cls2;
                for (int i14 = 0; i14 < 2; i14++) {
                    Object obj = objArr[i14];
                    if (obj == null) {
                        strA = "null";
                    } else {
                        try {
                            strA = obj.toString();
                        } catch (Exception e12) {
                            String strA2 = com.aliexpress.framework.base.a.a(obj.getClass().getName(), "@", Integer.toHexString(System.identityHashCode(obj)));
                            Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(strA2), (Throwable) e12);
                            strA = android.taobao.windvane.extra.uc.m.a("<", strA2, " threw ", e12.getClass().getName(), ">");
                        }
                    }
                    objArr[i14] = strA;
                }
                StringBuilder sb2 = new StringBuilder(118);
                int i15 = 0;
                while (i12 < 2 && (iIndexOf = "The cause of a TunnelException can never be a RuntimeException, but %s argument was %s".indexOf("%s", i15)) != -1) {
                    sb2.append((CharSequence) "The cause of a TunnelException can never be a RuntimeException, but %s argument was %s", i15, iIndexOf);
                    sb2.append(objArr[i12]);
                    i15 = iIndexOf + 2;
                    i12++;
                }
                sb2.append((CharSequence) "The cause of a TunnelException can never be a RuntimeException, but %s argument was %s", i15, 86);
                if (i12 < 2) {
                    sb2.append(" [");
                    sb2.append(objArr[i12]);
                    for (int i16 = i12 + 1; i16 < 2; i16++) {
                        sb2.append(AVFSCacheConstants.COMMA_SEP);
                        sb2.append(objArr[i16]);
                    }
                    sb2.append(']');
                }
                throw new IllegalArgumentException(sb2.toString());
            }
        }
        if (cls.isInstance(getCause())) {
            return (Exception) cls.cast(getCause());
        }
        Exception cause = getCause();
        ClassCastException classCastException = new ClassCastException("getCause(" + cls + ") doesn't match underlying exception");
        classCastException.initCause(cause);
        throw classCastException;
    }
}
