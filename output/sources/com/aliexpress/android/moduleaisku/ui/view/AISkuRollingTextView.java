package com.aliexpress.android.moduleaisku.ui.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.appcompat.widget.AppCompatTextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.l;
import kotlin.text.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/aliexpress/android/moduleaisku/ui/view/AISkuRollingTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "next", "Lkotlin/l;", "setNextNumber", "(I)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AISkuRollingTextView extends AppCompatTextView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f23009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f23010b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Paint f23011c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AISkuRollingTextView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.i.f(context, "context");
        this.f23011c = new Paint(getPaint());
    }

    public static void a(AISkuRollingTextView aISkuRollingTextView, ValueAnimator valueAnimator, ValueAnimator valueAnimator2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1131889755")) {
            iSurgeon.surgeon$dispatch("1131889755", new Object[]{aISkuRollingTextView, valueAnimator, valueAnimator2});
            return;
        }
        Object animatedValue = valueAnimator.getAnimatedValue();
        kotlin.jvm.internal.i.d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        aISkuRollingTextView.f23010b = ((Float) animatedValue).floatValue();
        aISkuRollingTextView.invalidate();
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1573035560")) {
            iSurgeon.surgeon$dispatch("1573035560", new Object[]{this, canvas});
            return;
        }
        kotlin.jvm.internal.i.f(canvas, "canvas");
        try {
            Integer numH = s.h(getText().toString());
            int iIntValue = numH != null ? numH.intValue() : 0;
            Paint paint = this.f23011c;
            float height = (getHeight() / 2) + (((paint.descent() - paint.ascent()) / 2) - paint.descent());
            canvas.drawText(String.valueOf(iIntValue), 0.0f, height - (getHeight() * this.f23010b), paint);
            canvas.drawText(String.valueOf(this.f23009a), 0.0f, androidx.appcompat.graphics.drawable.a.a(1, this.f23010b, getHeight(), height), paint);
            Result.m197constructorimpl(l.f58020a);
        } catch (Throwable th2) {
            Result.m197constructorimpl(kotlin.g.a(th2));
        }
    }

    public final void setNextNumber(int next) {
        String string;
        Integer numH;
        int iIntValue = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2020202665")) {
            iSurgeon.surgeon$dispatch("-2020202665", new Object[]{this, Integer.valueOf(next)});
            return;
        }
        this.f23009a = next;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1372176130")) {
            iSurgeon2.surgeon$dispatch("-1372176130", new Object[]{this});
            return;
        }
        CharSequence text = getText();
        if (text != null && (string = text.toString()) != null && (numH = s.h(string)) != null) {
            iIntValue = numH.intValue();
        }
        if (iIntValue == 0 || iIntValue == this.f23009a) {
            setText(String.valueOf(this.f23009a));
            return;
        }
        final ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(1000L);
        valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.aliexpress.android.moduleaisku.ui.view.h
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                AISkuRollingTextView.a(this.f23072a, valueAnimatorOfFloat, valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new i(this));
        valueAnimatorOfFloat.start();
    }
}
