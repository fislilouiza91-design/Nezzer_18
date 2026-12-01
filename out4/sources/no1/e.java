package no1;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.quickreplypanel.QuickReplyPanel;
import com.lazada.msg.ui.component.quickreplypanel.beans.QuickReplyInfo;
import com.taobao.message.uicommon.model.Event;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ QuickReplyPanel a;

    public e(QuickReplyPanel quickReplyPanel) {
        this.a = quickReplyPanel;
    }

    public final void a(QuickReplyInfo quickReplyInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "546703585")) {
            iSurgeon.surgeon$dispatch("546703585", new Object[]{this, quickReplyInfo});
            return;
        }
        if (quickReplyInfo == null || TextUtils.isEmpty(quickReplyInfo.getTxt())) {
            return;
        }
        QuickReplyPanel quickReplyPanel = this.a;
        if (quickReplyPanel.f != null) {
            ((oo1.a) quickReplyPanel.f).h(quickReplyPanel.l, quickReplyPanel.k, quickReplyInfo, quickReplyPanel.h);
        }
        Event<?> event = new Event<>(QuickReplyPanel.EVENT_QUICK_REPLY_BTN_DEFAULT);
        event.arg0 = quickReplyInfo;
        quickReplyPanel.dispatch(event);
    }
}
