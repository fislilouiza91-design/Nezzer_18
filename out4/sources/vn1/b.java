package vn1;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.messageflow.message.follow.FollowContent;
import com.lazada.msg.ui.view.viewwraper.MessageUrlImageView;
import com.taobao.message.kit.util.I18NUtil;
import com.taobao.message.uicommon.model.MessageVO;
import gn1.c;
import gn1.h;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b extends c<FollowContent, h> {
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
            if (InstrumentAPI.support(iSurgeon, "-27154219")) {
                iSurgeon.surgeon$dispatch("-27154219", new Object[]{this, view});
            } else {
                b.this.c(this.a);
            }
        }
    }

    @Override // gn1.c
    public final void a(h hVar, MessageVO<FollowContent> messageVO, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1024489927")) {
            iSurgeon.surgeon$dispatch("-1024489927", new Object[]{this, hVar, messageVO, Integer.valueOf(i)});
            return;
        }
        try {
            TextView textView = (TextView) hVar.h.findViewById(2131367405);
            MessageUrlImageView messageUrlImageView = (MessageUrlImageView) hVar.h.findViewById(2131364263);
            MessageUrlImageView messageUrlImageView2 = (MessageUrlImageView) hVar.h.findViewById(2131364179);
            TextView textView2 = (TextView) hVar.h.findViewById(2131367213);
            String strOptString = ((FollowContent) messageVO.content).title;
            try {
                JSONObject jSONObject = new JSONObject(strOptString);
                strOptString = jSONObject.optString(I18NUtil.getCurrentLanguage().getCode(), jSONObject.optString("en", strOptString));
            } catch (Exception e) {
                e.printStackTrace();
            }
            textView.setText(strOptString);
            messageUrlImageView.setImageUrl(((FollowContent) messageVO.content).iconUrl);
            textView2.setText(((FollowContent) messageVO.content).desc);
            messageUrlImageView2.setImageUrl(((FollowContent) messageVO.content).mallIconUrl);
            View viewFindViewById = hVar.h.findViewById(2131362726);
            View viewFindViewById2 = hVar.h.findViewById(2131362719);
            if (km1.a.b().h()) {
                viewFindViewById.setVisibility(8);
                viewFindViewById2.setVisibility(8);
            } else {
                viewFindViewById.setVisibility(0);
                viewFindViewById2.setVisibility(0);
                viewFindViewById2.setClickable(true);
                viewFindViewById2.setOnClickListener(new a(messageVO));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // gn1.c
    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "337709052")) {
            return ((Integer) iSurgeon.surgeon$dispatch("337709052", new Object[]{this})).intValue();
        }
        return 2131558902;
    }

    public final Object convert(Map map, Map map2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "293192668") ? (FollowContent) iSurgeon.surgeon$dispatch("293192668", new Object[]{this, map, map2}) : new FollowContent().fromMap((Map<String, Object>) map);
    }

    public final boolean isSupportType(@NonNull MessageVO messageVO) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-153485914")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-153485914", new Object[]{this, messageVO})).booleanValue();
        }
        if (messageVO == null) {
            return false;
        }
        return TextUtils.equals(messageVO.type, String.valueOf(10007));
    }

    public final h onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1788923089")) {
            return (h) iSurgeon.surgeon$dispatch("1788923089", new Object[]{this, viewGroup, Integer.valueOf(i)});
        }
        h hVarC = this.a.c(viewGroup, i, this);
        hVarC.h.setClickable(false);
        hVarC.h.setOnTouchListener(null);
        return hVarC;
    }
}
