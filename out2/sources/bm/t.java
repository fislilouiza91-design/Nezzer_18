package bm;

import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.sky.auth.user.pojo.PasskeyLoginResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.io.net.akita.net.NetType;
import com.aliexpress.module.launcher.BaseInitApplication;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class t extends GdmOceanNetScene<PasskeyLoginResult> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public t() {
        super("mtop.aliexpress.account.passkey.login", "mtop.aliexpress.account.passkey.login", "1.0", NetType.POST);
        BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
        putRequest("umidToken", com.alibaba.aliexpress.gundam.ocean.h.f(baseInitApplication));
        putRequest("wua", com.alibaba.aliexpress.gundam.ocean.h.g(baseInitApplication));
    }

    public final void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1769894407")) {
            iSurgeon.surgeon$dispatch("1769894407", new Object[]{this, str});
        } else {
            putRequest("authenticatorData", str);
        }
    }

    public final void c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1976561693")) {
            iSurgeon.surgeon$dispatch("1976561693", new Object[]{this, str});
        } else {
            putRequest("clientDataJSON", str);
        }
    }

    public final void d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1708704088")) {
            iSurgeon.surgeon$dispatch("-1708704088", new Object[]{this, str});
        } else {
            putRequest("credentialId", str);
        }
    }

    public final void e(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1805750036")) {
            iSurgeon.surgeon$dispatch("-1805750036", new Object[]{this, str});
        } else {
            putRequest("signature", str);
        }
    }

    public final void f(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-632420076")) {
            iSurgeon.surgeon$dispatch("-632420076", new Object[]{this, str});
        } else {
            putRequest(InitSecurityBridge.ARGS_USER_ID, str);
        }
    }
}
