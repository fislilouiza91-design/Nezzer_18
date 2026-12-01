package jp1;

import android.app.Application;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.common.inter.service.model.pdo.MessageDO;
import com.taobao.message.ripple.IMessageSummaryTransform;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g implements IMessageSummaryTransform<MessageDO, CallContext> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public Application a;

    public final String getSummary(Object obj, Object obj2) {
        Map<String, Object> map;
        MessageDO messageDO = (MessageDO) obj;
        CallContext callContext = (CallContext) obj2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1307744434")) {
            return (String) iSurgeon.surgeon$dispatch("1307744434", new Object[]{this, messageDO, callContext});
        }
        Application application = this.a;
        if (messageDO == null || (map = messageDO.messageData) == null) {
            return application.getString(2131888744);
        }
        return application.getString(2131888750) + String.valueOf(map.get("txt"));
    }
}
