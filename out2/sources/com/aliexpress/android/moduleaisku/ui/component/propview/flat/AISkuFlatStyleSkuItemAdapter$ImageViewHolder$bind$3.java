package com.aliexpress.android.moduleaisku.ui.component.propview.flat;

import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kv1.l;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
public final /* synthetic */ class AISkuFlatStyleSkuItemAdapter$ImageViewHolder$bind$3 extends FunctionReferenceImpl implements l<RemoteImageView, kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public AISkuFlatStyleSkuItemAdapter$ImageViewHolder$bind$3(Object obj) {
        super(1, obj, AISkuFlatStyleSkuItemAdapter.class, "setImageUtParams", "setImageUtParams(Lcom/alibaba/aliexpress/painter/widget/RemoteImageView;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((RemoteImageView) obj);
        return kotlin.l.a;
    }

    public final void invoke(@Nullable RemoteImageView remoteImageView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1032957989")) {
            iSurgeon.surgeon$dispatch("1032957989", new Object[]{this, remoteImageView});
        } else {
            AISkuFlatStyleSkuItemAdapter.x((AISkuFlatStyleSkuItemAdapter) ((CallableReference) this).receiver, remoteImageView);
        }
    }
}
