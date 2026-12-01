package com.lazada.msg.ui.view;

import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.analysis.v3.AbilitySpanImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/alibaba/aliexpress/painter/image/request/RequestParams;", "Lkotlin/l;", AbilitySpanImpl.INVOKE, "(Lcom/alibaba/aliexpress/painter/image/request/RequestParams;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nImageView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageView.kt\ncom/lazada/msg/ui/view/ImageViewKt$loadPhoto$1\n*L\n1#1,91:1\n*E\n"})
public final class ImageViewKt$loadPhoto$1 extends Lambda implements l<RequestParams, kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ we.h<?> $listener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageViewKt$loadPhoto$1(we.h<?> hVar) {
        super(1);
        this.$listener = hVar;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((RequestParams) obj);
        return kotlin.l.a;
    }

    public final void invoke(@NotNull RequestParams requestParams) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1168816384")) {
            iSurgeon.surgeon$dispatch("-1168816384", new Object[]{this, requestParams});
            return;
        }
        kotlin.jvm.internal.i.f(requestParams, "$this$loadPhotoWaitForLayout");
        we.h<?> hVar = this.$listener;
        if (hVar != null) {
            requestParams.t0(hVar);
        }
    }
}
