package com.alibaba.aliexpresshd.home.splash;

import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.update.service.IUpdateService;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class c extends va0.a<SplashScreen> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f8363a = {"splash_data", "boot.getSplashData", "100", "POST"};

    /* JADX WARN: Multi-variable type inference failed */
    public c() {
        super(f8363a);
        IUpdateService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IUpdateService.class);
        if (serviceInstance != null) {
            putRequest("deviceScore", CodeInputView.EMPTY_TEXT + serviceInstance.getDeviceScore());
        }
    }

    public final void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1507324386")) {
            iSurgeon.surgeon$dispatch("1507324386", new Object[]{this, str});
        } else {
            putRequest("_did", str);
        }
    }

    public final void c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "596341263")) {
            iSurgeon.surgeon$dispatch("596341263", new Object[]{this, str});
        } else {
            putRequest("_lang", str);
        }
    }

    public final boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-517145320")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-517145320", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-257588822")) {
            iSurgeon.surgeon$dispatch("-257588822", new Object[]{this, "android"});
        } else {
            putRequest("platform", "android");
        }
    }

    public final boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "143303958")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("143303958", new Object[]{this})).booleanValue();
        }
        return true;
    }
}
