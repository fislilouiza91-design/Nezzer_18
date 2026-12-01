package com.aliexpress.android.moduleaidetail.ui.floor.service;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alibaba.aliexpress.aeui.iconfont.AEIconFontView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.moduleaidetail.ui.base.AIDetailBaseHolder;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import st.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class BuyerProtectProvider extends a<a70.a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ui/floor/service/BuyerProtectProvider$BuyerProtectHolder;", "Lcom/aliexpress/android/moduleaidetail/ui/base/AIDetailBaseHolder;", "La70/a;", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class BuyerProtectHolder extends AIDetailBaseHolder<a70.a> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final TextView e;

        @NotNull
        public final AEIconFontView f;

        @NotNull
        public final ConstraintLayout g;

        public BuyerProtectHolder(@NotNull View view) {
            super(view, null);
            View viewFindViewById = view.findViewById(2131367219);
            i.e(viewFindViewById, "itemView.findViewById(R.id.tv_copy)");
            this.e = (TextView) viewFindViewById;
            AEIconFontView aEIconFontViewFindViewById = view.findViewById(2131367877);
            i.e(aEIconFontViewFindViewById, "itemView.findViewById(R.id.tv_select)");
            this.f = aEIconFontViewFindViewById;
            ConstraintLayout constraintLayoutFindViewById = view.findViewById(2131366335);
            i.e(constraintLayoutFindViewById, "itemView.findViewById(R.id.service_content)");
            this.g = constraintLayoutFindViewById;
        }

        @Override // com.aliexpress.android.moduleaidetail.ui.base.AIDetailBaseHolder
        public final void V(dt.a aVar) {
            a70.a aVar2 = (a70.a) aVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "829394897")) {
                iSurgeon.surgeon$dispatch("829394897", new Object[]{this, aVar2});
                return;
            }
            if (aVar2 == null) {
                return;
            }
            if (aVar2.getTitle() == null) {
                ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -2);
                layoutParams.height = 0;
                this.g.setLayoutParams(layoutParams);
            } else {
                n50.a aVar3 = n50.a.a;
                AEIconFontView aEIconFontView = this.f;
                Context context = aEIconFontView.getContext();
                i.e(context, "tvSelect.context");
                aVar3.a(context, aEIconFontView);
                this.e.setText(aVar2.getTitle());
            }
        }
    }

    @Override // st.a
    public final ANCHolder create(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-829447901")) {
            return (BuyerProtectHolder) iSurgeon.surgeon$dispatch("-829447901", new Object[]{this, viewGroup});
        }
        View viewB = c8.a.b(2131559884, viewGroup, viewGroup, "parent", false);
        i.e(viewB, "view");
        return new BuyerProtectHolder(viewB);
    }
}
