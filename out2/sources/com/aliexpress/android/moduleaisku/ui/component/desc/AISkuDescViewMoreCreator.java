package com.aliexpress.android.moduleaisku.ui.component.desc;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.moduleaisku.ui.AISkuNativeViewHolder;
import com.aliexpress.android.moduleaisku.util.w;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u70.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class AISkuDescViewMoreCreator extends st.a<e.a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final w a;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/moduleaisku/ui/component/desc/AISkuDescViewMoreCreator$AISkuDescViewMoreViewHolder;", "Lcom/aliexpress/android/moduleaisku/ui/AISkuNativeViewHolder;", "Lu70/e$a;", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class AISkuDescViewMoreViewHolder extends AISkuNativeViewHolder<e.a> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final TextView b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AISkuDescViewMoreViewHolder(@NotNull View view, @NotNull w wVar) {
            super(view, wVar);
            i.f(wVar, "skuTracker");
            this.b = (TextView) view.findViewById(2131362469);
        }

        public static void T(e.a aVar, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-639496264")) {
                iSurgeon.surgeon$dispatch("-639496264", new Object[]{aVar, view});
            } else {
                aVar.S0();
            }
        }

        @Override // com.aliexpress.android.moduleaisku.ui.AISkuNativeViewHolder
        /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
        public final void onBind(@Nullable e.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "642963451")) {
                iSurgeon.surgeon$dispatch("642963451", new Object[]{this, aVar});
                return;
            }
            if (aVar != null) {
                String strP0 = aVar.P0();
                if (strP0 != null && strP0.length() > 0) {
                    this.b.setText(aVar.P0());
                }
                ((RecyclerView.ViewHolder) this).itemView.setOnClickListener(new com.aliexpress.component.ahe.view.widgets.i(aVar, 2));
            }
        }
    }

    public AISkuDescViewMoreCreator(@NotNull w wVar) {
        this.a = wVar;
    }

    @Override // st.a
    public final ANCHolder create(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-611234264")) {
            return (AISkuDescViewMoreViewHolder) iSurgeon.surgeon$dispatch("-611234264", new Object[]{this, viewGroup});
        }
        View viewB = c8.a.b(2131558722, viewGroup, viewGroup, "parent", false);
        i.e(viewB, "itemView");
        return new AISkuDescViewMoreViewHolder(viewB, this.a);
    }
}
