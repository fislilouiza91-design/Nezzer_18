package bm;

import com.alibaba.sky.auth.user.pojo.SkyPhonePrecheckResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.apibase.util.LanguageUtil;
import com.aliexpress.common.io.net.akita.net.NetType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class d0 extends va0.a<SkyPhonePrecheckResult> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public d0() {
        super("mtop.aliexpress.member.member.center.preCheckPhoneParam", "mtop.aliexpress.member.member.center.preCheckPhoneParam", "1.0", NetType.POST);
        putRequest("actionType", "general_bind_phone");
        putRequest("isSeller", "false");
        putRequest("lang", LanguageUtil.getAppLanguage(com.aidc.immortal.a.a));
    }

    public final void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "432217274")) {
            iSurgeon.surgeon$dispatch("432217274", new Object[]{this, str});
        } else {
            putRequest("changeMobile", str);
        }
    }
}
