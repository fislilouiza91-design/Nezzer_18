package zm1;

import android.text.TextUtils;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.fragment.MessageListFragment;
import com.taobao.message.common.inter.service.model.pdo.MessageDO;
import com.taobao.message.opensdk.component.msgflow.FeaturePresenter;
import com.taobao.message.opensdk.component.msgflow.MessageFlowView;
import com.taobao.message.uicommon.listener.EventListener;
import com.taobao.message.uicommon.model.Event;
import com.taobao.message.uicommon.model.MessageVO;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e extends FeaturePresenter implements EventListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public FragmentActivity a;
    public f b;
    public MessageFlowView c;
    public EventListener d;
    public MessageListFragment e;
    public HashSet f;

    public final void a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1938092430")) {
            iSurgeon.surgeon$dispatch("-1938092430", new Object[]{this, str});
            return;
        }
        if (str == null || str.trim().length() <= 0) {
            return;
        }
        MessageDO messageDOE = hp1.a.e(str, "", null);
        ArrayList arrayList = new ArrayList();
        arrayList.add(messageDOE);
        this.e.H(arrayList);
    }

    public final void b(EventListener eventListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1281442658")) {
            iSurgeon.surgeon$dispatch("-1281442658", new Object[]{this, eventListener});
        } else {
            this.d = eventListener;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final boolean onEvent(Event event) {
        Map<String, Object> map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1347125786")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1347125786", new Object[]{this, event})).booleanValue();
        }
        EventListener eventListener = this.d;
        if (eventListener != null && eventListener.onEvent(event)) {
            if (TextUtils.equals(event.name, "click_event_coi_dialog_send")) {
                a(event.object.toString());
            }
            return true;
        }
        String str = event.name;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (!(InstrumentAPI.support(iSurgeon2, "-997418649") ? ((Boolean) iSurgeon2.surgeon$dispatch("-997418649", new Object[]{this, str})).booleanValue() : this.f.contains(str))) {
            String str2 = event.name;
            str2.getClass();
            switch (str2) {
                case "click_event_coi_dialog_send":
                    a(event.object.toString());
                    return false;
                case "message_click_resend":
                    MessageVO messageVO = (MessageVO) event.object;
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-1731753479")) {
                        iSurgeon3.surgeon$dispatch("-1731753479", new Object[]{this, messageVO});
                        return false;
                    }
                    MessageDO messageDO = (MessageDO) messageVO.tag;
                    if (messageDO != null && 2 == messageVO.status && (((map = messageDO.bodyExt) == null || !map.containsKey("warn") || !"true".equals(messageDO.bodyExt.get("warn"))) && messageDO.messageStatus != 2)) {
                        AlertDialog alertDialogCreate = new AlertDialog.Builder(this.a).setItems(2130903060, new d(this, messageVO)).create();
                        alertDialogCreate.setCanceledOnTouchOutside(false);
                        alertDialogCreate.show();
                    }
                    break;
                    break;
                case "message_click_headimg":
                    MessageVO messageVO2 = (MessageVO) event.object;
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "-844863650")) {
                        iSurgeon4.surgeon$dispatch("-844863650", new Object[]{this, messageVO2});
                        return false;
                    }
                    return false;
                case "event_long_click_translation":
                    this.c.notifyDataSetChanged(false);
                    return false;
            }
        }
        return false;
    }
}
