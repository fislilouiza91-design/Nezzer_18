package com.huawei.hms.hatool;

import android.content.Context;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f47301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k f47302b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f47303c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f47304d;

    public n1(Context context) {
        if (context != null) {
            this.f47303c = context.getApplicationContext();
        }
        this.f47301a = new k();
        this.f47302b = new k();
    }

    public n1 a(int i12, String str) {
        z.c("hmsSdk", "Builder.setCollectURL(int type,String collectURL) is execute.TYPE : " + i12);
        if (!w0.b(str)) {
            str = "";
        }
        if (i12 == 0) {
            this.f47301a.b(str);
            return this;
        }
        if (i12 != 1) {
            z.f("hmsSdk", "Builder.setCollectURL(int type,String collectURL): invalid type!");
            return this;
        }
        this.f47302b.b(str);
        return this;
    }

    @Deprecated
    public n1 b(boolean z12) {
        z.c("hmsSdk", "Builder.setEnableSN(boolean isReportSN) is execute.");
        this.f47301a.j().b(z12);
        this.f47302b.j().b(z12);
        return this;
    }

    @Deprecated
    public n1 c(boolean z12) {
        z.c("hmsSdk", "Builder.setEnableUDID(boolean isReportUDID) is execute.");
        this.f47301a.j().c(z12);
        this.f47302b.j().c(z12);
        return this;
    }

    public n1 a(String str) {
        z.c("hmsSdk", "Builder.setAppID is execute");
        this.f47304d = str;
        return this;
    }

    @Deprecated
    public n1 a(boolean z12) {
        z.c("hmsSdk", "Builder.setEnableImei(boolean isReportAndroidImei) is execute.");
        this.f47301a.j().a(z12);
        this.f47302b.j().a(z12);
        return this;
    }

    public void a() {
        if (this.f47303c == null) {
            z.b("hmsSdk", "analyticsConf create(): context is null,create failed!");
            return;
        }
        z.c("hmsSdk", "Builder.create() is execute.");
        k1 k1Var = new k1("_hms_config_tag");
        k1Var.b(new k(this.f47301a));
        k1Var.a(new k(this.f47302b));
        i1.a().a(this.f47303c);
        j1.a().a(this.f47303c);
        p1.c().a(k1Var);
        i1.a().a(this.f47304d);
    }
}
