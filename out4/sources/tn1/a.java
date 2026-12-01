package tn1;

import android.text.SpannableString;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.util.z;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.uicommon.model.MessageVO;
import com.taobao.message.uicommon.model.MsgViewDelegate;
import com.taobao.message.uicommon.model.PageHandler;
import gn1.h;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends MsgViewDelegate<MessageVO, h> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public PageHandler a;
    public zm1.b b;
    public String c;

    /* JADX INFO: renamed from: tn1.a$a, reason: collision with other inner class name */
    public class C0130a extends ClickableSpan {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "954146005")) {
                iSurgeon.surgeon$dispatch("954146005", new Object[]{this, view});
            }
        }
    }

    public final int getType(MessageVO messageVO, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "740401443") ? ((Integer) iSurgeon.surgeon$dispatch("740401443", new Object[]{this, messageVO, Integer.valueOf(i)})).intValue() : this.b.h(messageVO, i);
    }

    public final boolean isSupportType(@NonNull MessageVO messageVO) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-212569690")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-212569690", new Object[]{this, messageVO})).booleanValue();
        }
        return true;
    }

    public final void onBindMessageVOList(List<MessageVO> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2052551320")) {
            iSurgeon.surgeon$dispatch("-2052551320", new Object[]{this, list});
        }
    }

    public final void onBindViewHolder(h hVar, MessageVO messageVO, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1673033019")) {
            iSurgeon.surgeon$dispatch("-1673033019", new Object[]{this, hVar, messageVO, Integer.valueOf(i)});
            return;
        }
        super.onBindViewHolder(hVar, messageVO, i);
        if (hVar != null) {
            this.b.a(hVar, messageVO, i);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "369589083")) {
                iSurgeon2.surgeon$dispatch("369589083", new Object[]{this, messageVO});
            } else {
                MessageLog.e("ErrorBubbleMessageView", "im_msg_card_error_display, msgId:" + com.lazada.msg.ui.util.h.e(messageVO.code) + ",cardType:" + messageVO.type + ",tempId:" + z.c(messageVO));
                kp1.a.o(messageVO);
            }
            if (messageVO.direction == 0) {
                hVar.h.setBackgroundResource(2131231548);
            } else {
                hVar.h.setBackgroundResource(2131231552);
            }
            hVar.h.setClickable(false);
            ISurgeon iSurgeon3 = $surgeonFlag;
            String string = InstrumentAPI.support(iSurgeon3, "-1414313071") ? (String) iSurgeon3.surgeon$dispatch("-1414313071", new Object[]{this}) : Env.getApplication().getString(2131889101);
            try {
                if (TextUtils.isEmpty(null)) {
                    ((TextView) hVar.T(2131367161)).setText(string);
                    return;
                }
                SpannableString spannableString = new SpannableString(string);
                spannableString.setSpan(new ForegroundColorSpan(-16776961), string.length() - 4, string.length(), 33);
                spannableString.setSpan(new C0130a(), string.length() - 4, string.length(), 33);
                TextView textView = (TextView) hVar.T(2131367161);
                textView.setText(spannableString);
                textView.setMovementMethod(LinkMovementMethod.getInstance());
            } catch (Exception e) {
                MessageLog.e("ErrorBubbleMessageView", e.getMessage());
            }
        }
    }

    public final void onCreate(@NonNull MsgViewDelegate.Host host) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1324294455")) {
            iSurgeon.surgeon$dispatch("-1324294455", new Object[]{this, host});
        } else {
            super.onCreate(host);
            this.b = new zm1.b(this, host, getListenerList(), 2131558920, 2131558921, this.c);
        }
    }

    public final h onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1512449839") ? (h) iSurgeon.surgeon$dispatch("-1512449839", new Object[]{this, viewGroup, Integer.valueOf(i)}) : this.b.c(viewGroup, i, this);
    }
}
