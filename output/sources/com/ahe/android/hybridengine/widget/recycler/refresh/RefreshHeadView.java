package com.ahe.android.hybridengine.widget.recycler.refresh;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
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
    public static Typeface f8060d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static int f8061e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f8062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CustomProgressBar f8063b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f8064c;

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public RefreshHeadView(Context context, int i12, View view, boolean z12) {
        super(context);
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1973479715")) {
            iSurgeon.surgeon$dispatch("-1973479715", new Object[]{this, context, Integer.valueOf(i12), view, Boolean.valueOf(z12)});
            return;
        }
        float f12 = getResources().getDisplayMetrics().density;
        setOrientation(1);
        setGravity(17);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 1;
        if (view != null && z12) {
            addView(view, layoutParams);
        }
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setGravity(17);
        linearLayout.setOrientation(0);
        linearLayout.setId(2131368171);
        linearLayout.setPadding(0, (int) (32.0f * f12), 0, (int) (24.0f * f12));
        addView(linearLayout, new ViewGroup.LayoutParams(-1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        linearLayout.addView(frameLayout, new LinearLayout.LayoutParams(-2, -2));
        TextView textView = new TextView(context);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        frameLayout.addView(textView, layoutParams2);
        this.f8062a = textView;
        textView.setIncludeFontPadding(false);
        this.f8062a.setTextColor(-6710887);
        this.f8062a.setText(i12 == 0 ? "" : getContext().getResources().getString(i12));
        CustomProgressBar customProgressBar = new CustomProgressBar(context);
        int i13 = (int) (28.0f * f12);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(i13, i13);
        layoutParams3.gravity = 16;
        frameLayout.addView(customProgressBar, layoutParams3);
        this.f8063b = customProgressBar;
        TextView textView2 = new TextView(context);
        textView2.setText("下拉刷新");
        textView2.setTextSize(12.0f);
        textView2.setTextColor(-6710887);
        textView2.setMaxLines(3);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams((int) (100.0f * f12), -2);
        layoutParams4.leftMargin = (int) (f12 * 10.0f);
        linearLayout.addView(textView2, layoutParams4);
        this.f8064c = textView2;
        if (view == null || z12) {
            return;
        }
        addView(view, layoutParams);
    }

    public TextView getArrow() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "953598385") ? (TextView) iSurgeon.surgeon$dispatch("953598385", new Object[]{this}) : this.f8062a;
    }

    public CustomProgressBar getProgressbar() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-223982917") ? (CustomProgressBar) iSurgeon.surgeon$dispatch("-223982917", new Object[]{this}) : this.f8063b;
    }

    public TextView getRefreshStateText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "102560565") ? (TextView) iSurgeon.surgeon$dispatch("102560565", new Object[]{this}) : this.f8064c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2080882402")) {
            iSurgeon.surgeon$dispatch("2080882402", new Object[]{this});
            return;
        }
        super.onAttachedToWindow();
        if (f8060d == null) {
            try {
                f8060d = Typeface.createFromAsset(getContext().getAssets(), "uik_core_iconfont.ttf");
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
        this.f8062a.setTypeface(f8060d);
        f8061e++;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1658643845")) {
            iSurgeon.surgeon$dispatch("1658643845", new Object[]{this});
            return;
        }
        this.f8062a.setTypeface(null);
        int i12 = f8061e - 1;
        f8061e = i12;
        if (i12 == 0) {
            f8060d = null;
        }
        super.onDetachedFromWindow();
    }

    public void setProgressBarColor(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1072324360")) {
            iSurgeon.surgeon$dispatch("1072324360", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        CustomProgressBar customProgressBar = this.f8063b;
        if (customProgressBar != null) {
            customProgressBar.setPaintColor(i12);
        }
    }

    public void setProgressBarInitState(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1698498135")) {
            iSurgeon.surgeon$dispatch("1698498135", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f8063b.isInitShow(z12);
        }
    }

    public void setPullDownDistance(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2046803143")) {
            iSurgeon.surgeon$dispatch("2046803143", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f8063b.setPullDownDistance(i12);
        }
    }

    public void setRefreshViewColor(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "754778830")) {
            iSurgeon.surgeon$dispatch("754778830", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        CustomProgressBar customProgressBar = this.f8063b;
        if (customProgressBar != null) {
            customProgressBar.setPaintColor(i12);
        }
        TextView textView = this.f8064c;
        if (textView != null) {
            textView.setTextColor(i12);
        }
        TextView textView2 = this.f8062a;
        if (textView2 != null) {
            textView2.setTextColor(i12);
        }
    }
}
