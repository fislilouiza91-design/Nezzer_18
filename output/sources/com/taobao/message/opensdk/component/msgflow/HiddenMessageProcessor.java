package com.taobao.message.opensdk.component.msgflow;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.uicommon.model.MessageVO;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\t\u001a\u00020\n2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\fR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\r"}, d2 = {"Lcom/taobao/message/opensdk/component/msgflow/HiddenMessageProcessor;", "", "()V", "burnEndTime", "", "getBurnEndTime", "()J", "setBurnEndTime", "(J)V", "isBurnableHiddenMessage", "", "messageVO", "Lcom/taobao/message/uicommon/model/MessageVO;", "msg-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class HiddenMessageProcessor {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private long burnEndTime;

    public final long getBurnEndTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1420187608") ? ((Long) iSurgeon.surgeon$dispatch("1420187608", new Object[]{this})).longValue() : this.burnEndTime;
    }

    public final boolean isBurnableHiddenMessage(@NotNull MessageVO<?> messageVO) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-344972409")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-344972409", new Object[]{this, messageVO})).booleanValue();
        }
        i.f(messageVO, "messageVO");
        return messageVO.time < this.burnEndTime && messageVO.status == 3;
    }

    public final void setBurnEndTime(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1996207316")) {
            iSurgeon.surgeon$dispatch("1996207316", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.burnEndTime = j12;
        }
    }
}
