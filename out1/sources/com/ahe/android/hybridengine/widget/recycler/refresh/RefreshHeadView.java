package com.ahe.android.hybridengine.widget.recycler.refresh;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SuppressLint({"ViewConstructor"})
public class RefreshHeadView extends LinearLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int TYPE_FOOTER = 2;
    public static final int TYPE_FOOTER_HORIZONTAL = 4;
    public static final int TYPE_HEADER = 1;
    public static final int TYPE_HEADER_HORIZONTAL = 3;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Typeface f5957d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static int f5958e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f5959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CustomProgressBar f5960b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f5961c;

    public RefreshHeadView(Context context, int i10, View view, boolean z10) {
        super(context);
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1973479715")) {
            iSurgeon.surgeon$dispatch("-1973479715", new Object[]{this, context, Integer.valueOf(i10), view, Boolean.valueOf(z10)});
            return;
        }
        float f10 = getResources().getDisplayMetrics().density;
        setOrientation(1);
        setGravity(17);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 1;
        if (view != null && z10) {
            addView(view, layoutParams);
        }
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setGravity(17);
        linearLayout.setOrientation(0);
        linearLayout.setId(2131368171);
        linearLayout.setPadding(0, (int) (32.0f * f10), 0, (int) (24.0f * f10));
        addView(linearLayout, new ViewGroup.LayoutParams(-1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        linearLayout.addView(frameLayout, new LinearLayout.LayoutParams(-2, -2));
        TextView textView = new TextView(context);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        frameLayout.addView(textView, layoutParams2);
        this.f5959a = textView;
        textView.setIncludeFontPadding(false);
        this.f5959a.setTextColor(-6710887);
        this.f5959a.setText(i10 == 0 ? CodeInputView.EMPTY_TEXT : getContext().getResources().getString(i10));
        CustomProgressBar customProgressBar = new CustomProgressBar(context);
        int i11 = (int) (28.0f * f10);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(i11, i11);
        layoutParams3.gravity = 16;
        frameLayout.addView(customProgressBar, layoutParams3);
        this.f5960b = customProgressBar;
        TextView textView2 = new TextView(context);
        textView2.setText("下拉刷新");
        textView2.setTextSize(12.0f);
        textView2.setTextColor(-6710887);
        textView2.setMaxLines(3);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams((int) (100.0f * f10), -2);
        layoutParams4.leftMargin = (int) (f10 * 10.0f);
        linearLayout.addView(textView2, layoutParams4);
        this.f5961c = textView2;
        if (view == null || z10) {
            return;
        }
        addView(view, layoutParams);
    }

    public TextView getArrow() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "953598385") ? (TextView) iSurgeon.surgeon$dispatch("953598385", new Object[]{this}) : this.f5959a;
    }

    public CustomProgressBar getProgressbar() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-223982917") ? (CustomProgressBar) iSurgeon.surgeon$dispatch("-223982917", new Object[]{this}) : this.f5960b;
    }

    public TextView getRefreshStateText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "102560565") ? (TextView) iSurgeon.surgeon$dispatch("102560565", new Object[]{this}) : this.f5961c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2080882402")) {
            iSurgeon.surgeon$dispatch("2080882402", new Object[]{this});
            return;
        }
        super.onAttachedToWindow();
        if (f5957d == null) {
            try {
                f5957d = Typeface.createFromAsset(getContext().getAssets(), "uik_core_iconfont.ttf");
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        this.f5959a.setTypeface(f5957d);
        f5958e++;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1658643845")) {
            iSurgeon.surgeon$dispatch("1658643845", new Object[]{this});
            return;
        }
        this.f5959a.setTypeface(null);
        int i10 = f5958e - 1;
        f5958e = i10;
        if (i10 == 0) {
            f5957d = null;
        }
        super.onDetachedFromWindow();
    }

    public void setProgressBarColor(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1072324360")) {
            iSurgeon.surgeon$dispatch("1072324360", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        CustomProgressBar customProgressBar = this.f5960b;
        if (customProgressBar != null) {
            customProgressBar.setPaintColor(i10);
        }
    }

    public void setProgressBarInitState(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1698498135")) {
            iSurgeon.surgeon$dispatch("1698498135", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.f5960b.isInitShow(z10);
        }
    }

    public void setPullDownDistance(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2046803143")) {
            iSurgeon.surgeon$dispatch("2046803143", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f5960b.setPullDownDistance(i10);
        }
    }

    public void setRefreshViewColor(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "754778830")) {
            iSurgeon.surgeon$dispatch("754778830", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        CustomProgressBar customProgressBar = this.f5960b;
        if (customProgressBar != null) {
            customProgressBar.setPaintColor(i10);
        }
        TextView textView = this.f5961c;
        if (textView != null) {
            textView.setTextColor(i10);
        }
        TextView textView2 = this.f5959a;
        if (textView2 != null) {
            textView2.setTextColor(i10);
        }
    }
}
