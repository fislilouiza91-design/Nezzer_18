package com.aliexpress.android.aeaicart.ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.view.ai.AHEAIRatingWidgetNode;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b6\n\u0002\u0018\u0002\n\u0002\b\u001c\u0018\u00002\u00020\u0001:\u0003\u008b\u00014B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\r2\b\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b!\u0010\"J\u0015\u0010$\u001a\u00020\r2\u0006\u0010#\u001a\u00020\b¢\u0006\u0004\b$\u0010\u001eJ\u0015\u0010&\u001a\u00020\r2\u0006\u0010%\u001a\u00020\b¢\u0006\u0004\b&\u0010\u001eJ\u0015\u0010(\u001a\u00020\r2\u0006\u0010'\u001a\u00020\b¢\u0006\u0004\b(\u0010\u001eJ\u000f\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020\r2\u0006\u0010,\u001a\u00020)H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u00101\u001a\u00020\r2\b\u00100\u001a\u0004\u0018\u00010/¢\u0006\u0004\b1\u00102R\u0017\u00108\u001a\u0002038\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0017\u0010>\u001a\u0002098\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\"\u0010D\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010\u001eR\"\u0010G\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010@\u001a\u0004\bE\u0010B\"\u0004\bF\u0010\u001eR\"\u0010K\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010@\u001a\u0004\bI\u0010B\"\u0004\bJ\u0010\u001eR\"\u0010O\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010@\u001a\u0004\bM\u0010B\"\u0004\bN\u0010\u001eR\"\u0010S\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bP\u0010@\u001a\u0004\bQ\u0010B\"\u0004\bR\u0010\u001eR\"\u0010W\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bT\u0010@\u001a\u0004\bU\u0010B\"\u0004\bV\u0010\u001eR\"\u0010[\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bX\u0010@\u001a\u0004\bY\u0010B\"\u0004\bZ\u0010\u001eR\"\u0010_\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\\\u0010@\u001a\u0004\b]\u0010B\"\u0004\b^\u0010\u001eR\"\u0010c\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b`\u0010@\u001a\u0004\ba\u0010B\"\u0004\bb\u0010\u001eR\"\u0010g\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bd\u0010@\u001a\u0004\be\u0010B\"\u0004\bf\u0010\u001eR\"\u0010k\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bh\u0010@\u001a\u0004\bi\u0010B\"\u0004\bj\u0010\u001eR\"\u0010o\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bl\u0010@\u001a\u0004\bm\u0010B\"\u0004\bn\u0010\u001eR(\u0010v\u001a\u0004\u0018\u00010p2\b\u0010q\u001a\u0004\u0018\u00010p8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR$\u0010z\u001a\u00020\b2\u0006\u0010w\u001a\u00020\b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bx\u0010B\"\u0004\by\u0010\u001eR$\u0010~\u001a\u00020\b2\u0006\u0010{\u001a\u00020\b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b|\u0010B\"\u0004\b}\u0010\u001eR'\u0010\u0082\u0001\u001a\u00020\b2\u0006\u0010\u007f\u001a\u00020\b8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0080\u0001\u0010B\"\u0005\b\u0081\u0001\u0010\u001eR(\u0010\u0086\u0001\u001a\u00020\b2\u0007\u0010\u0083\u0001\u001a\u00020\b8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0084\u0001\u0010B\"\u0005\b\u0085\u0001\u0010\u001eR(\u0010\u008a\u0001\u001a\u00020\b2\u0007\u0010\u0087\u0001\u001a\u00020\b8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0088\u0001\u0010B\"\u0005\b\u0089\u0001\u0010\u001e¨\u0006\u008c\u0001"}, d2 = {"Lcom/aliexpress/android/aeaicart/ui/widget/BubbleLayout;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", InitSecurityBridge.BLANK_STRING, "w", "h", "oldw", "oldh", "Lkotlin/l;", "onSizeChanged", "(IIII)V", "invalidate", "()V", "postInvalidate", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "Landroid/view/MotionEvent;", "event", InitSecurityBridge.BLANK_STRING, "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "bubblePadding", "setBubblePadding", "(I)V", "Landroid/graphics/Bitmap;", "bitmap", "setBubbleImageBg", "(Landroid/graphics/Bitmap;)V", "res", "setBubbleImageBgRes", "bubbleBorderSize", "setBubbleBorderSize", "bubbleBorderColor", "setBubbleBorderColor", "Landroid/os/Parcelable;", "onSaveInstanceState", "()Landroid/os/Parcelable;", "state", "onRestoreInstanceState", "(Landroid/os/Parcelable;)V", "Lcom/aliexpress/android/aeaicart/ui/widget/BubbleLayout$a;", "l", "setOnClickEdgeListener", "(Lcom/aliexpress/android/aeaicart/ui/widget/BubbleLayout$a;)V", "Landroid/graphics/Paint;", "a", "Landroid/graphics/Paint;", "getPaint", "()Landroid/graphics/Paint;", "paint", "Landroid/graphics/Path;", "b", "Landroid/graphics/Path;", "getPath", "()Landroid/graphics/Path;", "path", "k", "I", "getArrowOffset", "()I", "setArrowOffset", "arrowOffset", "getArrowWidth", "setArrowWidth", "arrowWidth", "n", "getShadowColor", "setShadowColor", "shadowColor", "o", "getShadowRadius", "setShadowRadius", "shadowRadius", "p", "getShadowX", "setShadowX", "shadowX", "q", "getShadowY", "setShadowY", "shadowY", "r", "getBubbleRadius", "setBubbleRadius", "bubbleRadius", "s", "getBubbleColor", "setBubbleColor", "bubbleColor", "x", "getArrowTopLeftRadius", "setArrowTopLeftRadius", "arrowTopLeftRadius", "y", "getArrowTopRightRadius", "setArrowTopRightRadius", "arrowTopRightRadius", "z", "getArrowDownLeftRadius", "setArrowDownLeftRadius", "arrowDownLeftRadius", "A", "getArrowDownRightRadius", "setArrowDownRightRadius", "arrowDownRightRadius", "Lcom/aliexpress/android/aeaicart/ui/widget/BubbleLayout$ArrowPosition;", "mLook", "getLook", "()Lcom/aliexpress/android/aeaicart/ui/widget/BubbleLayout$ArrowPosition;", "setLook", "(Lcom/aliexpress/android/aeaicart/ui/widget/BubbleLayout$ArrowPosition;)V", "look", "mLookLength", "getLookLength", "setLookLength", "lookLength", "mLTR", "getLTR", "setLTR", "lTR", "mRTR", "getRTR", "setRTR", "rTR", "mRDR", "getRDR", "setRDR", "rDR", "mLDR", "getLDR", "setLDR", "lDR", "ArrowPosition", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class BubbleLayout extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public int arrowDownRightRadius;

    @NotNull
    public final Region B;
    public int C;

    @Nullable
    public Bitmap D;

    @NotNull
    public final RectF E;

    @NotNull
    public final Rect F;

    @NotNull
    public final Paint G;

    @NotNull
    public final Paint H;
    public int I;
    public int J;

    @NotNull
    public final Paint K;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Paint paint;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Path path;

    @Nullable
    public ArrowPosition c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public int arrowOffset;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public int arrowWidth;
    public int m;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public int shadowColor;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public int shadowRadius;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public int shadowX;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public int shadowY;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public int bubbleRadius;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public int bubbleColor;
    public int t;
    public int u;
    public int v;
    public int w;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public int arrowTopLeftRadius;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public int arrowTopRightRadius;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public int arrowDownLeftRadius;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/aliexpress/android/aeaicart/ui/widget/BubbleLayout$ArrowPosition;", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "value", "<init>", "(Ljava/lang/String;II)V", "I", "getValue", "()I", "Companion", "a", "LEFT", "TOP", "RIGHT", "BOTTOM", "TOP_CENTER", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum ArrowPosition {
        LEFT(1),
        TOP(2),
        RIGHT(3),
        BOTTOM(4),
        TOP_CENTER(5);


        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion();
        private final int value;

        /* JADX INFO: renamed from: com.aliexpress.android.aeaicart.ui.widget.BubbleLayout$ArrowPosition$a, reason: from kotlin metadata */
        public static final class Companion {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final ArrowPosition a(int i) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1767936064")) {
                    return (ArrowPosition) iSurgeon.surgeon$dispatch("1767936064", new Object[]{this, Integer.valueOf(i)});
                }
                if (i == 1) {
                    return ArrowPosition.LEFT;
                }
                if (i == 2) {
                    return ArrowPosition.TOP;
                }
                if (i == 3) {
                    return ArrowPosition.RIGHT;
                }
                if (i != 4) {
                    return i != 5 ? ArrowPosition.BOTTOM : ArrowPosition.TOP_CENTER;
                }
                return ArrowPosition.BOTTOM;
            }
        }

        ArrowPosition(int i) {
            this.value = i;
        }

        public final int getValue() {
            return this.value;
        }
    }

    public interface a {
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ArrowPosition.values().length];
            iArr[ArrowPosition.BOTTOM.ordinal()] = 1;
            iArr[ArrowPosition.TOP.ordinal()] = 2;
            iArr[ArrowPosition.TOP_CENTER.ordinal()] = 3;
            iArr[ArrowPosition.LEFT.ordinal()] = 4;
            iArr[ArrowPosition.RIGHT.ordinal()] = 5;
            a = iArr;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public BubbleLayout(@NotNull Context context) {
        i.f(context, "context");
        AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1464595376")) {
            iSurgeon.surgeon$dispatch("-1464595376", new Object[]{this});
            return;
        }
        Paint paint = this.paint;
        paint.setShadowLayer(this.shadowRadius, this.shadowX, this.shadowY, this.shadowColor);
        Paint paint2 = this.K;
        paint2.setColor(this.I);
        paint2.setStrokeWidth(this.J);
        paint2.setStyle(Paint.Style.STROKE);
        int i = this.shadowRadius;
        int i2 = this.shadowX;
        int i3 = (i2 < 0 ? -i2 : 0) + i;
        ArrowPosition arrowPosition = this.c;
        this.g = i3 + (arrowPosition == ArrowPosition.LEFT ? this.m : 0);
        int i4 = this.shadowY;
        this.h = (i4 < 0 ? -i4 : 0) + i + ((arrowPosition == ArrowPosition.TOP || arrowPosition == ArrowPosition.TOP_CENTER) ? this.m : 0);
        this.i = ((this.e - i) + (i2 > 0 ? -i2 : 0)) - (arrowPosition == ArrowPosition.RIGHT ? this.m : 0);
        this.j = ((this.f - i) + (i4 > 0 ? -i4 : 0)) - (arrowPosition == ArrowPosition.BOTTOM ? this.m : 0);
        paint.setColor(this.bubbleColor);
        Path path = this.path;
        path.reset();
        int i5 = this.arrowOffset;
        int i6 = this.m + i5;
        int i7 = this.j;
        if (i6 > i7) {
            i5 = i7 - this.arrowWidth;
        }
        int iMax = Math.max(i5, this.shadowRadius);
        int i8 = this.arrowOffset;
        int i9 = this.m + i8;
        int i11 = this.i;
        if (i9 > i11) {
            i8 = i11 - this.arrowWidth;
        }
        int iMax2 = Math.max(i8, this.shadowRadius);
        ArrowPosition arrowPosition2 = this.c;
        int i12 = arrowPosition2 == null ? -1 : b.a[arrowPosition2.ordinal()];
        if (i12 == 1) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1622081752")) {
                iSurgeon2.surgeon$dispatch("-1622081752", new Object[]{this, Integer.valueOf(iMax2)});
            } else {
                int ldr = getLDR();
                int i13 = this.arrowDownRightRadius;
                if (iMax2 >= ldr + i13) {
                    path.moveTo(iMax2 - i13, this.j);
                    float f = this.arrowDownRightRadius;
                    float f2 = this.arrowWidth / 2.0f;
                    float f3 = (f2 - this.arrowTopRightRadius) + f;
                    float f4 = this.m;
                    path.rCubicTo(f, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, f3, f4, f2 + f, f4);
                } else {
                    path.moveTo((this.arrowWidth / 2.0f) + iMax2, this.j + this.m);
                }
                int i14 = this.arrowWidth + iMax2;
                int rdr = this.i - getRDR();
                int i15 = this.arrowDownLeftRadius;
                if (i14 < rdr - i15) {
                    float f5 = this.arrowTopLeftRadius;
                    float f6 = this.arrowWidth / 2.0f;
                    float f7 = -this.m;
                    path.rCubicTo(f5, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, f6, f7, f6 + i15, f7);
                    path.lineTo(this.i - getRDR(), this.j);
                }
                float f8 = this.i;
                int i16 = this.j;
                path.quadTo(f8, i16, f8, i16 - getRDR());
                path.lineTo(this.i, getRTR() + this.h);
                int i17 = this.i;
                path.quadTo(i17, this.h, i17 - getRTR(), this.h);
                path.lineTo(getLTR() + this.g, this.h);
                float f9 = this.g;
                int i18 = this.h;
                path.quadTo(f9, i18, f9, getLTR() + i18);
                path.lineTo(this.g, this.j - getLDR());
                if (iMax2 >= getLDR() + this.arrowDownRightRadius) {
                    int i19 = this.g;
                    path.quadTo(i19, this.j, getLDR() + i19, this.j);
                } else {
                    float f11 = this.g;
                    int i21 = this.j;
                    path.quadTo(f11, i21, (this.arrowWidth / 2.0f) + iMax2, i21 + this.m);
                }
            }
        } else if (i12 == 2) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1931992300")) {
                iSurgeon3.surgeon$dispatch("-1931992300", new Object[]{this, Integer.valueOf(iMax2)});
            } else {
                int ltr = getLTR();
                int i22 = this.arrowDownLeftRadius;
                if (iMax2 >= ltr + i22) {
                    path.moveTo(iMax2 - i22, this.h);
                    float f12 = this.arrowDownLeftRadius;
                    float f13 = this.arrowWidth / 2.0f;
                    float f14 = (f13 - this.arrowTopLeftRadius) + f12;
                    float f15 = -this.m;
                    path.rCubicTo(f12, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, f14, f15, f13 + f12, f15);
                } else {
                    path.moveTo((this.arrowWidth / 2.0f) + iMax2, this.h - this.m);
                }
                int i23 = this.arrowWidth + iMax2;
                int rtr = this.i - getRTR();
                int i24 = this.arrowDownRightRadius;
                if (i23 < rtr - i24) {
                    float f16 = this.arrowTopRightRadius;
                    float f17 = this.arrowWidth / 2.0f;
                    float f18 = this.m;
                    path.rCubicTo(f16, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, f17, f18, f17 + i24, f18);
                    path.lineTo(this.i - getRTR(), this.h);
                }
                float f19 = this.i;
                int i25 = this.h;
                path.quadTo(f19, i25, f19, getRTR() + i25);
                path.lineTo(this.i, this.j - getRDR());
                int i26 = this.i;
                path.quadTo(i26, this.j, i26 - getRDR(), this.j);
                path.lineTo(getLDR() + this.g, this.j);
                float f21 = this.g;
                int i27 = this.j;
                path.quadTo(f21, i27, f21, i27 - getLDR());
                path.lineTo(this.g, getLTR() + this.h);
                if (iMax2 >= getLTR() + this.arrowDownLeftRadius) {
                    int i28 = this.g;
                    path.quadTo(i28, this.h, getLTR() + i28, this.h);
                } else {
                    float f22 = this.g;
                    int i29 = this.h;
                    path.quadTo(f22, i29, (this.arrowWidth / 2.0f) + iMax2, i29 - this.m);
                }
            }
        } else if (i12 == 4) {
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-1321959740")) {
                iSurgeon4.surgeon$dispatch("-1321959740", new Object[]{this, Integer.valueOf(iMax)});
            } else {
                int ltr2 = getLTR();
                int i31 = this.arrowDownRightRadius;
                if (iMax >= ltr2 + i31) {
                    path.moveTo(this.g, iMax - i31);
                    float f23 = this.arrowDownRightRadius;
                    float f24 = -this.m;
                    float f25 = this.arrowWidth / 2.0f;
                    path.rCubicTo(CommonSearchBar.STYLE_ALPHA_TRANSPARENT, f23, f24, (f25 - this.arrowTopRightRadius) + f23, f24, f25 + f23);
                } else {
                    path.moveTo(this.g - this.m, (this.arrowWidth / 2.0f) + iMax);
                }
                int i32 = this.arrowWidth + iMax;
                int ldr2 = this.j - getLDR();
                int i33 = this.arrowDownLeftRadius;
                if (i32 < ldr2 - i33) {
                    float f26 = this.arrowTopLeftRadius;
                    float f27 = this.m;
                    float f28 = this.arrowWidth / 2.0f;
                    path.rCubicTo(CommonSearchBar.STYLE_ALPHA_TRANSPARENT, f26, f27, f28, f27, f28 + i33);
                    path.lineTo(this.g, this.j - getLDR());
                }
                int i34 = this.g;
                path.quadTo(i34, this.j, getLDR() + i34, this.j);
                path.lineTo(this.i - getRDR(), this.j);
                float f29 = this.i;
                int i35 = this.j;
                path.quadTo(f29, i35, f29, i35 - getRDR());
                path.lineTo(this.i, getRTR() + this.h);
                int i36 = this.i;
                path.quadTo(i36, this.h, i36 - getRTR(), this.h);
                path.lineTo(getLTR() + this.g, this.h);
                if (iMax >= getLTR() + this.arrowDownRightRadius) {
                    float f31 = this.g;
                    int i37 = this.h;
                    path.quadTo(f31, i37, f31, getLTR() + i37);
                } else {
                    int i38 = this.g;
                    path.quadTo(i38, this.h, i38 - this.m, (this.arrowWidth / 2.0f) + iMax);
                }
            }
        } else if (i12 != 5) {
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "281171386")) {
                iSurgeon5.surgeon$dispatch("281171386", new Object[]{this});
            } else {
                float f32 = (this.g + this.i) / 2.0f;
                path.moveTo(f32 - (this.arrowWidth / 2.0f), this.h);
                path.lineTo(f32, this.h - this.m);
                path.lineTo((this.arrowWidth / 2.0f) + f32, this.h);
                path.lineTo(this.i - getRTR(), this.h);
                float f33 = this.i;
                int i39 = this.h;
                path.quadTo(f33, i39, f33, getRTR() + i39);
                path.lineTo(this.i, this.j - getRDR());
                int i41 = this.i;
                path.quadTo(i41, this.j, i41 - getRDR(), this.j);
                path.lineTo(getLDR() + this.g, this.j);
                float f34 = this.g;
                int i42 = this.j;
                path.quadTo(f34, i42, f34, i42 - getLDR());
                path.lineTo(this.g, getLTR() + this.h);
                int i43 = this.g;
                path.quadTo(i43, this.h, getLTR() + i43, this.h);
            }
        } else {
            ISurgeon iSurgeon6 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon6, "-1291376613")) {
                iSurgeon6.surgeon$dispatch("-1291376613", new Object[]{this, Integer.valueOf(iMax)});
            } else {
                int rtr2 = getRTR();
                int i44 = this.arrowDownLeftRadius;
                if (iMax >= rtr2 + i44) {
                    path.moveTo(this.i, iMax - i44);
                    float f35 = this.arrowDownLeftRadius;
                    float f36 = this.m;
                    float f37 = this.arrowWidth / 2.0f;
                    path.rCubicTo(CommonSearchBar.STYLE_ALPHA_TRANSPARENT, f35, f36, (f37 - this.arrowTopLeftRadius) + f35, f36, f37 + f35);
                } else {
                    path.moveTo(this.i + this.m, (this.arrowWidth / 2.0f) + iMax);
                }
                int i45 = this.arrowWidth + iMax;
                int rdr2 = this.j - getRDR();
                int i46 = this.arrowDownRightRadius;
                if (i45 < rdr2 - i46) {
                    float f38 = this.arrowTopRightRadius;
                    float f39 = -this.m;
                    float f40 = this.arrowWidth / 2.0f;
                    path.rCubicTo(CommonSearchBar.STYLE_ALPHA_TRANSPARENT, f38, f39, f40, f39, f40 + i46);
                    path.lineTo(this.i, this.j - getRDR());
                }
                int i47 = this.i;
                path.quadTo(i47, this.j, i47 - getRDR(), this.j);
                path.lineTo(getLDR() + this.g, this.j);
                float f41 = this.g;
                int i48 = this.j;
                path.quadTo(f41, i48, f41, i48 - getLDR());
                path.lineTo(this.g, getLTR() + this.h);
                int i49 = this.g;
                path.quadTo(i49, this.h, getLTR() + i49, this.h);
                path.lineTo(this.i - getRTR(), this.h);
                if (iMax >= getRTR() + this.arrowDownLeftRadius) {
                    float f42 = this.i;
                    int i51 = this.h;
                    path.quadTo(f42, i51, f42, getRTR() + i51);
                } else {
                    int i52 = this.i;
                    path.quadTo(i52, this.h, i52 + this.m, (this.arrowWidth / 2.0f) + iMax);
                }
            }
        }
        path.close();
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "926265055")) {
            iSurgeon.surgeon$dispatch("926265055", new Object[]{this});
            return;
        }
        int i = this.d + this.shadowRadius;
        ArrowPosition arrowPosition = this.c;
        int i2 = arrowPosition == null ? -1 : b.a[arrowPosition.ordinal()];
        if (i2 == 1) {
            setPadding(i, i, this.shadowX + i, this.m + i + this.shadowY);
            return;
        }
        if (i2 == 2) {
            setPadding(i, this.m + i, this.shadowX + i, this.shadowY + i);
            return;
        }
        if (i2 == 3) {
            setPadding(i, this.m + i, this.shadowX + i, this.shadowY + i);
            return;
        }
        if (i2 == 4) {
            setPadding(this.m + i, i, this.shadowX + i, this.shadowY + i);
        } else if (i2 != 5) {
            setPadding(i, this.m + i, this.shadowX + i, this.shadowY + i);
        } else {
            setPadding(i, i, this.m + i + this.shadowX, this.shadowY + i);
        }
    }

    public final int getArrowDownLeftRadius() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-47315729") ? ((Integer) iSurgeon.surgeon$dispatch("-47315729", new Object[]{this})).intValue() : this.arrowDownLeftRadius;
    }

    public final int getArrowDownRightRadius() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "673881914") ? ((Integer) iSurgeon.surgeon$dispatch("673881914", new Object[]{this})).intValue() : this.arrowDownRightRadius;
    }

    public final int getArrowOffset() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-706672361") ? ((Integer) iSurgeon.surgeon$dispatch("-706672361", new Object[]{this})).intValue() : this.arrowOffset;
    }

    public final int getArrowTopLeftRadius() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1993261928") ? ((Integer) iSurgeon.surgeon$dispatch("-1993261928", new Object[]{this})).intValue() : this.arrowTopLeftRadius;
    }

    public final int getArrowTopRightRadius() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "479091889") ? ((Integer) iSurgeon.surgeon$dispatch("479091889", new Object[]{this})).intValue() : this.arrowTopRightRadius;
    }

    public final int getArrowWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1762368384") ? ((Integer) iSurgeon.surgeon$dispatch("-1762368384", new Object[]{this})).intValue() : this.arrowWidth;
    }

    public final int getBubbleColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1412641532") ? ((Integer) iSurgeon.surgeon$dispatch("1412641532", new Object[]{this})).intValue() : this.bubbleColor;
    }

    public final int getBubbleRadius() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2101173601") ? ((Integer) iSurgeon.surgeon$dispatch("-2101173601", new Object[]{this})).intValue() : this.bubbleRadius;
    }

    public final int getLDR() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "455554905")) {
            return ((Integer) iSurgeon.surgeon$dispatch("455554905", new Object[]{this})).intValue();
        }
        int i = this.w;
        return i == -1 ? this.bubbleRadius : i;
    }

    public final int getLTR() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "470331241")) {
            return ((Integer) iSurgeon.surgeon$dispatch("470331241", new Object[]{this})).intValue();
        }
        int i = this.t;
        return i == -1 ? this.bubbleRadius : i;
    }

    @Nullable
    public final ArrowPosition getLook() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "747502226") ? (ArrowPosition) iSurgeon.surgeon$dispatch("747502226", new Object[]{this}) : this.c;
    }

    public final int getLookLength() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "68968536") ? ((Integer) iSurgeon.surgeon$dispatch("68968536", new Object[]{this})).intValue() : this.m;
    }

    @NotNull
    public final Paint getPaint() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-421190295") ? (Paint) iSurgeon.surgeon$dispatch("-421190295", new Object[]{this}) : this.paint;
    }

    @NotNull
    public final Path getPath() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "358899661") ? (Path) iSurgeon.surgeon$dispatch("358899661", new Object[]{this}) : this.path;
    }

    public final int getRDR() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "627329811")) {
            return ((Integer) iSurgeon.surgeon$dispatch("627329811", new Object[]{this})).intValue();
        }
        int i = this.v;
        return i == -1 ? this.bubbleRadius : i;
    }

    public final int getRTR() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "642106147")) {
            return ((Integer) iSurgeon.surgeon$dispatch("642106147", new Object[]{this})).intValue();
        }
        int i = this.u;
        return i == -1 ? this.bubbleRadius : i;
    }

    public final int getShadowColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1559616624") ? ((Integer) iSurgeon.surgeon$dispatch("-1559616624", new Object[]{this})).intValue() : this.shadowColor;
    }

    public final int getShadowRadius() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "248104075") ? ((Integer) iSurgeon.surgeon$dispatch("248104075", new Object[]{this})).intValue() : this.shadowRadius;
    }

    public final int getShadowX() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1182323749") ? ((Integer) iSurgeon.surgeon$dispatch("-1182323749", new Object[]{this})).intValue() : this.shadowX;
    }

    public final int getShadowY() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1182293958") ? ((Integer) iSurgeon.surgeon$dispatch("-1182293958", new Object[]{this})).intValue() : this.shadowY;
    }

    @Override // android.view.View
    public void invalidate() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-643003633")) {
            iSurgeon.surgeon$dispatch("-643003633", new Object[]{this});
        } else {
            a();
            super.invalidate();
        }
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "132216126")) {
            iSurgeon.surgeon$dispatch("132216126", new Object[]{this, canvas});
            return;
        }
        i.f(canvas, "canvas");
        super.onDraw(canvas);
        Path path = this.path;
        canvas.drawPath(path, this.paint);
        Bitmap bitmap = this.D;
        if (bitmap != null) {
            RectF rectF = this.E;
            path.computeBounds(rectF, true);
            int iSaveLayer = canvas.saveLayer(rectF, null, 31);
            canvas.drawPath(path, this.H);
            float fWidth = rectF.width() / rectF.height();
            float width = (bitmap.getWidth() * 1.0f) / bitmap.getHeight();
            Rect rect = this.F;
            if (fWidth > width) {
                int height = (int) ((bitmap.getHeight() - (bitmap.getWidth() / fWidth)) / 2);
                rect.set(0, height, bitmap.getWidth(), ((int) (bitmap.getWidth() / fWidth)) + height);
            } else {
                int width2 = (int) ((bitmap.getWidth() - (bitmap.getHeight() * fWidth)) / 2);
                rect.set(width2, 0, ((int) (bitmap.getHeight() * fWidth)) + width2, bitmap.getHeight());
            }
            canvas.drawBitmap(bitmap, rect, rectF, this.G);
            canvas.restoreToCount(iSaveLayer);
        }
        if (this.J != 0) {
            canvas.drawPath(path, this.K);
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(@NotNull Parcelable state) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1456671542")) {
            iSurgeon.surgeon$dispatch("1456671542", new Object[]{this, state});
            return;
        }
        i.f(state, "state");
        if (!(state instanceof Bundle)) {
            super.onRestoreInstanceState(state);
            return;
        }
        Bundle bundle = (Bundle) state;
        this.arrowOffset = bundle.getInt("mLookPosition");
        this.arrowWidth = bundle.getInt("mLookWidth");
        this.m = bundle.getInt("mLookLength");
        this.shadowColor = bundle.getInt("mShadowColor");
        this.shadowRadius = bundle.getInt("mShadowRadius");
        this.shadowX = bundle.getInt("mShadowX");
        this.shadowY = bundle.getInt("mShadowY");
        this.bubbleRadius = bundle.getInt("mBubbleRadius");
        this.t = bundle.getInt("mLTR");
        this.u = bundle.getInt("mRTR");
        this.v = bundle.getInt("mRDR");
        this.w = bundle.getInt("mLDR");
        this.d = bundle.getInt("mBubblePadding");
        this.arrowTopLeftRadius = bundle.getInt("mArrowTopLeftRadius");
        this.arrowTopRightRadius = bundle.getInt("mArrowTopRightRadius");
        this.arrowDownLeftRadius = bundle.getInt("mArrowDownLeftRadius");
        this.arrowDownRightRadius = bundle.getInt("mArrowDownRightRadius");
        this.e = bundle.getInt("mWidth");
        this.f = bundle.getInt("mHeight");
        this.g = bundle.getInt("mLeft");
        this.h = bundle.getInt("mTop");
        this.i = bundle.getInt("mRight");
        this.j = bundle.getInt("mBottom");
        int i = bundle.getInt("mBubbleBgRes");
        this.C = i;
        if (i != -1) {
            this.D = BitmapFactory.decodeResource(getResources(), this.C);
        }
        this.J = bundle.getInt("mBubbleBorderSize");
        this.I = bundle.getInt("mBubbleBorderColor");
        super.onRestoreInstanceState(bundle.getParcelable("instanceState"));
    }

    @Override // android.view.View
    @NotNull
    public Parcelable onSaveInstanceState() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1574372093")) {
            return (Parcelable) iSurgeon.surgeon$dispatch("-1574372093", new Object[]{this});
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putInt("mLookPosition", this.arrowOffset);
        bundle.putInt("mLookWidth", this.arrowWidth);
        bundle.putInt("mLookLength", this.m);
        bundle.putInt("mShadowColor", this.shadowColor);
        bundle.putInt("mShadowRadius", this.shadowRadius);
        bundle.putInt("mShadowX", this.shadowX);
        bundle.putInt("mShadowY", this.shadowY);
        bundle.putInt("mBubbleRadius", this.bubbleRadius);
        bundle.putInt("mLTR", this.t);
        bundle.putInt("mRTR", this.u);
        bundle.putInt("mRDR", this.v);
        bundle.putInt("mLDR", this.w);
        bundle.putInt("mBubblePadding", this.d);
        bundle.putInt("mArrowTopLeftRadius", this.arrowTopLeftRadius);
        bundle.putInt("mArrowTopRightRadius", this.arrowTopRightRadius);
        bundle.putInt("mArrowDownLeftRadius", this.arrowDownLeftRadius);
        bundle.putInt("mArrowDownRightRadius", this.arrowDownRightRadius);
        bundle.putInt("mWidth", this.e);
        bundle.putInt("mHeight", this.f);
        bundle.putInt("mLeft", this.g);
        bundle.putInt("mTop", this.h);
        bundle.putInt("mRight", this.i);
        bundle.putInt("mBottom", this.j);
        bundle.putInt("mBubbleBgRes", this.C);
        bundle.putInt("mBubbleBorderColor", this.I);
        bundle.putInt("mBubbleBorderSize", this.J);
        return bundle;
    }

    @Override // android.view.View
    public void onSizeChanged(int w, int h, int oldw, int oldh) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-351289652")) {
            iSurgeon.surgeon$dispatch("-351289652", new Object[]{this, Integer.valueOf(w), Integer.valueOf(h), Integer.valueOf(oldw), Integer.valueOf(oldh)});
            return;
        }
        super.onSizeChanged(w, h, oldw, oldh);
        this.e = w;
        this.f = h;
        a();
    }

    @Override // android.view.View
    public boolean onTouchEvent(@NotNull MotionEvent event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-721907991")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-721907991", new Object[]{this, event})).booleanValue();
        }
        i.f(event, "event");
        if (event.getAction() == 0) {
            RectF rectF = new RectF();
            Path path = this.path;
            path.computeBounds(rectF, true);
            Region region = this.B;
            region.setPath(path, new Region((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom));
            region.contains((int) event.getX(), (int) event.getY());
        }
        return super.onTouchEvent(event);
    }

    @Override // android.view.View
    public void postInvalidate() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1589363663")) {
            iSurgeon.surgeon$dispatch("1589363663", new Object[]{this});
        } else {
            a();
            super.postInvalidate();
        }
    }

    public final void setArrowDownLeftRadius(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1094520069")) {
            iSurgeon.surgeon$dispatch("-1094520069", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.arrowDownLeftRadius = i;
        }
    }

    public final void setArrowDownRightRadius(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1930000984")) {
            iSurgeon.surgeon$dispatch("-1930000984", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.arrowDownRightRadius = i;
        }
    }

    public final void setArrowOffset(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "488056787")) {
            iSurgeon.surgeon$dispatch("488056787", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.arrowOffset = i;
        }
    }

    public final void setArrowTopLeftRadius(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-818256118")) {
            iSurgeon.surgeon$dispatch("-818256118", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.arrowTopLeftRadius = i;
        }
    }

    public final void setArrowTopRightRadius(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1955753095")) {
            iSurgeon.surgeon$dispatch("-1955753095", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.arrowTopRightRadius = i;
        }
    }

    public final void setArrowWidth(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "261031970")) {
            iSurgeon.surgeon$dispatch("261031970", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.arrowWidth = i;
        }
    }

    public final void setBubbleBorderColor(int bubbleBorderColor) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1369291262")) {
            iSurgeon.surgeon$dispatch("-1369291262", new Object[]{this, Integer.valueOf(bubbleBorderColor)});
        } else {
            this.I = bubbleBorderColor;
            invalidate();
        }
    }

    public final void setBubbleBorderSize(int bubbleBorderSize) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2123071902")) {
            iSurgeon.surgeon$dispatch("2123071902", new Object[]{this, Integer.valueOf(bubbleBorderSize)});
        } else {
            this.J = bubbleBorderSize;
            invalidate();
        }
    }

    public final void setBubbleColor(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1762278030")) {
            iSurgeon.surgeon$dispatch("1762278030", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.bubbleColor = i;
        }
    }

    public final void setBubbleImageBg(@Nullable Bitmap bitmap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1135738774")) {
            iSurgeon.surgeon$dispatch("1135738774", new Object[]{this, bitmap});
        } else {
            this.D = bitmap;
            invalidate();
        }
    }

    public final void setBubbleImageBgRes(int res) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2004547409")) {
            iSurgeon.surgeon$dispatch("2004547409", new Object[]{this, Integer.valueOf(res)});
        } else {
            this.D = BitmapFactory.decodeResource(getResources(), res);
            invalidate();
        }
    }

    public final void setBubblePadding(int bubblePadding) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "120558844")) {
            iSurgeon.surgeon$dispatch("120558844", new Object[]{this, Integer.valueOf(bubblePadding)});
            return;
        }
        this.d = bubblePadding;
        b();
        invalidate();
    }

    public final void setBubbleRadius(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2039397091")) {
            iSurgeon.surgeon$dispatch("2039397091", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.bubbleRadius = i;
        }
    }

    public final void setLDR(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1120832047")) {
            iSurgeon.surgeon$dispatch("-1120832047", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.w = i;
            invalidate();
        }
    }

    public final void setLTR(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-662765631")) {
            iSurgeon.surgeon$dispatch("-662765631", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.t = i;
            invalidate();
        }
    }

    public final void setLook(@Nullable ArrowPosition arrowPosition) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-836427098")) {
            iSurgeon.surgeon$dispatch("-836427098", new Object[]{this, arrowPosition});
            return;
        }
        this.c = arrowPosition;
        b();
        invalidate();
    }

    public final void setLookLength(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1197901642")) {
            iSurgeon.surgeon$dispatch("1197901642", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        this.m = i;
        b();
        invalidate();
    }

    public final void setOnClickEdgeListener(@Nullable a l) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "403172241")) {
            iSurgeon.surgeon$dispatch("403172241", new Object[]{this, l});
        }
    }

    public final void setRDR(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-90777257")) {
            iSurgeon.surgeon$dispatch("-90777257", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.v = i;
            invalidate();
        }
    }

    public final void setRTR(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "367289159")) {
            iSurgeon.surgeon$dispatch("367289159", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.u = i;
            invalidate();
        }
    }

    public final void setShadowColor(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-183411590")) {
            iSurgeon.surgeon$dispatch("-183411590", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.shadowColor = i;
        }
    }

    public final void setShadowRadius(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1852561015")) {
            iSurgeon.surgeon$dispatch("1852561015", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.shadowRadius = i;
        }
    }

    public final void setShadowX(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "230963087")) {
            iSurgeon.surgeon$dispatch("230963087", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.shadowX = i;
        }
    }

    public final void setShadowY(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "231886608")) {
            iSurgeon.surgeon$dispatch("231886608", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.shadowY = i;
        }
    }

    public /* synthetic */ BubbleLayout(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BubbleLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        i.f(context, "context");
        this.B = new Region();
        this.C = -1;
        this.E = new RectF();
        this.F = new Rect();
        Paint paint = new Paint(5);
        this.G = paint;
        this.H = new Paint(5);
        this.I = AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR;
        this.K = new Paint(5);
        setWillNotDraw(false);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.B1);
        i.e(typedArrayObtainStyledAttributes, "context.obtainStyledAttr….HarnessCartBubbleLayout)");
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-696532508")) {
            iSurgeon.surgeon$dispatch("-696532508", new Object[]{this, typedArrayObtainStyledAttributes});
        } else {
            this.c = ArrowPosition.INSTANCE.a(typedArrayObtainStyledAttributes.getInt(14, ArrowPosition.BOTTOM.getValue()));
            this.arrowOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(16, 0);
            this.arrowWidth = typedArrayObtainStyledAttributes.getDimensionPixelOffset(17, com.aliexpress.service.utils.a.a(getContext(), 10.0f));
            this.m = typedArrayObtainStyledAttributes.getDimensionPixelOffset(15, com.aliexpress.service.utils.a.a(getContext(), 12.0f));
            this.shadowRadius = typedArrayObtainStyledAttributes.getDimensionPixelOffset(19, com.aliexpress.service.utils.a.a(getContext(), 3.3f));
            this.shadowX = typedArrayObtainStyledAttributes.getDimensionPixelOffset(20, com.aliexpress.service.utils.a.a(getContext(), 1.0f));
            this.shadowY = typedArrayObtainStyledAttributes.getDimensionPixelOffset(21, com.aliexpress.service.utils.a.a(getContext(), 1.0f));
            this.bubbleRadius = typedArrayObtainStyledAttributes.getDimensionPixelOffset(11, com.aliexpress.service.utils.a.a(getContext(), 8.0f));
            this.t = typedArrayObtainStyledAttributes.getDimensionPixelOffset(9, -1);
            this.u = typedArrayObtainStyledAttributes.getDimensionPixelOffset(13, -1);
            this.v = typedArrayObtainStyledAttributes.getDimensionPixelOffset(12, -1);
            this.w = typedArrayObtainStyledAttributes.getDimensionPixelOffset(8, -1);
            this.arrowTopLeftRadius = typedArrayObtainStyledAttributes.getDimensionPixelOffset(2, com.aliexpress.service.utils.a.a(getContext(), 3.0f));
            this.arrowTopRightRadius = typedArrayObtainStyledAttributes.getDimensionPixelOffset(3, com.aliexpress.service.utils.a.a(getContext(), 3.0f));
            this.arrowDownLeftRadius = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, com.aliexpress.service.utils.a.a(getContext(), 6.0f));
            this.arrowDownRightRadius = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, com.aliexpress.service.utils.a.a(getContext(), 6.0f));
            this.d = typedArrayObtainStyledAttributes.getDimensionPixelOffset(10, com.aliexpress.service.utils.a.a(getContext(), 8.0f));
            this.shadowColor = typedArrayObtainStyledAttributes.getColor(18, -7829368);
            this.bubbleColor = typedArrayObtainStyledAttributes.getColor(7, -1);
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(4, -1);
            this.C = resourceId;
            if (resourceId != -1) {
                this.D = BitmapFactory.decodeResource(getResources(), this.C);
            }
            this.I = typedArrayObtainStyledAttributes.getColor(5, AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR);
            this.J = typedArrayObtainStyledAttributes.getDimensionPixelOffset(6, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
        Paint paint2 = new Paint(5);
        this.paint = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.path = new Path();
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        b();
        setLayerType(1, null);
    }
}
