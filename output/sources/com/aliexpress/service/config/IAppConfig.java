package com.aliexpress.service.config;

import com.aliexpress.service.utils.Pack;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public interface IAppConfig {

    public enum Type {
        release,
        preRelease,
        preReleaseLowFlow,
        Test,
        TestAliapySIT,
        preRelease2,
        preReleaseHZ,
        custom
    }

    boolean a();

    boolean b();

    boolean c();

    boolean d();

    boolean e();

    void f();

    Pack<String> g();

    String getAppKey();

    boolean h();

    boolean isDebug();
}
