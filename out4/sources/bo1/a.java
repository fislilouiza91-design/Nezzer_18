package bo1;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.messageflow.message.redpack.RedPacketCard;
import com.lazada.msg.ui.util.c0;
import com.taobao.message.kit.util.I18NUtil;
import com.taobao.message.uicommon.model.MessageVO;
import gn1.c;
import gn1.h;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends c<RedPacketCard, h> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: bo1.a$a, reason: collision with other inner class name */
    public class ViewOnClickListenerC0001a implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ MessageVO a;

        public ViewOnClickListenerC0001a(MessageVO messageVO) {
            this.a = messageVO;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1861880428")) {
                iSurgeon.surgeon$dispatch("1861880428", new Object[]{this, view});
            } else {
                RedPacketCard redPacketCard = (RedPacketCard) this.a.content;
                c0.a(redPacketCard.actionCode, redPacketCard.sellerMasterUserId, "", null, false);
            }
        }
    }

    @Override // gn1.c
    public final void a(h hVar, MessageVO<RedPacketCard> messageVO, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-724766640")) {
            iSurgeon.surgeon$dispatch("-724766640", new Object[]{this, hVar, messageVO, Integer.valueOf(i)});
            return;
        }
        TextView textView = (TextView) hVar.h.findViewById(2131364035);
        TextView textView2 = (TextView) hVar.h.findViewById(2131364034);
        TextView textView3 = (TextView) hVar.h.findViewById(2131364032);
        String code = I18NUtil.getCurrentLanguage().getCode();
        textView.setText(d(code, ((RedPacketCard) messageVO.content).title));
        textView2.setText(d(code, ((RedPacketCard) messageVO.content).text));
        textView3.setText(d(code, ((RedPacketCard) messageVO.content).seal));
        TextView textView4 = (TextView) hVar.h.findViewById(2131364033);
        if (TextUtils.equals("true", ((RedPacketCard) messageVO.content).collected)) {
            textView4.setVisibility(0);
            textView3.setClickable(false);
            textView3.setEnabled(false);
            textView3.setFocusable(false);
        } else {
            textView4.setVisibility(8);
            textView3.setClickable(true);
            textView3.setEnabled(true);
            textView3.setFocusable(true);
        }
        textView3.setOnClickListener(new ViewOnClickListenerC0001a(messageVO));
    }

    @Override // gn1.c
    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1379718573")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1379718573", new Object[]{this})).intValue();
        }
        return 2131558910;
    }

    public final Object convert(Map map, Map map2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2110158891") ? (RedPacketCard) iSurgeon.surgeon$dispatch("-2110158891", new Object[]{this, map, map2}) : new RedPacketCard().fromMap((Map<String, Object>) map);
    }

    public final String d(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1223712925")) {
            return (String) iSurgeon.surgeon$dispatch("-1223712925", new Object[]{this, str, str2});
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
        if (InstrumentAPI.support(iSurgeon, "-694108931")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-694108931", new Object[]{this, messageVO})).booleanValue();
        }
        if (messageVO == null) {
            return false;
        }
        return TextUtils.equals(messageVO.type, String.valueOf(10022));
    }

    public final h onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1058790374") ? (h) iSurgeon.surgeon$dispatch("-1058790374", new Object[]{this, viewGroup, Integer.valueOf(i)}) : this.a.c(viewGroup, i, this);
    }
}
