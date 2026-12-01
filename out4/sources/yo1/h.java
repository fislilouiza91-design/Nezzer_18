package yo1;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.orm_common.model.ChatMessageBody;
import com.taobao.message.ripple.datasource.dataobject.Message;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h implements c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // yo1.c
    public final boolean a(Message message) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1461923675")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1461923675", new Object[]{this, message})).booleanValue();
        }
        if (message.getBody() != null && (message.getBody() instanceof ChatMessageBody)) {
            ChatMessageBody chatMessageBody = (ChatMessageBody) message.getBody();
            StringBuilder sb = new StringBuilder("message.readStatus = ");
            sb.append(chatMessageBody.getReadStatus() == 0);
            MessageLog.d("notifyFilter", sb.toString());
            if (chatMessageBody.getReadStatus() != 0) {
                return false;
            }
        }
        return true;
    }
}
