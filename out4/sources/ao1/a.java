package ao1;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.lazada.msg.ui.component.messageflow.message.productlist.ProductInfo;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.uicommon.listener.EventListener;
import com.taobao.message.uicommon.model.Event;
import com.taobao.message.uicommon.model.MessageVO;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ MessageVO a;
    public final /* synthetic */ ProductInfo b;
    public final /* synthetic */ b c;

    public a(b bVar, MessageVO messageVO, ProductInfo productInfo) {
        this.c = bVar;
        this.a = messageVO;
        this.b = productInfo;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "604984943")) {
            iSurgeon.surgeon$dispatch("604984943", new Object[]{this, view});
            return;
        }
        Iterator it = this.c.getListenerList().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            ProductInfo productInfo = this.b;
            MessageVO messageVO = this.a;
            if (!zHasNext) {
                HashMap map = new HashMap();
                map.put(RemoteMessageConst.MSGID, messageVO.code.getId());
                map.put("cardType", messageVO.type);
                map.put("objectId", productInfo.getProdId());
                ConfigManager.getInstance().getMessageUTTrackProvider().onIMMonitorReport("IM_Card_Click", map);
                return;
            }
            EventListener eventListener = (EventListener) it.next();
            Event event = new Event("message_click_content", messageVO);
            event.arg0 = "click_event_productlist_item";
            event.arg1 = productInfo.getProdUrlForAPP();
            eventListener.onEvent(event);
        }
    }
}
