package cn1;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.combinepanel.MessagePanel;
import com.lazada.msg.ui.component.messageflow.cmd.content.CMDMessageContent;
import com.lazada.msg.ui.component.messageflow.cmd.content.MetaData;
import com.taobao.message.uicommon.model.MessageVO;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i extends c<Object, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final WeakReference<MessagePanel> a;

    public i(@NonNull MessagePanel messagePanel) {
        this.a = new WeakReference<>(messagePanel);
    }

    @Override // cn1.c
    public final void b(@NonNull MessageVO<CMDMessageContent<?, ?>> messageVO, @NonNull String str, @Nullable Object obj, @Nullable Object obj2, @Nullable MetaData metaData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1101695935")) {
            iSurgeon.surgeon$dispatch("1101695935", new Object[]{this, messageVO, str, obj, obj2, metaData});
            return;
        }
        MessagePanel messagePanel = this.a.get();
        if (messagePanel != null) {
            messagePanel.refreshQuickReplyPanel();
        }
    }
}
