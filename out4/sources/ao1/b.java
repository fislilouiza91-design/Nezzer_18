package ao1;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.messageflow.message.productlist.ProductInfo;
import com.lazada.msg.ui.component.messageflow.message.productlist.ProductListContent;
import com.lazada.msg.ui.data.model.CardType;
import com.lazada.msg.ui.view.viewwraper.MessageUrlImageView;
import com.taobao.message.kit.util.I18NUtil;
import com.taobao.message.uicommon.model.MessageVO;
import gn1.h;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b extends gn1.c<ProductListContent, h> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // gn1.c
    public final void a(h hVar, MessageVO<ProductListContent> messageVO, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1595007277")) {
            iSurgeon.surgeon$dispatch("-1595007277", new Object[]{this, hVar, messageVO, Integer.valueOf(i)});
            return;
        }
        TextView textView = (TextView) hVar.T(2131364023);
        String strOptString = ((ProductListContent) messageVO.content).title;
        try {
            JSONObject jSONObject = new JSONObject(strOptString);
            strOptString = jSONObject.optString(I18NUtil.getCurrentLanguage().getCode(), jSONObject.optString("en", strOptString));
        } catch (Exception e) {
            e.printStackTrace();
        }
        textView.setText(strOptString);
        LinearLayout linearLayout = (LinearLayout) hVar.T(2131364022);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1504747739")) {
            iSurgeon2.surgeon$dispatch("-1504747739", new Object[]{this, messageVO, linearLayout});
            return;
        }
        Object obj = messageVO.content;
        if (obj == null) {
            return;
        }
        List<ProductInfo> list = ((ProductListContent) obj).productList;
        if (linearLayout == null || list == null || list.isEmpty()) {
            return;
        }
        linearLayout.removeAllViews();
        for (int i2 = 0; i2 < list.size(); i2++) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            View viewInflate = InstrumentAPI.support(iSurgeon3, "759418918") ? (View) iSurgeon3.surgeon$dispatch("759418918", new Object[]{this, linearLayout}) : LayoutInflater.from(linearLayout.getContext()).inflate(2131558895, (ViewGroup) null, false);
            ProductInfo productInfo = list.get(i2);
            MessageUrlImageView messageUrlImageView = (MessageUrlImageView) viewInflate.findViewById(2131364030);
            TextView textView2 = (TextView) viewInflate.findViewById(2131364053);
            TextView textView3 = (TextView) viewInflate.findViewById(2131364031);
            messageUrlImageView.setImageUrl(productInfo.getProdIconUrl());
            textView2.setText(productInfo.getProdTitle());
            textView3.setText(productInfo.getProdPriceStr());
            linearLayout.addView(viewInflate);
            viewInflate.setOnClickListener(new a(this, messageVO, productInfo));
        }
    }

    @Override // gn1.c
    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "639897110")) {
            return ((Integer) iSurgeon.surgeon$dispatch("639897110", new Object[]{this})).intValue();
        }
        return 2131558896;
    }

    public final Object convert(Map map, Map map2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "412852946") ? (ProductListContent) iSurgeon.surgeon$dispatch("412852946", new Object[]{this, map, map2}) : new ProductListContent().fromMap((Map<String, Object>) map);
    }

    public final boolean isSupportType(@NonNull MessageVO messageVO) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1826397760")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1826397760", new Object[]{this, messageVO})).booleanValue();
        }
        if (messageVO == null) {
            return false;
        }
        return TextUtils.equals(messageVO.type, String.valueOf(CardType.MULTI_GOODS));
    }

    public final h onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1744529801") ? (h) iSurgeon.surgeon$dispatch("-1744529801", new Object[]{this, viewGroup, Integer.valueOf(i)}) : this.a.c(viewGroup, i, this);
    }
}
