package com.aliexpress.android.moduleaisku.ui;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.text.style.StyleSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.aeui.iconfont.AEIconFontView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.module.cart.biz.components.beans.TagInfo;
import com.aliexpress.module.product.service.pojo.ClothInfo;
import com.aliexpress.service.nav.Nav;
import kotlin.Metadata;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class AISkuNPNSSkuSizeFeedBackProvider extends st.a<com.aliexpress.android.moduleaisku.viewmodel.o0> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final com.aliexpress.android.moduleaisku.util.w a;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/moduleaisku/ui/AISkuNPNSSkuSizeFeedBackProvider$AISkuNPAncSkuSizeFeedBackVH;", "Lcom/aliexpress/android/moduleaisku/ui/AISkuNativeViewHolder;", "Lcom/aliexpress/android/moduleaisku/viewmodel/o0;", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class AISkuNPAncSkuSizeFeedBackVH extends AISkuNativeViewHolder<com.aliexpress.android.moduleaisku.viewmodel.o0> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final LinearLayout b;

        @NotNull
        public final AppCompatTextView c;

        @NotNull
        public final AEIconFontView d;

        public static final class a extends ClickableSpan {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public a() {
            }

            @Override // android.text.style.ClickableSpan
            public void onClick(@NotNull View view) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-401746083")) {
                    iSurgeon.surgeon$dispatch("-401746083", new Object[]{this, view});
                } else {
                    kotlin.jvm.internal.i.f(view, "widget");
                }
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(@NotNull TextPaint textPaint) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1368002182")) {
                    iSurgeon.surgeon$dispatch("-1368002182", new Object[]{this, textPaint});
                    return;
                }
                kotlin.jvm.internal.i.f(textPaint, "ds");
                textPaint.setUnderlineText(false);
                v7.a.a aVar = v7.a.c;
                AISkuNPAncSkuSizeFeedBackVH aISkuNPAncSkuSizeFeedBackVH = AISkuNPAncSkuSizeFeedBackVH.this;
                Context context = ((RecyclerView.ViewHolder) aISkuNPAncSkuSizeFeedBackVH).itemView.getContext();
                kotlin.jvm.internal.i.e(context, "itemView.context");
                aVar.getClass();
                if (v7.a.a.b(1, context) == null) {
                    textPaint.setTypeface(Typeface.create(textPaint.getTypeface(), 1));
                    return;
                }
                Context context2 = ((RecyclerView.ViewHolder) aISkuNPAncSkuSizeFeedBackVH).itemView.getContext();
                kotlin.jvm.internal.i.e(context2, "itemView.context");
                textPaint.setTypeface(v7.a.a.b(1, context2));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AISkuNPAncSkuSizeFeedBackVH(@NotNull View view, @NotNull com.aliexpress.android.moduleaisku.util.w wVar) {
            super(view, wVar);
            kotlin.jvm.internal.i.f(wVar, "skuTracker");
            View viewFindViewById = view.findViewById(2131364851);
            kotlin.jvm.internal.i.e(viewFindViewById, "itemView.findViewById<Li…>(R.id.ll_size_feed_back)");
            this.b = (LinearLayout) viewFindViewById;
            AppCompatTextView appCompatTextViewFindViewById = view.findViewById(2131367936);
            kotlin.jvm.internal.i.e(appCompatTextViewFindViewById, "itemView.findViewById<Ap…>(R.id.tv_size_feed_back)");
            this.c = appCompatTextViewFindViewById;
            AEIconFontView aEIconFontViewFindViewById = view.findViewById(2131364100);
            kotlin.jvm.internal.i.e(aEIconFontViewFindViewById, "itemView.findViewById<AE…ontView>(R.id.iv_arrow_2)");
            this.d = aEIconFontViewFindViewById;
        }

        public static void T(AISkuNPAncSkuSizeFeedBackVH aISkuNPAncSkuSizeFeedBackVH, com.aliexpress.android.moduleaisku.viewmodel.o0 o0Var, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1642882329")) {
                iSurgeon.surgeon$dispatch("1642882329", new Object[]{aISkuNPAncSkuSizeFeedBackVH, o0Var, view});
                return;
            }
            kotlin.jvm.internal.i.f(aISkuNPAncSkuSizeFeedBackVH, "this$0");
            kotlin.jvm.internal.i.f(o0Var, "$viewModel");
            Context context = ((RecyclerView.ViewHolder) aISkuNPAncSkuSizeFeedBackVH).itemView.getContext();
            kotlin.jvm.internal.i.e(context, "itemView.context");
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1950277616")) {
                iSurgeon2.surgeon$dispatch("1950277616", new Object[]{aISkuNPAncSkuSizeFeedBackVH, o0Var, context});
                return;
            }
            try {
                Bundle bundle = new Bundle();
                JSONObject jSONObjectU0 = o0Var.U0();
                bundle.putString("rootData", jSONObjectU0 != null ? jSONObjectU0.toJSONString() : null);
                bundle.putString("dxName", o0Var.P0());
                bundle.putString("dxUrl", o0Var.S0());
                bundle.putString("dxVersion", o0Var.T0());
                bundle.putString("aheName", o0Var.getAheName());
                bundle.putString("aheUrl", o0Var.getAheUrl());
                bundle.putString("aheVersion", o0Var.getAheVersion());
                bundle.putBoolean("showSizeFeedBackOverlay", true);
                Result.constructor-impl(Boolean.valueOf(Nav.d(context).C(bundle).z("https://m.aliexpress.com/app/tips_overlay.htm")));
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0027  */
        @Override // com.aliexpress.android.moduleaisku.ui.AISkuNativeViewHolder
        /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
        public final void onBind(@Nullable com.aliexpress.android.moduleaisku.viewmodel.o0 o0Var) {
            kotlin.l lVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "884768874")) {
                iSurgeon.surgeon$dispatch("884768874", new Object[]{this, o0Var});
                return;
            }
            if (o0Var != null) {
                try {
                    ClothInfo clothInfoO0 = o0Var.O0();
                    if (clothInfoO0 != null) {
                        V(clothInfoO0, o0Var);
                        lVar = kotlin.l.a;
                    } else {
                        lVar = null;
                    }
                } catch (Throwable th) {
                    Result.constructor-impl(kotlin.g.a(th));
                    return;
                }
            } else {
                lVar = null;
            }
            Result.constructor-impl(lVar);
        }

        public final void V(ClothInfo clothInfo, final com.aliexpress.android.moduleaisku.viewmodel.o0 o0Var) {
            String str;
            String str2;
            final int i = 0;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1483633106")) {
                iSurgeon.surgeon$dispatch("-1483633106", new Object[]{this, clothInfo, o0Var});
                return;
            }
            ClothInfo.SizeChartReview sizeChartReview = clothInfo.sizeChartReview;
            String str3 = sizeChartReview != null ? sizeChartReview.text : null;
            LinearLayout linearLayout = this.b;
            if (str3 == null) {
                linearLayout.setVisibility(8);
                return;
            }
            linearLayout.setVisibility(0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            ClothInfo.SizeChartReview sizeChartReview2 = clothInfo.sizeChartReview;
            if (sizeChartReview2 != null && (str2 = sizeChartReview2.text) != null) {
                spannableStringBuilder.append((CharSequence) str2);
            }
            ClothInfo.SizeChartReview sizeChartReview3 = clothInfo.sizeChartReview;
            if (sizeChartReview3 != null && (str = sizeChartReview3.action) != null) {
                int length = spannableStringBuilder.length();
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) str);
                spannableStringBuilder.setSpan(new StyleSpan(1), length, spannableStringBuilder.length(), 33);
                spannableStringBuilder.setSpan(new a(), length, spannableStringBuilder.length(), 33);
            }
            this.c.setText(spannableStringBuilder);
            AEIconFontView aEIconFontView = this.d;
            if (com.aliexpress.service.utils.a.p(aEIconFontView.getContext())) {
                aEIconFontView.setRotation(180.0f);
            } else {
                aEIconFontView.setRotation(CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
            }
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.moduleaisku.ui.j1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i) {
                        case 0:
                            AISkuNPNSSkuSizeFeedBackProvider.AISkuNPAncSkuSizeFeedBackVH.T((AISkuNPNSSkuSizeFeedBackProvider.AISkuNPAncSkuSizeFeedBackVH) this, (com.aliexpress.android.moduleaisku.viewmodel.o0) o0Var, view);
                            break;
                        case 1:
                            ol0.m.f((ViewGroup) this, (TagInfo) o0Var, view);
                            break;
                        default:
                            yo0.a.s((to0.a) this, (View) o0Var, view);
                            break;
                    }
                }
            });
        }
    }

    public AISkuNPNSSkuSizeFeedBackProvider(@NotNull com.aliexpress.android.moduleaisku.util.w wVar) {
        this.a = wVar;
    }

    @Override // st.a
    public final ANCHolder create(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1036988365")) {
            return (AISkuNPAncSkuSizeFeedBackVH) iSurgeon.surgeon$dispatch("1036988365", new Object[]{this, viewGroup});
        }
        View viewB = c8.a.b(2131558746, viewGroup, viewGroup, "parent", false);
        kotlin.jvm.internal.i.e(viewB, "view");
        return new AISkuNPAncSkuSizeFeedBackVH(viewB, this.a);
    }
}
