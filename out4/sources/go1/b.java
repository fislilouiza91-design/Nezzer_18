package go1;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.messageflow.message.text.TextContent;
import com.taobao.message.uicommon.listener.OperationResultListener;
import com.taobao.message.uicommon.model.Event;
import com.taobao.message.uicommon.model.MessageVO;
import com.taobao.message.uicommon.model.OperationResultModel;
import zm1.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements OperationResultListener<String, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ MessageVO a;
    public final /* synthetic */ c b;

    public b(c cVar, MessageVO messageVO) {
        this.b = cVar;
        this.a = messageVO;
    }

    public final void onOperationFailed(int i, String str, OperationResultModel<String, Object> operationResultModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "843127285")) {
            iSurgeon.surgeon$dispatch("843127285", new Object[]{this, Integer.valueOf(i), str, operationResultModel});
        }
    }

    public final void onOperationSuccess(OperationResultModel<String, Object> operationResultModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "539023570")) {
            iSurgeon.surgeon$dispatch("539023570", new Object[]{this, operationResultModel});
            return;
        }
        String str = ((TextContent) this.a.content).title;
        c cVar = this.b;
        c.a(cVar, str);
        h hVar = cVar.a;
        if (hVar == null || hVar.a() == null) {
            return;
        }
        cVar.a.a().onEvent(new Event("event_long_click_copy"));
    }
}
