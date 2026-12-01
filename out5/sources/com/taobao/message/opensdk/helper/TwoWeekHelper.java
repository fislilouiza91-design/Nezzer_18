package com.taobao.message.opensdk.helper;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.conversationlist.model.ConversationViewModel;
import com.taobao.message.uicommon.model.MessageVO;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0012\u0010\u0005\u001a\u00020\u00062\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\nJ\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/taobao/message/opensdk/helper/TwoWeekHelper;", "", "()V", "mCurrentTime", "", "isOver2Weeks", "", "viewModel", "Lcom/lazada/msg/ui/component/conversationlist/model/ConversationViewModel;", "messageVO", "Lcom/taobao/message/uicommon/model/MessageVO;", "time", "Companion", "msg-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TwoWeekHelper {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long TWO_WEEKS = 1209600000;
    private final long mCurrentTime = System.currentTimeMillis();

    public final boolean isOver2Weeks(@NotNull MessageVO<?> messageVO) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2111739021")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2111739021", new Object[]{this, messageVO})).booleanValue();
        }
        i.f(messageVO, "messageVO");
        return isOver2Weeks(messageVO.time);
    }

    public final boolean isOver2Weeks(@NotNull ConversationViewModel viewModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1104413182")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1104413182", new Object[]{this, viewModel})).booleanValue();
        }
        i.f(viewModel, "viewModel");
        return isOver2Weeks(viewModel.lastMsgTimeMs);
    }

    public final boolean isOver2Weeks(long time) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "806795989")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("806795989", new Object[]{this, Long.valueOf(time)})).booleanValue();
        }
        return this.mCurrentTime - time >= TWO_WEEKS;
    }
}
