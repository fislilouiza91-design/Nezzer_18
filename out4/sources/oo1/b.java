package oo1;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.lazada.msg.ui.component.quickreplypanel.beans.QuickReplyInfo;
import com.taobao.message.uicommon.model.PageHandler;
import java.lang.ref.WeakReference;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JvmField
    @Nullable
    public final String a;

    public b(@Nullable String str, @NotNull PageHandler pageHandler, @NotNull QuickReplyInfo quickReplyInfo) {
        i.f(pageHandler, "pageHandler");
        i.f(quickReplyInfo, "replyInfo");
        this.a = str;
        new WeakReference(pageHandler);
    }
}
