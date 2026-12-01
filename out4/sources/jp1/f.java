package jp1;

import android.app.Application;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.common.inter.service.model.pdo.MessageDO;
import com.taobao.message.ripple.IMessageSummaryTransform;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f implements IMessageSummaryTransform<MessageDO, CallContext> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public Application a;

    public final String getSummary(Object obj, Object obj2) {
        MessageDO messageDO = (MessageDO) obj;
        CallContext callContext = (CallContext) obj2;
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2097692204") ? (String) iSurgeon.surgeon$dispatch("-2097692204", new Object[]{this, messageDO, callContext}) : this.a.getString(2131888748);
    }
}
