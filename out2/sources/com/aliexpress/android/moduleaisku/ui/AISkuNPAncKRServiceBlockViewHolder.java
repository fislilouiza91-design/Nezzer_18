package com.aliexpress.android.moduleaisku.ui;

import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/moduleaisku/ui/AISkuNPAncKRServiceBlockViewHolder;", "Lcom/aliexpress/android/moduleaisku/ui/AISkuNativeViewHolder;", "Lcom/aliexpress/android/moduleaisku/viewmodel/k0;", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AISkuNPAncKRServiceBlockViewHolder extends AISkuNativeViewHolder<com.aliexpress.android.moduleaisku.viewmodel.k0> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final com.aliexpress.android.moduleaisku.util.b b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AISkuNPAncKRServiceBlockViewHolder(@NotNull View view, @NotNull com.ahe.android.hybridengine.x0 x0Var, @NotNull com.aliexpress.android.moduleaisku.util.w wVar) {
        super(view, wVar);
        kotlin.jvm.internal.i.f(x0Var, "aheEngine");
        kotlin.jvm.internal.i.f(wVar, "skuTracker");
        this.b = new com.aliexpress.android.moduleaisku.util.b(x0Var);
        kotlin.jvm.internal.i.e(view.findViewById(2131366449), "itemView.findViewById(R.id.sl_shimmer_layout)");
    }

    @Override // com.aliexpress.android.moduleaisku.ui.AISkuNativeViewHolder
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public final void onBind(@Nullable com.aliexpress.android.moduleaisku.viewmodel.k0 k0Var) {
        String aheUrl;
        String aheName;
        JSONObject fields;
        Long lI;
        String aheName2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1763232118")) {
            iSurgeon.surgeon$dispatch("1763232118", new Object[]{this, k0Var});
            return;
        }
        if (k0Var == null) {
            return;
        }
        com.aliexpress.android.moduleaisku.util.z zVar = com.aliexpress.android.moduleaisku.util.z.a;
        String strG1 = zVar.g1();
        boolean z = strG1.length() > 0 && (aheName2 = k0Var.getAheName()) != null && aheName2.length() > 0 && kotlin.text.w.u(strG1, k0Var.getAheName(), false);
        if (zVar.m1() && (aheUrl = k0Var.getAheUrl()) != null && aheUrl.length() > 0 && (aheName = k0Var.getAheName()) != null && aheName.length() > 0) {
            String aheVersion = k0Var.getAheVersion();
            if ((aheVersion != null ? kotlin.text.s.i(aheVersion) : null) != null && !kotlin.jvm.internal.i.a(k0Var.getAheDegrade(), Boolean.TRUE) && !z && (fields = k0Var.getComponent().getFields()) != null) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1047172129")) {
                    iSurgeon2.surgeon$dispatch("1047172129", new Object[]{this, k0Var, fields});
                } else {
                    AHETemplateItem aHETemplateItem = new AHETemplateItem();
                    String aheName3 = k0Var.getAheName();
                    String str = InitSecurityBridge.BLANK_STRING;
                    if (aheName3 == null) {
                        aheName3 = InitSecurityBridge.BLANK_STRING;
                    }
                    aHETemplateItem.name = aheName3;
                    String aheVersion2 = k0Var.getAheVersion();
                    aHETemplateItem.version = (aheVersion2 == null || (lI = kotlin.text.s.i(aheVersion2)) == null) ? 1L : lI.longValue();
                    String aheUrl2 = k0Var.getAheUrl();
                    if (aheUrl2 != null) {
                        str = aheUrl2;
                    }
                    aHETemplateItem.templateUrl = str;
                    this.b.b(aHETemplateItem, fields, (FrameLayout) ((RecyclerView.ViewHolder) this).itemView.findViewById(2131363177), k0Var.getComponent());
                }
            }
        }
        JSONObject fields2 = k0Var.getComponent().getFields();
        if (fields2 != null) {
            k0Var.updateServiceInfoForPdp(fields2);
        }
    }
}
