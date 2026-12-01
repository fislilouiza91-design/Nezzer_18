package ho1;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.messageflow.message.tpcard.TPCContent;
import com.lazada.msg.ui.data.model.CardType;
import com.taobao.message.kit.util.I18NUtil;
import com.taobao.message.uicommon.listener.EventListener;
import com.taobao.message.uicommon.model.Event;
import com.taobao.message.uicommon.model.MessageVO;
import gn1.h;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends gn1.c<TPCContent, h> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: ho1.a$a, reason: collision with other inner class name */
    public class ViewOnClickListenerC0084a implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ MessageVO a;

        public ViewOnClickListenerC0084a(MessageVO messageVO) {
            this.a = messageVO;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-647411500")) {
                iSurgeon.surgeon$dispatch("-647411500", new Object[]{this, view});
                return;
            }
            for (EventListener eventListener : a.this.getListenerList()) {
                Event event = new Event("message_click_content", this.a);
                event.arg0 = "click_event_tpc_left";
                eventListener.onEvent(event);
            }
        }
    }

    public class b implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ MessageVO a;

        public b(MessageVO messageVO) {
            this.a = messageVO;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1637451955")) {
                iSurgeon.surgeon$dispatch("1637451955", new Object[]{this, view});
                return;
            }
            for (EventListener eventListener : a.this.getListenerList()) {
                Event event = new Event("message_click_content", this.a);
                event.arg0 = "click_event_tpc_right";
                eventListener.onEvent(event);
            }
        }
    }

    @Override // gn1.c
    public final void a(h hVar, MessageVO<TPCContent> messageVO, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-459547976")) {
            iSurgeon.surgeon$dispatch("-459547976", new Object[]{this, hVar, messageVO, Integer.valueOf(i)});
            return;
        }
        TPCContent tPCContent = (TPCContent) messageVO.content;
        String str = tPCContent.sellerId;
        String str2 = tPCContent.buyerUserId;
        String str3 = tPCContent.pcTxt;
        String str4 = tPCContent.title;
        String str5 = tPCContent.brandId;
        String str6 = tPCContent.orderId;
        String str7 = tPCContent.subOrderIcon;
        String str8 = tPCContent.subOrderTitle;
        String str9 = tPCContent.subOrderSKU;
        String str10 = tPCContent.subOrderCount;
        String str11 = tPCContent.orderStatus;
        String str12 = tPCContent.orderDate;
        String str13 = tPCContent.orderPrice;
        String str14 = tPCContent.toPayAPPUrl4Buyer;
        String str15 = tPCContent.toPayPCUrl4Buyer;
        String str16 = tPCContent.totalItem;
        String str17 = tPCContent.otherCount;
        String code = I18NUtil.getCurrentLanguage().getCode();
        hVar.W(2131363980, d(code, str4)).U(2131363977, ((TPCContent) messageVO.content).iconUrl).W(2131363978, ((TPCContent) messageVO.content).itemTxt).W(2131363976, ((TPCContent) messageVO.content).itemSize + d(code, ((TPCContent) messageVO.content).itemStr)).W(2131363979, d(code, ((TPCContent) messageVO.content).priceLabel) + ((TPCContent) messageVO.content).priceStr).W(2131363974, d(code, ((TPCContent) messageVO.content).buttonLeftLabel)).W(2131363975, d(code, ((TPCContent) messageVO.content).buttonRightLabel));
        LinearLayout linearLayout = (LinearLayout) hVar.T(2131366106);
        List<ho1.b> list = ((TPCContent) messageVO.content).attributeInfos;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1490514884")) {
            iSurgeon2.surgeon$dispatch("1490514884", new Object[]{this, list, linearLayout});
        } else if (linearLayout != null && list != null && !list.isEmpty()) {
            String code2 = I18NUtil.getCurrentLanguage().getCode();
            linearLayout.removeAllViews();
            for (int i2 = 0; i2 < list.size(); i2++) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                View viewInflate = InstrumentAPI.support(iSurgeon3, "1811447393") ? (View) iSurgeon3.surgeon$dispatch("1811447393", new Object[]{this, linearLayout}) : LayoutInflater.from(linearLayout.getContext()).inflate(2131558933, (ViewGroup) null, false);
                TextView textView = (TextView) viewInflate.findViewById(2131366928);
                TextView textView2 = (TextView) viewInflate.findViewById(2131366929);
                textView.setText(d(code2, list.get(i2).a()));
                textView2.setText(d(code2, list.get(i2).b()));
                linearLayout.addView(viewInflate);
            }
        }
        hVar.T(2131363974).setOnClickListener(new ViewOnClickListenerC0084a(messageVO));
        hVar.T(2131363975).setOnClickListener(new b(messageVO));
    }

    @Override // gn1.c
    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-183383365")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-183383365", new Object[]{this})).intValue();
        }
        return 2131558897;
    }

    public final Object convert(Map map, Map map2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "924345820") ? (TPCContent) iSurgeon.surgeon$dispatch("924345820", new Object[]{this, map, map2}) : new TPCContent().fromMap((Map<String, Object>) map);
    }

    public final String d(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1308994101")) {
            return (String) iSurgeon.surgeon$dispatch("-1308994101", new Object[]{this, str, str2});
        }
        try {
            JSONObject jSONObject = new JSONObject(str2);
            return jSONObject.optString(str, jSONObject.optString("en", str2));
        } catch (Exception unused) {
            return str2;
        }
    }

    public final boolean isSupportType(@NonNull MessageVO messageVO) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1944114533")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1944114533", new Object[]{this, messageVO})).booleanValue();
        }
        if (messageVO == null) {
            return false;
        }
        return TextUtils.equals(messageVO.type, String.valueOf(CardType.URGE_PAY));
    }

    public final h onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1977892174") ? (h) iSurgeon.surgeon$dispatch("-1977892174", new Object[]{this, viewGroup, Integer.valueOf(i)}) : this.a.c(viewGroup, i, this);
    }
}
