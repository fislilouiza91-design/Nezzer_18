package com.aliexpress.android.moduleaidetail.ahe.widget;

import aa0.z0;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.credentials.e;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.felin.core.horizon.SimpleHorizontalFlowLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.ahe.widget.DXImpressionTagsView;
import com.aliexpress.android.placeorder.ui.half.n;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.module.feedback.service.pojo.EvaluationImpression;
import com.aliexpress.service.nav.Nav;
import java.text.MessageFormat;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import ol0.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x50.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001a2\u00020\u0001:\u0003\u001b\u001c\u001dB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0014\u001a\u00020\f2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J1\u0010\u0018\u001a\u00020\f2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001e"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ahe/widget/DXImpressionTagsView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", InitSecurityBridge.BLANK_STRING, "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/l;", "addView", "()V", InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/android/moduleaidetail/ahe/widget/DXImpressionTagsView$b;", AHEWrapperView.DATA, InitSecurityBridge.BLANK_STRING, "productId", "setData", "(Ljava/util/List;Ljava/lang/String;)V", "Lcom/aliexpress/android/moduleaidetail/ahe/widget/DXImpressionTagsView$c;", "tagAttr", "setDataWithTagAttr", "(Ljava/util/List;Ljava/lang/String;Lcom/aliexpress/android/moduleaidetail/ahe/widget/DXImpressionTagsView$c;)V", "Companion", "a", "b", "c", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DXImpressionTagsView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public SimpleHorizontalFlowLayout a;

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public static final a d = new a();

        @Nullable
        public final String a;

        @Nullable
        public final String b;

        @Nullable
        public final String c;

        public static final class a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final b a(@Nullable EvaluationImpression evaluationImpression) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1639015240")) {
                    return (b) iSurgeon.surgeon$dispatch("-1639015240", new Object[]{this, evaluationImpression});
                }
                if (evaluationImpression == null) {
                    return null;
                }
                return new b("impression:" + evaluationImpression.id, String.valueOf(evaluationImpression.num), evaluationImpression.content);
            }
        }

        public b(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            this.a = str;
            this.b = str2;
            this.c = str3;
        }

        @Nullable
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "660666336") ? (String) iSurgeon.surgeon$dispatch("660666336", new Object[]{this}) : this.b;
        }

        @Nullable
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1713655456") ? (String) iSurgeon.surgeon$dispatch("1713655456", new Object[]{this}) : this.a;
        }

        @Nullable
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1921301904") ? (String) iSurgeon.surgeon$dispatch("1921301904", new Object[]{this}) : this.c;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1764824838")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1764824838", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return i.a(this.a, bVar.a) && i.a(this.b, bVar.b) && i.a(this.c, bVar.c);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1859120975")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1859120975", new Object[]{this})).intValue();
            }
            String str = this.a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.b;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.c;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2058286221")) {
                return (String) iSurgeon.surgeon$dispatch("-2058286221", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("FeedBackTag(id=");
            sb.append(this.a);
            sb.append(", count=");
            sb.append(this.b);
            sb.append(", name=");
            return z0.b(sb, this.c, ')');
        }
    }

    public static final class c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final boolean a;
        public final int b;
        public final int c;
        public final double d;
        public final int e;
        public final int f;
        public final int g;

        public c(boolean z, int i, int i2, double d, int i3, int i4, int i5) {
            this.a = z;
            this.b = i;
            this.c = i2;
            this.d = d;
            this.e = i3;
            this.f = i4;
            this.g = i5;
        }

        public final int a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1510724740") ? ((Integer) iSurgeon.surgeon$dispatch("1510724740", new Object[]{this})).intValue() : this.b;
        }

        public final int b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1563608578") ? ((Integer) iSurgeon.surgeon$dispatch("1563608578", new Object[]{this})).intValue() : this.c;
        }

        public final double c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "805308602") ? ((Double) iSurgeon.surgeon$dispatch("805308602", new Object[]{this})).doubleValue() : this.d;
        }

        public final int d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1082216528") ? ((Integer) iSurgeon.surgeon$dispatch("1082216528", new Object[]{this})).intValue() : this.e;
        }

        public final int e() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2104346811") ? ((Integer) iSurgeon.surgeon$dispatch("2104346811", new Object[]{this})).intValue() : this.f;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-88216055")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-88216055", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.a == cVar.a && this.b == cVar.b && this.c == cVar.c && Double.valueOf(this.d).equals(Double.valueOf(cVar.d)) && this.e == cVar.e && this.f == cVar.f && this.g == cVar.g;
        }

        public final int f() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1824216719") ? ((Integer) iSurgeon.surgeon$dispatch("-1824216719", new Object[]{this})).intValue() : this.g;
        }

        public final boolean g() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1169732957") ? ((Boolean) iSurgeon.surgeon$dispatch("1169732957", new Object[]{this})).booleanValue() : this.a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0 */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v14 */
        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "529601472")) {
                return ((Integer) iSurgeon.surgeon$dispatch("529601472", new Object[]{this})).intValue();
            }
            boolean z = this.a;
            int i = (((((z ? 1 : z) * 31) + this.b) * 31) + this.c) * 31;
            long jDoubleToLongBits = Double.doubleToLongBits(this.d);
            return ((((((i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31) + this.e) * 31) + this.f) * 31) + this.g;
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1623021500")) {
                return (String) iSurgeon.surgeon$dispatch("-1623021500", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("FeedBackTagAttr(isBold=");
            sb.append(this.a);
            sb.append(", tagBackgroundColor=");
            sb.append(this.b);
            sb.append(", tagBorderColor=");
            sb.append(this.c);
            sb.append(", tagBorderWidth=");
            sb.append(this.d);
            sb.append(", tagCornerRadius=");
            sb.append(this.e);
            sb.append(", textColor=");
            sb.append(this.f);
            sb.append(", textSize=");
            return android.taobao.windvane.webview.c.a(sb, this.g, ')');
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DXImpressionTagsView(@NotNull Context context) {
        super(context);
        i.f(context, "context");
    }

    public static void a(DXImpressionTagsView dXImpressionTagsView, b bVar, String str, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1102808018")) {
            iSurgeon.surgeon$dispatch("1102808018", new Object[]{dXImpressionTagsView, bVar, str, view});
            return;
        }
        Context context = view.getContext();
        i.e(context, "v.context");
        dXImpressionTagsView.c(context, bVar.b(), str);
    }

    public static void b(DXImpressionTagsView dXImpressionTagsView, b bVar, String str, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1322218838")) {
            iSurgeon.surgeon$dispatch("1322218838", new Object[]{dXImpressionTagsView, bVar, str, view});
            return;
        }
        Context context = view.getContext();
        i.e(context, "v.context");
        dXImpressionTagsView.c(context, bVar.b(), str);
    }

    public final void addView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-833336166")) {
            iSurgeon.surgeon$dispatch("-833336166", new Object[]{this});
            return;
        }
        removeAllViews();
        SimpleHorizontalFlowLayout simpleHorizontalFlowLayoutInflate = LayoutInflater.from(getContext()).inflate(2131559073, (ViewGroup) null);
        i.d(simpleHorizontalFlowLayoutInflate, "null cannot be cast to non-null type com.alibaba.felin.core.horizon.SimpleHorizontalFlowLayout");
        SimpleHorizontalFlowLayout simpleHorizontalFlowLayout = simpleHorizontalFlowLayoutInflate;
        this.a = simpleHorizontalFlowLayout;
        addView((View) simpleHorizontalFlowLayout, (ViewGroup.LayoutParams) new FrameLayout.LayoutParams(-1, -2));
        SimpleHorizontalFlowLayout simpleHorizontalFlowLayout2 = this.a;
        i.c(simpleHorizontalFlowLayout2);
        simpleHorizontalFlowLayout2.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
    }

    public final void c(Context context, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1101969702")) {
            iSurgeon.surgeon$dispatch("-1101969702", new Object[]{this, context, str, str2});
            return;
        }
        if (str == null || str.length() <= 0 || str2 == null || str2.length() <= 0) {
            return;
        }
        Nav.d(context).C(e.a("productId", str2, "feedbackFilter", str)).z(MessageFormat.format("https://m.aliexpress.com/getSiteProductEvaluationPwa.htm", new Object[0]));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("tagId", str);
        ke.i.f("Detail", "detail_impression_click", linkedHashMap);
    }

    @SuppressLint({"SetTextI18n"})
    public final void setData(@Nullable List<b> data, @Nullable final String productId) {
        final int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1482029553")) {
            iSurgeon.surgeon$dispatch("-1482029553", new Object[]{this, data, productId});
            return;
        }
        if (data != null) {
            SimpleHorizontalFlowLayout simpleHorizontalFlowLayout = this.a;
            if (simpleHorizontalFlowLayout != null) {
                simpleHorizontalFlowLayout.removeAllViews();
            }
            for (final b bVar : data) {
                View viewInflate = LayoutInflater.from(getContext()).inflate(2131559074, (ViewGroup) null, false);
                i.d(viewInflate, "null cannot be cast to non-null type android.widget.TextView");
                ((TextView) viewInflate).setText(bVar.c() + " (" + bVar.a() + ')');
                ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, getResources().getDimensionPixelOffset(2131165679));
                viewInflate.setOnClickListener(new View.OnClickListener() { // from class: d50.a
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        switch (i) {
                            case 0:
                                DXImpressionTagsView.a((DXImpressionTagsView) this, (DXImpressionTagsView.b) bVar, (String) productId, view);
                                break;
                            default:
                                m.a((m.a) this, (RemoteImageView) bVar, productId, view);
                                break;
                        }
                    }
                });
                SimpleHorizontalFlowLayout simpleHorizontalFlowLayout2 = this.a;
                if (simpleHorizontalFlowLayout2 != null) {
                    simpleHorizontalFlowLayout2.addView(viewInflate, layoutParams);
                }
            }
        }
        if (a.a.b()) {
            ke.i.f("Detail", "detail_impression_exposure", new LinkedHashMap());
        }
    }

    @SuppressLint({"SetTextI18n"})
    public final void setDataWithTagAttr(@Nullable List<b> data, @Nullable String productId, @NotNull c tagAttr) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1144326809")) {
            iSurgeon.surgeon$dispatch("1144326809", new Object[]{this, data, productId, tagAttr});
            return;
        }
        i.f(tagAttr, "tagAttr");
        if (data != null) {
            SimpleHorizontalFlowLayout simpleHorizontalFlowLayout = this.a;
            if (simpleHorizontalFlowLayout != null) {
                simpleHorizontalFlowLayout.removeAllViews();
            }
            for (b bVar : data) {
                View viewInflate = LayoutInflater.from(getContext()).inflate(2131559074, (ViewGroup) null, false);
                i.d(viewInflate, "null cannot be cast to non-null type android.widget.TextView");
                TextView textView = (TextView) viewInflate;
                textView.setText(bVar.c() + " (" + bVar.a() + ')');
                textView.setTextSize(0, (float) tagAttr.f());
                if (tagAttr.g()) {
                    try {
                        v7.a.a aVar = v7.a.c;
                        Context context = getContext();
                        i.e(context, "context");
                        aVar.getClass();
                        Typeface typefaceB = v7.a.a.b(1, context);
                        if (typefaceB != null) {
                            textView.setTypeface(typefaceB);
                        } else {
                            textView.setTypeface(Typeface.DEFAULT_BOLD);
                        }
                        obj = Result.constructor-impl(l.a);
                    } catch (Throwable th) {
                        obj = Result.constructor-impl(g.a(th));
                    }
                    if (Result.exceptionOrNull-impl(obj) != null) {
                        textView.setTypeface(Typeface.DEFAULT_BOLD);
                    }
                }
                textView.setTextColor(tagAttr.e());
                Drawable background = textView.getBackground();
                i.d(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
                GradientDrawable gradientDrawable = (GradientDrawable) background;
                gradientDrawable.setColor(tagAttr.a());
                gradientDrawable.setStroke((int) tagAttr.c(), tagAttr.b());
                gradientDrawable.setCornerRadius(tagAttr.d());
                ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, getResources().getDimensionPixelOffset(2131165679));
                viewInflate.setOnClickListener(new n(this, bVar, productId, 1));
                SimpleHorizontalFlowLayout simpleHorizontalFlowLayout2 = this.a;
                if (simpleHorizontalFlowLayout2 != null) {
                    simpleHorizontalFlowLayout2.addView(viewInflate, layoutParams);
                }
            }
        }
        if (a.a.b()) {
            ke.i.f("Detail", "detail_impression_exposure", new LinkedHashMap());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DXImpressionTagsView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        i.f(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DXImpressionTagsView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        i.f(context, "context");
    }
}
