package hn1;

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
import com.lazada.msg.ui.component.messageflow.message.coicard.CoiContent;
import com.taobao.message.kit.util.I18NUtil;
import com.taobao.message.uicommon.listener.EventListener;
import com.taobao.message.uicommon.model.Event;
import com.taobao.message.uicommon.model.MessageVO;
import gn1.d;
import gn1.h;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends d<CoiContent, h> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String d;

    /* JADX INFO: renamed from: hn1.a$a, reason: collision with other inner class name */
    public class ViewOnClickListenerC0081a implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ View a;
        public final /* synthetic */ MessageVO b;

        /* JADX INFO: renamed from: hn1.a$a$a, reason: collision with other inner class name */
        public class C0082a implements c.b {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public final /* synthetic */ c a;

            /* JADX INFO: renamed from: hn1.a$a$a$a, reason: collision with other inner class name */
            public class RunnableC0083a implements Runnable {
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public RunnableC0083a() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-1087341233")) {
                        iSurgeon.surgeon$dispatch("-1087341233", new Object[]{this});
                        return;
                    }
                    C0082a c0082a = C0082a.this;
                    c cVar = c0082a.a;
                    if (cVar != null) {
                        ViewOnClickListenerC0081a viewOnClickListenerC0081a = ViewOnClickListenerC0081a.this;
                        Object obj = viewOnClickListenerC0081a.b.content;
                        cVar.a(((CoiContent) obj).appActionUrl, ((CoiContent) obj).action, a.this.d);
                    }
                }
            }

            public C0082a(c cVar) {
                this.a = cVar;
            }

            @Override // hn1.c.b
            public final void a(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-814520973")) {
                    iSurgeon.surgeon$dispatch("-814520973", new Object[]{this, str});
                    return;
                }
                Event event = new Event("click_event_coi_dialog_send", str);
                ViewOnClickListenerC0081a viewOnClickListenerC0081a = ViewOnClickListenerC0081a.this;
                Iterator it = a.this.getListenerList().iterator();
                while (it.hasNext()) {
                    ((EventListener) it.next()).onEvent(event);
                }
                View view = viewOnClickListenerC0081a.a;
                if (view != null) {
                    view.postDelayed(new RunnableC0083a(), 1000L);
                }
            }
        }

        public ViewOnClickListenerC0081a(View view, MessageVO messageVO) {
            this.a = view;
            this.b = messageVO;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1007187045")) {
                iSurgeon.surgeon$dispatch("-1007187045", new Object[]{this, view});
                return;
            }
            c cVar = new c(this.a.getContext());
            cVar.c(new C0082a(cVar));
            cVar.show();
        }
    }

    @Override // gn1.d
    public final void a(h hVar, MessageVO<CoiContent> messageVO) {
        char c;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1964878460")) {
            iSurgeon.surgeon$dispatch("-1964878460", new Object[]{this, hVar, messageVO});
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
            c = 0;
            try {
                strOptString = jSONObject.optString(I18NUtil.getCurrentLanguage().getCode(), jSONObject.optString("en", strOptString));
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            c = 0;
        }
        TextView textView = (TextView) hVar.T(2131363992);
        hVar.W(2131363993, strOptString).U(2131363989, str7).W(2131363990, textView.getContext().getString(2131888089) + str6).W(2131363991, textView.getContext().getString(2131888090) + str10).W(2131363992, textView.getContext().getString(2131888092) + str9).W(2131363985, str11).W(2131363988, str16).W(2131363994, str13);
        View viewT = hVar.T(2131363986);
        String string = textView.getText().toString();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "798989760")) {
            Object[] objArr = new Object[4];
            objArr[c] = this;
            objArr[1] = textView;
            objArr[2] = str9;
            objArr[3] = string;
            iSurgeon2.surgeon$dispatch("798989760", objArr);
        } else {
            try {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int iIndexOf = string.toLowerCase().indexOf(str9.toLowerCase());
                spannableStringBuilder.setSpan(new ForegroundColorSpan(textView.getContext().getResources().getColor(2131099996)), iIndexOf, str9.length() + iIndexOf, 33);
                spannableStringBuilder.setSpan(new StyleSpan(1), iIndexOf, str9.length() + iIndexOf, 33);
                textView.setText(spannableStringBuilder);
            } catch (Exception unused3) {
                textView.setText(string);
            }
        }
        viewT.setOnClickListener(new ViewOnClickListenerC0081a(viewT, messageVO));
    }

    @Override // gn1.d
    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1562937922")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1562937922", new Object[]{this})).intValue();
        }
        return 2131558900;
    }

    public final void c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "792970235")) {
            iSurgeon.surgeon$dispatch("792970235", new Object[]{this, str});
        } else {
            this.d = str;
        }
    }

    public final Object convert(Map map, Map map2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1070754510") ? (CoiContent) iSurgeon.surgeon$dispatch("1070754510", new Object[]{this, map, map2}) : new CoiContent().fromMap((Map<String, Object>) map);
    }

    public final boolean isSupportType(@NonNull MessageVO messageVO) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "914571756")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("914571756", new Object[]{this, messageVO})).booleanValue();
        }
        if (messageVO == null) {
            return false;
        }
        return TextUtils.equals("10010", messageVO.type);
    }

    public final h onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-963428661") ? (h) iSurgeon.surgeon$dispatch("-963428661", new Object[]{this, viewGroup, Integer.valueOf(i)}) : this.a.c(viewGroup, i, this);
    }
}
