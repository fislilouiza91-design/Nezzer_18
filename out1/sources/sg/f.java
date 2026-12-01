package sg;

import com.alibaba.aliexpresshd.push.pojo.NotificationPhoneSendCodeResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.apibase.util.LanguageUtil;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class f extends va0.a<NotificationPhoneSendCodeResult> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: Multi-variable type inference failed */
    public f() {
        super(yg.a.f17327i);
        putRequest("actionType", "general_bind_phone");
        putRequest("isSeller", "false");
        putRequest("lang", LanguageUtil.getAppLanguage(com.aidc.immortal.a.f6247a));
    }

    public final void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2140491666")) {
            iSurgeon.surgeon$dispatch("2140491666", new Object[]{this, str});
        } else {
            putRequest("changeMobile", str);
        }
    }
}
