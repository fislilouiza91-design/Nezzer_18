package un1;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.facebook.l;
import com.taobao.accs.utl.BaseMonitor;
import com.taobao.message.common.inter.service.model.pdo.MessageDO;
import com.taobao.message.uicommon.listener.EventListener;
import com.taobao.message.uicommon.model.Event;
import com.taobao.message.uicommon.model.MessagePresenter;
import com.taobao.message.uicommon.model.MessageVO;
import java.util.ArrayList;
import zm1.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends MessagePresenter implements EventListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public h a;

    public final boolean onEvent(Event event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1171206862")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1171206862", new Object[]{this, event})).booleanValue();
        }
        String str = event.name;
        str.getClass();
        if (str.equals("message_long_click_content")) {
            MessageVO messageVO = (MessageVO) event.object;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1873236449")) {
                iSurgeon2.surgeon$dispatch("-1873236449", new Object[]{this, event, messageVO});
            } else {
                MessageDO messageDO = (MessageDO) messageVO.tag;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                int i = messageDO.messageStatus;
                h hVar = this.a;
                if (i == 13) {
                    l.a(arrayList, BaseMonitor.COUNT_POINT_RESEND, hVar, 2131888978, arrayList2);
                }
                l.a(arrayList, "delete", hVar, 2131888976, arrayList2);
                this.a.c(event, messageDO, arrayList, arrayList2, null);
            }
        }
        return false;
    }
}
