package gn1;

import android.view.ViewStub;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.opensdk.component.msgflow.message.MessageContentConverter;
import com.taobao.message.uicommon.model.MessageVO;
import com.taobao.message.uicommon.model.MsgViewDelegate;
import gn1.h;
import gn1.i;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class d<RichMessageContent extends i, Holder extends h> extends MsgViewDelegate<RichMessageContent, Holder> implements MessageContentConverter<RichMessageContent> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public zm1.b a;
    public List<MessageVO> b;
    public final String c;

    public d(String str) {
        this.c = str;
    }

    public abstract void a(h hVar, MessageVO<RichMessageContent> messageVO);

    public abstract int b();

    public final int getType(MessageVO<RichMessageContent> messageVO, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1881789945") ? ((Integer) iSurgeon.surgeon$dispatch("1881789945", new Object[]{this, messageVO, Integer.valueOf(i)})).intValue() : this.a.h(messageVO, i);
    }

    public final void onBindMessageVOList(List<MessageVO> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "120548286")) {
            iSurgeon.surgeon$dispatch("120548286", new Object[]{this, list});
        } else {
            this.b = list;
        }
    }

    public final void onBindViewHolder(Holder holder, MessageVO<RichMessageContent> messageVO, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1923055259")) {
            iSurgeon.surgeon$dispatch("1923055259", new Object[]{this, holder, messageVO, Integer.valueOf(i)});
            return;
        }
        super.onBindViewHolder(holder, messageVO, i);
        if (holder != null) {
            this.a.a(holder, messageVO, i);
            this.a.j(holder, this.b, i);
            try {
                ViewStub viewStub = (ViewStub) holder.h.findViewById(2131368135);
                if (viewStub != null) {
                    viewStub.setLayoutResource(b());
                    viewStub.inflate();
                }
                a(holder, messageVO);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public final void onCreate(@NonNull MsgViewDelegate.Host host) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1675597773")) {
            iSurgeon.surgeon$dispatch("-1675597773", new Object[]{this, host});
        } else {
            super.onCreate(host);
            this.a = new zm1.b(this, host, getListenerList(), 2131558891, 2131558891, this.c);
        }
    }
}
