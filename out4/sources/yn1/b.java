package yn1;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.messageflow.message.presale.PreSaleContent;
import com.taobao.message.kit.util.I18NUtil;
import com.taobao.message.uicommon.listener.EventListener;
import com.taobao.message.uicommon.model.Event;
import com.taobao.message.uicommon.model.MessageVO;
import gn1.d;
import gn1.h;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b extends d<PreSaleContent, h> {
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
            if (InstrumentAPI.support(iSurgeon, "-99978611")) {
                iSurgeon.surgeon$dispatch("-99978611", new Object[]{this, view});
                return;
            }
            for (EventListener eventListener : b.this.getListenerList()) {
                Event event = new Event("message_click_content", this.a);
                event.arg0 = "click_event_presale_paynow";
                eventListener.onEvent(event);
            }
        }
    }

    /* JADX INFO: renamed from: yn1.b$b, reason: collision with other inner class name */
    public class ViewOnClickListenerC0147b implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ MessageVO a;

        public ViewOnClickListenerC0147b(MessageVO messageVO) {
            this.a = messageVO;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2110082452")) {
                iSurgeon.surgeon$dispatch("-2110082452", new Object[]{this, view});
                return;
            }
            for (EventListener eventListener : b.this.getListenerList()) {
                Event event = new Event("message_click_content", this.a);
                event.arg0 = "click_event_presale_vieworder";
                eventListener.onEvent(event);
            }
        }
    }

    @Override // gn1.d
    public final void a(h hVar, MessageVO<PreSaleContent> messageVO) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "91457874")) {
            iSurgeon.surgeon$dispatch("91457874", new Object[]{this, hVar, messageVO});
            return;
        }
        PreSaleContent preSaleContent = (PreSaleContent) messageVO.content;
        String str = preSaleContent.cardType;
        String str2 = preSaleContent.masterUserId;
        String str3 = preSaleContent.fromAccountId;
        String str4 = preSaleContent.fromAccountType;
        String str5 = preSaleContent.toAccountId;
        String str6 = preSaleContent.toAccountType;
        String str7 = preSaleContent.title;
        String str8 = preSaleContent.imageUrl;
        String str9 = preSaleContent.itemTitle;
        String str10 = preSaleContent.itemSku;
        String str11 = preSaleContent.orderId;
        String str12 = preSaleContent.orderStatusLabel;
        String str13 = preSaleContent.orderStatusValue;
        String str14 = preSaleContent.orderValidUnitlLabel;
        String str15 = preSaleContent.orderValidUnitlValue;
        String str16 = preSaleContent.orderRTimeLabel;
        String str17 = preSaleContent.orderRTimeValue;
        String str18 = preSaleContent.orderDepositeLabel;
        String str19 = preSaleContent.orderDepositeValue;
        String str20 = preSaleContent.button1Txt;
        String str21 = preSaleContent.button1UrlAppBuyer;
        String str22 = preSaleContent.button1UrlAppSeller;
        String str23 = preSaleContent.button2Txt;
        String str24 = preSaleContent.button2UrlAppBuyer;
        String str25 = preSaleContent.button2UrlAppSeller;
        String code = I18NUtil.getCurrentLanguage().getCode();
        String strC = c(code, str13);
        String strC2 = c(code, str15);
        String strC3 = c(code, str17);
        String strC4 = c(code, str19);
        hVar.Y(2131367743, c(code, str7)).Y(2131367742, str9).Y(2131367741, str10).Y(2131367739, c(code, str12) + strC).Y(2131367740, c(code, str14) + strC2).Y(2131367738, c(code, str16) + strC3).Y(2131367737, c(code, str18) + strC4);
        hVar.U(2131364338, str8);
        TextView textView = (TextView) hVar.T(2131362722);
        TextView textView2 = (TextView) hVar.T(2131362721);
        TextView textView3 = (TextView) hVar.T(2131367743);
        TextView textView4 = (TextView) hVar.T(2131367739);
        TextView textView5 = (TextView) hVar.T(2131367740);
        TextView textView6 = (TextView) hVar.T(2131367738);
        TextView textView7 = (TextView) hVar.T(2131367737);
        d(textView3, c(code, str7), -1);
        d(textView4, strC, -1);
        d(textView5, strC2, -1);
        d(textView6, strC3, -1);
        d(textView7, strC4, 2131099999);
        textView.setText(c(code, str20));
        textView2.setText(c(code, str23));
        textView2.setOnClickListener(new a(messageVO));
        textView.setOnClickListener(new ViewOnClickListenerC0147b(messageVO));
    }

    @Override // gn1.d
    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1951393868")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1951393868", new Object[]{this})).intValue();
        }
        return 2131558925;
    }

    public final String c(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "608014980")) {
            return (String) iSurgeon.surgeon$dispatch("608014980", new Object[]{this, str, str2});
        }
        try {
            JSONObject jSONObject = new JSONObject(str2);
            return jSONObject.optString(str, jSONObject.optString("en", str2));
        } catch (Exception unused) {
            return str2;
        }
    }

    public final Object convert(Map map, Map map2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1355118250") ? (PreSaleContent) iSurgeon.surgeon$dispatch("1355118250", new Object[]{this, map, map2}) : new PreSaleContent().fromMap((Map<String, Object>) map);
    }

    public final void d(TextView textView, String str, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2023910757")) {
            iSurgeon.surgeon$dispatch("-2023910757", new Object[]{this, textView, str, Integer.valueOf(i)});
            return;
        }
        if (textView == null || TextUtils.isEmpty(textView.getText().toString())) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(textView.getText().toString());
            int iIndexOf = textView.getText().toString().toLowerCase().indexOf(str.toLowerCase());
            if (i > 0) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(textView.getContext().getResources().getColor(i)), iIndexOf, str.length() + iIndexOf, 33);
            }
            spannableStringBuilder.setSpan(new StyleSpan(1), iIndexOf, str.length() + iIndexOf, 33);
            textView.setText(spannableStringBuilder);
        } catch (Exception unused) {
        }
    }

    public final boolean isSupportType(@NonNull MessageVO messageVO) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-385026722")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-385026722", new Object[]{this, messageVO})).booleanValue();
        }
        if (messageVO == null) {
            return false;
        }
        return TextUtils.equals(messageVO.type, String.valueOf(10020));
    }

    public final h onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1338993177") ? (h) iSurgeon.surgeon$dispatch("1338993177", new Object[]{this, viewGroup, Integer.valueOf(i)}) : this.a.c(viewGroup, i, this);
    }
}
