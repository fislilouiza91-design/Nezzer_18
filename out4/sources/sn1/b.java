package sn1;

import android.graphics.Color;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.messageflow.message.coicard.CoiContent;
import com.taobao.message.common.inter.service.model.pdo.MessageDO;
import com.taobao.message.kit.util.I18NUtil;
import com.taobao.message.uicommon.listener.EventListener;
import com.taobao.message.uicommon.model.Event;
import com.taobao.message.uicommon.model.MessageVO;
import gn1.d;
import gn1.h;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b extends d<CoiContent, h> {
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
            if (InstrumentAPI.support(iSurgeon, "383035555")) {
                iSurgeon.surgeon$dispatch("383035555", new Object[]{this, view});
                return;
            }
            for (EventListener eventListener : b.this.getListenerList()) {
                Event event = new Event("message_click_content", this.a);
                event.arg0 = "click_event_change";
                eventListener.onEvent(event);
            }
        }
    }

    /* JADX INFO: renamed from: sn1.b$b, reason: collision with other inner class name */
    public class ViewOnClickListenerC0127b implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ MessageVO a;

        public ViewOnClickListenerC0127b(MessageVO messageVO) {
            this.a = messageVO;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1627068286")) {
                iSurgeon.surgeon$dispatch("-1627068286", new Object[]{this, view});
                return;
            }
            for (EventListener eventListener : b.this.getListenerList()) {
                Event event = new Event("message_click_content", this.a);
                event.arg0 = "click_event_confirm";
                eventListener.onEvent(event);
            }
        }
    }

    @Override // gn1.d
    public final void a(h hVar, MessageVO<CoiContent> messageVO) {
        int i;
        int i2;
        Map<String, String> map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1055515780")) {
            iSurgeon.surgeon$dispatch("-1055515780", new Object[]{this, hVar, messageVO});
            return;
        }
        CoiContent coiContent = (CoiContent) messageVO.content;
        String str = coiContent.sellerId;
        String str2 = coiContent.buyserUserId;
        String str3 = coiContent.pcTxt;
        String strOptString = coiContent.title;
        String str4 = coiContent.brandId;
        String str5 = coiContent.changeTxt;
        String str6 = coiContent.orderId;
        String str7 = coiContent.orderIcon;
        String str8 = coiContent.orderTitle;
        String str9 = coiContent.orderPrice;
        String str10 = coiContent.orderCount;
        String str11 = coiContent.addrUserName;
        String str12 = coiContent.addrDetail1;
        String str13 = coiContent.addrDetail2;
        String str14 = coiContent.addrCity;
        String str15 = coiContent.addrCountry;
        String str16 = coiContent.addrPhone;
        String str17 = coiContent.viewAPPUrl4Buyer;
        String str18 = coiContent.viewPCUrl4Buyer;
        String str19 = coiContent.action;
        String str20 = coiContent.actionUrl;
        boolean z = coiContent.isConfirm;
        try {
            JSONObject jSONObject = new JSONObject(strOptString);
            strOptString = jSONObject.optString(I18NUtil.getCurrentLanguage().getCode(), jSONObject.optString("en", strOptString));
        } catch (Exception unused) {
        }
        StringBuffer stringBuffer = new StringBuffer();
        if (!TextUtils.isEmpty(str11)) {
            stringBuffer.append(str11);
        }
        if (!TextUtils.isEmpty(str12)) {
            stringBuffer.append("\n");
            stringBuffer.append(str12);
        }
        if (!TextUtils.isEmpty(str14)) {
            stringBuffer.append("\n");
            stringBuffer.append(str14);
        }
        if (!TextUtils.isEmpty(str16)) {
            stringBuffer.append("\n");
            stringBuffer.append(str16);
        }
        String strReplace = stringBuffer.toString().replace("\\n", "\n");
        TextView textView = (TextView) hVar.T(2131362488);
        RelativeLayout relativeLayout = (RelativeLayout) hVar.T(2131366023);
        try {
            int i3 = Integer.parseInt(str10);
            try {
                if (i3 > 1) {
                    relativeLayout.setVisibility(0);
                    hVar.T(2131368141).setVisibility(4);
                    hVar.T(2131368146).setVisibility(4);
                    i = i3 - 1;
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
        hVar.U(2131364464, ((CoiContent) messageVO.content).orderIcon).W(2131367150, strOptString).W(2131368144, ((CoiContent) messageVO.content).orderTitle).W(2131368141, relativeLayout.getContext().getResources().getString(2131889107, str10)).W(2131368142, textView.getContext().getResources().getString(2131889107, str10)).W(2131368147, str9).W(2131368023, "+" + i).W(2131368146, ((CoiContent) messageVO.content).orderPrice);
        if (!TextUtils.isEmpty(strReplace) && !TextUtils.isEmpty(str11)) {
            SpannableString spannableString = new SpannableString(strReplace);
            int iIndexOf = strReplace.indexOf(str11);
            if (iIndexOf >= 0) {
                spannableString.setSpan(new StyleSpan(1), iIndexOf, str11.length(), 33);
                hVar.X(spannableString);
            }
        }
        hVar.V(2131362487, new a(messageVO));
        MessageDO messageDO = (MessageDO) messageVO.tag;
        hVar.T(2131362487).setVisibility(8);
        if (messageDO == null || (map = messageDO.localData) == null || !TextUtils.equals(map.get("confirm_status"), "1")) {
            i2 = 2131362488;
            textView.setBackgroundResource(2131233978);
            textView.setTextColor(Color.parseColor("#FFFFFF"));
            hVar.W(2131362488, textView.getContext().getString(2131888992));
        } else {
            textView.setBackgroundResource(2131233979);
            textView.setTextColor(Color.parseColor("#4B536E"));
            i2 = 2131362488;
            hVar.W(2131362488, textView.getContext().getString(2131888993));
        }
        hVar.V(i2, new ViewOnClickListenerC0127b(messageVO));
    }

    @Override // gn1.d
    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "944558410")) {
            return ((Integer) iSurgeon.surgeon$dispatch("944558410", new Object[]{this})).intValue();
        }
        return 2131558899;
    }

    public final Object convert(Map map, Map map2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "838335446") ? (CoiContent) iSurgeon.surgeon$dispatch("838335446", new Object[]{this, map, map2}) : new CoiContent().fromMap((Map<String, Object>) map);
    }

    public final boolean isSupportType(@NonNull MessageVO messageVO) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-292167436")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-292167436", new Object[]{this, messageVO})).booleanValue();
        }
        if (messageVO == null) {
            return false;
        }
        return TextUtils.equals("10010", messageVO.type);
    }

    public final h onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-538504509") ? (h) iSurgeon.surgeon$dispatch("-538504509", new Object[]{this, viewGroup, Integer.valueOf(i)}) : this.a.c(viewGroup, i, this);
    }
}
