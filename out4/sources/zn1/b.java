package zn1;

import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.messageflow.message.productcard.ProductContent;
import com.lazada.msg.ui.data.model.CardType;
import com.lazada.msg.ui.view.viewwraper.MessageUrlImageView;
import com.taobao.message.uicommon.model.MessageVO;
import gn1.c;
import gn1.h;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b extends c<ProductContent, h> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // gn1.c
    public final void a(h hVar, MessageVO<ProductContent> messageVO, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2000681109")) {
            iSurgeon.surgeon$dispatch("-2000681109", new Object[]{this, hVar, messageVO, Integer.valueOf(i)});
            return;
        }
        TextView textView = (TextView) hVar.h.findViewById(2131368062);
        MessageUrlImageView messageUrlImageView = (MessageUrlImageView) hVar.h.findViewById(2131364263);
        TextView textView2 = (TextView) hVar.h.findViewById(2131367744);
        TextView textView3 = (TextView) hVar.h.findViewById(2131367267);
        TextView textView4 = (TextView) hVar.h.findViewById(2131367268);
        textView.setText(((ProductContent) messageVO.content).title);
        messageUrlImageView.setImageUrl(((ProductContent) messageVO.content).iconUrl);
        messageUrlImageView.setPlaceHoldImageResId(2131231724);
        textView2.setText(((ProductContent) messageVO.content).price);
        textView3.getPaint().setFlags(17);
        textView4.setText(((ProductContent) messageVO.content).discount);
        textView3.setText(((ProductContent) messageVO.content).oldPrice);
    }

    @Override // gn1.c
    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1858633554")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1858633554", new Object[]{this})).intValue();
        }
        return 2131558927;
    }

    public final Object convert(Map map, Map map2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-682544098") ? (ProductContent) iSurgeon.surgeon$dispatch("-682544098", new Object[]{this, map, map2}) : new ProductContent().fromMap((Map<String, Object>) map);
    }

    public final boolean isSupportType(@NonNull MessageVO messageVO) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "24534104")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("24534104", new Object[]{this, messageVO})).booleanValue();
        }
        if (messageVO == null) {
            return false;
        }
        return TextUtils.equals(messageVO.type, String.valueOf(CardType.SINGLE_GOOD));
    }

    public final h onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1680931617") ? (h) iSurgeon.surgeon$dispatch("-1680931617", new Object[]{this, viewGroup, Integer.valueOf(i)}) : this.a.c(viewGroup, i, this);
    }
}
