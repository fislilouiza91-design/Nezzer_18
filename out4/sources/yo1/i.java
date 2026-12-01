package yo1;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.orm_common.model.ChatMessageBody;
import com.taobao.message.ripple.datasource.dataobject.Message;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i implements c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // yo1.c
    public final boolean a(Message message) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1596908773")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1596908773", new Object[]{this, message})).booleanValue();
        }
        if (message.getBody() != null && (message.getBody() instanceof ChatMessageBody)) {
            MessageLog.d("notifyFilter", "templateType = " + ((ChatMessageBody) message.getBody()).getTemplateType());
            if (((ChatMessageBody) message.getBody()).getTemplateType() != 2) {
                return true;
            }
        }
        return false;
    }
}
