package ho1;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.messageflow.message.tpcard.TPCContent;
import com.taobao.message.kit.util.I18NUtil;
import com.taobao.message.uicommon.listener.EventListener;
import com.taobao.message.uicommon.model.Event;
import com.taobao.message.uicommon.model.MessageVO;
import gn1.h;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d extends gn1.c<TPCContent, h> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public class a implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ MessageVO a;

        public a(MessageVO messageVO) {
            this.a = messageVO;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2027403144")) {
                iSurgeon.surgeon$dispatch("-2027403144", new Object[]{this, view});
                return;
            }
            for (EventListener eventListener : d.this.getListenerList()) {
                Event event = new Event("message_click_content", this.a);
                event.arg0 = "click_event_pay_now";
                eventListener.onEvent(event);
            }
        }
    }

    @Override // gn1.c
    public final void a(h hVar, MessageVO<TPCContent> messageVO, int i) {
        int iIntValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1724627036")) {
            iSurgeon.surgeon$dispatch("1724627036", new Object[]{this, hVar, messageVO, Integer.valueOf(i)});
            return;
        }
        TPCContent tPCContent = (TPCContent) messageVO.content;
        String str = tPCContent.sellerId;
        String str2 = tPCContent.buyerUserId;
        String str3 = tPCContent.pcTxt;
        String strOptString = tPCContent.title;
        String str4 = tPCContent.brandId;
        String str5 = tPCContent.orderId;
        String str6 = tPCContent.subOrderIcon;
        String str7 = tPCContent.subOrderTitle;
        String str8 = tPCContent.subOrderSKU;
        String str9 = tPCContent.subOrderCount;
        String str10 = tPCContent.orderStatus;
        String str11 = tPCContent.orderDate;
        String str12 = tPCContent.orderPrice;
        String str13 = tPCContent.toPayAPPUrl4Buyer;
        String str14 = tPCContent.toPayPCUrl4Buyer;
        String str15 = tPCContent.totalItem;
        String str16 = tPCContent.otherCount;
        try {
            JSONObject jSONObject = new JSONObject(strOptString);
            strOptString = jSONObject.optString(I18NUtil.getCurrentLanguage().getCode(), jSONObject.optString("en", strOptString));
        } catch (Exception e) {
            e.printStackTrace();
        }
        h hVarW = hVar.W(2131368092, strOptString).U(2131364445, str6).W(2131368091, str7).W(2131368090, str8).W(2131368093, this.a.g().getString(2131889081) + str15);
        StringBuilder sb = new StringBuilder("+");
        sb.append(str16);
        hVarW.W(2131368089, sb.toString()).W(2131368087, this.a.g().getString(2131889079) + str11).W(2131368088, str12);
        try {
            iIntValue = Integer.valueOf(str15).intValue();
        } catch (Exception e2) {
            e2.printStackTrace();
            iIntValue = 0;
        }
        if (iIntValue > 1) {
            hVar.T(2131366081).setVisibility(0);
        } else {
            hVar.T(2131366081).setVisibility(8);
        }
        if (km1.a.b().h()) {
            hVar.W(2131362720, this.a.g().getString(2131889082));
        } else {
            hVar.W(2131362720, this.a.g().getString(2131889080));
        }
        hVar.T(2131362720).setOnClickListener(new a(messageVO));
    }

    @Override // gn1.c
    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-830912673")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-830912673", new Object[]{this})).intValue();
        }
        return 2131558934;
    }

    public final Object convert(Map map, Map map2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2086332488") ? (TPCContent) iSurgeon.surgeon$dispatch("-2086332488", new Object[]{this, map, map2}) : new TPCContent().fromMap((Map<String, Object>) map);
    }

    public final boolean isSupportType(@NonNull MessageVO messageVO) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1169677833")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1169677833", new Object[]{this, messageVO})).booleanValue();
        }
        if (messageVO == null) {
            return false;
        }
        return TextUtils.equals(messageVO.type, String.valueOf(10011));
    }

    public final h onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-495280242") ? (h) iSurgeon.surgeon$dispatch("-495280242", new Object[]{this, viewGroup, Integer.valueOf(i)}) : this.a.c(viewGroup, i, this);
    }
}
