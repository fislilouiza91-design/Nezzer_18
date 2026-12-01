package ko1;

import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.messageflow.message.walletrebate.WalletRebateCard;
import com.taobao.message.uicommon.model.MessageVO;
import gn1.c;
import gn1.h;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b extends c<WalletRebateCard, h> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // gn1.c
    public final void a(h hVar, MessageVO<WalletRebateCard> messageVO, int i) {
        int iIndexOf;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "177393529")) {
            iSurgeon.surgeon$dispatch("177393529", new Object[]{this, hVar, messageVO, Integer.valueOf(i)});
            return;
        }
        TextView textView = (TextView) hVar.h.findViewById(2131364055);
        TextView textView2 = (TextView) hVar.h.findViewById(2131364057);
        TextView textView3 = (TextView) hVar.h.findViewById(2131364056);
        textView.setText(((WalletRebateCard) messageVO.content).currencyCode);
        textView2.setText(((WalletRebateCard) messageVO.content).amount);
        String str = textView3.getContext().getResources().getString(2131888134) + " " + ((WalletRebateCard) messageVO.content).expireTime;
        String str2 = ((WalletRebateCard) messageVO.content).expireTime;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1177274048")) {
            iSurgeon2.surgeon$dispatch("1177274048", new Object[]{this, textView3, str, str2});
            return;
        }
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && (iIndexOf = str.indexOf(str2)) >= 0 && iIndexOf <= str.length()) {
                SpannableString spannableString = new SpannableString(str);
                spannableString.setSpan(new StyleSpan(1), iIndexOf, str2.length() + iIndexOf, 33);
                textView3.setText(spannableString);
            }
        } catch (Exception unused) {
        }
    }

    @Override // gn1.c
    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1706000068")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1706000068", new Object[]{this})).intValue();
        }
        return 2131558911;
    }

    public final Object convert(Map map, Map map2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-546307023") ? (WalletRebateCard) iSurgeon.surgeon$dispatch("-546307023", new Object[]{this, map, map2}) : new WalletRebateCard().fromMap((Map<String, Object>) map);
    }

    public final boolean isSupportType(@NonNull MessageVO messageVO) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1046951654")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1046951654", new Object[]{this, messageVO})).booleanValue();
        }
        if (messageVO == null) {
            return false;
        }
        return TextUtils.equals(messageVO.type, String.valueOf(10023));
    }

    public final h onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2054785937") ? (h) iSurgeon.surgeon$dispatch("2054785937", new Object[]{this, viewGroup, Integer.valueOf(i)}) : this.a.c(viewGroup, i, this);
    }
}
