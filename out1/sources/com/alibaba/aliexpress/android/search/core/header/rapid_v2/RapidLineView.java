package com.alibaba.aliexpress.android.search.core.header.rapid_v2;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import com.ahe.jscore.sdk.render.common.Constants;
import com.ahe.jscore.sdk.util.ScreenUtil;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ-\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/alibaba/aliexpress/android/search/core/header/rapid_v2/RapidLineView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", CodeInputView.EMPTY_TEXT, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", Constants.Event.PARAM_DIRECTION_LEFT, "top", Constants.Event.PARAM_DIRECTION_RIGHT, "bottom", "Lkotlin/l;", "refreshLine", "(IIII)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class RapidLineView extends View {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Paint f6993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Path f6994b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6995c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f6996d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RapidLineView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        i.f(context, "context");
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "191099494")) {
            iSurgeon.surgeon$dispatch("191099494", new Object[]{this, canvas});
            return;
        }
        i.f(canvas, "canvas");
        super.onDraw(canvas);
        if (this.f6995c == 0) {
            return;
        }
        canvas.drawPath(this.f6994b, this.f6993a);
    }

    public final void refreshLine(int left, int top, int right, int bottom) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1343992583")) {
            iSurgeon.surgeon$dispatch("-1343992583", new Object[]{this, Integer.valueOf(left), Integer.valueOf(top), Integer.valueOf(right), Integer.valueOf(bottom)});
            return;
        }
        this.f6995c = left;
        int iA = com.aliexpress.service.utils.a.a(getContext(), 0.5f) + top;
        float f10 = left;
        float f11 = right;
        float f12 = iA;
        float f13 = bottom;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "928222727")) {
            iSurgeon2.surgeon$dispatch("928222727", new Object[]{this, Float.valueOf(f10), Float.valueOf(f11), Float.valueOf(f12), Float.valueOf(f13)});
        } else {
            Path path = this.f6994b;
            path.reset();
            float f14 = this.f6996d;
            float f15 = f13 + f14;
            path.moveTo(0.0f, f15);
            path.lineTo(f10 - f14, f15);
            path.quadTo(f10, f15, f10, f13);
            path.lineTo(f10, f13);
            float f16 = f12 + f14;
            path.lineTo(f10, f16);
            path.quadTo(f10, f12, f10 + f14, f12);
            path.lineTo(f11 - f14, f12);
            path.quadTo(f11, f12, f11, f16);
            path.lineTo(f11, f13);
            path.quadTo(f11, f15, f14 + f11, f15);
            path.lineTo(ScreenUtil.getScreenWidth(getContext()), f15);
        }
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RapidLineView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        i.f(context, "context");
    }

    public /* synthetic */ RapidLineView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RapidLineView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        i.f(context, "context");
        Paint paint = new Paint();
        paint.setColor(Color.parseColor("#1A191919"));
        paint.setStrokeWidth(com.aliexpress.service.utils.a.a(context, 1.0f));
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.ROUND);
        this.f6993a = paint;
        this.f6994b = new Path();
        this.f6996d = com.aliexpress.service.utils.a.a(context, 6.0f);
    }
}
