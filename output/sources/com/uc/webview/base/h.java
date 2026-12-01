package com.uc.webview.base;

import android.os.Build;
import android.text.TextUtils;
import java.lang.reflect.Method;
import java.util.HashSet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String[] f49171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f49172b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Method f49173c;

    public final boolean a() {
        String[] strArrSplit;
        if ("1".equals(a("ro.kernel.qemu")) || "1".equals(a("ro.boot.qemu"))) {
            this.f49172b = "qemu";
            return false;
        }
        String str = Build.HARDWARE;
        if (TextUtils.isEmpty(str) || !str.contains("vbox")) {
            String str2 = Build.FINGERPRINT;
            if (TextUtils.isEmpty(str2) || !str2.contains("vbox")) {
                if (GlobalSettings.getBoolValue(106)) {
                    if ((!TextUtils.isEmpty(str) && str.contains("x86")) || (!TextUtils.isEmpty(str2) && str2.contains("x86"))) {
                        this.f49172b = "hf-x86";
                        return false;
                    }
                    String[] strArr = this.f49171a;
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
                        this.f49171a = strArr;
                    }
                    if (strArr != null && strArr.length > 0) {
                        for (String str5 : strArr) {
                            if (!TextUtils.isEmpty(str5) && str5.contains("x86")) {
                                this.f49172b = "abi-x86";
                                return false;
                            }
                        }
                    }
                }
                return true;
            }
        }
        this.f49172b = "vbox";
        return false;
    }

    public final String a(String str) {
        try {
            if (this.f49173c == null) {
                this.f49173c = Class.forName("android.os.SystemProperties").getMethod("get", String.class);
            }
            return (String) this.f49173c.invoke(null, str);
        } catch (Throwable unused) {
            return null;
        }
    }
}
