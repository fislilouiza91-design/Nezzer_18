package com.alipay.android.phone.mobilesdk.socketcraft.platform.logcat;

import android.taobao.windvane.extra.uc.v;
import b.b;
import com.taobao.analysis.v3.Constants;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Date;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class JavaSCLogCatImpl implements SCLogCatInterface {
    private String getCommonPrefix(String str, String str2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(new Date().toLocaleString());
        sb2.append(" ");
        sb2.append(Thread.currentThread().getId());
        sb2.append(" ");
        sb2.append(Thread.currentThread().getName());
        sb2.append(" ");
        sb2.append(str2);
        return b.a(" ", str, " ", sb2);
    }

    private void printLog(String str, Throwable th2) {
        if (th2 != null) {
            StringBuilder sbB = v.b(str, " ");
            sbB.append(exception2String(th2));
            str = sbB.toString();
        }
        systemOut(str);
    }

    private void systemOut(String str) {
        try {
            Object obj = System.class.getField("out").get(System.class);
            obj.getClass().getMethod("println", String.class).invoke(obj, str);
        } catch (Throwable unused) {
        }
    }

    @Override // com.alipay.android.phone.mobilesdk.socketcraft.platform.logcat.SCLogCatInterface
    public void debug(String str, String str2) {
        systemOut(b.a(getCommonPrefix(str, "D"), Constants.Symbol.COLON, str2, new StringBuilder()));
    }

    @Override // com.alipay.android.phone.mobilesdk.socketcraft.platform.logcat.SCLogCatInterface
    public void error(String str, String str2) {
        printLog(b.a(getCommonPrefix(str, "E"), Constants.Symbol.COLON, str2, new StringBuilder()), null);
    }

    public String exception2String(Throwable th2) {
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        try {
            th2.getClass().getMethod("printStackTrace", PrintWriter.class).invoke(th2, printWriter);
            printWriter.flush();
        } catch (Throwable unused) {
        }
        return stringWriter.toString();
    }

    @Override // com.alipay.android.phone.mobilesdk.socketcraft.platform.logcat.SCLogCatInterface
    public void info(String str, String str2) {
        systemOut(b.a(getCommonPrefix(str, "I"), Constants.Symbol.COLON, str2, new StringBuilder()));
    }

    @Override // com.alipay.android.phone.mobilesdk.socketcraft.platform.logcat.SCLogCatInterface
    public void printError(String str, Throwable th2) {
        error(str, th2);
    }

    @Override // com.alipay.android.phone.mobilesdk.socketcraft.platform.logcat.SCLogCatInterface
    public void printInfo(String str, String str2) {
        info(str, str2);
    }

    @Override // com.alipay.android.phone.mobilesdk.socketcraft.platform.logcat.SCLogCatInterface
    public void verbose(String str, String str2) {
        systemOut(b.a(getCommonPrefix(str, "V"), Constants.Symbol.COLON, str2, new StringBuilder()));
    }

    @Override // com.alipay.android.phone.mobilesdk.socketcraft.platform.logcat.SCLogCatInterface
    public void warn(String str, String str2) {
        systemOut(b.a(getCommonPrefix(str, "W"), Constants.Symbol.COLON, str2, new StringBuilder()));
    }

    @Override // com.alipay.android.phone.mobilesdk.socketcraft.platform.logcat.SCLogCatInterface
    public void error(String str, Throwable th2) {
        printLog(getCommonPrefix(str, "E"), th2);
    }

    @Override // com.alipay.android.phone.mobilesdk.socketcraft.platform.logcat.SCLogCatInterface
    public void warn(String str, Throwable th2) {
        printLog(getCommonPrefix(str, "W"), th2);
    }

    @Override // com.alipay.android.phone.mobilesdk.socketcraft.platform.logcat.SCLogCatInterface
    public void error(String str, String str2, Throwable th2) {
        printLog(b.a(getCommonPrefix(str, "E"), Constants.Symbol.COLON, str2, new StringBuilder()), th2);
    }

    @Override // com.alipay.android.phone.mobilesdk.socketcraft.platform.logcat.SCLogCatInterface
    public void warn(String str, String str2, Throwable th2) {
        printLog(b.a(getCommonPrefix(str, "W"), Constants.Symbol.COLON, str2, new StringBuilder()), th2);
    }
}
