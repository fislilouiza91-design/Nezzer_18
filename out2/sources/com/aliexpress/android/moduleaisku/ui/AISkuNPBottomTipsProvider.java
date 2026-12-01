package com.aliexpress.android.moduleaisku.ui;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class AISkuNPBottomTipsProvider extends st.a<com.aliexpress.android.moduleaisku.viewmodel.c> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final com.ahe.android.hybridengine.x0 a;

    @NotNull
    public final com.aliexpress.android.moduleaisku.util.w b;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/moduleaisku/ui/AISkuNPBottomTipsProvider$AISkuAncBottomTipsVH;", "Lcom/aliexpress/android/moduleaisku/ui/AISkuNativeViewHolder;", "Lcom/aliexpress/android/moduleaisku/viewmodel/c;", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class AISkuAncBottomTipsVH extends AISkuNativeViewHolder<com.aliexpress.android.moduleaisku.viewmodel.c> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final com.aliexpress.android.moduleaisku.util.b b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AISkuAncBottomTipsVH(@NotNull View view, @NotNull com.ahe.android.hybridengine.x0 x0Var, @NotNull com.aliexpress.android.moduleaisku.util.w wVar) {
            super(view, wVar);
            kotlin.jvm.internal.i.f(x0Var, "aheEngine");
            kotlin.jvm.internal.i.f(wVar, "skuTracker");
            this.b = new com.aliexpress.android.moduleaisku.util.b(x0Var);
        }

        @Override // com.aliexpress.android.moduleaisku.ui.AISkuNativeViewHolder
        /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
        public final void onBind(@Nullable com.aliexpress.android.moduleaisku.viewmodel.c cVar) {
            String aheUrl;
            String aheName;
            IGalaxyComponent component;
            JSONObject fields;
            Long lI;
            String aheName2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "230137234")) {
                iSurgeon.surgeon$dispatch("230137234", new Object[]{this, cVar});
                return;
            }
            if (cVar == null) {
                return;
            }
            com.aliexpress.android.moduleaisku.util.z zVar = com.aliexpress.android.moduleaisku.util.z.a;
            String strG1 = zVar.g1();
            boolean z = strG1.length() > 0 && (aheName2 = cVar.getAheName()) != null && aheName2.length() > 0 && kotlin.text.w.u(strG1, cVar.getAheName(), false);
            if (!zVar.m1() || (aheUrl = cVar.getAheUrl()) == null || aheUrl.length() <= 0 || (aheName = cVar.getAheName()) == null || aheName.length() <= 0) {
                return;
            }
            String aheVersion = cVar.getAheVersion();
            if ((aheVersion != null ? kotlin.text.s.i(aheVersion) : null) == null || kotlin.jvm.internal.i.a(cVar.getAheDegrade(), Boolean.TRUE) || z || (component = cVar.getComponent()) == null || (fields = component.getFields()) == null) {
                return;
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-798611771")) {
                iSurgeon2.surgeon$dispatch("-798611771", new Object[]{this, cVar, fields});
                return;
            }
            AHETemplateItem aHETemplateItem = new AHETemplateItem();
            String aheName3 = cVar.getAheName();
            String str = InitSecurityBridge.BLANK_STRING;
            if (aheName3 == null) {
                aheName3 = InitSecurityBridge.BLANK_STRING;
            }
            aHETemplateItem.name = aheName3;
            String aheVersion2 = cVar.getAheVersion();
            aHETemplateItem.version = (aheVersion2 == null || (lI = kotlin.text.s.i(aheVersion2)) == null) ? 1L : lI.longValue();
            String aheUrl2 = cVar.getAheUrl();
            if (aheUrl2 != null) {
                str = aheUrl2;
            }
            aHETemplateItem.templateUrl = str;
            FrameLayout frameLayout = (FrameLayout) ((RecyclerView.ViewHolder) this).itemView.findViewById(2131362378);
            com.aliexpress.android.moduleaisku.util.b bVar = this.b;
            if (bVar != null) {
                bVar.b(aHETemplateItem, fields, frameLayout, cVar.getComponent());
            }
        }
    }

    public AISkuNPBottomTipsProvider(@NotNull com.ahe.android.hybridengine.x0 x0Var, @NotNull com.aliexpress.android.moduleaisku.util.w wVar) {
        kotlin.jvm.internal.i.f(x0Var, "aheEngine");
        this.a = x0Var;
        this.b = wVar;
    }

    @Override // st.a
    public final ANCHolder create(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1665699251")) {
            return (AISkuAncBottomTipsVH) iSurgeon.surgeon$dispatch("-1665699251", new Object[]{this, viewGroup});
        }
        View viewB = c8.a.b(2131558714, viewGroup, viewGroup, "parent", false);
        kotlin.jvm.internal.i.e(viewB, "view");
        return new AISkuAncBottomTipsVH(viewB, this.a, this.b);
    }
}
