package gn1;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.opensdk.component.msgflow.message.MessageContentConverter;
import com.taobao.message.uicommon.model.MessageVO;
import com.taobao.message.uicommon.model.MsgViewDelegate;
import gn1.h;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class e<T, Holder extends h> extends MsgViewDelegate<T, Holder> implements MessageContentConverter<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public List<MessageVO> a;

    public final void onBindMessageVOList(List<MessageVO> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1554401113")) {
            iSurgeon.surgeon$dispatch("1554401113", new Object[]{this, list});
        } else {
            this.a = list;
        }
    }
}
