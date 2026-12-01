package eo1;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.messageflow.message.sharecard.ShareContent;
import com.lazada.msg.ui.view.viewwraper.MessageUrlImageView;
import com.taobao.message.kit.util.I18NUtil;
import com.taobao.message.uicommon.model.MessageVO;
import gn1.h;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c extends gn1.c<ShareContent, h> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // gn1.c
    public final void a(h hVar, MessageVO<ShareContent> messageVO, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-112705909")) {
            iSurgeon.surgeon$dispatch("-112705909", new Object[]{this, hVar, messageVO, Integer.valueOf(i)});
            return;
        }
        ShareContent shareContent = (ShareContent) messageVO.content;
        String str = shareContent.fromAccountId;
        String str2 = shareContent.toAccountId;
        String str3 = shareContent.title;
        String str4 = shareContent.content;
        String str5 = shareContent.imgUrl;
        String str6 = shareContent.androidUrl;
        String str7 = shareContent.iosUrl;
        TextView textView = (TextView) hVar.h.findViewById(2131364045);
        TextView textView2 = (TextView) hVar.h.findViewById(2131364043);
        MessageUrlImageView messageUrlImageView = (MessageUrlImageView) hVar.h.findViewById(2131364044);
        String code = I18NUtil.getCurrentLanguage().getCode();
        textView.setText(d(code, str3));
        textView2.setText(d(code, str4));
        View viewFindViewById = hVar.h.findViewById(2131364044);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2010154772")) {
            iSurgeon2.surgeon$dispatch("2010154772", new Object[]{this, viewFindViewById, messageUrlImageView, str5});
        } else {
            if (viewFindViewById == null || messageUrlImageView == null) {
                return;
            }
            viewFindViewById.post(new b(viewFindViewById, messageUrlImageView, str5));
        }
    }

    @Override // gn1.c
    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1575079986")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1575079986", new Object[]{this})).intValue();
        }
        return 2131558932;
    }

    public final Object convert(Map map, Map map2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-597114978") ? (ShareContent) iSurgeon.surgeon$dispatch("-597114978", new Object[]{this, map, map2}) : new ShareContent().fromMap((Map<String, Object>) map);
    }

    public final String d(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1779871774")) {
            return (String) iSurgeon.surgeon$dispatch("1779871774", new Object[]{this, str, str2});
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
        if (InstrumentAPI.support(iSurgeon, "-976786568")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-976786568", new Object[]{this, messageVO})).booleanValue();
        }
        if (messageVO == null) {
            return false;
        }
        return TextUtils.equals(messageVO.type, String.valueOf(10021));
    }

    public final h onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1677925953") ? (h) iSurgeon.surgeon$dispatch("-1677925953", new Object[]{this, viewGroup, Integer.valueOf(i)}) : this.a.c(viewGroup, i, this);
    }
}
