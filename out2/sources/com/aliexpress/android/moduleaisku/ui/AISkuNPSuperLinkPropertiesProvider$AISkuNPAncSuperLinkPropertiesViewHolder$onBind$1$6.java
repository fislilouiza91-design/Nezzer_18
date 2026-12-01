package com.aliexpress.android.moduleaisku.ui;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
public final /* synthetic */ class AISkuNPSuperLinkPropertiesProvider$AISkuNPAncSuperLinkPropertiesViewHolder$onBind$1$6 extends FunctionReferenceImpl implements kv1.p<Context, String, kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public AISkuNPSuperLinkPropertiesProvider$AISkuNPAncSuperLinkPropertiesViewHolder$onBind$1$6(Object obj) {
        super(2, obj, AISkuPanelViewModel.class, "jumpToBigImagePage", "jumpToBigImagePage(Landroid/content/Context;Ljava/lang/String;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((Context) obj, (String) obj2);
        return kotlin.l.a;
    }

    public final void invoke(@NotNull Context context, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1111753242")) {
            iSurgeon.surgeon$dispatch("-1111753242", new Object[]{this, context, str});
            return;
        }
        kotlin.jvm.internal.i.f(context, "p0");
        kotlin.jvm.internal.i.f(str, "p1");
        ((AISkuPanelViewModel) ((CallableReference) this).receiver).q3(context, str);
    }
}
