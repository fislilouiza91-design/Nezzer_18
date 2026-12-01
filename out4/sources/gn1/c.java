package gn1;

import android.view.ViewStub;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.opensdk.component.msgflow.message.MessageContentConverter;
import com.taobao.message.uicommon.listener.EventListener;
import com.taobao.message.uicommon.model.Event;
import com.taobao.message.uicommon.model.MessageVO;
import com.taobao.message.uicommon.model.MsgViewDelegate;
import gn1.h;
import gn1.i;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class c<RichMessageContent extends i, Holder extends h> extends MsgViewDelegate<RichMessageContent, Holder> implements MessageContentConverter<RichMessageContent> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public zm1.b a;
    public List<MessageVO> b;
    public final String c;

    public c(String str) {
        this.c = str;
    }

    public abstract void a(Holder holder, MessageVO<RichMessageContent> messageVO, int i);

    public abstract int b();

    public final void c(MessageVO messageVO) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1098525917")) {
            iSurgeon.surgeon$dispatch("1098525917", new Object[]{this, messageVO});
            return;
        }
        Event event = new Event("message_click_content", messageVO);
        Iterator it = getListenerList().iterator();
        while (it.hasNext()) {
            ((EventListener) it.next()).onEvent(event);
        }
    }

    public final int getType(MessageVO<RichMessageContent> messageVO, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-846629373") ? ((Integer) iSurgeon.surgeon$dispatch("-846629373", new Object[]{this, messageVO, Integer.valueOf(i)})).intValue() : this.a.h(messageVO, i);
    }

    public final void onBindMessageVOList(List<MessageVO> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-969549240")) {
            iSurgeon.surgeon$dispatch("-969549240", new Object[]{this, list});
        } else {
            this.b = list;
        }
    }

    public final void onBindViewHolder(Holder holder, MessageVO<RichMessageContent> messageVO, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1486884773")) {
            iSurgeon.surgeon$dispatch("1486884773", new Object[]{this, holder, messageVO, Integer.valueOf(i)});
            return;
        }
        super.onBindViewHolder(holder, messageVO, i);
        if (holder != null) {
            this.a.a(holder, messageVO, i);
            this.a.j(holder, this.b, i);
            if (messageVO.direction != 0) {
                holder.h.setBackgroundResource(2131231552);
            } else if (messageVO.status == 2) {
                holder.h.setBackgroundResource(2131231549);
            } else {
                holder.h.setBackgroundResource(2131231546);
            }
            try {
                ViewStub viewStub = (ViewStub) holder.h.findViewById(2131368135);
                if (viewStub != null) {
                    viewStub.setLayoutResource(b());
                    viewStub.inflate();
                }
                a(holder, messageVO, i);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public final void onCreate(@NonNull MsgViewDelegate.Host host) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-777175575")) {
            iSurgeon.surgeon$dispatch("-777175575", new Object[]{this, host});
        } else {
            super.onCreate(host);
            this.a = new zm1.b(this, host, getListenerList(), 2131558889, 2131558892, this.c);
        }
    }
}
