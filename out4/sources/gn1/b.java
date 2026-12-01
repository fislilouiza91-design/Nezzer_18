package gn1;

import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.opensdk.component.msgflow.message.MessageContentConverter;
import com.taobao.message.uicommon.model.MessageVO;
import com.taobao.message.uicommon.model.MsgViewDelegate;
import gn1.i;
import java.util.List;
import zm1.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class b<RichMessageContent extends i, Holder extends j> extends MsgViewDelegate<RichMessageContent, Holder> implements MessageContentConverter<RichMessageContent> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public zm1.b a;
    public List<MessageVO> b;
    public String c;

    public final void onBindMessageVOList(List<MessageVO> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1945211736")) {
            iSurgeon.surgeon$dispatch("1945211736", new Object[]{this, list});
        } else {
            this.b = list;
        }
    }

    public final void onBindViewHolder(h hVar, MessageVO messageVO, int i) {
        j jVar = (j) hVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1868155223")) {
            iSurgeon.surgeon$dispatch("-1868155223", new Object[]{this, jVar, messageVO, Integer.valueOf(i)});
        } else {
            super.onBindViewHolder(jVar, messageVO, i);
            jVar.b0(messageVO, this.b, i, getListenerList());
        }
    }

    public final void onCreate(@NonNull MsgViewDelegate.Host host) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1956830937")) {
            iSurgeon.surgeon$dispatch("1956830937", new Object[]{this, host});
        } else {
            super.onCreate(host);
            this.a = new zm1.b(this, host, getListenerList(), 2131558890, 2131558893, this.c);
        }
    }
}
