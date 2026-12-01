package com.uc.webview.base;

import android.os.Build;
import android.text.TextUtils;
import com.taobao.tao.messagekit.base.network.MtopConnection;
import java.lang.reflect.Method;
import java.util.HashSet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class h {
    public String[] a;
    public String b;
    public Method c;

    public final boolean a() {
        String[] strArrSplit;
        if ("1".equals(a("ro.kernel.qemu")) || "1".equals(a("ro.boot.qemu"))) {
            this.b = "qemu";
            return false;
        }
        String str = Build.HARDWARE;
        if (TextUtils.isEmpty(str) || !str.contains("vbox")) {
            String str2 = Build.FINGERPRINT;
            if (TextUtils.isEmpty(str2) || !str2.contains("vbox")) {
                if (GlobalSettings.getBoolValue(106)) {
                    if ((!TextUtils.isEmpty(str) && str.contains("x86")) || (!TextUtils.isEmpty(str2) && str2.contains("x86"))) {
                        this.b = "hf-x86";
                        return false;
                    }
                    String[] strArr = this.a;
                    if (strArr == null) {
                        HashSet hashSet = new HashSet();
                        String property = System.getProperty("os.arch");
                        if (!TextUtils.isEmpty(property)) {
                            hashSet.add(property.toLowerCase());
                        }
                        String str3 = Build.CPU_ABI;
                        if (!TextUtils.isEmpty(str3)) {
                            hashSet.add(str3.toLowerCase());
                        }
                        try {
                            strArrSplit = (String[]) Build.class.getField("SUPPORTED_ABIS").get(null);
                        } catch (Throwable unused) {
                            strArrSplit = null;
                        }
                        String strA = a("ro.product.cpu.abi");
                        if (!TextUtils.isEmpty(strA)) {
                            hashSet.add(strA.toLowerCase());
                        }
                        if (strArrSplit == null) {
                            String strA2 = a("ro.product.cpu.abilist");
                            if (!TextUtils.isEmpty(strA2)) {
                                strArrSplit = strA2.toLowerCase().split(",");
                            }
                        }
                        if (strArrSplit != null) {
                            try {
                                if (strArrSplit.length != 0) {
                                    for (String str4 : strArrSplit) {
                                        hashSet.add(str4.toLowerCase());
                                    }
                                }
                            } catch (Throwable unused2) {
                            }
                        }
                        strArr = hashSet.isEmpty() ? null : (String[]) hashSet.toArray(new String[0]);
                        this.a = strArr;
                    }
                    if (strArr != null && strArr.length > 0) {
                        for (String str5 : strArr) {
                            if (!TextUtils.isEmpty(str5) && str5.contains("x86")) {
                                this.b = "abi-x86";
                                return false;
                            }
                        }
                    }
                }
                return true;
            }
        }
        this.b = "vbox";
        return false;
    }

    public final String a(String str) {
        try {
            if (this.c == null) {
                this.c = Class.forName("android.os.SystemProperties").getMethod(MtopConnection.REQ_MODE_GET, String.class);
            }
            return (String) this.c.invoke(null, str);
        } catch (Throwable unused) {
            return null;
        }
    }
}
