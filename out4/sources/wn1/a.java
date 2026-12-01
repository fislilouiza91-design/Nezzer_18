package wn1;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.facebook.l;
import com.taobao.accs.utl.BaseMonitor;
import com.taobao.message.common.inter.service.BaseMessageService;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.common.inter.service.model.pdo.MessageDO;
import com.taobao.message.platform.ServiceBus;
import com.taobao.message.uicommon.listener.EventListener;
import com.taobao.message.uicommon.model.Event;
import com.taobao.message.uicommon.model.MessagePresenter;
import com.taobao.message.uicommon.model.MessageVO;
import java.util.ArrayList;
import java.util.HashMap;
import zm1.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends MessagePresenter implements EventListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String a;
    public h b;

    public final boolean onEvent(Event event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2038375032")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2038375032", new Object[]{this, event})).booleanValue();
        }
        String str = event.name;
        str.getClass();
        if (str.equals("message_long_click_content")) {
            MessageVO messageVO = (MessageVO) event.object;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1517100327")) {
                iSurgeon2.surgeon$dispatch("-1517100327", new Object[]{this, event, messageVO});
            } else {
                MessageDO messageDO = (MessageDO) messageVO.tag;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                int i = messageDO.messageStatus;
                h hVar = this.b;
                if (i == 13) {
                    l.a(arrayList, BaseMonitor.COUNT_POINT_RESEND, hVar, 2131888978, arrayList2);
                }
                l.a(arrayList, "delete", hVar, 2131888976, arrayList2);
                if (messageDO.messageStatus != 13 && Math.abs(System.currentTimeMillis() - messageDO.sendTime) <= 120000 && messageVO.direction == 0) {
                    l.a(arrayList, "recall", hVar, 2131888123, arrayList2);
                }
                this.b.c(event, messageDO, arrayList, arrayList2, null);
            }
        } else if (str.equals("aus_get_url")) {
            MessageDO messageDO2 = (MessageDO) ((MessageVO) event.object).tag;
            String str2 = (String) event.arg1;
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1879353395")) {
                iSurgeon3.surgeon$dispatch("-1879353395", new Object[]{this, messageDO2, str2});
            } else if (messageDO2 != null && !TextUtils.isEmpty(str2)) {
                ArrayList arrayList3 = new ArrayList();
                if (messageDO2.localData == null) {
                    messageDO2.localData = new HashMap();
                }
                messageDO2.localData.put("realImageUrl", str2);
                arrayList3.add(messageDO2);
                String str3 = this.a;
                ((BaseMessageService) ServiceBus.getInstance().get(BaseMessageService.class, str3)).updateMessageList(arrayList3, null, CallContext.obtain(str3));
            }
        }
        return false;
    }
}
