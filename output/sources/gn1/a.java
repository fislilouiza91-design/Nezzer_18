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
import com.taobao.message.opensdk.component.msgflow.MessageFlowConstant;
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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final zm1.h f53778a;

    public a(zm1.h hVar) {
        this.f53778a = hVar;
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
        int i12 = messageDO.messageStatus;
        zm1.h hVar = this.f53778a;
        if (i12 == 13) {
            l.a(arrayList, BaseMonitor.COUNT_POINT_RESEND, hVar, 2131888978, arrayList2);
        }
        l.a(arrayList, "delete", hVar, 2131888976, arrayList2);
        if (messageDO.messageStatus != 13 && Math.abs(System.currentTimeMillis() - messageDO.sendTime) <= 120000 && messageVO.direction == 0) {
            l.a(arrayList, "recall", hVar, 2131888123, arrayList2);
        }
        this.f53778a.c(event, messageDO, arrayList, arrayList2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onEvent(Event event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "774476514")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("774476514", new Object[]{this, event})).booleanValue();
        }
        String str = event.name;
        str.getClass();
        if (str.equals(MessageFlowConstant.EVENT_LONG_CLICK_CONTENT)) {
            b(event, (MessageVO) event.object);
        } else if (str.equals(MessageFlowConstant.EVENT_CLICK_CONTENT)) {
            a((MessageVO) event.object);
            HashMap map = new HashMap();
            map.put(RemoteMessageConst.MSGID, ((MessageVO) event.object).code.getId());
            map.put("cardType", ((MessageVO) event.object).type);
            Content content = ((MessageVO) event.object).content;
            if (content instanceof ProductContent) {
                map.put("objectId", ((ProductContent) content).itemId);
            }
            Content content2 = ((MessageVO) event.object).content;
            if (content2 instanceof VoucherContent) {
                map.put("objectId", ((VoucherContent) content2).voucherId);
            }
            ConfigManager.getInstance().getMessageUTTrackProvider().onIMMonitorReport("IM_Card_Click", map);
        }
        return false;
    }
}
