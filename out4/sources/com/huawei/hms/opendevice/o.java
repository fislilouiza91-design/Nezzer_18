package com.huawei.hms.opendevice;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.IOUtils;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class o {
    private static final String a = "o";
    private static Map<String, String> b = new HashMap();
    private static final Object c = new Object();

    private static byte[] a(String str, String str2, String str3, String str4) {
        return Build.VERSION.SDK_INT >= 26 ? am1.a.a(str, str2, str3, am1.d.d(str4), 32, true) : am1.a.a(str, str2, str3, am1.d.d(str4), 32, false);
    }

    private static byte[] b() {
        return a(d(), e(), c(), g());
    }

    public static void c(Context context) {
        synchronized (c) {
            try {
                d(context.getApplicationContext());
                if (i()) {
                    HMSLog.i(a, "The local secret is already in separate file mode.");
                    return;
                }
                File file = new File(d.c(context.getApplicationContext()) + "/shared_prefs/LocalAvengers.xml");
                if (file.exists()) {
                    if (file.exists()) {
                        file.delete();
                    }
                    HMSLog.i(a, "destroy C, delete file LocalAvengers.xml.");
                }
                byte[] bArrA = am1.c.a(32);
                byte[] bArrA2 = am1.c.a(32);
                byte[] bArrA3 = am1.c.a(32);
                byte[] bArrA4 = am1.c.a(32);
                String strA = c.a(bArrA);
                String strA2 = c.a(bArrA2);
                String strA3 = c.a(bArrA3);
                String strA4 = c.a(bArrA4);
                a(strA, strA2, strA3, strA4, aq0.e.c(c.a(am1.c.a(32)), a(strA, strA2, strA3, strA4)), context);
                HMSLog.i(a, "generate D.");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void d(Context context) throws Throwable {
        if (i()) {
            HMSLog.i(a, "secretKeyCache not empty.");
            return;
        }
        b.clear();
        String strC = d.c(context);
        if (TextUtils.isEmpty(strC)) {
            return;
        }
        String strA = p.a(strC + "/files/math/m");
        String strA2 = p.a(strC + "/files/panda/p");
        String strA3 = p.a(strC + "/files/panda/d");
        String strA4 = p.a(strC + "/files/math/t");
        String strA5 = p.a(strC + "/files/s");
        if (q.a(strA, strA2, strA3, strA4, strA5)) {
            b.put("m", strA);
            b.put("p", strA2);
            b.put("d", strA3);
            b.put("t", strA4);
            b.put("s", strA5);
        }
    }

    private static synchronized String e(Context context) {
        String strA = aq0.e.a(f(), b());
        if (q.a(strA)) {
            HMSLog.i(a, "keyS has been upgraded, no require operate again.");
            return strA;
        }
        String strA2 = aq0.e.a(f(), (byte[]) h().a.clone());
        if (q.a(strA2)) {
            HMSLog.i(a, "keyS is encrypt by RootKeyUtil, upgrade encrypt mode.");
            a(aq0.e.c(strA2, b()), context);
            return strA2;
        }
        String strA3 = aq0.e.a(f(), am1.a.a(d(), e(), c(), am1.d.d(g()), 32, false));
        if (!q.a(strA3)) {
            HMSLog.e(a, "all mode unable to decrypt root key.");
            return "";
        }
        HMSLog.i(a, "keyS is encrypt by ExportRootKey with sha1, upgrade encrypt mode to sha256.");
        a(aq0.e.c(strA3, b()), context);
        return strA3;
    }

    private static String f() {
        return a("s");
    }

    private static String g() {
        return a("t");
    }

    private static am1.e h() {
        String strD = d();
        String strE = e();
        String strC = c();
        String strG = g();
        am1.e eVar = new am1.e();
        eVar.a = null;
        byte[] bArrD = am1.d.d(strG);
        if (Build.VERSION.SDK_INT < 26) {
            eVar.a = am1.a.a(strD, strE, strC, bArrD, 16, false);
            return eVar;
        }
        eVar.a = am1.a.a(strD, strE, strC, bArrD, 16, true);
        return eVar;
    }

    private static boolean i() {
        return !TextUtils.isEmpty(f());
    }

    public static String b(Context context) {
        if (!i()) {
            HMSLog.i(a, "work key is empty, execute init.");
            c(context);
        }
        String strA = aq0.e.a(f(), b());
        return q.a(strA) ? strA : e(context);
    }

    public static byte[] a(Context context) {
        byte[] bArrA = c.a(context.getString(2131890414));
        byte[] bArrA2 = c.a(context.getString(2131890413));
        return a(a(a(bArrA, bArrA2), c.a(a())));
    }

    private static String a() {
        return "2A57086C86EF54970C1E6EB37BFC72B1";
    }

    private static byte[] a(byte[] bArr, byte[] bArr2) {
        if (bArr != null && bArr2 != null && bArr.length != 0 && bArr2.length != 0) {
            int length = bArr.length;
            if (length != bArr2.length) {
                return new byte[0];
            }
            byte[] bArr3 = new byte[length];
            for (int i = 0; i < length; i++) {
                bArr3[i] = (byte) (bArr[i] ^ bArr2[i]);
            }
            return bArr3;
        }
        return new byte[0];
    }

    private static byte[] a(byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            for (int i = 0; i < bArr.length; i++) {
                bArr[i] = (byte) (bArr[i] >> 2);
            }
            return bArr;
        }
        return new byte[0];
    }

    private static String d() {
        return a("m");
    }

    private static void a(String str, String str2, String str3, String str4, String str5, Context context) throws Throwable {
        String strC = d.c(context.getApplicationContext());
        if (TextUtils.isEmpty(strC)) {
            return;
        }
        try {
            a("m", str, strC + "/files/math/m");
            a("p", str2, strC + "/files/panda/p");
            a("d", str3, strC + "/files/panda/d");
            a("t", str4, strC + "/files/math/t");
            a("s", str5, strC + "/files/s");
        } catch (IOException unused) {
            HMSLog.e(a, "save key IOException.");
        }
    }

    private static String c() {
        return a("d");
    }

    private static String e() {
        return a("p");
    }

    private static void a(String str, Context context) throws Throwable {
        String strC = d.c(context.getApplicationContext());
        if (TextUtils.isEmpty(strC)) {
            return;
        }
        try {
            a("s", str, strC + "/files/s");
        } catch (IOException unused) {
            HMSLog.e(a, "save keyS IOException.");
        }
    }

    private static void a(String str, String str2, String str3) throws Throwable {
        OutputStreamWriter outputStreamWriter;
        HMSLog.i(a, "save local secret key.");
        BufferedWriter bufferedWriter = null;
        try {
            File file = new File(str3);
            p.a(file);
            outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), "UTF-8");
            try {
                BufferedWriter bufferedWriter2 = new BufferedWriter(outputStreamWriter);
                try {
                    bufferedWriter2.write(str2);
                    bufferedWriter2.flush();
                    b.put(str, str2);
                    IOUtils.closeQuietly((Writer) outputStreamWriter);
                    IOUtils.closeQuietly((Writer) bufferedWriter2);
                } catch (Throwable th) {
                    th = th;
                    bufferedWriter = bufferedWriter2;
                    IOUtils.closeQuietly((Writer) outputStreamWriter);
                    IOUtils.closeQuietly((Writer) bufferedWriter);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            outputStreamWriter = null;
        }
    }

    private static String a(String str) {
        String str2 = b.get(str);
        return TextUtils.isEmpty(str2) ? "" : str2;
    }
}
