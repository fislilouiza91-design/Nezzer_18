package iu1;

import aa0.w0;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.CookieManager;
import androidx.core.app.q;
import com.taobao.tlog.adapter.AdapterForTLog;
import com.uploader.export.IUploaderLog;
import java.util.HashSet;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.l;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.types.checker.p;
import kotlin.reflect.jvm.internal.impl.types.e0;
import kotlin.reflect.jvm.internal.impl.types.e1;
import kotlin.reflect.jvm.internal.impl.types.n0;
import rw1.f;
import su1.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b {
    public static volatile IUploaderLog a;

    public static final int a(int i, String str, String str2, Exception exc) {
        String strConcat = "<aus>".concat(str);
        if (a != null) {
            if (i == 1) {
                AdapterForTLog.logv(strConcat, str2);
                return 0;
            }
            if (i == 2) {
                AdapterForTLog.logd(strConcat, str2);
                return 0;
            }
            if (i == 4) {
                AdapterForTLog.logi(strConcat, str2);
                return 0;
            }
            if (i == 8) {
                AdapterForTLog.logw(strConcat, str2, exc);
                return 0;
            }
            if (i == 16) {
                AdapterForTLog.loge(strConcat, str2, exc);
                return 0;
            }
        } else if ((31 & i) != 0) {
            if (i == 1) {
                if (exc != null) {
                    StringBuilder sbB = q.b(str2, '\n');
                    sbB.append(Log.getStackTraceString(exc));
                    str2 = sbB.toString();
                }
                return Log.println(2, strConcat, str2);
            }
            if (i == 2) {
                if (exc != null) {
                    StringBuilder sbB2 = q.b(str2, '\n');
                    sbB2.append(Log.getStackTraceString(exc));
                    str2 = sbB2.toString();
                }
                return Log.println(3, strConcat, str2);
            }
            if (i == 4) {
                if (exc != null) {
                    StringBuilder sbB3 = q.b(str2, '\n');
                    sbB3.append(Log.getStackTraceString(exc));
                    str2 = sbB3.toString();
                }
                return Log.println(4, strConcat, str2);
            }
            if (i == 8) {
                if (exc != null) {
                    StringBuilder sbB4 = q.b(str2, '\n');
                    sbB4.append(Log.getStackTraceString(exc));
                    str2 = sbB4.toString();
                }
                return Log.println(5, strConcat, str2);
            }
            if (i == 16) {
                if (exc != null) {
                    StringBuilder sbB5 = q.b(str2, '\n');
                    sbB5.append(Log.getStackTraceString(exc));
                    str2 = sbB5.toString();
                }
                return Log.println(6, strConcat, str2);
            }
        }
        return 0;
    }

    public static final boolean b(int i) {
        IUploaderLog iUploaderLog = a;
        if (iUploaderLog == null) {
            return (i & 31) != 0;
        }
        d dVar = (d) iUploaderLog;
        int iIntValue = ((Integer) d.b.get(AdapterForTLog.getLogLevel())).intValue();
        if (iIntValue != dVar.a) {
            dVar.a = iIntValue;
        }
        return (i & dVar.a) != 0;
    }

    public static final rw1.d c(rw1.d receiver, HashSet hashSet) {
        rw1.d dVarC;
        p pVar = p.a;
        e1 e1VarI = pVar.i(receiver);
        if (!hashSet.add(e1VarI)) {
            return null;
        }
        z0 z0VarQ = kotlin.reflect.jvm.internal.impl.types.checker.b.a.q(e1VarI);
        if (z0VarQ != null) {
            if (!(z0VarQ instanceof z0)) {
                StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                sb.append(z0VarQ);
                sb.append(", ");
                throw new IllegalArgumentException(w0.a(l.a, z0VarQ.getClass(), sb).toString());
            }
            rw1.d dVarF = sw1.c.f(z0VarQ);
            rw1.d dVarC2 = c(dVarF, hashSet);
            if (dVarC2 == null) {
                return null;
            }
            boolean z = kotlin.reflect.jvm.internal.impl.types.checker.b.a.B(pVar.i(dVarF)) || ((dVarF instanceof f) && kotlin.reflect.jvm.internal.impl.types.checker.b.a.H((f) dVarF));
            if ((dVarC2 instanceof f) && kotlin.reflect.jvm.internal.impl.types.checker.b.a.H((f) dVarC2) && kotlin.reflect.jvm.internal.impl.types.checker.b.a.G(receiver) && z) {
                return pVar.q0(dVarF);
            }
            return (kotlin.reflect.jvm.internal.impl.types.checker.b.a.G(dVarC2) || !kotlin.reflect.jvm.internal.impl.types.checker.b.a.E(receiver)) ? dVarC2 : pVar.q0(dVarC2);
        }
        if (kotlin.reflect.jvm.internal.impl.types.checker.b.a.B(e1VarI)) {
            i.f(receiver, "$receiver");
            if (!(receiver instanceof e0)) {
                StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                sb2.append(receiver);
                sb2.append(", ");
                throw new IllegalArgumentException(w0.a(l.a, receiver.getClass(), sb2).toString());
            }
            n0 n0VarI = iw1.i.i((e0) receiver);
            if (n0VarI == null || (dVarC = c(n0VarI, hashSet)) == null) {
                return null;
            }
            if (!kotlin.reflect.jvm.internal.impl.types.checker.b.a.G(receiver)) {
                return dVarC;
            }
            if (!kotlin.reflect.jvm.internal.impl.types.checker.b.a.G(dVarC) && (!(dVarC instanceof f) || !kotlin.reflect.jvm.internal.impl.types.checker.b.a.H((f) dVarC))) {
                return pVar.q0(dVarC);
            }
        }
        return receiver;
    }

    public static boolean d(String str) {
        int length;
        if (str != null && (length = str.length()) != 0) {
            for (int i = 0; i < length; i++) {
                if (!Character.isWhitespace(str.charAt(i))) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void e(String str, String str2) {
        if (TextUtils.isEmpty(str) || str2 == null) {
            return;
        }
        if (!CookieManager.getInstance().acceptCookie()) {
            CookieManager.getInstance().setAcceptCookie(true);
        }
        CookieManager.getInstance().setCookie(str, str2);
    }
}
