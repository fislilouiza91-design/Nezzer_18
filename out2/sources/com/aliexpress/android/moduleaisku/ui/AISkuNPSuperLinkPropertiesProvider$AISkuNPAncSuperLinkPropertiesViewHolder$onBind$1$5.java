package com.aliexpress.android.moduleaisku.ui;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
public final /* synthetic */ class AISkuNPSuperLinkPropertiesProvider$AISkuNPAncSuperLinkPropertiesViewHolder$onBind$1$5 extends FunctionReferenceImpl implements kv1.l<String, kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public AISkuNPSuperLinkPropertiesProvider$AISkuNPAncSuperLinkPropertiesViewHolder$onBind$1$5(Object obj) {
        super(1, obj, AISkuPanelViewModel.class, "asyncSkuAfterChangeCountry", "asyncSkuAfterChangeCountry(Ljava/lang/String;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((String) obj);
        return kotlin.l.a;
    }

    public final void invoke(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "500628823")) {
            iSurgeon.surgeon$dispatch("500628823", new Object[]{this, str});
        } else {
            kotlin.jvm.internal.i.f(str, "p0");
            ((AISkuPanelViewModel) ((CallableReference) this).receiver).u1(str);
        }
    }
}
