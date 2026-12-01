package com.aliexpress.android.moduleaisku.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.moduleaisku.data.model.AISkuCustomParam;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUProperty;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUPropertyValue;
import com.aliexpress.android.moduleaisku.ui.component.propview.flat.AISkuNPSKUPropertiesFlatStyleContainer;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class AISkuNPSuperLinkPropertiesProvider extends st.a<com.aliexpress.android.moduleaisku.viewmodel.o2> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final com.aliexpress.android.moduleaisku.util.w a;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/moduleaisku/ui/AISkuNPSuperLinkPropertiesProvider$AISkuNPAncSuperLinkPropertiesViewHolder;", "Lcom/aliexpress/android/moduleaisku/ui/AISkuNativeViewHolder;", "Lcom/aliexpress/android/moduleaisku/viewmodel/o2;", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class AISkuNPAncSuperLinkPropertiesViewHolder extends AISkuNativeViewHolder<com.aliexpress.android.moduleaisku.viewmodel.o2> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public AISkuNPSKUPropertiesFlatStyleContainer b;

        @Nullable
        public com.alibaba.global.verifysdk.sms.d c;

        @NotNull
        public final LinearLayout d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AISkuNPAncSuperLinkPropertiesViewHolder(@NotNull View view, @NotNull com.aliexpress.android.moduleaisku.util.w wVar) {
            super(view, wVar);
            kotlin.jvm.internal.i.f(wVar, "skuTracker");
            View viewFindViewById = view.findViewById(2131366440);
            kotlin.jvm.internal.i.e(viewFindViewById, "itemView.findViewById(R.id.sku_info_container)");
            this.d = (LinearLayout) viewFindViewById;
        }

        public static void T(AISkuNPAncSuperLinkPropertiesViewHolder aISkuNPAncSuperLinkPropertiesViewHolder, List list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1478919698")) {
                iSurgeon.surgeon$dispatch("1478919698", new Object[]{aISkuNPAncSuperLinkPropertiesViewHolder, list});
                return;
            }
            kotlin.jvm.internal.i.f(aISkuNPAncSuperLinkPropertiesViewHolder, "this$0");
            if (list != null) {
                AISkuNPSKUPropertiesFlatStyleContainer aISkuNPSKUPropertiesFlatStyleContainer = aISkuNPAncSuperLinkPropertiesViewHolder.b;
                if (aISkuNPSKUPropertiesFlatStyleContainer != null) {
                    aISkuNPSKUPropertiesFlatStyleContainer.setData(list);
                } else {
                    kotlin.jvm.internal.i.o("propsContainer");
                    throw null;
                }
            }
        }

        @Override // com.aliexpress.android.moduleaisku.ui.AISkuNativeViewHolder
        /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
        public final void onBind(@Nullable final com.aliexpress.android.moduleaisku.viewmodel.o2 o2Var) {
            AISkuNPSKUPropertiesFlatStyleContainer aISkuNPSKUPropertiesFlatStyleContainer;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "950974855")) {
                iSurgeon.surgeon$dispatch("950974855", new Object[]{this, o2Var});
                return;
            }
            if (o2Var != null) {
                LinearLayout linearLayout = this.d;
                if (linearLayout.getChildCount() == 0) {
                    linearLayout.removeAllViews();
                    if (com.aliexpress.android.moduleaisku.util.z.a.e0((JSONObject) o2Var.N0().o2().d())) {
                        Context context = linearLayout.getContext();
                        kotlin.jvm.internal.i.e(context, "skuInfoContainer.context");
                        aISkuNPSKUPropertiesFlatStyleContainer = new AISkuNPSKUPropertiesFlatStyleContainer(context, new kv1.l<GalaxySKUPropertyValue, kotlin.l>() { // from class: com.aliexpress.android.moduleaisku.ui.AISkuNPSuperLinkPropertiesProvider$AISkuNPAncSuperLinkPropertiesViewHolder$onBind$1$1
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((GalaxySKUPropertyValue) obj);
                                return kotlin.l.a;
                            }

                            public final void invoke(@NotNull GalaxySKUPropertyValue galaxySKUPropertyValue) {
                                ISurgeon iSurgeon2 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon2, "-1850755929")) {
                                    iSurgeon2.surgeon$dispatch("-1850755929", new Object[]{this, galaxySKUPropertyValue});
                                } else {
                                    kotlin.jvm.internal.i.f(galaxySKUPropertyValue, "pvItem");
                                    o2Var.O0(galaxySKUPropertyValue);
                                }
                            }
                        }, new AISkuNPSuperLinkPropertiesProvider$AISkuNPAncSuperLinkPropertiesViewHolder$onBind$1$2(o2Var.N0()), S(), o2Var.U0(), o2Var.V0(), o2Var.X0(), null, new AISkuNPSuperLinkPropertiesProvider$AISkuNPAncSuperLinkPropertiesViewHolder$onBind$1$3(o2Var.N0()), new AISkuCustomParam((String) o2Var.N0().F2().d(), o2Var.getComponent().getCompName(), false, 4, null), o2Var.T0(), 128, null);
                    } else {
                        Context context2 = linearLayout.getContext();
                        kotlin.jvm.internal.i.e(context2, "skuInfoContainer.context");
                        aISkuNPSKUPropertiesFlatStyleContainer = new AISkuNPSKUPropertiesFlatStyleContainer(context2, new kv1.l<GalaxySKUPropertyValue, kotlin.l>() { // from class: com.aliexpress.android.moduleaisku.ui.AISkuNPSuperLinkPropertiesProvider$AISkuNPAncSuperLinkPropertiesViewHolder$onBind$1$4
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((GalaxySKUPropertyValue) obj);
                                return kotlin.l.a;
                            }

                            public final void invoke(@NotNull GalaxySKUPropertyValue galaxySKUPropertyValue) {
                                ISurgeon iSurgeon2 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon2, "15748996")) {
                                    iSurgeon2.surgeon$dispatch("15748996", new Object[]{this, galaxySKUPropertyValue});
                                } else {
                                    kotlin.jvm.internal.i.f(galaxySKUPropertyValue, "pvItem");
                                    o2Var.O0(galaxySKUPropertyValue);
                                }
                            }
                        }, new AISkuNPSuperLinkPropertiesProvider$AISkuNPAncSuperLinkPropertiesViewHolder$onBind$1$5(o2Var.N0()), S(), o2Var.U0(), o2Var.V0(), o2Var.X0(), new AISkuNPSuperLinkPropertiesProvider$AISkuNPAncSuperLinkPropertiesViewHolder$onBind$1$6(o2Var.N0()), null, new AISkuCustomParam((String) o2Var.N0().F2().d(), o2Var.getComponent().getCompName(), false, 4, null), null, 1280, null);
                    }
                    this.b = aISkuNPSKUPropertiesFlatStyleContainer;
                    aISkuNPSKUPropertiesFlatStyleContainer.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
                    AISkuNPSKUPropertiesFlatStyleContainer aISkuNPSKUPropertiesFlatStyleContainer2 = this.b;
                    if (aISkuNPSKUPropertiesFlatStyleContainer2 == null) {
                        kotlin.jvm.internal.i.o("propsContainer");
                        throw null;
                    }
                    linearLayout.addView(aISkuNPSKUPropertiesFlatStyleContainer2);
                }
                androidx.lifecycle.x owner = getOwner();
                if (owner != null) {
                    com.alibaba.global.verifysdk.sms.d dVar = this.c;
                    if (dVar != null) {
                        o2Var.W0().k(dVar);
                    }
                    this.c = new com.alibaba.global.verifysdk.sms.d(this, 1);
                    androidx.lifecycle.e0<List<GalaxySKUProperty>> e0VarW0 = o2Var.W0();
                    com.alibaba.global.verifysdk.sms.d dVar2 = this.c;
                    kotlin.jvm.internal.i.c(dVar2);
                    e0VarW0.f(owner, dVar2);
                }
            }
        }
    }

    public AISkuNPSuperLinkPropertiesProvider(@NotNull com.aliexpress.android.moduleaisku.util.w wVar) {
        this.a = wVar;
    }

    @Override // st.a
    public final ANCHolder create(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "393529801")) {
            return (AISkuNPAncSuperLinkPropertiesViewHolder) iSurgeon.surgeon$dispatch("393529801", new Object[]{this, viewGroup});
        }
        View viewB = c8.a.b(2131558736, viewGroup, viewGroup, "parent", false);
        kotlin.jvm.internal.i.e(viewB, "view");
        return new AISkuNPAncSuperLinkPropertiesViewHolder(viewB, this.a);
    }
}
