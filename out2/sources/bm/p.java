package bm;

import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.sky.auth.user.pojo.PasskeyCreateAccountResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.io.net.akita.net.NetType;
import com.aliexpress.component.photopicker.PhotoPickerActivity;
import com.aliexpress.module.launcher.BaseInitApplication;
import com.alipay.apmobilesecuritysdk.face.APSecuritySdk;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class p extends GdmOceanNetScene<PasskeyCreateAccountResult> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public p() {
        super("mtop.aliexpress.account.fast.register.passkey", "mtop.aliexpress.account.fast.register.passkey", "1.0", NetType.POST);
        BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
        putRequest(PhotoPickerActivity.BIZ_CODE, "GLOBAL");
        if (baseInitApplication != null) {
            putRequest("umidToken", com.alibaba.aliexpress.gundam.ocean.h.f(baseInitApplication));
            putRequest("wua", com.alibaba.aliexpress.gundam.ocean.h.g(baseInitApplication));
            String apdidToken = APSecuritySdk.getInstance(baseInitApplication).getApdidToken();
            if (apdidToken != null) {
                putRequest("alipayToken", apdidToken);
            }
        }
    }

    public final void b(HashMap<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-241593295")) {
            iSurgeon.surgeon$dispatch("-241593295", new Object[]{this, map});
            return;
        }
        for (String str : map.keySet()) {
            putRequest(str, map.get(str));
        }
    }
}
