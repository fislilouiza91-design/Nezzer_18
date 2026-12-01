package com.lazada.msg.ui.component.messageflow.message.ahe.widget.node;

import android.content.Context;
import android.view.View;
import bc0.f;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.view.AHEAEImageViewWidgetNodeV2;
import com.lazada.msg.ui.component.messageflow.message.ahe.widget.IMAERemoteImageView;
import com.lazada.msg.ui.component.messageflow.message.ahe.widget.IMRemoteImageView;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001:\u0001\nB\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\tH\u0014¨\u0006\u000b"}, d2 = {"Lcom/lazada/msg/ui/component/messageflow/message/ahe/widget/node/IMAHEAEImageViewWidgetNode;", "Lcom/aliexpress/component/ahe/view/AHEAEImageViewWidgetNodeV2;", "()V", "build", "Lcom/ahe/android/hybridengine/widget/AHEWidgetNode;", "context", "", "onCreateView", "Landroid/view/View;", "Landroid/content/Context;", "Builder", "msg-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class IMAHEAEImageViewWidgetNode extends AHEAEImageViewWidgetNodeV2 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/lazada/msg/ui/component/messageflow/message/ahe/widget/node/IMAHEAEImageViewWidgetNode$Builder;", "Lcom/ahe/android/hybridengine/widget/u;", "<init>", "()V", "", "context", "Lcom/ahe/android/hybridengine/widget/AHEWidgetNode;", "build", "(Ljava/lang/Object;)Lcom/ahe/android/hybridengine/widget/AHEWidgetNode;", "msg-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public AHEWidgetNode build(@Nullable Object context) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2058233503") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-2058233503", new Object[]{this, context}) : new IMAHEAEImageViewWidgetNode();
        }
    }

    @NotNull
    public AHEWidgetNode build(@Nullable Object context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1932415286") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1932415286", new Object[]{this, context}) : new IMAHEAEImageViewWidgetNode();
    }

    @NotNull
    public View onCreateView(@NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1854440982")) {
            return (View) iSurgeon.surgeon$dispatch("1854440982", new Object[]{this, context});
        }
        i.f(context, "context");
        RemoteImageView iMAERemoteImageView = f.a.c() ? new IMAERemoteImageView(context) : new IMRemoteImageView(context);
        iMAERemoteImageView.setTag(2131362104, Long.valueOf(System.currentTimeMillis()));
        return iMAERemoteImageView;
    }
}
