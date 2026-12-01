package com.huawei.hms.hatool;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f47182a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f47183b = 4;

    public static String a() {
        return "FormalHASDK_2.2.0.313" + l1.a();
    }

    public void b(int i12, String str, String str2) {
        a(i12, "FormalHASDK", com.aliexpress.framework.base.a.a(str, "=> ", str2));
    }

    public void a(int i12) {
        System.lineSeparator();
        System.lineSeparator();
        a();
        System.lineSeparator();
        this.f47183b = i12;
        this.f47182a = true;
    }

    public void a(int i12, String str, String str2) {
    }

    public boolean b(int i12) {
        return this.f47182a && i12 >= this.f47183b;
    }
}
