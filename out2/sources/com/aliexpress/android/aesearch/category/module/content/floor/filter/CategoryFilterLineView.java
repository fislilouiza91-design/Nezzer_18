package com.aliexpress.android.aesearch.category.module.content.floor.filter;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ-\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/aliexpress/android/aesearch/category/module/content/floor/filter/CategoryFilterLineView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", InitSecurityBridge.BLANK_STRING, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "left", "top", "right", "bottom", "Lkotlin/l;", "refreshLine", "(IIII)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "harness-ae-category_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CategoryFilterLineView extends View {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @Deprecated
    public static final float CORNER_RADIUS_DP = 6.0f;

    @Deprecated
    @NotNull
    public static final String LINE_COLOR = "#1A191919";

    @Deprecated
    public static final float STROKE_WIDTH_DP = 1.0f;

    @Deprecated
    public static final float TOP_OFFSET_DP = 0.5f;

    @NotNull
    public final Paint a;

    @NotNull
    public final Path b;
    public int c;
    public int d;
    public final int e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CategoryFilterLineView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        i.f(context, "context");
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-846744948")) {
            iSurgeon.surgeon$dispatch("-846744948", new Object[]{this, canvas});
            return;
        }
        i.f(canvas, "canvas");
        super.onDraw(canvas);
        if (this.c == 0) {
            return;
        }
        canvas.drawPath(this.b, this.a);
    }

    public final void refreshLine(int left, int top, int right, int bottom) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1545004769")) {
            iSurgeon.surgeon$dispatch("-1545004769", new Object[]{this, Integer.valueOf(left), Integer.valueOf(top), Integer.valueOf(right), Integer.valueOf(bottom)});
            return;
        }
        this.c = left;
        this.d = right;
        wt.f.a aVar = wt.f.a;
        Context context = getContext();
        i.e(context, "context");
        int iA = aVar.a(context, 0.5f) + top;
        float f = this.c;
        float f2 = this.d;
        float f3 = iA;
        float f4 = bottom;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-685588517")) {
            iSurgeon2.surgeon$dispatch("-685588517", new Object[]{this, Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3), Float.valueOf(f4)});
        } else {
            Path path = this.b;
            path.reset();
            float f5 = this.e;
            float f6 = f4 + f5;
            path.moveTo(CommonSearchBar.STYLE_ALPHA_TRANSPARENT, f6);
            path.lineTo(f - f5, f6);
            path.quadTo(f, f6, f, f4);
            float f7 = f3 + f5;
            path.lineTo(f, f7);
            path.quadTo(f, f3, f + f5, f3);
            path.lineTo(f2 - f5, f3);
            path.quadTo(f2, f3, f2, f7);
            path.lineTo(f2, f4);
            path.quadTo(f2, f6, f5 + f2, f6);
            ISurgeon iSurgeon3 = $surgeonFlag;
            path.lineTo(InstrumentAPI.support(iSurgeon3, "-1802067801") ? ((Integer) iSurgeon3.surgeon$dispatch("-1802067801", new Object[]{this})).intValue() : getContext().getResources().getDisplayMetrics().widthPixels, f6);
        }
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CategoryFilterLineView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        i.f(context, "context");
    }

    public /* synthetic */ CategoryFilterLineView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CategoryFilterLineView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        i.f(context, "context");
        Paint paint = new Paint();
        paint.setColor(Color.parseColor(LINE_COLOR));
        wt.f.a aVar = wt.f.a;
        paint.setStrokeWidth(aVar.a(context, 1.0f));
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.ROUND);
        this.a = paint;
        this.b = new Path();
        this.e = aVar.a(context, 6.0f);
    }
}
