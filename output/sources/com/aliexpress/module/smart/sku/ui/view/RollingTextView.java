package com.aliexpress.module.smart.sku.ui.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.appcompat.widget.AppCompatTextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.text.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/aliexpress/module/smart/sku/ui/view/RollingTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "next", "Lkotlin/l;", "setNextNumber", "(I)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "module-smart-sku_release"}, k = 1, mv = {1, 4, 1})
public final class RollingTextView extends AppCompatTextView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f38401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f38402b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f38403c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public HashMap f38404d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RollingTextView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.i.f(context, "context");
        this.f38403c = new Paint(getPaint());
    }

    public void _$_clearFindViewByIdCache() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1454061306")) {
            iSurgeon.surgeon$dispatch("-1454061306", new Object[]{this});
            return;
        }
        HashMap map = this.f38404d;
        if (map != null) {
            map.clear();
        }
    }

    public View _$_findCachedViewById(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-807631156")) {
            return (View) iSurgeon.surgeon$dispatch("-807631156", new Object[]{this, Integer.valueOf(i12)});
        }
        if (this.f38404d == null) {
            this.f38404d = new HashMap();
        }
        View view = (View) this.f38404d.get(Integer.valueOf(i12));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i12);
        this.f38404d.put(Integer.valueOf(i12), viewFindViewById);
        return viewFindViewById;
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "883169859")) {
            iSurgeon.surgeon$dispatch("883169859", new Object[]{this, canvas});
            return;
        }
        kotlin.jvm.internal.i.f(canvas, "canvas");
        try {
            Integer numH = s.h(getText().toString());
            int iIntValue = numH != null ? numH.intValue() : 0;
            Paint paint = this.f38403c;
            float height = (getHeight() / 2) + (((paint.descent() - paint.ascent()) / 2) - paint.descent());
            canvas.drawText(String.valueOf(iIntValue), 0.0f, height - (getHeight() * this.f38402b), paint);
            canvas.drawText(String.valueOf(this.f38401a), 0.0f, androidx.appcompat.graphics.drawable.a.a(1, this.f38402b, getHeight(), height), paint);
            Result.m197constructorimpl(kotlin.l.f58020a);
        } catch (Throwable th2) {
            Result.m197constructorimpl(kotlin.g.a(th2));
        }
    }

    public final void setNextNumber(int next) {
        String string;
        Integer numH;
        int iIntValue = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-707598884")) {
            iSurgeon.surgeon$dispatch("-707598884", new Object[]{this, Integer.valueOf(next)});
            return;
        }
        this.f38401a = next;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-59572349")) {
            iSurgeon2.surgeon$dispatch("-59572349", new Object[]{this});
            return;
        }
        CharSequence text = getText();
        if (text != null && (string = text.toString()) != null && (numH = s.h(string)) != null) {
            iIntValue = numH.intValue();
        }
        if (iIntValue == 0 || iIntValue == this.f38401a) {
            setText(String.valueOf(this.f38401a));
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(1000L);
        valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new m(valueAnimatorOfFloat, this));
        valueAnimatorOfFloat.addListener(new n(this));
        valueAnimatorOfFloat.start();
    }
}
