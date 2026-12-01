package com.aliexpress.android.moduleaidetail.ui.headerimage.widget;

import android.content.Context;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.moduleaidetail.ui.headerimage.widget.SellPointFlipperView;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import com.aliexpress.service.utils.a;
import d50.c;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.y;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u000e\u0018\u0000 \"2\u00020\u0001:\u0001#B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\r¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0015\u0010\u0014R\"\u0010\u001d\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010!\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001f\u0010\u001a\"\u0004\b \u0010\u001c¨\u0006$"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ui/headerimage/widget/SellPointFlipperView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attr", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lcom/alibaba/fastjson/JSONArray;", AHEWrapperView.DATA, InitSecurityBridge.BLANK_STRING, "flipViewMaxWidthPx", "Lkotlin/l;", "setData", "(Lcom/alibaba/fastjson/JSONArray;I)V", InitSecurityBridge.BLANK_STRING, "isInitialized", "()Z", "startFlipper", "()V", "onDetachedFromWindow", InitSecurityBridge.BLANK_STRING, "b", "J", "getFlipInterval", "()J", "setFlipInterval", "(J)V", "flipInterval", "c", "getFirstDelayT", "setFirstDelayT", "firstDelayT", "Companion", "a", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SellPointFlipperView extends LinearLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final JSONArray a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public long flipInterval;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public long firstDelayT;
    public int d;
    public int e;
    public boolean f;

    @NotNull
    public final b g;

    public static final class b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "536575357")) {
                iSurgeon.surgeon$dispatch("536575357", new Object[]{this});
                return;
            }
            SellPointFlipperView sellPointFlipperView = SellPointFlipperView.this;
            try {
                Object objJ = y.J(sellPointFlipperView.d % sellPointFlipperView.a.size(), sellPointFlipperView.a);
                JSONObject jSONObject = objJ instanceof JSONObject ? (JSONObject) objJ : null;
                if (jSONObject != null) {
                    SellPointFlipperView.access$dealItem(sellPointFlipperView, jSONObject);
                }
                sellPointFlipperView.d++;
                Result.constructor-impl(Boolean.valueOf(sellPointFlipperView.postDelayed(this, sellPointFlipperView.getFlipInterval())));
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SellPointFlipperView(@NotNull Context context) {
        this(context, null);
        i.f(context, "context");
    }

    public static void a(SellPointFlipperView sellPointFlipperView, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1069094675")) {
            iSurgeon.surgeon$dispatch("-1069094675", new Object[]{sellPointFlipperView, view});
        } else {
            sellPointFlipperView.removeView(view);
        }
    }

    public static final void access$dealItem(final SellPointFlipperView sellPointFlipperView, JSONObject jSONObject) {
        sellPointFlipperView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-812243827")) {
            iSurgeon.surgeon$dispatch("-812243827", new Object[]{sellPointFlipperView, jSONObject});
            return;
        }
        sellPointFlipperView.addView(sellPointFlipperView.b(jSONObject), 0);
        int childCount = sellPointFlipperView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = sellPointFlipperView.getChildAt(i);
            if (childAt != null) {
                AnimationSet animationSet = new AnimationSet(false);
                animationSet.addAnimation(new TranslateAnimation(1, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, 1, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, 1, -1.0f, 1, CommonSearchBar.STYLE_ALPHA_TRANSPARENT));
                animationSet.setDuration(420L);
                childAt.setAnimation(animationSet);
                animationSet.start();
            }
        }
        if (sellPointFlipperView.getChildCount() >= 3) {
            int childCount2 = sellPointFlipperView.getChildCount();
            for (int i2 = 3; i2 < childCount2; i2++) {
                final View childAt2 = sellPointFlipperView.getChildAt(i2);
                if (childAt2 != null) {
                    childAt2.getAnimation().reset();
                    if (i2 > 3) {
                        sellPointFlipperView.removeView(childAt2);
                    } else {
                        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
                        alphaAnimation.setDuration(420L);
                        Animation animation = childAt2.getAnimation();
                        AnimationSet animationSet2 = animation instanceof AnimationSet ? (AnimationSet) animation : null;
                        if (animationSet2 != null) {
                            animationSet2.addAnimation(alphaAnimation);
                            childAt2.getAnimation().reset();
                            animationSet2.start();
                        }
                        sellPointFlipperView.postDelayed(new Runnable() { // from class: j60.a
                            @Override // java.lang.Runnable
                            public final void run() {
                                SellPointFlipperView.a(this.a, childAt2);
                            }
                        }, 420L);
                    }
                }
            }
        }
    }

    public static /* synthetic */ void setData$default(SellPointFlipperView sellPointFlipperView, JSONArray jSONArray, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = a.a(sellPointFlipperView.getContext(), 220.0f);
        }
        sellPointFlipperView.setData(jSONArray, i);
    }

    public final View b(JSONObject jSONObject) {
        Object obj;
        SpannableStringBuilder spannableStringBuilder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "492528484")) {
            return (View) iSurgeon.surgeon$dispatch("492528484", new Object[]{this, jSONObject});
        }
        View viewInflate = LayoutInflater.from(getContext()).inflate(2131560967, (ViewGroup) this, false);
        RemoteImageView remoteImageViewFindViewById = viewInflate.findViewById(2131364263);
        TextView textView = (TextView) viewInflate.findViewById(2131367211);
        String string = jSONObject.getString(AEDetailRichTextBannerItem.TYPE_ICON);
        if (string == null || string.length() <= 0) {
            remoteImageViewFindViewById.setVisibility(8);
        } else {
            remoteImageViewFindViewById.load(string);
            remoteImageViewFindViewById.setVisibility(0);
        }
        String string2 = jSONObject.getString("content");
        if (string2 == null) {
            string2 = InitSecurityBridge.BLANK_STRING;
        }
        i.e(textView, "tvContent");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-581954932")) {
            spannableStringBuilder = (SpannableStringBuilder) iSurgeon2.surgeon$dispatch("-581954932", new Object[]{this, string2, textView});
        } else {
            try {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(Html.fromHtml(string2));
                ImageSpan[] imageSpanArr = (ImageSpan[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), ImageSpan.class);
                i.e(imageSpanArr, "images");
                for (ImageSpan imageSpan : imageSpanArr) {
                    i.c(imageSpan);
                    c(spannableStringBuilder2, imageSpan, textView.getLineHeight(), textView.getLineHeight());
                }
                obj = Result.constructor-impl(spannableStringBuilder2);
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
            if (Result.isFailure-impl(obj)) {
                obj = spannableStringBuilder3;
            }
            spannableStringBuilder = (SpannableStringBuilder) obj;
        }
        textView.setText(spannableStringBuilder);
        textView.setMaxWidth(this.e);
        viewInflate.setRotation(180.0f);
        return viewInflate;
    }

    public final void c(SpannableStringBuilder spannableStringBuilder, ImageSpan imageSpan, int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-670348916")) {
            iSurgeon.surgeon$dispatch("-670348916", new Object[]{this, spannableStringBuilder, imageSpan, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            spannableStringBuilder.setSpan(new c(imageSpan.getSource(), i, i2), spannableStringBuilder.getSpanStart(imageSpan), spannableStringBuilder.getSpanEnd(imageSpan), spannableStringBuilder.getSpanFlags(imageSpan));
            spannableStringBuilder.removeSpan(imageSpan);
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1798486631")) {
            iSurgeon.surgeon$dispatch("-1798486631", new Object[]{this});
        } else {
            removeAllViews();
            removeCallbacks(this.g);
        }
    }

    public final long getFirstDelayT() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-707589557") ? ((Long) iSurgeon.surgeon$dispatch("-707589557", new Object[]{this})).longValue() : this.firstDelayT;
    }

    public final long getFlipInterval() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2046146996") ? ((Long) iSurgeon.surgeon$dispatch("2046146996", new Object[]{this})).longValue() : this.flipInterval;
    }

    public final boolean isInitialized() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2103470398") ? ((Boolean) iSurgeon.surgeon$dispatch("-2103470398", new Object[]{this})).booleanValue() : this.f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2078573527")) {
            iSurgeon.surgeon$dispatch("2078573527", new Object[]{this});
            return;
        }
        super.onDetachedFromWindow();
        try {
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                Animation animation = getChildAt(i).getAnimation();
                if (animation != null) {
                    animation.cancel();
                }
            }
            d();
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public final void setData(@NotNull JSONArray data, int flipViewMaxWidthPx) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1581156225")) {
            iSurgeon.surgeon$dispatch("-1581156225", new Object[]{this, data, Integer.valueOf(flipViewMaxWidthPx)});
            return;
        }
        i.f(data, AHEWrapperView.DATA);
        this.e = flipViewMaxWidthPx;
        if (data.isEmpty()) {
            d();
            setVisibility(8);
            return;
        }
        setVisibility(0);
        JSONArray jSONArray = this.a;
        jSONArray.clear();
        jSONArray.addAll(data);
        int size = jSONArray.size();
        if (2 <= size && size < 4) {
            jSONArray.addAll(data);
        }
        if (jSONArray.size() == 1) {
            d();
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-304015221")) {
                iSurgeon2.surgeon$dispatch("-304015221", new Object[]{this});
            } else {
                Object objI = y.I(jSONArray);
                JSONObject jSONObject = objI instanceof JSONObject ? (JSONObject) objI : null;
                if (jSONObject != null) {
                    addView(b(jSONObject), 0);
                }
            }
        } else {
            startFlipper();
        }
        this.f = true;
    }

    public final void setFirstDelayT(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "459624641")) {
            iSurgeon.surgeon$dispatch("459624641", new Object[]{this, Long.valueOf(j)});
        } else {
            this.firstDelayT = j;
        }
    }

    public final void setFlipInterval(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1757317648")) {
            iSurgeon.surgeon$dispatch("1757317648", new Object[]{this, Long.valueOf(j)});
        } else {
            this.flipInterval = j;
        }
    }

    public final void startFlipper() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-474013516")) {
            iSurgeon.surgeon$dispatch("-474013516", new Object[]{this});
            return;
        }
        b bVar = this.g;
        removeCallbacks(bVar);
        postDelayed(bVar, this.firstDelayT);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SellPointFlipperView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        i.f(context, "context");
        this.a = new JSONArray();
        this.flipInterval = 2000L;
        this.firstDelayT = 1000L;
        this.e = a.a(getContext(), 220.0f);
        this.g = new b();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "554913997")) {
            iSurgeon.surgeon$dispatch("554913997", new Object[]{this});
            return;
        }
        setOrientation(1);
        setRotation(180.0f);
        setGravity(8388613);
    }
}
