package com.aliexpress.w.library.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\n\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u0012\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/aliexpress/w/library/widget/SelectedView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "selectState", "Lkotlin/l;", "select", "(I)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "a", "I", "getSelectState$annotations", "()V", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SelectedView extends View {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public int selectState;

    @NotNull
    public final Paint b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SelectedView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.i.f(context, "context");
    }

    private static /* synthetic */ void getSelectState$annotations() {
    }

    @Override // android.view.View
    public void onDraw(@Nullable Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-652292235")) {
            iSurgeon.surgeon$dispatch("-652292235", new Object[]{this, canvas});
            return;
        }
        if (canvas == null) {
            super.onDraw(canvas);
            return;
        }
        float fMin = Math.min(getMeasuredWidth(), getMeasuredHeight()) / 2;
        int i = this.selectState;
        Paint paint = this.b;
        if (i == 1) {
            float f = fMin - i.d;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-171213653")) {
                iSurgeon2.surgeon$dispatch("-171213653", new Object[]{this, canvas, Float.valueOf(fMin), Float.valueOf(f)});
            } else {
                Paint.Style style = Paint.Style.FILL;
                paint.setStyle(style);
                paint.setColor(i.b);
                canvas.drawCircle(fMin, fMin, fMin, paint);
                paint.setStyle(style);
                paint.setColor(-1);
                canvas.drawCircle(fMin, fMin, f, paint);
            }
        } else if (i == 2) {
            float f2 = (3 * fMin) / 7;
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "2088112146")) {
                iSurgeon3.surgeon$dispatch("2088112146", new Object[]{this, canvas, Float.valueOf(fMin), Float.valueOf(f2)});
            } else {
                Paint.Style style2 = Paint.Style.FILL;
                paint.setStyle(style2);
                paint.setColor(i.a);
                canvas.drawCircle(fMin, fMin, fMin, paint);
                paint.setStyle(style2);
                paint.setColor(-1);
                canvas.drawCircle(fMin, fMin, f2, paint);
            }
        } else if (i == 3) {
            float f3 = fMin - i.d;
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "1361144850")) {
                iSurgeon4.surgeon$dispatch("1361144850", new Object[]{this, canvas, Float.valueOf(fMin), Float.valueOf(f3)});
            } else {
                Paint.Style style3 = Paint.Style.FILL;
                paint.setStyle(style3);
                paint.setColor(i.b);
                canvas.drawCircle(fMin, fMin, fMin, paint);
                paint.setStyle(style3);
                paint.setColor(i.c);
                canvas.drawCircle(fMin, fMin, f3, paint);
            }
        }
        super.onDraw(canvas);
    }

    public final void select(int selectState) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "922943948")) {
            iSurgeon.surgeon$dispatch("922943948", new Object[]{this, Integer.valueOf(selectState)});
        } else {
            this.selectState = selectState;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SelectedView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.i.f(context, "context");
    }

    public /* synthetic */ SelectedView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SelectedView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.i.f(context, "context");
        this.selectState = 1;
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        this.b = paint;
    }
}
