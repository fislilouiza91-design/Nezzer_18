package com.aliexpress.android.moduleaisku.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.lifecycle.LiveData;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.moduleaisku.data.model.AISkuCustomParam;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUProperty;
import com.aliexpress.android.moduleaisku.ui.component.propview.horizontal.AISkuUSSKUPropertiesHorizontalContainerV2;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class AISkuUSPropertiesProvider extends st.a<com.aliexpress.android.moduleaisku.viewmodel.b2> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final com.aliexpress.android.moduleaisku.util.w a;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/moduleaisku/ui/AISkuUSPropertiesProvider$AISkuANCPropertiesViewHolder;", "Lcom/aliexpress/android/moduleaisku/ui/AISkuNativeViewHolder;", "Lcom/aliexpress/android/moduleaisku/viewmodel/b2;", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class AISkuANCPropertiesViewHolder extends AISkuNativeViewHolder<com.aliexpress.android.moduleaisku.viewmodel.b2> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final LinearLayout b;
        public AISkuUSSKUPropertiesHorizontalContainerV2 c;

        @Nullable
        public com.alibaba.global.payment.cards.a d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AISkuANCPropertiesViewHolder(@NotNull View view, @NotNull com.aliexpress.android.moduleaisku.util.w wVar) {
            super(view, wVar);
            kotlin.jvm.internal.i.f(wVar, "skuTracker");
            View viewFindViewById = view.findViewById(2131366440);
            kotlin.jvm.internal.i.e(viewFindViewById, "itemView.findViewById(R.id.sku_info_container)");
            this.b = (LinearLayout) viewFindViewById;
        }

        public static void T(AISkuANCPropertiesViewHolder aISkuANCPropertiesViewHolder, List list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-793535538")) {
                iSurgeon.surgeon$dispatch("-793535538", new Object[]{aISkuANCPropertiesViewHolder, list});
                return;
            }
            kotlin.jvm.internal.i.f(aISkuANCPropertiesViewHolder, "this$0");
            if (list != null) {
                AISkuUSSKUPropertiesHorizontalContainerV2 aISkuUSSKUPropertiesHorizontalContainerV2 = aISkuANCPropertiesViewHolder.c;
                if (aISkuUSSKUPropertiesHorizontalContainerV2 != null) {
                    aISkuUSSKUPropertiesHorizontalContainerV2.setData(list);
                } else {
                    kotlin.jvm.internal.i.o("propsContainer");
                    throw null;
                }
            }
        }

        public static void U(AISkuANCPropertiesViewHolder aISkuANCPropertiesViewHolder, List list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1353335598")) {
                iSurgeon.surgeon$dispatch("1353335598", new Object[]{aISkuANCPropertiesViewHolder, list});
                return;
            }
            kotlin.jvm.internal.i.f(aISkuANCPropertiesViewHolder, "this$0");
            if (list != null) {
                AISkuUSSKUPropertiesHorizontalContainerV2 aISkuUSSKUPropertiesHorizontalContainerV2 = aISkuANCPropertiesViewHolder.c;
                if (aISkuUSSKUPropertiesHorizontalContainerV2 != null) {
                    aISkuUSSKUPropertiesHorizontalContainerV2.setData(list);
                } else {
                    kotlin.jvm.internal.i.o("propsContainer");
                    throw null;
                }
            }
        }

        @Override // com.aliexpress.android.moduleaisku.ui.AISkuNativeViewHolder
        /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
        public final void onBind(@Nullable com.aliexpress.android.moduleaisku.viewmodel.b2 b2Var) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-767402218")) {
                iSurgeon.surgeon$dispatch("-767402218", new Object[]{this, b2Var});
                return;
            }
            if (b2Var != null) {
                LinearLayout linearLayout = this.b;
                if (linearLayout.getChildCount() == 0) {
                    linearLayout.removeAllViews();
                    Context context = linearLayout.getContext();
                    kotlin.jvm.internal.i.e(context, "skuInfoContainer.context");
                    AISkuUSSKUPropertiesHorizontalContainerV2 aISkuUSSKUPropertiesHorizontalContainerV2 = new AISkuUSSKUPropertiesHorizontalContainerV2(context, new AISkuUSPropertiesProvider$AISkuANCPropertiesViewHolder$onBind$1$1(b2Var.N0()), new AISkuCustomParam((String) b2Var.N0().F2().d(), b2Var.getComponent().getCompName(), false, 4, null));
                    this.c = aISkuUSSKUPropertiesHorizontalContainerV2;
                    aISkuUSSKUPropertiesHorizontalContainerV2.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
                    AISkuUSSKUPropertiesHorizontalContainerV2 aISkuUSSKUPropertiesHorizontalContainerV3 = this.c;
                    if (aISkuUSSKUPropertiesHorizontalContainerV3 == null) {
                        kotlin.jvm.internal.i.o("propsContainer");
                        throw null;
                    }
                    linearLayout.addView(aISkuUSSKUPropertiesHorizontalContainerV3);
                }
                List<GalaxySKUProperty> list = (List) b2Var.N0().f3().d();
                if (list != null) {
                    AISkuUSSKUPropertiesHorizontalContainerV2 aISkuUSSKUPropertiesHorizontalContainerV4 = this.c;
                    if (aISkuUSSKUPropertiesHorizontalContainerV4 == null) {
                        kotlin.jvm.internal.i.o("propsContainer");
                        throw null;
                    }
                    aISkuUSSKUPropertiesHorizontalContainerV4.setData(list);
                }
                if (!com.aliexpress.android.moduleaisku.util.z.a.f1()) {
                    androidx.lifecycle.x owner = getOwner();
                    if (owner != null) {
                        b2Var.N0().f3().f(owner, new com.aliexpress.android.moduleaidetail.ui.m0(this, 1));
                        return;
                    }
                    return;
                }
                androidx.lifecycle.x owner2 = getOwner();
                if (owner2 != null) {
                    com.alibaba.global.payment.cards.a aVar = this.d;
                    if (aVar != null) {
                        b2Var.N0().f3().k(aVar);
                    }
                    this.d = new com.alibaba.global.payment.cards.a(this, 2);
                    LiveData<List<GalaxySKUProperty>> liveDataF3 = b2Var.N0().f3();
                    com.alibaba.global.payment.cards.a aVar2 = this.d;
                    kotlin.jvm.internal.i.c(aVar2);
                    liveDataF3.f(owner2, aVar2);
                }
            }
        }
    }

    public AISkuUSPropertiesProvider(@NotNull com.aliexpress.android.moduleaisku.util.w wVar) {
        this.a = wVar;
    }

    @Override // st.a
    public final ANCHolder create(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1103700470")) {
            return (AISkuANCPropertiesViewHolder) iSurgeon.surgeon$dispatch("1103700470", new Object[]{this, viewGroup});
        }
        View viewB = c8.a.b(2131559902, viewGroup, viewGroup, "parent", false);
        kotlin.jvm.internal.i.e(viewB, "view");
        return new AISkuANCPropertiesViewHolder(viewB, this.a);
    }
}
