package com.aliexpress.android.aesearch.srp.module.appbar.filter;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.category.module.content.floor.filter.CategoryFilterLineView;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001dB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0018¨\u0006\u001e"}, d2 = {"Lcom/aliexpress/android/aesearch/srp/module/appbar/filter/FilterIndicatorView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", InitSecurityBridge.BLANK_STRING, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", InitSecurityBridge.BLANK_STRING, "left", "right", "itemHeight", "Lkotlin/l;", "show", "(FFI)V", "hide", "()V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "getCornerRadius", "()F", "cornerRadius", "getTopOffset", "topOffset", "Companion", "a", "harness-ae-search_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class FilterIndicatorView extends View {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Paint a;

    @NotNull
    public final Path b;
    public float c;
    public float d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FilterIndicatorView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        i.f(context, "context");
    }

    private final float getCornerRadius() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1050844842") ? ((Float) iSurgeon.surgeon$dispatch("1050844842", new Object[]{this})).floatValue() : getResources().getDisplayMetrics().density * 6.0f;
    }

    private final float getTopOffset() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1826220977") ? ((Float) iSurgeon.surgeon$dispatch("1826220977", new Object[]{this})).floatValue() : getResources().getDisplayMetrics().density * 6.0f;
    }

    public final void hide() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1209556497")) {
            iSurgeon.surgeon$dispatch("1209556497", new Object[]{this});
        } else {
            setVisibility(8);
        }
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1327132405")) {
            iSurgeon.surgeon$dispatch("1327132405", new Object[]{this, canvas});
            return;
        }
        i.f(canvas, "canvas");
        super.onDraw(canvas);
        if (getVisibility() != 0) {
            return;
        }
        float cornerRadius = getCornerRadius();
        Paint paint = this.a;
        float strokeWidth = paint.getStrokeWidth() / 2.0f;
        float topOffset = getTopOffset();
        float height = getHeight() - strokeWidth;
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        float f = iArr[0];
        float f2 = this.c - f;
        float f3 = this.d - f;
        Path path = this.b;
        path.reset();
        path.moveTo(CommonSearchBar.STYLE_ALPHA_TRANSPARENT, height);
        path.lineTo(f2 - cornerRadius, height);
        float f4 = height - cornerRadius;
        path.quadTo(f2, height, f2, f4);
        float f5 = topOffset + cornerRadius;
        path.lineTo(f2, f5);
        path.quadTo(f2, topOffset, f2 + cornerRadius, topOffset);
        path.lineTo(f3 - cornerRadius, topOffset);
        path.quadTo(f3, topOffset, f3, f5);
        path.lineTo(f3, f4);
        path.quadTo(f3, height, cornerRadius + f3, height);
        path.lineTo(getWidth(), height);
        canvas.drawPath(path, paint);
    }

    public final void show(float left, float right, int itemHeight) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-419586867")) {
            iSurgeon.surgeon$dispatch("-419586867", new Object[]{this, Float.valueOf(left), Float.valueOf(right), Integer.valueOf(itemHeight)});
            return;
        }
        this.c = left;
        this.d = right;
        setVisibility(0);
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FilterIndicatorView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        i.f(context, "context");
    }

    public /* synthetic */ FilterIndicatorView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FilterIndicatorView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        i.f(context, "context");
        Paint paint = new Paint(1);
        paint.setColor(Color.parseColor(CategoryFilterLineView.LINE_COLOR));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(getResources().getDisplayMetrics().density);
        this.a = paint;
        this.b = new Path();
    }
}
