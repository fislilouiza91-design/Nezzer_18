package sn1;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.messageflow.message.coicard.CoiContent;
import com.taobao.message.uicommon.model.Event;
import com.taobao.message.uicommon.model.MessageVO;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends gn1.a<CoiContent> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // gn1.a
    public final boolean onEvent(Event event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1575997172")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1575997172", new Object[]{this, event})).booleanValue();
        }
        String str = event.name;
        str.getClass();
        if (str.equals("message_click_content") && ((MessageVO) event.object) != null) {
            String str2 = (String) event.arg0;
            if (!TextUtils.isEmpty(str2) && !str2.equals("click_event_change")) {
                str2.equals("click_event_confirm");
            }
        }
        return false;
    }
}
