package com.aliexpress.android.moduleaisku.ui;

import android.graphics.drawable.GradientDrawable;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.ViewFlipper;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import kotlin.Metadata;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/moduleaisku/ui/AISkuAncSellPointVH;", "Lcom/aliexpress/android/moduleaisku/ui/AISkuNativeViewHolder;", "Lcom/aliexpress/android/moduleaisku/viewmodel/j2;", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AISkuAncSellPointVH extends AISkuNativeViewHolder<com.aliexpress.android.moduleaisku.viewmodel.j2> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final ViewFlipper b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AISkuAncSellPointVH(@NotNull View view, @NotNull com.aliexpress.android.moduleaisku.util.w wVar) {
        super(view, wVar);
        kotlin.jvm.internal.i.f(wVar, "skuTracker");
        this.b = (ViewFlipper) view.findViewById(2131368283);
    }

    public final void T(SpannableStringBuilder spannableStringBuilder, ImageSpan imageSpan, int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1188255654")) {
            iSurgeon.surgeon$dispatch("1188255654", new Object[]{this, spannableStringBuilder, imageSpan, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            spannableStringBuilder.setSpan(new com.aliexpress.android.moduleaisku.ui.component.b(imageSpan.getSource(), i, i2), spannableStringBuilder.getSpanStart(imageSpan), spannableStringBuilder.getSpanEnd(imageSpan), spannableStringBuilder.getSpanFlags(imageSpan));
            spannableStringBuilder.removeSpan(imageSpan);
        }
    }

    @Override // com.aliexpress.android.moduleaisku.ui.AISkuNativeViewHolder
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public final void onBind(@Nullable com.aliexpress.android.moduleaisku.viewmodel.j2 j2Var) {
        SpannableStringBuilder spannableStringBuilder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-804859999")) {
            iSurgeon.surgeon$dispatch("-804859999", new Object[]{this, j2Var});
            return;
        }
        if (j2Var == null) {
            return;
        }
        JSONArray jSONArrayS0 = j2Var.S0();
        ViewFlipper viewFlipper = this.b;
        if (jSONArrayS0 == null || !(!jSONArrayS0.isEmpty())) {
            viewFlipper.setVisibility(8);
            return;
        }
        viewFlipper.removeAllViews();
        for (Object obj : j2Var.S0()) {
            if (obj instanceof JSONObject) {
                View viewInflate = LayoutInflater.from(((RecyclerView.ViewHolder) this).itemView.getContext()).inflate(2131558741, (ViewGroup) viewFlipper, false);
                RemoteImageView remoteImageViewFindViewById = viewInflate.findViewById(2131364263);
                TextView textView = (TextView) viewInflate.findViewById(2131367211);
                JSONObject jSONObject = (JSONObject) obj;
                String string = jSONObject.getString(AEDetailRichTextBannerItem.TYPE_ICON);
                if (string == null || string.length() <= 0) {
                    remoteImageViewFindViewById.setVisibility(8);
                } else {
                    remoteImageViewFindViewById.load(jSONObject.getString(AEDetailRichTextBannerItem.TYPE_ICON));
                    remoteImageViewFindViewById.setVisibility(0);
                }
                String string2 = jSONObject.getString("content");
                if (string2 == null) {
                    string2 = InitSecurityBridge.BLANK_STRING;
                }
                kotlin.jvm.internal.i.e(textView, "tv_content");
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "320391206")) {
                    spannableStringBuilder = (SpannableStringBuilder) iSurgeon2.surgeon$dispatch("320391206", new Object[]{this, string2, textView});
                } else {
                    try {
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(Html.fromHtml(string2));
                        ImageSpan[] imageSpanArr = (ImageSpan[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), ImageSpan.class);
                        kotlin.jvm.internal.i.e(imageSpanArr, "images");
                        for (ImageSpan imageSpan : imageSpanArr) {
                            kotlin.jvm.internal.i.c(imageSpan);
                            T(spannableStringBuilder2, imageSpan, textView.getLineHeight(), textView.getLineHeight());
                        }
                        spannableStringBuilder = spannableStringBuilder2;
                    } catch (Throwable th) {
                        Result.constructor-impl(kotlin.g.a(th));
                        spannableStringBuilder = new SpannableStringBuilder();
                    }
                }
                textView.setText(spannableStringBuilder);
                viewFlipper.addView(viewInflate);
            }
        }
        if (j2Var.P0() != null && j2Var.O0() != null) {
            viewFlipper.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{j2Var.P0().intValue(), j2Var.O0().intValue()}));
        }
        viewFlipper.setAutoStart(false);
        if (viewFlipper.getChildCount() > 1) {
            viewFlipper.setFlipInterval(SecExceptionCode.SEC_ERROR_ORANGE);
            viewFlipper.startFlipping();
        } else {
            viewFlipper.stopFlipping();
        }
        viewFlipper.setVisibility(0);
    }
}
