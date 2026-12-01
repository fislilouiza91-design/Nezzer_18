package eo1;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.messageflow.message.sharecard.ShareContent;
import com.taobao.message.uicommon.model.MessageVO;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends gn1.a<ShareContent> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // gn1.a
    public final void a(MessageVO<ShareContent> messageVO) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1192603500")) {
            iSurgeon.surgeon$dispatch("1192603500", new Object[]{this, messageVO});
        } else {
            super.a(messageVO);
        }
    }
}
