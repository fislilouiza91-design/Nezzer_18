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
import com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class AISkuBuyTogetherProvider extends st.a<com.aliexpress.android.moduleaisku.viewmodel.f> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final com.ahe.android.hybridengine.x0 a;

    @NotNull
    public final com.aliexpress.android.moduleaisku.util.w b;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/moduleaisku/ui/AISkuBuyTogetherProvider$AISkuANCBuyTogetherVH;", "Lcom/aliexpress/android/moduleaisku/ui/AISkuNativeViewHolder;", "Lcom/aliexpress/android/moduleaisku/viewmodel/f;", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class AISkuANCBuyTogetherVH extends AISkuNativeViewHolder<com.aliexpress.android.moduleaisku.viewmodel.f> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final com.ahe.android.hybridengine.x0 b;

        @Nullable
        public com.aliexpress.android.moduleaisku.viewmodel.f c;

        @Nullable
        public com.aliexpress.android.moduleaisku.util.b d;
        public boolean e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AISkuANCBuyTogetherVH(@NotNull com.ahe.android.hybridengine.x0 x0Var, @NotNull FrameLayout frameLayout, @NotNull com.aliexpress.android.moduleaisku.util.w wVar) {
            super(frameLayout, wVar);
            kotlin.jvm.internal.i.f(x0Var, "aheEngineRouter");
            kotlin.jvm.internal.i.f(wVar, "tracker");
            this.b = x0Var;
            this.e = true;
        }

        public static void T(AISkuANCBuyTogetherVH aISkuANCBuyTogetherVH, i70.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "451296907")) {
                iSurgeon.surgeon$dispatch("451296907", new Object[]{aISkuANCBuyTogetherVH, aVar});
            } else {
                kotlin.jvm.internal.i.f(aISkuANCBuyTogetherVH, "this$0");
                aISkuANCBuyTogetherVH.V(aISkuANCBuyTogetherVH.c, aVar != null ? aVar.a() : null);
            }
        }

        @Override // com.aliexpress.android.moduleaisku.ui.AISkuNativeViewHolder
        /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
        public final void onBind(@Nullable com.aliexpress.android.moduleaisku.viewmodel.f fVar) {
            com.aliexpress.android.moduleaisku.viewmodel.f fVar2;
            AISkuPanelViewModel aISkuPanelViewModelN0;
            androidx.lifecycle.d0<i70.a> d0VarC2;
            AISkuPanelViewModel aISkuPanelViewModelN1;
            androidx.lifecycle.d0<i70.a> d0VarC3;
            i70.a aVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-744565689")) {
                iSurgeon.surgeon$dispatch("-744565689", new Object[]{this, fVar});
                return;
            }
            this.c = fVar;
            V(fVar, (fVar == null || (aISkuPanelViewModelN1 = fVar.N0()) == null || (d0VarC3 = aISkuPanelViewModelN1.c2()) == null || (aVar = (i70.a) d0VarC3.d()) == null) ? null : aVar.a());
            if (this.e) {
                androidx.lifecycle.x owner = getOwner();
                if (owner != null && (fVar2 = this.c) != null && (aISkuPanelViewModelN0 = fVar2.N0()) != null && (d0VarC2 = aISkuPanelViewModelN0.c2()) != null) {
                    d0VarC2.f(owner, new com.alibaba.global.payment.ui.viewholder2.m(this, 2));
                }
                this.e = false;
            }
        }

        public final void V(com.aliexpress.android.moduleaisku.viewmodel.f fVar, JSONObject jSONObject) {
            String string;
            String string2;
            String string3;
            Long lI;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "994478271")) {
                iSurgeon.surgeon$dispatch("994478271", new Object[]{this, fVar, jSONObject});
                return;
            }
            com.ahe.android.hybridengine.x0 x0Var = this.b;
            if (x0Var == null || jSONObject == null || fVar == null) {
                return;
            }
            JSONObject engineInfo = fVar.getData().getEngineInfo();
            JSONObject jSONObject2 = engineInfo != null ? engineInfo.getJSONObject("extension") : null;
            AHETemplateItem aHETemplateItem = new AHETemplateItem();
            String str = InitSecurityBridge.BLANK_STRING;
            if (jSONObject2 == null || (string = jSONObject2.getString("aheName")) == null) {
                string = InitSecurityBridge.BLANK_STRING;
            }
            aHETemplateItem.name = string;
            aHETemplateItem.version = (jSONObject2 == null || (string3 = jSONObject2.getString("aheVersion")) == null || (lI = kotlin.text.s.i(string3)) == null) ? 1L : lI.longValue();
            if (jSONObject2 != null && (string2 = jSONObject2.getString("aheUrl")) != null) {
                str = string2;
            }
            aHETemplateItem.templateUrl = str;
            if (this.d == null) {
                this.d = new com.aliexpress.android.moduleaisku.util.b(x0Var);
            }
            com.aliexpress.android.moduleaisku.util.b bVar = this.d;
            if (bVar != null) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put(AHEWrapperView.DATA, jSONObject);
                kotlin.l lVar = kotlin.l.a;
                View view = ((RecyclerView.ViewHolder) this).itemView;
                bVar.b(aHETemplateItem, jSONObject3, view instanceof ViewGroup ? (ViewGroup) view : null, fVar.getData());
            }
        }
    }

    public AISkuBuyTogetherProvider(@NotNull com.ahe.android.hybridengine.x0 x0Var, @NotNull com.aliexpress.android.moduleaisku.util.w wVar) {
        kotlin.jvm.internal.i.f(x0Var, "aheEngineRouter");
        this.a = x0Var;
        this.b = wVar;
    }

    @Override // st.a
    @NotNull
    public final ANCHolder<com.aliexpress.android.moduleaisku.viewmodel.f> create(@NotNull ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1593218726")) {
            return (ANCHolder) iSurgeon.surgeon$dispatch("1593218726", new Object[]{this, viewGroup});
        }
        kotlin.jvm.internal.i.f(viewGroup, "parent");
        FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        return new AISkuANCBuyTogetherVH(this.a, frameLayout, this.b);
    }
}
