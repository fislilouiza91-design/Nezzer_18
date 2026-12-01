package jp1;

import android.app.Application;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.common.inter.service.model.pdo.MessageDO;
import com.taobao.message.ripple.IMessageSummaryTransform;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h implements IMessageSummaryTransform<MessageDO, CallContext> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Application f57128a;

    @Override // com.taobao.message.ripple.IMessageSummaryTransform
    public final String getSummary(MessageDO messageDO, CallContext callContext) {
        Map<String, Object> map;
        MessageDO messageDO2 = messageDO;
        CallContext callContext2 = callContext;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "221731184")) {
            return (String) iSurgeon.surgeon$dispatch("221731184", new Object[]{this, messageDO2, callContext2});
        }
        return (messageDO2 == null || (map = messageDO2.messageData) == null) ? this.f57128a.getString(2131888744) : String.valueOf(map.get("txt"));
    }
}
