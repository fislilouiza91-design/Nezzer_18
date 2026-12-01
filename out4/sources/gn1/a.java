package gn1;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.facebook.l;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.lazada.msg.ui.component.messageflow.message.productcard.ProductContent;
import com.lazada.msg.ui.component.messageflow.message.voucher.VoucherContent;
import com.taobao.accs.utl.BaseMonitor;
import com.taobao.message.common.inter.service.model.pdo.MessageDO;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.uicommon.listener.EventListener;
import com.taobao.message.uicommon.model.Event;
import com.taobao.message.uicommon.model.MessagePresenter;
import com.taobao.message.uicommon.model.MessageVO;
import gn1.i;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class a<RichMessageContent extends i> extends MessagePresenter implements EventListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final zm1.h a;

    public a(zm1.h hVar) {
        this.a = hVar;
    }

    public void a(MessageVO<RichMessageContent> messageVO) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1151349727")) {
            iSurgeon.surgeon$dispatch("1151349727", new Object[]{this, messageVO});
        }
    }

    public void b(Event<MessageVO> event, MessageVO<RichMessageContent> messageVO) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "363053619")) {
            iSurgeon.surgeon$dispatch("363053619", new Object[]{this, event, messageVO});
            return;
        }
        MessageDO messageDO = (MessageDO) messageVO.tag;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = messageDO.messageStatus;
        zm1.h hVar = this.a;
        if (i == 13) {
            l.a(arrayList, BaseMonitor.COUNT_POINT_RESEND, hVar, 2131888978, arrayList2);
        }
        l.a(arrayList, "delete", hVar, 2131888976, arrayList2);
        if (messageDO.messageStatus != 13 && Math.abs(System.currentTimeMillis() - messageDO.sendTime) <= 120000 && messageVO.direction == 0) {
            l.a(arrayList, "recall", hVar, 2131888123, arrayList2);
        }
        this.a.c(event, messageDO, arrayList, arrayList2, null);
    }

    public boolean onEvent(Event event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "774476514")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("774476514", new Object[]{this, event})).booleanValue();
        }
        String str = event.name;
        str.getClass();
        if (str.equals("message_long_click_content")) {
            b(event, (MessageVO) event.object);
        } else if (str.equals("message_click_content")) {
            a((MessageVO) event.object);
            HashMap map = new HashMap();
            map.put(RemoteMessageConst.MSGID, ((MessageVO) event.object).code.getId());
            map.put("cardType", ((MessageVO) event.object).type);
            Object obj = ((MessageVO) event.object).content;
            if (obj instanceof ProductContent) {
                map.put("objectId", ((ProductContent) obj).itemId);
            }
            Object obj2 = ((MessageVO) event.object).content;
            if (obj2 instanceof VoucherContent) {
                map.put("objectId", ((VoucherContent) obj2).voucherId);
            }
            ConfigManager.getInstance().getMessageUTTrackProvider().onIMMonitorReport("IM_Card_Click", map);
        }
        return false;
    }
}
