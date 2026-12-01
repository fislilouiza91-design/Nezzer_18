package com.huawei.hms.hatool;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class a0 {
    public boolean a = false;
    public int b = 4;

    public static String a() {
        return "FormalHASDK_2.2.0.313" + l1.a();
    }

    public void b(int i, String str, String str2) {
        a(i, "FormalHASDK", com.aliexpress.framework.base.a.a(str, "=> ", str2));
    }

    public void a(int i) {
        System.lineSeparator();
        System.lineSeparator();
        a();
        System.lineSeparator();
        this.b = i;
        this.a = true;
    }

    public void a(int i, String str, String str2) {
    }

    public boolean b(int i) {
        return this.a && i >= this.b;
    }
}
