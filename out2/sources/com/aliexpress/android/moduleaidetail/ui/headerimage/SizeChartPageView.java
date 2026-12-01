package com.aliexpress.android.moduleaidetail.ui.headerimage;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ui/headerimage/SizeChartPageView;", "Landroid/widget/ScrollView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lkotlin/Function1;", InitSecurityBridge.BLANK_STRING, "Lkotlin/l;", "listener", "setOnViewFullChartClickListener", "(Lkv1/l;)V", "La60/c$h;", "item", "bindData", "(La60/c$h;)V", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SizeChartPageView extends ScrollView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final LinearLayout a;

    @Nullable
    public kv1.l<? super String, kotlin.l> b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SizeChartPageView(@NotNull Context context) {
        super(context);
        kotlin.jvm.internal.i.f(context, "context");
        setBackgroundColor(Color.parseColor("#F0F3F7"));
        setFillViewport(true);
        LayoutInflater.from(context).inflate(2131560915, (ViewGroup) this, true);
        View viewFindViewById = findViewById(2131364850);
        kotlin.jvm.internal.i.e(viewFindViewById, "findViewById(R.id.ll_size_chart_content)");
        this.a = (LinearLayout) viewFindViewById;
    }

    public static void a(SizeChartPageView sizeChartPageView, String str, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1168829950")) {
            iSurgeon.surgeon$dispatch("-1168829950", new Object[]{sizeChartPageView, str, view});
            return;
        }
        kotlin.jvm.internal.i.f(str, "$url");
        kv1.l<? super String, kotlin.l> lVar = sizeChartPageView.b;
        if (lVar != null) {
            lVar.invoke(str);
        }
    }

    public final LinearLayout b(List<String> list, boolean z, float f) {
        TextView textView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1430433118")) {
            return (LinearLayout) iSurgeon.surgeon$dispatch("1430433118", new Object[]{this, list, Boolean.valueOf(z), Float.valueOf(f)});
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        int i = (int) (8 * f);
        int i2 = 0;
        for (String str : list) {
            int i3 = i2 + 1;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1478113767")) {
                textView = (TextView) iSurgeon2.surgeon$dispatch("-1478113767", new Object[]{this, str, Boolean.valueOf(z), Integer.valueOf(i2), Integer.valueOf(i), Float.valueOf(f)});
            } else {
                textView = new TextView(getContext());
                textView.setText(str);
                textView.setTextSize(2, 12.0f);
                if (z || i2 == 0) {
                    textView.setTextColor(Color.parseColor("#191919"));
                    textView.setTypeface(Typeface.DEFAULT_BOLD);
                } else {
                    textView.setTextColor(Color.argb(229, 25, 25, 25));
                    textView.setTypeface(Typeface.DEFAULT);
                }
                textView.setGravity(17);
                textView.setPadding(i, i, i, i);
                textView.setMinWidth((int) (60 * f));
                textView.setMaxLines(1);
                textView.setEllipsize(TextUtils.TruncateAt.END);
            }
            linearLayout.addView(textView, new LinearLayout.LayoutParams(0, -2, 1.0f));
            i2 = i3;
        }
        return linearLayout;
    }

    public final void bindData(@NotNull a60.c.h item) {
        char c;
        char c2;
        char c3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "858133691")) {
            iSurgeon.surgeon$dispatch("858133691", new Object[]{this, item});
            return;
        }
        kotlin.jvm.internal.i.f(item, "item");
        LinearLayout linearLayout = this.a;
        linearLayout.removeAllViews();
        float f = getContext().getResources().getDisplayMetrics().density;
        int i = (int) (16 * f);
        String strE = item.e();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-753394840")) {
            c = 1;
            iSurgeon2.surgeon$dispatch("-753394840", new Object[]{this, strE, Float.valueOf(f), Integer.valueOf(i)});
        } else {
            c = 1;
            TextView textView = new TextView(getContext());
            textView.setText(strE);
            textView.setTextSize(2, 16.0f);
            textView.setTextColor(Color.parseColor("#191919"));
            textView.setTypeface(Typeface.DEFAULT_BOLD);
            textView.setGravity(17);
            textView.setPadding(i, i, i, 0);
            linearLayout.addView(textView, new LinearLayout.LayoutParams(-1, -2));
        }
        if (item.d().length() > 0) {
            String strD = item.d();
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1695938423")) {
                Float fValueOf = Float.valueOf(f);
                Object[] objArr = new Object[3];
                objArr[0] = this;
                objArr[c] = strD;
                objArr[2] = fValueOf;
                iSurgeon3.surgeon$dispatch("1695938423", objArr);
            } else {
                TextView textView2 = new TextView(getContext());
                textView2.setText(strD);
                textView2.setTextSize(2, 12.0f);
                textView2.setTextColor(Color.parseColor("#8E90A1"));
                textView2.setGravity(17);
                textView2.setPadding(0, (int) (2 * f), 0, 0);
                linearLayout.addView(textView2, new LinearLayout.LayoutParams(-1, -2));
            }
        }
        if (item.a().isEmpty() && item.c().isEmpty()) {
            c2 = 3;
            c3 = 2;
        } else {
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-1674936732")) {
                Float fValueOf2 = Float.valueOf(f);
                Integer numValueOf = Integer.valueOf(i);
                c2 = 3;
                c3 = 2;
                Object[] objArr2 = new Object[4];
                objArr2[0] = this;
                objArr2[c] = item;
                objArr2[2] = fValueOf2;
                objArr2[3] = numValueOf;
                iSurgeon4.surgeon$dispatch("-1674936732", objArr2);
            } else {
                c2 = 3;
                c3 = 2;
                HorizontalScrollView horizontalScrollView = new HorizontalScrollView(getContext());
                horizontalScrollView.setHorizontalScrollBarEnabled(false);
                horizontalScrollView.setFillViewport(true);
                LinearLayout linearLayout2 = new LinearLayout(getContext());
                linearLayout2.setOrientation(1);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(-1);
                float f2 = 6 * f;
                gradientDrawable.setCornerRadius(f2);
                gradientDrawable.setStroke((int) (0.5f * f), Color.parseColor("#DEE0E9"));
                linearLayout2.setBackground(gradientDrawable);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                if (!item.a().isEmpty()) {
                    View viewB = b(item.a(), true, f);
                    GradientDrawable gradientDrawable2 = new GradientDrawable();
                    gradientDrawable2.setColor(Color.parseColor("#F0F3F7"));
                    gradientDrawable2.setCornerRadii(new float[]{f2, f2, f2, f2, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT});
                    viewB.setBackground(gradientDrawable2);
                    linearLayout2.addView(viewB, layoutParams);
                }
                Iterator<List<String>> it = item.c().iterator();
                while (it.hasNext()) {
                    linearLayout2.addView(b(it.next(), false, f), layoutParams);
                }
                horizontalScrollView.addView(linearLayout2, new FrameLayout.LayoutParams(-2, -2));
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
                layoutParams2.setMargins(i, (int) (8 * f), i, 0);
                linearLayout.addView(horizontalScrollView, layoutParams2);
            }
        }
        if (item.b().length() > 0) {
            final String strB = item.b();
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "1775073655")) {
                Float fValueOf3 = Float.valueOf(f);
                Integer numValueOf2 = Integer.valueOf(i);
                Object[] objArr3 = new Object[4];
                objArr3[0] = this;
                objArr3[1] = strB;
                objArr3[c3] = fValueOf3;
                objArr3[c2] = numValueOf2;
                iSurgeon5.surgeon$dispatch("1775073655", objArr3);
                return;
            }
            LinearLayout linearLayout3 = new LinearLayout(getContext());
            linearLayout3.setOrientation(0);
            linearLayout3.setGravity(17);
            linearLayout3.setPadding(i, (int) (12 * f), i, i);
            TextView textView3 = new TextView(getContext());
            textView3.setText("View full size chart");
            textView3.setTextSize(2, 12.0f);
            textView3.setTextColor(Color.parseColor("#606472"));
            linearLayout3.addView(textView3);
            TextView textView4 = new TextView(getContext());
            textView4.setText(" >");
            textView4.setTextSize(2, 12.0f);
            textView4.setTextColor(Color.parseColor("#606472"));
            linearLayout3.addView(textView4);
            linearLayout3.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.moduleaidetail.ui.headerimage.b0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SizeChartPageView.a(this.a, strB, view);
                }
            });
            linearLayout.addView(linearLayout3, new LinearLayout.LayoutParams(-1, -2));
        }
    }

    public final void setOnViewFullChartClickListener(@NotNull kv1.l<? super String, kotlin.l> listener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-863949461")) {
            iSurgeon.surgeon$dispatch("-863949461", new Object[]{this, listener});
        } else {
            kotlin.jvm.internal.i.f(listener, "listener");
            this.b = listener;
        }
    }
}
