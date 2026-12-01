package cn1;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.messageflow.MessageFlowWidget;
import com.lazada.msg.ui.component.messageflow.cmd.content.MetaData;
import com.lazada.msg.ui.component.messageflow.cmd.content.commanddata.BurnUpdateCommandData;
import com.taobao.message.uicommon.model.MessageVO;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b extends c<BurnUpdateCommandData, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final WeakReference<MessageFlowWidget> a;

    public b(@NonNull MessageFlowWidget messageFlowWidget) {
        this.a = new WeakReference<>(messageFlowWidget);
    }

    @Override // cn1.c
    public final void b(@NonNull MessageVO messageVO, @NonNull String str, @Nullable BurnUpdateCommandData burnUpdateCommandData, @Nullable Object obj, @Nullable MetaData metaData) {
        BurnUpdateCommandData burnUpdateCommandData2 = burnUpdateCommandData;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1699957285")) {
            iSurgeon.surgeon$dispatch("1699957285", new Object[]{this, messageVO, str, burnUpdateCommandData2, obj, metaData});
            return;
        }
        MessageFlowWidget messageFlowWidget = this.a.get();
        if (messageFlowWidget == null || burnUpdateCommandData2 == null) {
            return;
        }
        long j = burnUpdateCommandData2.burnEndTime;
        if (j > 0) {
            messageFlowWidget.setBurnEndTime(j);
        }
    }
}
