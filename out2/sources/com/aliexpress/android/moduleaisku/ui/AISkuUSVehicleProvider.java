package com.aliexpress.android.moduleaisku.ui;

import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.felin.optional.draweetext.DraweeTextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.moduleaisku.viewmodel.z2;
import com.aliexpress.service.nav.Nav;
import kotlin.Metadata;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class AISkuUSVehicleProvider extends st.a<z2> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final com.aliexpress.android.moduleaisku.util.w a;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/moduleaisku/ui/AISkuUSVehicleProvider$AISkuAncVehicleVH;", "Lcom/aliexpress/android/moduleaisku/ui/AISkuNativeViewHolder;", "Lcom/aliexpress/android/moduleaisku/viewmodel/z2;", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class AISkuAncVehicleVH extends AISkuNativeViewHolder<z2> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final RemoteImageView b;

        @NotNull
        public final LinearLayout c;

        @NotNull
        public final LinearLayout d;

        @NotNull
        public final LinearLayout e;

        @NotNull
        public final DraweeTextView f;

        @NotNull
        public final DraweeTextView g;

        @NotNull
        public final AppCompatTextView h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AISkuAncVehicleVH(@NotNull View view, @NotNull com.aliexpress.android.moduleaisku.util.w wVar) {
            super(view, wVar);
            kotlin.jvm.internal.i.f(wVar, "skuTracker");
            RemoteImageView remoteImageViewFindViewById = view.findViewById(2131364201);
            kotlin.jvm.internal.i.e(remoteImageViewFindViewById, "itemView.findViewById(R.id.iv_edit_vehicle)");
            this.b = remoteImageViewFindViewById;
            View viewFindViewById = view.findViewById(2131364685);
            kotlin.jvm.internal.i.e(viewFindViewById, "itemView.findViewById(R.id.ll_find_similar_layout)");
            this.c = (LinearLayout) viewFindViewById;
            View viewFindViewById2 = view.findViewById(2131364740);
            kotlin.jvm.internal.i.e(viewFindViewById2, "itemView.findViewById(R.….ll_match_vehicle_layout)");
            this.d = (LinearLayout) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(2131364904);
            kotlin.jvm.internal.i.e(viewFindViewById3, "itemView.findViewById(R.id.ll_wait_select_layout)");
            this.e = (LinearLayout) viewFindViewById3;
            DraweeTextView draweeTextViewFindViewById = view.findViewById(2131367581);
            kotlin.jvm.internal.i.e(draweeTextViewFindViewById, "itemView.findViewById(R.id.tv_match_tips)");
            this.f = draweeTextViewFindViewById;
            DraweeTextView draweeTextViewFindViewById2 = view.findViewById(2131368062);
            kotlin.jvm.internal.i.e(draweeTextViewFindViewById2, "itemView.findViewById(R.id.tv_title)");
            this.g = draweeTextViewFindViewById2;
            AppCompatTextView appCompatTextViewFindViewById = view.findViewById(2131368069);
            kotlin.jvm.internal.i.e(appCompatTextViewFindViewById, "itemView.findViewById(R.id.tv_title_find)");
            this.h = appCompatTextViewFindViewById;
        }

        public static void T(AISkuAncVehicleVH aISkuAncVehicleVH, z2 z2Var, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "659400295")) {
                iSurgeon.surgeon$dispatch("659400295", new Object[]{aISkuAncVehicleVH, z2Var, view});
                return;
            }
            kotlin.jvm.internal.i.f(aISkuAncVehicleVH, "this$0");
            com.aliexpress.android.moduleaisku.util.w wVarS = aISkuAncVehicleVH.S();
            if (wVarS != null) {
                com.aliexpress.android.moduleaisku.util.w.c(wVarS, "BDG_Vehicle_Click", "chexingku", null, null, SecExceptionCode.SEC_ERROR_INIT_LOW_VERSION_DATA);
            }
            Nav.d(((RecyclerView.ViewHolder) aISkuAncVehicleVH).itemView.getContext()).z(z2Var.X0());
        }

        public static void U(AISkuAncVehicleVH aISkuAncVehicleVH, z2 z2Var, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "923097320")) {
                iSurgeon.surgeon$dispatch("923097320", new Object[]{aISkuAncVehicleVH, z2Var, view});
                return;
            }
            kotlin.jvm.internal.i.f(aISkuAncVehicleVH, "this$0");
            com.aliexpress.android.moduleaisku.util.w wVarS = aISkuAncVehicleVH.S();
            if (wVarS != null) {
                com.aliexpress.android.moduleaisku.util.w.c(wVarS, "BDG_Vehicle_Click", "chexingku", null, null, SecExceptionCode.SEC_ERROR_INIT_LOW_VERSION_DATA);
            }
            Nav.d(((RecyclerView.ViewHolder) aISkuAncVehicleVH).itemView.getContext()).z(z2Var.X0());
        }

        public static void V(AISkuAncVehicleVH aISkuAncVehicleVH, z2 z2Var, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1186794345")) {
                iSurgeon.surgeon$dispatch("1186794345", new Object[]{aISkuAncVehicleVH, z2Var, view});
            } else {
                kotlin.jvm.internal.i.f(aISkuAncVehicleVH, "this$0");
                Nav.d(((RecyclerView.ViewHolder) aISkuAncVehicleVH).itemView.getContext()).z(z2Var.S0());
            }
        }

        public final SpannableStringBuilder W(int i, String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1941189373")) {
                return (SpannableStringBuilder) iSurgeon.surgeon$dispatch("-1941189373", new Object[]{this, str, Integer.valueOf(i)});
            }
            try {
                if (str == null) {
                    return new SpannableStringBuilder();
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(Html.fromHtml(str));
                ImageSpan[] imageSpanArr = (ImageSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ImageSpan.class);
                kotlin.jvm.internal.i.e(imageSpanArr, "images");
                for (ImageSpan imageSpan : imageSpanArr) {
                    kotlin.jvm.internal.i.c(imageSpan);
                    X(spannableStringBuilder, imageSpan, i, i);
                }
                return spannableStringBuilder;
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
                return new SpannableStringBuilder();
            }
        }

        public final void X(SpannableStringBuilder spannableStringBuilder, ImageSpan imageSpan, int i, int i2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1072302532")) {
                iSurgeon.surgeon$dispatch("1072302532", new Object[]{this, spannableStringBuilder, imageSpan, Integer.valueOf(i), Integer.valueOf(i2)});
            } else {
                spannableStringBuilder.setSpan(new com.aliexpress.android.moduleaisku.ui.component.b(imageSpan.getSource(), i, i2), spannableStringBuilder.getSpanStart(imageSpan), spannableStringBuilder.getSpanEnd(imageSpan), spannableStringBuilder.getSpanFlags(imageSpan));
                spannableStringBuilder.removeSpan(imageSpan);
            }
        }

        @Override // com.aliexpress.android.moduleaisku.ui.AISkuNativeViewHolder
        /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
        public final void onBind(@Nullable final z2 z2Var) {
            String strP0;
            final int i = 0;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-846069246")) {
                iSurgeon.surgeon$dispatch("-846069246", new Object[]{this, z2Var});
                return;
            }
            if (z2Var != null) {
                boolean zA = kotlin.jvm.internal.i.a(z2Var.W0(), "wait_select");
                DraweeTextView draweeTextView = this.g;
                LinearLayout linearLayout = this.d;
                LinearLayout linearLayout2 = this.e;
                if (zA) {
                    linearLayout2.setVisibility(0);
                    linearLayout.setVisibility(8);
                    draweeTextView.setText(W(draweeTextView.getLineHeight(), z2Var.U0()));
                    linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.moduleaisku.ui.t2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            switch (i) {
                                case 0:
                                    AISkuUSVehicleProvider.AISkuAncVehicleVH.T((AISkuUSVehicleProvider.AISkuAncVehicleVH) this, (z2) z2Var, view);
                                    break;
                                default:
                                    com.aliexpress.module.addon.anc.biz.components.recommend.grid.a.S(this, (JSONObject) z2Var, view);
                                    break;
                            }
                        }
                    });
                } else {
                    linearLayout2.setVisibility(8);
                    linearLayout.setVisibility(0);
                    this.f.setText(W(draweeTextView.getLineHeight(), z2Var.U0()));
                    this.b.load(z2Var.V0());
                    linearLayout.setOnClickListener(new com.aliexpress.android.aeaicart.ui.floor.d(this, z2Var, 1));
                    if (!z2Var.T0() && (strP0 = z2Var.P0()) != null && strP0.length() > 0) {
                        LinearLayout linearLayout3 = this.c;
                        linearLayout3.setVisibility(0);
                        this.h.setText(z2Var.P0());
                        linearLayout3.setOnClickListener(new u2(this, z2Var, 0));
                    }
                }
                com.aliexpress.android.moduleaisku.util.w wVarS = S();
                if (wVarS != null) {
                    com.aliexpress.android.moduleaisku.util.w.a(wVarS, "Page_SKUSelecting_BDG_Vehicle_Exposure", "chexingku", null, null, false, 60);
                }
                z2Var.N0().w2().m(z2Var.O0());
            }
        }
    }

    public AISkuUSVehicleProvider(@NotNull com.aliexpress.android.moduleaisku.util.w wVar) {
        this.a = wVar;
    }

    @Override // st.a
    public final ANCHolder create(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1036515130")) {
            return (AISkuAncVehicleVH) iSurgeon.surgeon$dispatch("-1036515130", new Object[]{this, viewGroup});
        }
        View viewB = c8.a.b(2131558749, viewGroup, viewGroup, "parent", false);
        kotlin.jvm.internal.i.e(viewB, "view");
        return new AISkuAncVehicleVH(viewB, this.a);
    }
}
