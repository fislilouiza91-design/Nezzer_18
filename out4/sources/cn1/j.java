package cn1;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.messageflow.cmd.content.CMDMessageContent;
import com.lazada.msg.ui.component.messageflow.cmd.content.MetaData;
import com.lazada.msg.ui.fragment.MessageListFragment;
import com.taobao.message.uicommon.model.MessageVO;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j extends c<Object, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final MessageListFragment a;

    public j(@NonNull MessageListFragment messageListFragment) {
        this.a = messageListFragment;
    }

    @Override // cn1.c
    public final void b(@NonNull MessageVO<CMDMessageContent<?, ?>> messageVO, @NonNull String str, @Nullable Object obj, @Nullable Object obj2, @Nullable MetaData metaData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "752983710")) {
            iSurgeon.surgeon$dispatch("752983710", new Object[]{this, messageVO, str, obj, obj2, metaData});
        } else {
            this.a.i1();
        }
    }
}
