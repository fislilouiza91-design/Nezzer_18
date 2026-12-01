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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Application f57126a;

    @Override // com.taobao.message.ripple.IMessageSummaryTransform
    public final String getSummary(MessageDO messageDO, CallContext callContext) {
        MessageDO messageDO2 = messageDO;
        CallContext callContext2 = callContext;
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2097692204") ? (String) iSurgeon.surgeon$dispatch("-2097692204", new Object[]{this, messageDO2, callContext2}) : this.f57126a.getString(2131888748);
    }
}
