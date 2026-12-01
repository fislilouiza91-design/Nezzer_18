package xn1;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.huawei.hms.common.internal.RequestManager;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.iap.ac.android.rpc.constant.BodyFields;
import com.lazada.msg.ui.component.messageflow.message.interactioncard.InteractionContent;
import com.lazada.msg.ui.component.messageflow.message.interactioncard.InteractionItem;
import com.taobao.message.kit.network.ConnectionAdapterManager;
import com.taobao.message.kit.util.I18NUtil;
import com.taobao.message.uicommon.model.MessageVO;
import gn1.h;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b extends gn1.c<InteractionContent, h> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public class a implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;

        public a(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "667138253")) {
                iSurgeon.surgeon$dispatch("667138253", new Object[]{this, view});
            } else {
                if (km1.a.b().h()) {
                    return;
                }
                String str = this.a;
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                b.d(b.this, this.b, str);
            }
        }
    }

    public static void d(b bVar, String str, String str2) {
        bVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1313079536")) {
            iSurgeon.surgeon$dispatch("1313079536", new Object[]{bVar, str, str2});
            return;
        }
        HashMap map = new HashMap();
        String str3 = (String) androidx.appcompat.graphics.drawable.a.b("interaction_card_action_api");
        if (TextUtils.isEmpty(str3)) {
            str3 = "mtop.im.lzd.imcenter.app.buyer.action";
        }
        map.put("apiName", str3);
        map.put("apiVersion", "1.0");
        Boolean bool = Boolean.TRUE;
        map.put("needEcode", bool);
        map.put("needSession", bool);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("actionCode", str2);
            jSONObject.put("targetAccountId", str);
            if (km1.a.b().h()) {
                jSONObject.put("loginAccountType", 2);
            } else {
                jSONObject.put("loginAccountType", 1);
            }
            if (km1.a.b().h()) {
                jSONObject.put("targetAccountType", 1);
            } else {
                jSONObject.put("targetAccountType", 2);
            }
            jSONObject.put(CommonConstant.ReqAccessTokenParam.LANGUAGE_LABEL, I18NUtil.getCurrentLanguage().getCode());
        } catch (Exception e) {
            e.printStackTrace();
        }
        map.put(BodyFields.REQUEST_DATA, jSONObject.toString());
        ConnectionAdapterManager.instance().getConnection(1).asyncRequest(map, new c());
    }

    @Override // gn1.c
    public final void a(h hVar, MessageVO<InteractionContent> messageVO, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1068448305")) {
            iSurgeon.surgeon$dispatch("1068448305", new Object[]{this, hVar, messageVO, Integer.valueOf(i)});
            return;
        }
        InteractionContent interactionContent = (InteractionContent) messageVO.content;
        String str = interactionContent.sellerId;
        String strOptString = interactionContent.txt;
        String str2 = interactionContent.sellerMasterUserId;
        String str3 = interactionContent.buyerUserId;
        String str4 = interactionContent.actionSize;
        List<InteractionItem> list = interactionContent.interactionList;
        TextView textView = (TextView) hVar.T(2131367494);
        LinearLayout linearLayout = (LinearLayout) hVar.T(2131364720);
        linearLayout.removeAllViews();
        try {
            JSONObject jSONObject = new JSONObject(strOptString);
            strOptString = jSONObject.optString(I18NUtil.getCurrentLanguage().getCode(), jSONObject.optString("en", strOptString));
        } catch (Exception unused) {
        }
        textView.setText(strOptString);
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            InteractionItem interactionItem = list.get(i2);
            String actionTxt = interactionItem.getActionTxt();
            String actionCode = interactionItem.getActionCode();
            try {
                JSONObject jSONObject2 = new JSONObject(actionTxt);
                actionTxt = jSONObject2.optString(I18NUtil.getCurrentLanguage().getCode(), jSONObject2.optString("en", actionTxt));
            } catch (Exception unused2) {
            }
            if (!TextUtils.isEmpty(actionTxt)) {
                View viewInflate = LayoutInflater.from(textView.getContext()).inflate(2131558906, (ViewGroup) null, false);
                linearLayout.addView(viewInflate);
                TextView textView2 = (TextView) viewInflate.findViewById(2131366986);
                textView2.setText(actionTxt);
                textView2.setOnClickListener(new a(actionCode, str2));
            }
        }
    }

    @Override // gn1.c
    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1797247500")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1797247500", new Object[]{this})).intValue();
        }
        return 2131558905;
    }

    public final Object convert(Map map, Map map2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1841458730") ? (InteractionContent) iSurgeon.surgeon$dispatch("1841458730", new Object[]{this, map, map2}) : new InteractionContent().fromMap((Map<String, Object>) map);
    }

    public final boolean isSupportType(@NonNull MessageVO messageVO) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-302396514")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-302396514", new Object[]{this, messageVO})).booleanValue();
        }
        if (messageVO == null) {
            return false;
        }
        return TextUtils.equals(messageVO.type, String.valueOf(RequestManager.NOTIFY_CONNECT_FAILED));
    }

    public final h onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1567265831") ? (h) iSurgeon.surgeon$dispatch("-1567265831", new Object[]{this, viewGroup, Integer.valueOf(i)}) : this.a.c(viewGroup, i, this);
    }
}
