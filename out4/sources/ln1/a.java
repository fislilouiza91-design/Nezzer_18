package ln1;

import android.taobao.windvane.jsbridge.WVCallBackContext;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.messageflow.message.ahe.jsbridge.MessageBus;
import com.lazada.msg.ui.component.messageflow.message.ahe.jsbridge.model.MessageReq;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // ln1.b
    public final boolean a(@Nullable WVCallBackContext wVCallBackContext, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1483870711")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1483870711", new Object[]{this, str, wVCallBackContext})).booleanValue();
        }
        if (str != null && str.length() != 0) {
            try {
                MessageReq messageReq = (MessageReq) JSON.parseObject(str, MessageReq.class);
                if (wVCallBackContext != null) {
                    MessageBus messageBusA = MessageBus.b.a();
                    String str2 = messageReq.messageId;
                    if (str2 == null) {
                        str2 = "";
                    }
                    wVCallBackContext.success(messageBusA.b(str2));
                }
                return true;
            } catch (Exception e) {
                if (wVCallBackContext != null) {
                    wVCallBackContext.error(e.getMessage());
                }
            }
        } else if (wVCallBackContext != null) {
            wVCallBackContext.error("params is null");
        }
        return false;
    }
}
