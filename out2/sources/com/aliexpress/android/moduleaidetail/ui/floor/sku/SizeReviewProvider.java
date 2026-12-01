package com.aliexpress.android.moduleaidetail.ui.floor.sku;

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
import com.aliexpress.android.moduleaidetail.ui.base.AIDetailBaseHolder;
import com.aliexpress.module.product.service.pojo.ClothInfo;
import com.aliexpress.service.nav.Nav;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import st.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class SizeReviewProvider extends a<b70.a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ui/floor/sku/SizeReviewProvider$SizeReviewHolder;", "Lcom/aliexpress/android/moduleaidetail/ui/base/AIDetailBaseHolder;", "Lb70/a;", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class SizeReviewHolder extends AIDetailBaseHolder<b70.a> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final LinearLayout e;

        @NotNull
        public final AppCompatTextView f;

        @NotNull
        public final AEIconFontView g;

        public static final class a extends ClickableSpan {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public a() {
            }

            @Override // android.text.style.ClickableSpan
            public void onClick(@NotNull View view) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1779576097")) {
                    iSurgeon.surgeon$dispatch("1779576097", new Object[]{this, view});
                } else {
                    i.f(view, "widget");
                }
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(@NotNull TextPaint textPaint) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "615651894")) {
                    iSurgeon.surgeon$dispatch("615651894", new Object[]{this, textPaint});
                    return;
                }
                i.f(textPaint, "ds");
                textPaint.setUnderlineText(false);
                v7.a.a aVar = v7.a.c;
                Context context = ((RecyclerView.ViewHolder) SizeReviewHolder.this).itemView.getContext();
                i.e(context, "itemView.context");
                aVar.getClass();
                Typeface typefaceB = v7.a.a.b(1, context);
                if (typefaceB == null) {
                    typefaceB = Typeface.create(textPaint.getTypeface(), 1);
                }
                textPaint.setTypeface(typefaceB);
            }
        }

        public SizeReviewHolder(@NotNull View view) {
            super(view, null);
            View viewFindViewById = view.findViewById(2131364851);
            i.e(viewFindViewById, "itemView.findViewById(R.id.ll_size_feed_back)");
            this.e = (LinearLayout) viewFindViewById;
            AppCompatTextView appCompatTextViewFindViewById = view.findViewById(2131367936);
            i.e(appCompatTextViewFindViewById, "itemView.findViewById(R.id.tv_size_feed_back)");
            this.f = appCompatTextViewFindViewById;
            AEIconFontView aEIconFontViewFindViewById = view.findViewById(2131364100);
            i.e(aEIconFontViewFindViewById, "itemView.findViewById(R.id.iv_arrow_2)");
            this.g = aEIconFontViewFindViewById;
        }

        public static void X(SizeReviewHolder sizeReviewHolder, b70.a aVar, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1697126146")) {
                iSurgeon.surgeon$dispatch("-1697126146", new Object[]{sizeReviewHolder, aVar, view});
                return;
            }
            i.f(sizeReviewHolder, "this$0");
            i.f(aVar, "$vm");
            Context context = ((RecyclerView.ViewHolder) sizeReviewHolder).itemView.getContext();
            i.e(context, "itemView.context");
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-761545608")) {
                iSurgeon2.surgeon$dispatch("-761545608", new Object[]{sizeReviewHolder, aVar, context});
                return;
            }
            try {
                Bundle bundle = new Bundle();
                JSONObject jSONObjectX0 = aVar.X0();
                bundle.putString("rootData", jSONObjectX0 != null ? jSONObjectX0.toJSONString() : null);
                bundle.putString("dxName", aVar.U0());
                bundle.putString("dxUrl", aVar.V0());
                bundle.putString("dxVersion", aVar.W0());
                bundle.putString("aheName", aVar.getAheName());
                bundle.putString("aheUrl", aVar.getAheUrl());
                bundle.putString("aheVersion", aVar.getAheVersion());
                bundle.putBoolean("showSizeFeedBackOverlay", true);
                Result.constructor-impl(Boolean.valueOf(Nav.d(context).C(bundle).z("https://m.aliexpress.com/app/tips_overlay.htm")));
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }

        @Override // com.aliexpress.android.moduleaidetail.ui.base.AIDetailBaseHolder
        public final void V(dt.a aVar) {
            l lVar;
            b70.a aVar2 = (b70.a) aVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1356500748")) {
                iSurgeon.surgeon$dispatch("-1356500748", new Object[]{this, aVar2});
                return;
            }
            if (aVar2 == null) {
                return;
            }
            try {
                ClothInfo.SizeChartReview sizeChartReview = aVar2.T0().sizeChartReview;
                if (sizeChartReview != null) {
                    Y(sizeChartReview, aVar2);
                    lVar = l.a;
                } else {
                    lVar = null;
                }
                if (lVar == null) {
                    this.e.setVisibility(8);
                }
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }

        public final void Y(ClothInfo.SizeChartReview sizeChartReview, b70.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1159741601")) {
                iSurgeon.surgeon$dispatch("1159741601", new Object[]{this, sizeChartReview, aVar});
                return;
            }
            String str = sizeChartReview.text;
            LinearLayout linearLayout = this.e;
            if (str == null) {
                linearLayout.setVisibility(8);
                return;
            }
            linearLayout.setVisibility(0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            String str2 = sizeChartReview.text;
            if (str2 != null) {
                spannableStringBuilder.append((CharSequence) str2);
            }
            String str3 = sizeChartReview.action;
            if (str3 != null) {
                int length = spannableStringBuilder.length();
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) str3);
                spannableStringBuilder.setSpan(new StyleSpan(1), length, spannableStringBuilder.length(), 33);
                spannableStringBuilder.setSpan(new a(), length, spannableStringBuilder.length(), 33);
            }
            this.f.setText(spannableStringBuilder);
            AEIconFontView aEIconFontView = this.g;
            if (com.aliexpress.service.utils.a.p(aEIconFontView.getContext())) {
                aEIconFontView.setRotation(180.0f);
            } else {
                aEIconFontView.setRotation(CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
            }
            linearLayout.setOnClickListener(new com.aliexpress.android.aeaicart.ui.floor.a(this, aVar, 2));
        }
    }

    @Override // st.a
    public final ANCHolder create(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-365681008")) {
            return (SizeReviewHolder) iSurgeon.surgeon$dispatch("-365681008", new Object[]{this, viewGroup});
        }
        View viewB = c8.a.b(2131560742, viewGroup, viewGroup, "parent", false);
        i.e(viewB, "view");
        return new SizeReviewHolder(viewB);
    }
}
