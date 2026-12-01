package com.aliexpress.android.moduleaisku.ui.component.bottombar;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ-\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/aliexpress/android/moduleaisku/ui/component/bottombar/AISkuRoundFrameLayout;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", InitSecurityBridge.BLANK_STRING, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", InitSecurityBridge.BLANK_STRING, "topLeftRadius", "topRightRadius", "bottomLeftRadius", "bottomRightRadius", "Lkotlin/l;", "setCorner", "(FFFF)V", "Landroid/graphics/Canvas;", "canvas", "dispatchDraw", "(Landroid/graphics/Canvas;)V", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AISkuRoundFrameLayout extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Path a;

    @NotNull
    public final RectF b;
    public float c;
    public float d;
    public float e;
    public float f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AISkuRoundFrameLayout(@NotNull Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.i.f(context, "context");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(@NotNull Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1234297793")) {
            iSurgeon.surgeon$dispatch("-1234297793", new Object[]{this, canvas});
            return;
        }
        kotlin.jvm.internal.i.f(canvas, "canvas");
        int iSave = canvas.save();
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.b;
        rectF.set(CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, width, height);
        Path path = this.a;
        path.reset();
        float f = this.c;
        float f2 = this.d;
        float f3 = this.f;
        float f4 = this.e;
        path.addRoundRect(rectF, new float[]{f, f, f2, f2, f3, f3, f4, f4}, Path.Direction.CW);
        canvas.clipPath(path);
        super.dispatchDraw(canvas);
        canvas.restoreToCount(iSave);
    }

    public final void setCorner(float topLeftRadius, float topRightRadius, float bottomLeftRadius, float bottomRightRadius) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1683643505")) {
            iSurgeon.surgeon$dispatch("-1683643505", new Object[]{this, Float.valueOf(topLeftRadius), Float.valueOf(topRightRadius), Float.valueOf(bottomLeftRadius), Float.valueOf(bottomRightRadius)});
            return;
        }
        this.c = topLeftRadius;
        this.d = topRightRadius;
        this.e = bottomLeftRadius;
        this.f = bottomRightRadius;
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AISkuRoundFrameLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.i.f(context, "context");
    }

    public /* synthetic */ AISkuRoundFrameLayout(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AISkuRoundFrameLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.i.f(context, "context");
        this.a = new Path();
        this.b = new RectF();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, com.aliexpress.app.d.N2, 0, 0);
        try {
            float dimension = typedArrayObtainStyledAttributes.getDimension(2, CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
            if (dimension > CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
                this.c = dimension;
                this.d = dimension;
                this.e = dimension;
                this.f = dimension;
            } else {
                this.c = typedArrayObtainStyledAttributes.getDimension(3, CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
                this.d = typedArrayObtainStyledAttributes.getDimension(4, CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
                this.e = typedArrayObtainStyledAttributes.getDimension(0, CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
                this.f = typedArrayObtainStyledAttributes.getDimension(1, CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
