package cn1;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.messageflow.cmd.content.CMDMessageContent;
import com.lazada.msg.ui.component.messageflow.cmd.content.MetaData;
import com.taobao.message.uicommon.model.MessageVO;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class c<T, R> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void a(@NonNull MessageVO<CMDMessageContent<?, ?>> messageVO, String str, @Nullable Object obj, @Nullable Object obj2, @Nullable MetaData metaData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "322054415")) {
            iSurgeon.surgeon$dispatch("322054415", new Object[]{this, messageVO, str, obj, obj2, metaData});
        } else {
            b(messageVO, str, obj, obj2, metaData);
        }
    }

    public abstract void b(@NonNull MessageVO<CMDMessageContent<?, ?>> messageVO, @NonNull String str, @Nullable T t, @Nullable R r, @Nullable MetaData metaData);
}
