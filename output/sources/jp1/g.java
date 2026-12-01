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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Application f57127a;

    @Override // com.taobao.message.ripple.IMessageSummaryTransform
    public final String getSummary(MessageDO messageDO, CallContext callContext) {
        Map<String, Object> map;
        MessageDO messageDO2 = messageDO;
        CallContext callContext2 = callContext;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1307744434")) {
            return (String) iSurgeon.surgeon$dispatch("1307744434", new Object[]{this, messageDO2, callContext2});
        }
        Application application = this.f57127a;
        if (messageDO2 == null || (map = messageDO2.messageData) == null) {
            return application.getString(2131888744);
        }
        return application.getString(2131888750) + String.valueOf(map.get("txt"));
    }
}
