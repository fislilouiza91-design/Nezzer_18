package xs1;

import android.os.Process;
import com.taobao.orange.OConstant;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import com.uc.crashsdk.export.CustomInfo;
import com.uc.webview.export.extension.UCCore;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c {
    public static boolean a = true;
    public static boolean c = false;
    public static String d;
    public static String f;
    public static final Object b = new Object();
    public static final Object e = new Object();

    public static void a(StringBuilder sb, String str, String str2) {
        if (sb.length() > 0) {
            sb.append("`");
        }
        ah0.a.a(str, "=", str2, sb);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0065  */
    public static void b(boolean z) throws Throwable {
        String str;
        long jN;
        int iN;
        String str2;
        if (c) {
            return;
        }
        c = !z;
        if (!ws1.a.b.equals("2.0") || (ws1.b.I & UCCore.VERIFY_POLICY_PAK_QUICK) == 0) {
            if (ws1.b.Z || !ws1.b.s()) {
                String str3 = ws1.g.e() + "bvu";
                String strA = a.a(str3);
                if (f.m(strA)) {
                    String[] strArrSplit = strA.split(" ", 4);
                    if (strArrSplit.length == 3) {
                        str = strArrSplit[0];
                        jN = f.n(strArrSplit[1]);
                        iN = (int) f.n(strArrSplit[2]);
                    } else {
                        str = null;
                        jN = 0;
                        iN = 0;
                    }
                } else {
                    str = null;
                    jN = 0;
                    iN = 0;
                }
                a = true;
                if (System.currentTimeMillis() - jN < 259200000) {
                    if ("o".equals(str)) {
                        return;
                    }
                    if ("2".equals(str)) {
                        a = false;
                        return;
                    } else if ("1".equals(str)) {
                        a = false;
                    }
                }
                if (z || iN == Process.myPid()) {
                    return;
                }
                d = "per";
                String strE = e();
                if (strE == null || !strE.contains("retcode=")) {
                    if (strE == null) {
                        d = "ner";
                        return;
                    } else {
                        d = "ser";
                        return;
                    }
                }
                if (strE.contains("retcode=0")) {
                    a = true;
                    str2 = "o";
                    d = "aus";
                } else {
                    a = false;
                    if ("1".equals(str)) {
                        str2 = "2";
                        d = "auf2";
                    } else {
                        str2 = "1";
                        d = "auf1";
                    }
                }
                Locale locale = Locale.US;
                a.b(str3, str2 + " " + System.currentTimeMillis() + " " + Process.myPid());
                if (f.m(strE)) {
                    for (String str4 : strE.split("`", 30)) {
                        String[] strArrSplit2 = str4.split("=", 2);
                        if (strArrSplit2.length == 2) {
                            String strTrim = strArrSplit2[0].trim();
                            String strTrim2 = strArrSplit2[1].trim();
                            boolean z2 = f.m(strTrim2) && strTrim2.startsWith(OConstant.HTTP);
                            if ("logurl".equals(strTrim)) {
                                if (z2) {
                                    ws1.e.N(strTrim2);
                                }
                            } else if ("staturl".equals(strTrim)) {
                                if (z2) {
                                    g.m(strTrim2);
                                }
                            } else if ("policyurl".equals(strTrim)) {
                                if (z2) {
                                    synchronized (e) {
                                        f = strTrim2;
                                        if (ws1.b.j == null) {
                                            ws1.b.j = ws1.g.e() + "authu";
                                        }
                                        a.b(ws1.b.j, strTrim2 + "\n");
                                    }
                                } else {
                                    continue;
                                }
                            } else if ("logpolicy".equals(strTrim)) {
                                ws1.e.T(strTrim2);
                            }
                        }
                    }
                }
            }
        }
    }

    public static void c() {
        synchronized (e) {
            f = null;
        }
    }

    public static boolean d() {
        try {
            if (!ws1.e.g0 && !ws1.b.e()) {
                b(true);
                return a;
            }
            return true;
        } catch (Throwable unused) {
        }
    }

    public static String e() {
        byte[] bArrE;
        byte[] bArrD;
        byte[] bArrE2;
        StringBuilder sb = new StringBuilder();
        a(sb, "platform", ws1.g.a.mAppId);
        a(sb, "pkgname", ws1.a.a);
        a(sb, "process", ws1.e.h0());
        a(sb, "version", ws1.a.e());
        a(sb, "cver", "3.6.5.3");
        a(sb, "ctag", "release");
        a(sb, "inter", ws1.g.a.mIsInternational ? MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES : "false");
        a(sb, "os", "android");
        String string = sb.toString();
        byte[] bArr = new byte[16];
        Object obj = g.a;
        b.a(0, bArr, new byte[]{127, 100, 110, 31});
        b.a(4, bArr, new byte[]{48, 25, 6, 55});
        b.a(8, bArr, new byte[]{6, 0, 23, 8});
        b.a(12, bArr, new byte[]{24, 99, 121, 60});
        try {
            bArrE = b.e(string.getBytes(), bArr, true, true);
        } catch (Throwable th) {
            f.h(false, th);
            bArrE = null;
        }
        if (bArrE != null) {
            String strB = f;
            if (f.l(strB)) {
                synchronized (e) {
                    try {
                        String str = "https://woodpecker.uc.cn";
                        CustomInfo customInfo = ws1.g.a;
                        if (customInfo.mProductHardcode == 1) {
                            str = "https://auth.wpk.quark.cn";
                        } else if (customInfo.mIsInternational) {
                            str = "https://wpk-auth.ucweb.com";
                        }
                        String strConcat = str.concat("/api/crashsdk/validate");
                        if (ws1.b.j == null) {
                            ws1.b.j = ws1.g.e() + "authu";
                        }
                        strB = f.b(ws1.b.j, strConcat, true);
                        f = strB;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            if (strB != null && (bArrD = b.d(strB, bArrE)) != null) {
                try {
                    bArrE2 = b.e(bArrD, bArr, false, true);
                } catch (Throwable th3) {
                    f.h(false, th3);
                    bArrE2 = null;
                }
                if (bArrE2 != null) {
                    return new String(bArrE2);
                }
            }
        }
        return null;
    }
}
