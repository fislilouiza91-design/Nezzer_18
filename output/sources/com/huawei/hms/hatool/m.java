package com.huawei.hms.hatool;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f47289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k f47290b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public k f47291c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public k f47292d;

    public m(String str) {
    }

    public k a() {
        return this.f47291c;
    }

    public k b() {
        return this.f47289a;
    }

    public k c() {
        return this.f47290b;
    }

    public k d() {
        return this.f47292d;
    }

    public k a(String str) {
        if (str.equals("oper")) {
            return c();
        }
        if (str.equals("maint")) {
            return b();
        }
        if (str.equals("diffprivacy")) {
            return a();
        }
        if (str.equals("preins")) {
            return d();
        }
        z.f("hmsSdk", "HiAnalyticsInstData.getConfig(type): wrong type: ".concat(str));
        return null;
    }

    public void b(k kVar) {
        this.f47290b = kVar;
    }

    public void a(k kVar) {
        this.f47289a = kVar;
    }
}
