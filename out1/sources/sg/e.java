package sg;

import com.alibaba.aliexpresshd.push.pojo.NotificationPhonePrecheckResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.apibase.util.LanguageUtil;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class e extends va0.a<NotificationPhonePrecheckResult> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: Multi-variable type inference failed */
    public e() {
        super(yg.a.f17326h);
        putRequest("actionType", "general_bind_phone");
        putRequest("isSeller", "false");
        putRequest("lang", LanguageUtil.getAppLanguage(com.aidc.immortal.a.f6247a));
    }

    public final void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1318556407")) {
            iSurgeon.surgeon$dispatch("-1318556407", new Object[]{this, str});
        } else {
            putRequest("changeMobile", str);
        }
    }
}
