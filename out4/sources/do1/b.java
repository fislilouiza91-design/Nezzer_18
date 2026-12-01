package do1;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.messageflow.message.rtmcard.RtmContent;
import com.taobao.message.kit.util.I18NUtil;
import com.taobao.message.uicommon.model.MessageVO;
import gn1.c;
import gn1.h;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b extends c<RtmContent, h> {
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
            if (InstrumentAPI.support(iSurgeon, "336241791")) {
                iSurgeon.surgeon$dispatch("336241791", new Object[]{this, view});
            } else {
                b.this.c(this.a);
            }
        }
    }

    @Override // gn1.c
    public final void a(h hVar, MessageVO<RtmContent> messageVO, int i) {
        String strOptString;
        int iIntValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "421471459")) {
            iSurgeon.surgeon$dispatch("421471459", new Object[]{this, hVar, messageVO, Integer.valueOf(i)});
            return;
        }
        RtmContent rtmContent = (RtmContent) messageVO.content;
        String str = rtmContent.sellerId;
        String str2 = rtmContent.targetUserId;
        String str3 = rtmContent.title;
        String str4 = rtmContent.brandId;
        String str5 = rtmContent.subOrderIcon;
        String str6 = rtmContent.subOrderIcon2;
        String str7 = rtmContent.subOrderTitle;
        String str8 = rtmContent.subOrderPrice;
        String str9 = rtmContent.subOrderPriceUnit;
        String str10 = rtmContent.subOrderSKU;
        String str11 = rtmContent.subOrderCount;
        String str12 = rtmContent.orderTotalCount;
        String str13 = rtmContent.orderTotalPrice;
        String str14 = rtmContent.orderTotalPriceUnit;
        String str15 = rtmContent.refundOrderId;
        String str16 = rtmContent.refundOrderDate;
        String str17 = rtmContent.refundOrderReason;
        String str18 = rtmContent.viewUrl4Buyer;
        String str19 = rtmContent.viewUrl4Seller;
        String str20 = rtmContent.viewAPPUrl4Buyer;
        String str21 = rtmContent.viewAPPUrl4Seller;
        String str22 = rtmContent.action;
        String str23 = rtmContent.actionUrl;
        try {
            JSONObject jSONObject = new JSONObject(str3);
            try {
                strOptString = jSONObject.optString(I18NUtil.getCurrentLanguage().getCode(), jSONObject.optString("en", str3));
            } catch (Exception e) {
                e = e;
                e.printStackTrace();
                strOptString = str3;
            }
        } catch (Exception e2) {
            e = e2;
        }
        hVar.W(2131367850, strOptString).U(2131364263, str5).U(2131364265, str6).W(2131367213, str7).W(2131364178, str10).W(2131364175, "x" + str11).W(2131367214, this.a.g().getString(2131888735) + str12).W(2131364176, str13).W(2131367673, this.a.g().getString(2131888731) + str15).W(2131367672, this.a.g().getString(2131888730) + str16).W(2131367674, this.a.g().getString(2131888733) + str17);
        try {
            iIntValue = Integer.valueOf(str12.trim()).intValue() - 1;
        } catch (Exception e3) {
            e3.printStackTrace();
            iIntValue = 0;
        }
        if (iIntValue > 0) {
            hVar.W(2131367675, "+" + String.valueOf(iIntValue));
            hVar.Z(2131367675, 0).Z(2131364265, 0);
        } else {
            hVar.Z(2131367675, 4).Z(2131364265, 4);
        }
        hVar.T(2131362720).setOnClickListener(new a(messageVO));
    }

    @Override // gn1.c
    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1026994214")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1026994214", new Object[]{this})).intValue();
        }
        return 2131558931;
    }

    public final Object convert(Map map, Map map2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-41011826") ? (RtmContent) iSurgeon.surgeon$dispatch("-41011826", new Object[]{this, map, map2}) : new RtmContent().fromMap((Map<String, Object>) map);
    }

    public final boolean isSupportType(@NonNull MessageVO messageVO) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-714165296")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-714165296", new Object[]{this, messageVO})).booleanValue();
        }
        if (messageVO == null) {
            return false;
        }
        return TextUtils.equals(messageVO.type, String.valueOf(10008));
    }

    public final h onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1898599833")) {
            return (h) iSurgeon.surgeon$dispatch("-1898599833", new Object[]{this, viewGroup, Integer.valueOf(i)});
        }
        h hVarC = this.a.c(viewGroup, i, this);
        hVarC.h.setClickable(false);
        hVarC.h.setOnTouchListener(null);
        return hVarC;
    }
}
