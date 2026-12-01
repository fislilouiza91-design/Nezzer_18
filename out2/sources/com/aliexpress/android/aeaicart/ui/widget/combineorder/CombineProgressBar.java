package com.aliexpress.android.aeaicart.ui.widget.combineorder;

import android.R;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ScaleDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.types.choicebar.PointBean;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u0000 !2\u00020\u0001:\u0001\"B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0018\u001a\u00020\u000e2\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010\u001b\u001a\u00020\u001a8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006#"}, d2 = {"Lcom/aliexpress/android/aeaicart/ui/widget/combineorder/CombineProgressBar;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", InitSecurityBridge.BLANK_STRING, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "startColor", "endColor", InitSecurityBridge.BLANK_STRING, "unreachedColor", "Lkotlin/l;", "setProgressColor", "(IILjava/lang/String;)V", InitSecurityBridge.BLANK_STRING, "ratio", "setData", "(F)V", InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/android/aeaicart/types/choicebar/PointBean;", "points", "setNewPointList", "(Ljava/util/List;)V", "Landroid/widget/ProgressBar;", "progressBar", "Landroid/widget/ProgressBar;", "getProgressBar", "()Landroid/widget/ProgressBar;", "setProgressBar", "(Landroid/widget/ProgressBar;)V", "Companion", "a", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class CombineProgressBar extends ConstraintLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String END_COLOR = "#FD384F";

    @NotNull
    public static final String START_COLOR = "#FF7E7E";

    @NotNull
    public static final String UNREACHED_COLOR = "#E1E1E1";
    public final int m;
    protected ProgressBar progressBar;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CombineProgressBar(@NotNull Context context) {
        this(context, null, 0, 6, null);
        i.f(context, "context");
    }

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
    public final int c(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1696478631") ? ((Integer) iSurgeon.surgeon$dispatch("-1696478631", new Object[]{this, Float.valueOf(f)})).intValue() : (int) TypedValue.applyDimension(1, f, getResources().getDisplayMetrics());
    }

    @NotNull
    public final ProgressBar getProgressBar() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "3538936")) {
            return (ProgressBar) iSurgeon.surgeon$dispatch("3538936", new Object[]{this});
        }
        ProgressBar progressBar = this.progressBar;
        if (progressBar != null) {
            return progressBar;
        }
        i.o("progressBar");
        throw null;
    }

    public void setData(float ratio) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-985327196")) {
            iSurgeon.surgeon$dispatch("-985327196", new Object[]{this, Float.valueOf(ratio)});
        } else {
            getProgressBar().setProgress((int) ratio);
        }
    }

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
    public final void setNewPointList(@Nullable List<? extends PointBean> points) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1981376983")) {
            iSurgeon.surgeon$dispatch("-1981376983", new Object[]{this, points});
            return;
        }
        removeAllViews();
        addView(getProgressBar(), getProgressBar().getLayoutParams());
        if (points != null) {
            for (PointBean pointBean : points) {
                String str = pointBean.location;
                ISurgeon iSurgeon2 = $surgeonFlag;
                boolean zSupport = InstrumentAPI.support(iSurgeon2, "-1867180851");
                float fFloatValue = CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
                if (zSupport) {
                    fFloatValue = ((Float) iSurgeon2.surgeon$dispatch("-1867180851", new Object[]{this, str, Float.valueOf(CommonSearchBar.STYLE_ALPHA_TRANSPARENT)})).floatValue();
                } else if (str != null && str.length() != 0) {
                    try {
                        fFloatValue = Float.parseFloat(str);
                    } catch (Exception unused) {
                    }
                }
                boolean z = pointBean.reached;
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-263896675")) {
                    iSurgeon3.surgeon$dispatch("-263896675", new Object[]{this, Float.valueOf(fFloatValue), Boolean.valueOf(z)});
                } else {
                    AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
                    appCompatTextView.setGravity(17);
                    appCompatTextView.setBackground(getResources().getDrawable(2131231494));
                    appCompatTextView.setTextColor(Color.parseColor(z ? END_COLOR : "#CCCCCC"));
                    appCompatTextView.setTextSize(1, 16.0f);
                    if (com.aliexpress.service.utils.a.p(getContext())) {
                        appCompatTextView.setLayoutDirection(1);
                    } else {
                        appCompatTextView.setLayoutDirection(0);
                    }
                    addView(appCompatTextView);
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "97637023")) {
                        iSurgeon4.surgeon$dispatch("97637023", new Object[]{this, appCompatTextView, Float.valueOf(fFloatValue)});
                    } else {
                        ViewGroup.LayoutParams layoutParams = appCompatTextView.getLayoutParams();
                        i.d(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                        int i = this.m;
                        ((ViewGroup.MarginLayoutParams) layoutParams2).height = i;
                        ((ViewGroup.MarginLayoutParams) layoutParams2).width = i;
                        layoutParams2.h = getProgressBar().getId();
                        layoutParams2.k = getProgressBar().getId();
                        layoutParams2.q = 0;
                        layoutParams2.s = 0;
                        layoutParams2.z = fFloatValue;
                        appCompatTextView.setLayoutParams(layoutParams2);
                    }
                }
            }
        }
    }

    public final void setProgressBar(@NotNull ProgressBar progressBar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-3034030")) {
            iSurgeon.surgeon$dispatch("-3034030", new Object[]{this, progressBar});
        } else {
            i.f(progressBar, "<set-?>");
            this.progressBar = progressBar;
        }
    }

    public final void setProgressColor(int startColor, int endColor, @Nullable String unreachedColor) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1606609592")) {
            iSurgeon.surgeon$dispatch("1606609592", new Object[]{this, Integer.valueOf(startColor), Integer.valueOf(endColor), unreachedColor});
            return;
        }
        Drawable progressDrawable = getProgressBar().getProgressDrawable();
        LayerDrawable layerDrawable = progressDrawable instanceof LayerDrawable ? (LayerDrawable) progressDrawable : null;
        Drawable drawableFindDrawableByLayerId = layerDrawable != null ? layerDrawable.findDrawableByLayerId(R.id.progress) : null;
        ScaleDrawable scaleDrawable = drawableFindDrawableByLayerId instanceof ScaleDrawable ? (ScaleDrawable) drawableFindDrawableByLayerId : null;
        Drawable drawable = scaleDrawable != null ? scaleDrawable.getDrawable() : null;
        GradientDrawable gradientDrawable = drawable instanceof GradientDrawable ? (GradientDrawable) drawable : null;
        if (gradientDrawable != null) {
            gradientDrawable.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
        }
        if (gradientDrawable != null) {
            gradientDrawable.setColors(new int[]{startColor, endColor});
        }
        if (unreachedColor == null || unreachedColor.length() == 0) {
            return;
        }
        try {
            int color = Color.parseColor(unreachedColor);
            Drawable drawableFindDrawableByLayerId2 = layerDrawable != null ? layerDrawable.findDrawableByLayerId(R.id.background) : null;
            GradientDrawable gradientDrawable2 = drawableFindDrawableByLayerId2 instanceof GradientDrawable ? (GradientDrawable) drawableFindDrawableByLayerId2 : null;
            if (gradientDrawable2 != null) {
                gradientDrawable2.setColor(color);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CombineProgressBar(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        i.f(context, "context");
    }

    public /* synthetic */ CombineProgressBar(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
    @JvmOverloads
    public CombineProgressBar(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        i.f(context, "context");
        setClipChildren(false);
        setClipToPadding(false);
        int iC = c(8.0f);
        this.m = c(20.0f);
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1212034570")) {
            iSurgeon.surgeon$dispatch("-1212034570", new Object[]{this, context});
            return;
        }
        if (com.aliexpress.service.utils.a.p(context)) {
            setLayoutDirection(1);
        } else {
            setLayoutDirection(0);
        }
        setProgressBar(new ProgressBar(context, null, R.attr.progressBarStyleHorizontal));
        getProgressBar().setMax(100);
        getProgressBar().setProgressDrawable(getResources().getDrawable(2131231599).mutate());
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(0, iC);
        layoutParams.q = 0;
        layoutParams.s = 0;
        layoutParams.h = 0;
        layoutParams.k = 0;
        getProgressBar().setId(View.generateViewId());
        addView(getProgressBar(), layoutParams);
    }
}
