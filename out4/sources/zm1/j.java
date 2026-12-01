package zm1;

import android.text.TextUtils;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.view.viewwraper.MessageUrlImageView;
import com.taobao.message.uicommon.listener.EventListener;
import com.taobao.message.uicommon.model.MessageVO;
import gn1.i;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class j<RichMessageContent extends gn1.i, ContentViewType> extends gn1.h<ContentViewType> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public b u;

    public abstract void a0(MessageVO<RichMessageContent> messageVO, int i, List<EventListener> list);

    public final void b0(MessageVO<RichMessageContent> messageVO, List<MessageVO> list, int i, List<EventListener> list2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2033550601")) {
            iSurgeon.surgeon$dispatch("-2033550601", new Object[]{this, messageVO, list, Integer.valueOf(i), list2});
            return;
        }
        b bVar = this.u;
        bVar.a(this, messageVO, i);
        bVar.j(this, list, i);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-82763381")) {
            iSurgeon2.surgeon$dispatch("-82763381", new Object[]{this, messageVO, Integer.valueOf(i)});
        } else {
            boolean z = messageVO.hideAvatar;
            MessageUrlImageView messageUrlImageView = this.b;
            if (messageUrlImageView != null) {
                messageUrlImageView.setVisibility(z ? 8 : 0);
            }
            TextView textView = this.c;
            if (textView != null) {
                if (z || TextUtils.isEmpty(messageVO.name)) {
                    textView.setVisibility(8);
                } else {
                    textView.setVisibility(0);
                }
            }
        }
        c0(messageVO);
        if (messageVO.direction != 0) {
            this.h.setBackgroundResource(2131231552);
        } else if (messageVO.status == 2) {
            this.h.setBackgroundResource(2131231549);
        } else {
            this.h.setBackgroundResource(2131231546);
        }
        try {
            a0(messageVO, i, list2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public abstract void c0(MessageVO<RichMessageContent> messageVO);
}
