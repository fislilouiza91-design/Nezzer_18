package com.aliexpress.android.moduleaidetail.ui.headerimage;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.felin.core.horizon.SimpleHorizontalFlowLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0002\f\u0014B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0012\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u001a\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010\"\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ui/headerimage/ReviewSummaryPageView;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "La60/c$g;", "item", "Lkotlin/l;", "bindData", "(La60/c$g;)V", InitSecurityBridge.BLANK_STRING, "a", "Ljava/lang/String;", "getProductId", "()Ljava/lang/String;", "setProductId", "(Ljava/lang/String;)V", "productId", "Lcom/aliexpress/android/moduleaidetail/ui/headerimage/ReviewSummaryPageView$b;", "b", "Lcom/aliexpress/android/moduleaidetail/ui/headerimage/ReviewSummaryPageView$b;", "getOnReviewClickListener", "()Lcom/aliexpress/android/moduleaidetail/ui/headerimage/ReviewSummaryPageView$b;", "setOnReviewClickListener", "(Lcom/aliexpress/android/moduleaidetail/ui/headerimage/ReviewSummaryPageView$b;)V", "onReviewClickListener", "Lcom/aliexpress/android/moduleaidetail/ui/headerimage/ReviewSummaryPageView$a;", "c", "Lcom/aliexpress/android/moduleaidetail/ui/headerimage/ReviewSummaryPageView$a;", "getOnBuyerShowClickListener", "()Lcom/aliexpress/android/moduleaidetail/ui/headerimage/ReviewSummaryPageView$a;", "setOnBuyerShowClickListener", "(Lcom/aliexpress/android/moduleaidetail/ui/headerimage/ReviewSummaryPageView$a;)V", "onBuyerShowClickListener", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ReviewSummaryPageView extends RelativeLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public String productId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public b onReviewClickListener;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public a onBuyerShowClickListener;

    @NotNull
    public final LinearLayout d;

    @NotNull
    public final TextView e;

    @NotNull
    public final TextView f;

    @NotNull
    public final TextView g;

    @NotNull
    public final TextView h;

    @NotNull
    public final TextView i;

    @NotNull
    public final TextView j;

    @NotNull
    public final SimpleHorizontalFlowLayout k;

    @NotNull
    public final LinearLayout l;

    @NotNull
    public final LinearLayout m;

    @NotNull
    public final LinearLayout n;

    @NotNull
    public final TextView o;

    public interface a {
        void a();
    }

    public interface b {
        void a(@NotNull JSONObject jSONObject, boolean z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReviewSummaryPageView(@NotNull Context context) {
        super(context);
        kotlin.jvm.internal.i.f(context, "context");
        this.productId = InitSecurityBridge.BLANK_STRING;
        setBackgroundColor(Color.parseColor("#F0F3F7"));
        LayoutInflater.from(context).inflate(2131560951, (ViewGroup) this, true);
        View viewFindViewById = findViewById(2131364872);
        kotlin.jvm.internal.i.e(viewFindViewById, "findViewById(R.id.ll_statistics_container)");
        this.d = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(2131367991);
        kotlin.jvm.internal.i.e(viewFindViewById2, "findViewById(R.id.tv_stat_value_1)");
        this.e = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(2131367988);
        kotlin.jvm.internal.i.e(viewFindViewById3, "findViewById(R.id.tv_stat_label_1)");
        this.f = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(2131367992);
        kotlin.jvm.internal.i.e(viewFindViewById4, "findViewById(R.id.tv_stat_value_2)");
        this.g = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(2131367989);
        kotlin.jvm.internal.i.e(viewFindViewById5, "findViewById(R.id.tv_stat_label_2)");
        this.h = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(2131367993);
        kotlin.jvm.internal.i.e(viewFindViewById6, "findViewById(R.id.tv_stat_value_3)");
        this.i = (TextView) viewFindViewById6;
        View viewFindViewById7 = findViewById(2131367990);
        kotlin.jvm.internal.i.e(viewFindViewById7, "findViewById(R.id.tv_stat_label_3)");
        this.j = (TextView) viewFindViewById7;
        SimpleHorizontalFlowLayout simpleHorizontalFlowLayoutFindViewById = findViewById(2131364714);
        kotlin.jvm.internal.i.e(simpleHorizontalFlowLayoutFindViewById, "findViewById(R.id.ll_impression_container)");
        this.k = simpleHorizontalFlowLayoutFindViewById;
        View viewFindViewById8 = findViewById(2131364696);
        kotlin.jvm.internal.i.e(viewFindViewById8, "findViewById(R.id.ll_gallery_container)");
        this.l = (LinearLayout) viewFindViewById8;
        View viewFindViewById9 = findViewById(2131364669);
        kotlin.jvm.internal.i.e(viewFindViewById9, "findViewById(R.id.ll_eva_container)");
        this.m = (LinearLayout) viewFindViewById9;
        View viewFindViewById10 = findViewById(2131364899);
        kotlin.jvm.internal.i.e(viewFindViewById10, "findViewById(R.id.ll_view_all)");
        this.n = (LinearLayout) viewFindViewById10;
        View viewFindViewById11 = findViewById(2131368128);
        kotlin.jvm.internal.i.e(viewFindViewById11, "findViewById(R.id.tv_view_all)");
        this.o = (TextView) viewFindViewById11;
    }

    public static void a(ReviewSummaryPageView reviewSummaryPageView, a60.c.g.d dVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-49696553")) {
            iSurgeon.surgeon$dispatch("-49696553", new Object[]{reviewSummaryPageView, dVar, view});
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("productId", reviewSummaryPageView.productId);
        jSONObject.put("content", dVar.a());
        jSONObject.put("filterId", dVar.b());
        jSONObject.put("filterType", dVar.d());
        b bVar = reviewSummaryPageView.onReviewClickListener;
        if (bVar != null) {
            bVar.a(jSONObject, false);
        }
    }

    public static void b(List list, float f, ReviewSummaryPageView reviewSummaryPageView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1456038013")) {
            iSurgeon.surgeon$dispatch("1456038013", new Object[]{list, Float.valueOf(f), reviewSummaryPageView});
            return;
        }
        int iMin = Math.min(list.size(), 4);
        int i = (int) (4 * f);
        LinearLayout linearLayout = reviewSummaryPageView.l;
        int width = linearLayout.getWidth();
        Integer numValueOf = Integer.valueOf(width);
        if (width <= 0) {
            numValueOf = null;
        }
        int iB = kotlin.ranges.h.b(((numValueOf != null ? numValueOf.intValue() : reviewSummaryPageView.getContext().getResources().getDisplayMetrics().widthPixels - ((int) (48 * f))) - ((iMin - 1) * i)) / iMin, (int) (48 * f), (int) (96 * f));
        linearLayout.removeAllViews();
        for (int i2 = 0; i2 < iMin; i2++) {
            a60.c.g.C0002c c0002c = (a60.c.g.C0002c) list.get(i2);
            View remoteImageView = new RemoteImageView(reviewSummaryPageView.getContext());
            remoteImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(Color.parseColor("#F0F3F7"));
            gradientDrawable.setCornerRadius(6 * f);
            remoteImageView.setBackground(gradientDrawable);
            remoteImageView.setClipToOutline(true);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iB, iB);
            if (i2 > 0) {
                layoutParams.setMarginStart(i);
            }
            remoteImageView.setLayoutParams(layoutParams);
            remoteImageView.load(c0002c.a());
            remoteImageView.setOnClickListener(new com.alibaba.aliexpress.android.search.core.loadmore.a(reviewSummaryPageView, 2));
            linearLayout.addView(remoteImageView);
        }
    }

    public static void c(ReviewSummaryPageView reviewSummaryPageView, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1082080511")) {
            iSurgeon.surgeon$dispatch("1082080511", new Object[]{reviewSummaryPageView, view});
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("productId", reviewSummaryPageView.productId);
        b bVar = reviewSummaryPageView.onReviewClickListener;
        if (bVar != null) {
            bVar.a(jSONObject, false);
        }
    }

    public static void d(ReviewSummaryPageView reviewSummaryPageView, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1290328465")) {
            iSurgeon.surgeon$dispatch("1290328465", new Object[]{reviewSummaryPageView, view});
            return;
        }
        a aVar = reviewSummaryPageView.onBuyerShowClickListener;
        if (aVar != null) {
            aVar.a();
        }
    }

    public static void e(ReviewSummaryPageView reviewSummaryPageView, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1737504461")) {
            iSurgeon.surgeon$dispatch("-1737504461", new Object[]{reviewSummaryPageView, view});
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("productId", reviewSummaryPageView.productId);
        b bVar = reviewSummaryPageView.onReviewClickListener;
        if (bVar != null) {
            bVar.a(jSONObject, true);
        }
    }

    /* JADX WARN: Code duplicated, block: B:84:0x039b  */
    public final void bindData(@NotNull a60.c.g item) {
        TextView textView;
        View view;
        View view2;
        int i = 3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "639547291")) {
            iSurgeon.surgeon$dispatch("639547291", new Object[]{this, item});
            return;
        }
        kotlin.jvm.internal.i.f(item, "item");
        List<a60.c.g.e> listE = item.e();
        ISurgeon iSurgeon2 = $surgeonFlag;
        int i2 = 8;
        if (InstrumentAPI.support(iSurgeon2, "-1192523022")) {
            iSurgeon2.surgeon$dispatch("-1192523022", new Object[]{this, listE});
        } else {
            boolean zIsEmpty = listE.isEmpty();
            LinearLayout linearLayout = this.d;
            if (zIsEmpty) {
                linearLayout.setVisibility(8);
            } else {
                linearLayout.setVisibility(0);
                List listG = kotlin.collections.r.g(new Pair[]{new Pair(this.e, this.f), new Pair(this.g, this.h), new Pair(this.i, this.j)});
                int size = listG.size();
                for (int i3 = 0; i3 < size; i3++) {
                    if (i3 < listE.size()) {
                        ((TextView) ((Pair) listG.get(i3)).getFirst()).setText(listE.get(i3).b());
                        ((TextView) ((Pair) listG.get(i3)).getSecond()).setText(listE.get(i3).a());
                        Object parent = ((TextView) ((Pair) listG.get(i3)).getFirst()).getParent();
                        View view3 = parent instanceof View ? (View) parent : null;
                        if (view3 != null) {
                            view3.setVisibility(0);
                        }
                    } else {
                        Object parent2 = ((TextView) ((Pair) listG.get(i3)).getFirst()).getParent();
                        View view4 = parent2 instanceof View ? (View) parent2 : null;
                        if (view4 != null) {
                            view4.setVisibility(8);
                        }
                    }
                }
            }
        }
        List<a60.c.g.d> listD = item.d();
        ISurgeon iSurgeon3 = $surgeonFlag;
        int i4 = 4;
        if (InstrumentAPI.support(iSurgeon3, "456193139")) {
            iSurgeon3.surgeon$dispatch("456193139", new Object[]{this, listD});
        } else {
            SimpleHorizontalFlowLayout simpleHorizontalFlowLayout = this.k;
            simpleHorizontalFlowLayout.removeAllViews();
            if (listD.isEmpty()) {
                simpleHorizontalFlowLayout.setVisibility(8);
            } else {
                simpleHorizontalFlowLayout.setVisibility(0);
                float f = getContext().getResources().getDisplayMetrics().density;
                for (final a60.c.g.d dVar : listD) {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "538224586")) {
                        textView = (TextView) iSurgeon4.surgeon$dispatch("538224586", new Object[]{this, dVar, Float.valueOf(f)});
                    } else {
                        textView = new TextView(getContext());
                        textView.setText(dVar.c().length() > 0 ? dVar.a() + " (" + dVar.c() + ')' : dVar.a());
                        textView.setTextSize(12.0f);
                        textView.setTextColor(Color.parseColor("#191919"));
                        textView.setTypeface(Typeface.DEFAULT);
                        textView.setMaxLines(1);
                        textView.setEllipsize(TextUtils.TruncateAt.END);
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setColor(Color.parseColor("#F0F3F7"));
                        gradientDrawable.setCornerRadius(2 * f);
                        textView.setBackground(gradientDrawable);
                        int i5 = (int) (8 * f);
                        int i6 = (int) (4 * f);
                        textView.setPadding(i5, i6, i5, i6);
                        textView.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
                        textView.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.moduleaidetail.ui.headerimage.a0
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view5) {
                                ReviewSummaryPageView.a(this.a, dVar, view5);
                            }
                        });
                    }
                    simpleHorizontalFlowLayout.addView(textView);
                }
            }
        }
        boolean zF = item.f();
        LinearLayout linearLayout2 = this.m;
        LinearLayout linearLayout3 = this.l;
        if (zF) {
            final List<a60.c.g.C0002c> listC = item.c();
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "153943890")) {
                iSurgeon5.surgeon$dispatch("153943890", new Object[]{this, listC});
            } else {
                linearLayout3.removeAllViews();
                linearLayout2.setVisibility(8);
                if (listC.isEmpty()) {
                    linearLayout3.setVisibility(8);
                } else {
                    linearLayout3.setVisibility(0);
                    final float f2 = getContext().getResources().getDisplayMetrics().density;
                    linearLayout3.post(new Runnable() { // from class: com.aliexpress.android.moduleaidetail.ui.headerimage.z
                        @Override // java.lang.Runnable
                        public final void run() {
                            ReviewSummaryPageView.b(listC, f2, this);
                        }
                    });
                }
            }
        } else {
            List<a60.c.g.b> listB = item.b();
            ISurgeon iSurgeon6 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon6, "-1899355094")) {
                iSurgeon6.surgeon$dispatch("-1899355094", new Object[]{this, listB});
            } else {
                linearLayout2.removeAllViews();
                linearLayout3.setVisibility(8);
                if (listB.isEmpty()) {
                    linearLayout2.setVisibility(8);
                } else {
                    linearLayout2.setVisibility(0);
                    float f3 = getContext().getResources().getDisplayMetrics().density;
                    int iMin = Math.min(listB.size(), 2);
                    int i7 = 0;
                    while (i7 < iMin) {
                        a60.c.g.b bVar = listB.get(i7);
                        ISurgeon iSurgeon7 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon7, "-1971058147")) {
                            Float fValueOf = Float.valueOf(f3);
                            Object[] objArr = new Object[i];
                            objArr[0] = this;
                            objArr[1] = bVar;
                            objArr[2] = fValueOf;
                            view2 = (LinearLayout) iSurgeon7.surgeon$dispatch("-1971058147", objArr);
                        } else {
                            LinearLayout linearLayout4 = new LinearLayout(getContext());
                            linearLayout4.setOrientation(0);
                            linearLayout4.setGravity(16);
                            GradientDrawable gradientDrawable2 = new GradientDrawable();
                            gradientDrawable2.setColor(Color.parseColor("#FEFEFE"));
                            gradientDrawable2.setStroke((int) (0.5f * f3), Color.parseColor("#17000000"));
                            float f4 = i4 * f3;
                            gradientDrawable2.setCornerRadius(f4);
                            linearLayout4.setBackground(gradientDrawable2);
                            int i8 = (int) (i2 * f3);
                            int i9 = (int) f4;
                            linearLayout4.setPadding(i8, i9, i8, i9);
                            linearLayout4.setLayoutParams(new LinearLayout.LayoutParams(-1, (int) (78 * f3)));
                            LinearLayout linearLayout5 = new LinearLayout(getContext());
                            linearLayout5.setOrientation(1);
                            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
                            layoutParams.weight = 1.0f;
                            linearLayout5.setLayoutParams(layoutParams);
                            TextView textView2 = new TextView(getContext());
                            textView2.setText(bVar.b());
                            textView2.setTextSize(12.0f);
                            textView2.setTextColor(Color.parseColor("#191919"));
                            textView2.setTypeface(Typeface.DEFAULT_BOLD);
                            textView2.setMaxLines(1);
                            linearLayout5.addView(textView2);
                            String strC = bVar.c();
                            if (strC.length() == 0) {
                                strC = bVar.a();
                            }
                            if (strC.length() > 0) {
                                TextView textView3 = new TextView(getContext());
                                textView3.setText(strC);
                                textView3.setTextSize(12.0f);
                                textView3.setTextColor(Color.parseColor("#191919"));
                                textView3.setMaxLines(2);
                                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
                                layoutParams2.topMargin = i9;
                                textView3.setLayoutParams(layoutParams2);
                                linearLayout5.addView(textView3);
                            }
                            linearLayout4.addView(linearLayout5);
                            linearLayout4.setOnClickListener(new com.aliexpress.android.aeaicart.ui.dialog.s(this, 1));
                            view = linearLayout4;
                        }
                        if (i7 > 0) {
                            ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
                            LinearLayout.LayoutParams layoutParams4 = layoutParams3 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams3 : null;
                            if (layoutParams4 == null) {
                                view = view2;
                                view = view2;
                                view = view2;
                            } else {
                                view = view2;
                                view = view2;
                                layoutParams4.topMargin = (int) (4 * f3);
                            }
                        } else {
                            view = view2;
                            view = view2;
                            view = view2;
                        }
                        linearLayout2.addView(view);
                        i7++;
                        i = 3;
                        i2 = 8;
                        i4 = 4;
                    }
                }
            }
        }
        a60.c.g.a aVarA = item.a();
        ISurgeon iSurgeon8 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon8, "433349609")) {
            iSurgeon8.surgeon$dispatch("433349609", new Object[]{this, aVarA});
            return;
        }
        LinearLayout linearLayout6 = this.n;
        if (aVarA == null) {
            linearLayout6.setVisibility(8);
            return;
        }
        linearLayout6.setVisibility(0);
        String strA = aVarA.a();
        if (strA.length() == 0) {
            strA = "View all reviews";
        }
        this.o.setText(strA);
        linearLayout6.setOnClickListener(new com.alibaba.global.payment.ui.widgets.h(this, 2));
    }

    @Nullable
    public final a getOnBuyerShowClickListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1525055669") ? (a) iSurgeon.surgeon$dispatch("-1525055669", new Object[]{this}) : this.onBuyerShowClickListener;
    }

    @Nullable
    public final b getOnReviewClickListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1510604145") ? (b) iSurgeon.surgeon$dispatch("1510604145", new Object[]{this}) : this.onReviewClickListener;
    }

    @NotNull
    public final String getProductId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-279850957") ? (String) iSurgeon.surgeon$dispatch("-279850957", new Object[]{this}) : this.productId;
    }

    public final void setOnBuyerShowClickListener(@Nullable a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1183408617")) {
            iSurgeon.surgeon$dispatch("-1183408617", new Object[]{this, aVar});
        } else {
            this.onBuyerShowClickListener = aVar;
        }
    }

    public final void setOnReviewClickListener(@Nullable b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1065594037")) {
            iSurgeon.surgeon$dispatch("-1065594037", new Object[]{this, bVar});
        } else {
            this.onReviewClickListener = bVar;
        }
    }

    public final void setProductId(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2050649949")) {
            iSurgeon.surgeon$dispatch("-2050649949", new Object[]{this, str});
        } else {
            kotlin.jvm.internal.i.f(str, "<set-?>");
            this.productId = str;
        }
    }
}
