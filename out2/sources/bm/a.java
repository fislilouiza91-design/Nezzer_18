package bm;

import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.sky.auth.user.pojo.LoginAfterSnsEmailLinkedResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.io.net.akita.net.NetType;
import com.aliexpress.framework.pojo.Env;
import com.aliexpress.module.launcher.BaseInitApplication;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class a extends GdmOceanNetScene<LoginAfterSnsEmailLinkedResult> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public a() {
        super("sendVerificationCodeForSnsLogin", "mtop.aliexpress.account.login.emailLoginWithVerificationCode", "1.0", NetType.POST);
        BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
        putRequest("umidToken", com.alibaba.aliexpress.gundam.ocean.h.f(baseInitApplication));
        putRequest("wua", com.alibaba.aliexpress.gundam.ocean.h.g(baseInitApplication));
        putRequest("locale", Env.findLocale());
        putRequest("appKey", y51.c.b().c().c());
    }

    public final void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-394344095")) {
            iSurgeon.surgeon$dispatch("-394344095", new Object[]{this, str});
        } else {
            putRequest("deviceId", str);
        }
    }

    public final void c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1545204752")) {
            iSurgeon.surgeon$dispatch("-1545204752", new Object[]{this, str});
        } else {
            putRequest("email", str);
        }
    }

    public final void d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1012986769")) {
            iSurgeon.surgeon$dispatch("1012986769", new Object[]{this, str});
        } else {
            putRequest("safeTicket", str);
        }
    }

    public final void e(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1907518993")) {
            iSurgeon.surgeon$dispatch("1907518993", new Object[]{this, str});
        } else {
            putRequest("snsToken", str);
        }
    }

    public final void f(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "7684033")) {
            iSurgeon.surgeon$dispatch("7684033", new Object[]{this, str});
        } else {
            putRequest("snsTokenSecret", str);
        }
    }

    public final void g(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1420672710")) {
            iSurgeon.surgeon$dispatch("-1420672710", new Object[]{this, str});
        } else {
            putRequest("snsType", str);
        }
    }

    public final void h(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2098867670")) {
            iSurgeon.surgeon$dispatch("-2098867670", new Object[]{this, str});
        } else {
            putRequest("verificationCode", str);
        }
    }
}
