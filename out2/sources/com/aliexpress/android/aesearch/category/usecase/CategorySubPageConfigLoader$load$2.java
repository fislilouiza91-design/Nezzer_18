package com.aliexpress.android.aesearch.category.usecase;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lhx/b;", ManifestProperty.FetchType.NETWORK, "Lkotlin/l;", "invoke", "(Lhx/b;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class CategorySubPageConfigLoader$load$2 extends Lambda implements kv1.l<hx.b, kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ kv1.l<hx.b, kotlin.l> $onRender;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CategorySubPageConfigLoader$load$2(kv1.l<? super hx.b, kotlin.l> lVar) {
        super(1);
        this.$onRender = lVar;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((hx.b) obj);
        return kotlin.l.a;
    }

    public final void invoke(@Nullable hx.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2023985981")) {
            iSurgeon.surgeon$dispatch("2023985981", new Object[]{this, bVar});
        } else if (bVar != null) {
            this.$onRender.invoke(bVar);
        }
    }
}
