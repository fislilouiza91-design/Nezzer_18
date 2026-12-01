package lo1;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.messageflow.message.wimocard.WimoContent;
import com.taobao.message.kit.util.I18NUtil;
import com.taobao.message.uicommon.listener.EventListener;
import com.taobao.message.uicommon.model.Event;
import com.taobao.message.uicommon.model.MessageVO;
import gn1.d;
import gn1.h;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b extends d<WimoContent, h> {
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
            if (InstrumentAPI.support(iSurgeon, "-693215515")) {
                iSurgeon.surgeon$dispatch("-693215515", new Object[]{this, view});
                return;
            }
            for (EventListener eventListener : b.this.getListenerList()) {
                Event event = new Event("message_click_content", this.a);
                event.arg0 = "click_event_more_orders";
                eventListener.onEvent(event);
            }
        }
    }

    /* JADX INFO: renamed from: lo1.b$b, reason: collision with other inner class name */
    public class ViewOnClickListenerC0099b implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ MessageVO a;

        public ViewOnClickListenerC0099b(MessageVO messageVO) {
            this.a = messageVO;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1591647940")) {
                iSurgeon.surgeon$dispatch("1591647940", new Object[]{this, view});
                return;
            }
            for (EventListener eventListener : b.this.getListenerList()) {
                Event event = new Event("message_click_content", this.a);
                event.arg0 = "click_event_package_detail";
                eventListener.onEvent(event);
            }
        }
    }

    @Override // gn1.d
    public final void a(h hVar, MessageVO<WimoContent> messageVO) {
        int i;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1470774778")) {
            iSurgeon.surgeon$dispatch("1470774778", new Object[]{this, hVar, messageVO});
            return;
        }
        WimoContent wimoContent = (WimoContent) messageVO.content;
        String str = wimoContent.sellerId;
        String str2 = wimoContent.buyerUserId;
        String str3 = wimoContent.pcTxt;
        String strOptString = wimoContent.title;
        String str4 = wimoContent.brandId;
        String str5 = wimoContent.orderId;
        String str6 = wimoContent.orderIcon;
        String str7 = wimoContent.orderTitle;
        String str8 = wimoContent.orderPrice;
        String str9 = wimoContent.orderCount;
        String str10 = wimoContent.orderStatus;
        String str11 = wimoContent.moreOrderViewAPPUrl4Buyer;
        String str12 = wimoContent.packageViewAPPUrl4Buyer;
        String str13 = wimoContent.packageViewPCUrl4Buyer;
        String str14 = wimoContent.action;
        String str15 = wimoContent.actionUrl;
        String str16 = wimoContent.orderDate;
        TextView textView = (TextView) hVar.T(2131368143);
        try {
            JSONObject jSONObject = new JSONObject(strOptString);
            strOptString = jSONObject.optString(I18NUtil.getCurrentLanguage().getCode(), jSONObject.optString("en", strOptString));
        } catch (Exception unused) {
        }
        RelativeLayout relativeLayout = (RelativeLayout) hVar.T(2131366023);
        try {
            int i2 = Integer.parseInt(str9);
            try {
                if (i2 > 1) {
                    relativeLayout.setVisibility(0);
                    hVar.T(2131368141).setVisibility(4);
                    hVar.T(2131368146).setVisibility(4);
                    i = i2 - 1;
                } else {
                    relativeLayout.setVisibility(8);
                    hVar.T(2131368141).setVisibility(0);
                    hVar.T(2131368146).setVisibility(0);
                    i = 1;
                }
            } catch (Exception unused2) {
            }
        } catch (Exception unused3) {
        }
        h hVarW = hVar.W(2131368143, strOptString + " #" + str5).U(2131364464, str6).W(2131368144, str7).W(2131368141, textView.getContext().getResources().getString(2131889107, str9)).W(2131368146, str8).W(2131368148, str10);
        StringBuilder sb = new StringBuilder("+");
        sb.append(i);
        hVarW.W(2131368023, sb.toString()).W(2131368142, textView.getContext().getResources().getString(2131889107, str9)).W(2131368147, str8).W(2131368145, textView.getContext().getResources().getString(2131889108, str16));
        hVar.V(2131362562, new a(messageVO));
        hVar.V(2131362563, new ViewOnClickListenerC0099b(messageVO));
    }

    @Override // gn1.d
    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1633218036")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1633218036", new Object[]{this})).intValue();
        }
        return 2131558939;
    }

    public final Object convert(Map map, Map map2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1646116924") ? (WimoContent) iSurgeon.surgeon$dispatch("1646116924", new Object[]{this, map, map2}) : new WimoContent().fromMap((Map<String, Object>) map);
    }

    public final boolean isSupportType(@NonNull MessageVO messageVO) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "252753846")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("252753846", new Object[]{this, messageVO})).booleanValue();
        }
        if (messageVO == null) {
            return false;
        }
        return TextUtils.equals(messageVO.type, String.valueOf(10009));
    }

    public final h onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "542996673") ? (h) iSurgeon.surgeon$dispatch("542996673", new Object[]{this, viewGroup, Integer.valueOf(i)}) : this.a.c(viewGroup, i, this);
    }
}
