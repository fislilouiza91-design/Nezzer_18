package com.aliexpress.android.moduleaisku.ui;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUPropertyValue;
import com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
public final /* synthetic */ class AISkuNPSuperLinkPropertiesProvider$AISkuNPAncSuperLinkPropertiesViewHolder$onBind$1$3 extends FunctionReferenceImpl implements kv1.r<Context, String, Integer, GalaxySKUPropertyValue, kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public AISkuNPSuperLinkPropertiesProvider$AISkuNPAncSuperLinkPropertiesViewHolder$onBind$1$3(Object obj) {
        super(4, obj, AISkuPanelViewModel.class, "navToNewBlackLightPage", "navToNewBlackLightPage(Landroid/content/Context;Ljava/lang/String;ILcom/aliexpress/android/moduleaisku/legacy/detail/data/sku/GalaxySKUPropertyValue;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        invoke((Context) obj, (String) obj2, ((Number) obj3).intValue(), (GalaxySKUPropertyValue) obj4);
        return kotlin.l.a;
    }

    public final void invoke(@NotNull Context context, @NotNull String str, int i, @Nullable GalaxySKUPropertyValue galaxySKUPropertyValue) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1785397034")) {
            iSurgeon.surgeon$dispatch("-1785397034", new Object[]{this, context, str, Integer.valueOf(i), galaxySKUPropertyValue});
            return;
        }
        kotlin.jvm.internal.i.f(context, "p0");
        kotlin.jvm.internal.i.f(str, "p1");
        ((AISkuPanelViewModel) ((CallableReference) this).receiver).v3(context, str, i, galaxySKUPropertyValue);
    }
}
