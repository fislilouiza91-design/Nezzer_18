package com.lazada.msg.ui.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.lazada.msg.ui.component.messageflow.message.ahe.widget.MoreLayout;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class FadingEdgeHelper {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public int a;
    public Paint d;
    public Matrix e;
    public LinearGradient f;
    public int[] i;
    public float[] j;
    public int k;
    public int l;
    public int m;
    public int n;
    public final MoreLayout q;
    public int b = 0;
    public boolean c = false;
    public int g = 255;
    public int h = 0;
    public boolean o = false;
    public boolean p = false;

    @Retention(RetentionPolicy.SOURCE)
    public @interface GravityFlag {
    }

    public interface a {
        int getBottom();

        float getBottomFadingEdgeStrength();

        int getBottomPaddingOffset();

        int getLayoutDirection();

        int getLeft();

        float getLeftFadingEdgeStrength();

        int getLeftPaddingOffset();

        int getPaddingBottom();

        int getPaddingLeft();

        int getPaddingRight();

        int getPaddingTop();

        int getRight();

        float getRightFadingEdgeStrength();

        int getRightPaddingOffset();

        int getScrollX();

        int getScrollY();

        int getTop();

        float getTopFadingEdgeStrength();

        int getTopPaddingOffset();

        void invalidate();

        boolean isPaddingOffsetRequired();

        boolean onSuperDraw(@NonNull Canvas canvas, @Nullable View view, long j);
    }

    public FadingEdgeHelper(MoreLayout moreLayout) {
        this.q = moreLayout;
    }

    public final void A(@IntRange(from = RemoteMessageConst.DEFAULT_SEND_TIME, to = 255) int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1782078572")) {
            iSurgeon.surgeon$dispatch("1782078572", new Object[]{this, Integer.valueOf(i)});
        } else {
            o(i, this.h);
        }
    }

    public final void B(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-302901667")) {
            iSurgeon.surgeon$dispatch("-302901667", new Object[]{this, Boolean.valueOf(z)});
        } else if (z) {
            q(this.b | 7);
        } else {
            q(this.b & 112);
        }
    }

    public final void C(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-774394869")) {
            iSurgeon.surgeon$dispatch("-774394869", new Object[]{this, Boolean.valueOf(z)});
        } else if (z) {
            q(this.b | 112);
        } else {
            q(this.b & 8388615);
        }
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1542657861")) {
            iSurgeon.surgeon$dispatch("-1542657861", new Object[]{this});
            return;
        }
        if (this.o && this.p) {
            this.p = false;
            if (k()) {
                this.f = new LinearGradient(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 1.0f, this.i, this.j, Shader.TileMode.CLAMP);
            } else {
                this.f = new LinearGradient(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 1.0f, this.g << 24, this.h << 24, Shader.TileMode.CLAMP);
            }
            this.d.setShader(this.f);
        }
    }

    public final boolean b(@NonNull Canvas canvas, @Nullable View view, long j) {
        boolean z;
        boolean z2;
        boolean z3;
        float f;
        boolean z4;
        float f2;
        boolean z5;
        float f3;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        Canvas canvas2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1134885987")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1134885987", new Object[]{this, canvas, view, Long.valueOf(j)})).booleanValue();
        }
        MoreLayout moreLayout = this.q;
        int layoutDirection = moreLayout.getLayoutDirection();
        int i8 = this.b;
        boolean z6 = (i8 & 48) == 48;
        boolean z7 = (i8 & 80) == 80;
        if (layoutDirection == 1) {
            z = (i8 & 8388611) == 8388611;
            z2 = (i8 & 8388613) == 8388613;
        } else {
            boolean z8 = (i8 & 8388611) == 8388611;
            z = (i8 & 8388613) == 8388613;
            z2 = z8;
        }
        int i9 = this.a;
        if (i9 == 0 || !(z6 || z7 || z2 || z)) {
            return moreLayout.onSuperDraw(canvas, view, j);
        }
        float f4 = i9;
        float fMax = BitmapDescriptorFactory.HUE_RED;
        if (z6) {
            float fMax2 = this.c ? 1.0f : Math.max(BitmapDescriptorFactory.HUE_RED, Math.min(1.0f, moreLayout.getTopFadingEdgeStrength()));
            z3 = fMax2 * f4 > 1.0f;
            f = fMax2;
        } else {
            z3 = z6;
            f = BitmapDescriptorFactory.HUE_RED;
        }
        if (z7) {
            float fMax3 = this.c ? 1.0f : Math.max(BitmapDescriptorFactory.HUE_RED, Math.min(1.0f, moreLayout.getBottomFadingEdgeStrength()));
            f2 = fMax3;
            z4 = fMax3 * f4 > 1.0f;
        } else {
            z4 = z7;
            f2 = BitmapDescriptorFactory.HUE_RED;
        }
        if (z2) {
            float fMax4 = this.c ? 1.0f : Math.max(BitmapDescriptorFactory.HUE_RED, Math.min(1.0f, moreLayout.getLeftFadingEdgeStrength()));
            z5 = fMax4 * f4 > 1.0f;
            f3 = fMax4;
        } else {
            z5 = z2;
            f3 = BitmapDescriptorFactory.HUE_RED;
        }
        if (z) {
            fMax = this.c ? 1.0f : Math.max(BitmapDescriptorFactory.HUE_RED, Math.min(1.0f, moreLayout.getRightFadingEdgeStrength()));
            z = fMax * f4 > 1.0f;
        }
        if (!z3 && !z4 && !z5 && !z) {
            return moreLayout.onSuperDraw(canvas, view, j);
        }
        int paddingLeft = moreLayout.getPaddingLeft();
        int paddingTop = moreLayout.getPaddingTop();
        int paddingRight = moreLayout.getPaddingRight();
        int paddingBottom = moreLayout.getPaddingBottom();
        int scrollX = moreLayout.getScrollX();
        int scrollY = moreLayout.getScrollY();
        int left = moreLayout.getLeft();
        int top = moreLayout.getTop();
        int right = moreLayout.getRight() - left;
        int bottom = moreLayout.getBottom() - top;
        boolean zIsPaddingOffsetRequired = moreLayout.isPaddingOffsetRequired();
        if (zIsPaddingOffsetRequired) {
            paddingLeft = moreLayout.getLeftPaddingOffset() + paddingLeft;
            paddingTop = moreLayout.getTopPaddingOffset() + paddingTop;
        }
        if (z3) {
            paddingTop += this.l;
        }
        if (z4) {
            paddingBottom += this.n;
        }
        if (layoutDirection == 1) {
            if (z5) {
                paddingLeft += this.m;
            }
            if (z) {
                i = this.k;
                paddingRight += i;
            }
        } else {
            if (z5) {
                paddingLeft += this.k;
            }
            if (z) {
                i = this.m;
                paddingRight += i;
            }
        }
        int i10 = scrollX + paddingLeft;
        int rightPaddingOffset = ((i10 + right) - paddingRight) - paddingLeft;
        int i11 = scrollY + paddingTop;
        int bottomPaddingOffset = ((i11 + bottom) - paddingBottom) - paddingTop;
        if (zIsPaddingOffsetRequired) {
            rightPaddingOffset += moreLayout.getRightPaddingOffset();
            bottomPaddingOffset = moreLayout.getBottomPaddingOffset() + bottomPaddingOffset;
        }
        int i12 = (int) f4;
        if (z3 && z4) {
            i2 = i11;
            if (i11 + i12 > bottomPaddingOffset - i12) {
                i12 = (bottomPaddingOffset - i2) / 2;
            }
        } else {
            i2 = i11;
        }
        if (z5 && z && i10 + i12 > rightPaddingOffset - i12) {
            i12 = (rightPaddingOffset - i10) / 2;
        }
        int i13 = i12;
        int i14 = rightPaddingOffset;
        float f5 = f3;
        int i15 = bottomPaddingOffset;
        int i16 = i2;
        int iSaveLayer = canvas.saveLayer(scrollX, scrollY, scrollX + right, scrollY + bottom, null);
        boolean zOnSuperDraw = moreLayout.onSuperDraw(canvas, view, j);
        if (z3) {
            this.e.setScale(1.0f, f4 * f);
            float f6 = i10;
            i4 = i16;
            float f7 = i4;
            this.e.postTranslate(f6, f7);
            this.f.setLocalMatrix(this.e);
            this.d.setShader(this.f);
            i5 = i14;
            i3 = iSaveLayer;
            canvas.drawRect(f6, f7, i5, i4 + i13, this.d);
        } else {
            i3 = iSaveLayer;
            i4 = i16;
            i5 = i14;
        }
        if (z4) {
            this.e.setScale(1.0f, f4 * f2);
            this.e.postRotate(180.0f);
            float f8 = i10;
            float f9 = i15;
            this.e.postTranslate(f8, f9);
            this.f.setLocalMatrix(this.e);
            this.d.setShader(this.f);
            i6 = i15;
            canvas.drawRect(f8, i15 - i13, i5, f9, this.d);
        } else {
            i6 = i15;
        }
        if (z5) {
            this.e.setScale(1.0f, f4 * f5);
            this.e.postRotate(-90.0f);
            float f10 = i10;
            float f11 = i4;
            this.e.postTranslate(f10, f11);
            this.f.setLocalMatrix(this.e);
            this.d.setShader(this.f);
            float f12 = i10 + i13;
            i7 = i6;
            canvas.drawRect(f10, f11, f12, i7, this.d);
        } else {
            i7 = i6;
        }
        if (z) {
            this.e.setScale(1.0f, f4 * fMax);
            this.e.postRotate(90.0f);
            float f13 = i5;
            float f14 = i4;
            this.e.postTranslate(f13, f14);
            this.f.setLocalMatrix(this.e);
            this.d.setShader(this.f);
            canvas2 = canvas;
            canvas2.drawRect(i5 - i13, f14, f13, i7, this.d);
        } else {
            canvas2 = canvas;
        }
        canvas2.restoreToCount(i3);
        return zOnSuperDraw;
    }

    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1950699038") ? ((Integer) iSurgeon.surgeon$dispatch("-1950699038", new Object[]{this})).intValue() : this.n;
    }

    public final int d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "447222344") ? ((Integer) iSurgeon.surgeon$dispatch("447222344", new Object[]{this})).intValue() : this.m;
    }

    public final int e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-71804255") ? ((Integer) iSurgeon.surgeon$dispatch("-71804255", new Object[]{this})).intValue() : this.k;
    }

    public final int f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "877940622") ? ((Integer) iSurgeon.surgeon$dispatch("877940622", new Object[]{this})).intValue() : this.l;
    }

    public final int g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1212219093")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1212219093", new Object[]{this})).intValue();
        }
        if (j()) {
            return this.a;
        }
        return 0;
    }

    public final int h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1274355033")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1274355033", new Object[]{this})).intValue();
        }
        if (l()) {
            return this.a;
        }
        return 0;
    }

    public final void i() {
        boolean zBooleanValue = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1955037104")) {
            iSurgeon.surgeon$dispatch("-1955037104", new Object[]{this});
            return;
        }
        if (this.o) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "679246839")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("679246839", new Object[]{this})).booleanValue();
        } else {
            int i = this.b;
            if ((8388615 & i) != 0 || (i & 112) != 0) {
                zBooleanValue = true;
            }
        }
        if (!zBooleanValue || this.a <= 0) {
            return;
        }
        this.o = true;
        this.p = true;
        this.d = new Paint();
        this.e = new Matrix();
        this.p = true;
        a();
        this.d.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public final boolean j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1309748555")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1309748555", new Object[]{this})).booleanValue();
        }
        return (Gravity.getAbsoluteGravity(this.b, this.q.getLayoutDirection()) & 7) != 0;
    }

    public final boolean k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-921806643")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-921806643", new Object[]{this})).booleanValue();
        }
        return (this.i == null || this.j == null) ? false : true;
    }

    public final boolean l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-948445753")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-948445753", new Object[]{this})).booleanValue();
        }
        return (this.b & 112) != 0;
    }

    public final void m(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        int i2 = 4;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1787085029")) {
            iSurgeon.surgeon$dispatch("-1787085029", new Object[]{this, context, attributeSet, Integer.valueOf(i), 0});
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.H0, i, 0);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        int i3 = 0;
        int dimensionPixelSize = -1;
        int dimensionPixelSize2 = -1;
        int dimensionPixelSize3 = -1;
        int dimensionPixelSize4 = -1;
        int dimensionPixelSize5 = -1;
        int dimensionPixelSize6 = -1;
        int dimensionPixelSize7 = -1;
        while (i3 < indexCount) {
            int index = typedArrayObtainStyledAttributes.getIndex(i3);
            if (index == i2) {
                dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, -1);
            } else if (index == 7) {
                dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, -1);
            } else if (index == 10) {
                dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, -1);
            } else if (index == 9) {
                dimensionPixelSize4 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, -1);
            } else if (index == 5) {
                dimensionPixelSize5 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, -1);
            } else if (index == 8) {
                dimensionPixelSize6 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, -1);
            } else if (index == 6) {
                dimensionPixelSize7 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, -1);
            } else if (index == 2) {
                this.b = typedArrayObtainStyledAttributes.getInt(index, 0);
            } else if (index == 11) {
                this.g = (int) (typedArrayObtainStyledAttributes.getFraction(index, 1, 1, 1.0f) * 255.0f);
            } else if (index == 3) {
                this.h = (int) (typedArrayObtainStyledAttributes.getFraction(index, 1, 1, BitmapDescriptorFactory.HUE_RED) * 255.0f);
            } else if (index == 0) {
                this.a = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
            } else if (index == 1) {
                this.c = typedArrayObtainStyledAttributes.getBoolean(index, false);
            }
            i3++;
            i2 = 4;
        }
        i();
        typedArrayObtainStyledAttributes.recycle();
        if (dimensionPixelSize < 0) {
            if (dimensionPixelSize2 >= 0) {
                dimensionPixelSize = dimensionPixelSize2;
            } else {
                dimensionPixelSize = dimensionPixelSize6;
                dimensionPixelSize2 = dimensionPixelSize7;
            }
            if (dimensionPixelSize3 < 0) {
                dimensionPixelSize3 = dimensionPixelSize4;
            }
            this.k = dimensionPixelSize;
            this.l = dimensionPixelSize3;
            this.m = dimensionPixelSize2;
            this.n = dimensionPixelSize5;
        }
        dimensionPixelSize2 = dimensionPixelSize;
        dimensionPixelSize3 = dimensionPixelSize2;
        dimensionPixelSize5 = dimensionPixelSize3;
        this.k = dimensionPixelSize;
        this.l = dimensionPixelSize3;
        this.m = dimensionPixelSize2;
        this.n = dimensionPixelSize5;
    }

    public final void n(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-335938768")) {
            iSurgeon.surgeon$dispatch("-335938768", new Object[]{this, Boolean.valueOf(z)});
        } else if (this.c != z) {
            this.c = z;
            this.q.invalidate();
        }
    }

    public final void o(@IntRange(from = RemoteMessageConst.DEFAULT_SEND_TIME, to = 255) int i, @IntRange(from = RemoteMessageConst.DEFAULT_SEND_TIME, to = 255) int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "37676825")) {
            iSurgeon.surgeon$dispatch("37676825", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        if (this.g == i && this.h == i2 && !k()) {
            return;
        }
        if (i < 0 || i > 255 || i2 < 0 || i2 > 255) {
            throw new IllegalArgumentException("alpha must be between 0 and 255.");
        }
        this.i = null;
        this.j = null;
        this.g = i;
        this.h = i2;
        this.p = true;
        a();
        this.q.invalidate();
    }

    public final void p(@IntRange(from = RemoteMessageConst.DEFAULT_SEND_TIME, to = 255) int[] iArr, @FloatRange(from = 0.0d, to = 1.0d) float[] fArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "332862839")) {
            iSurgeon.surgeon$dispatch("332862839", new Object[]{this, iArr, fArr});
            return;
        }
        int length = iArr == null ? 0 : iArr.length;
        if (length != (fArr == null ? 0 : fArr.length)) {
            throw new IllegalArgumentException("alphas position length must equals.");
        }
        if (length == 0) {
            this.i = null;
            this.j = null;
        } else {
            this.i = new int[length];
            for (int i = 0; i < length; i++) {
                int i2 = iArr[i];
                if (i2 < 0 || i2 > 255) {
                    throw new IllegalArgumentException("alpha must be between 0 and 255.");
                }
                this.i[i] = i2 << 24;
            }
            this.j = fArr;
        }
        this.p = true;
        a();
        this.q.invalidate();
    }

    public final void q(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "133053853")) {
            iSurgeon.surgeon$dispatch("133053853", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        int i2 = i & 119;
        if (this.b != i2) {
            this.b = i2;
            if (i2 != 0) {
                i();
            }
            this.q.invalidate();
        }
    }

    public final void r(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2099296723")) {
            iSurgeon.surgeon$dispatch("2099296723", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        this.a = i;
        if (i > 0) {
            i();
        }
        this.q.invalidate();
    }

    public final void s(@IntRange(from = RemoteMessageConst.DEFAULT_SEND_TIME, to = 255) int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "980988051")) {
            iSurgeon.surgeon$dispatch("980988051", new Object[]{this, Integer.valueOf(i)});
        } else {
            o(this.g, i);
        }
    }

    public final void t(int i, int i2, int i3, int i4) {
        boolean z = true;
        boolean z2 = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1980258982")) {
            iSurgeon.surgeon$dispatch("1980258982", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)});
            return;
        }
        if (this.k != i) {
            this.k = i;
            z2 = true;
        }
        if (this.l != i2) {
            this.l = i2;
            z2 = true;
        }
        if (this.m != i3) {
            this.m = i3;
            z2 = true;
        }
        if (this.n != i4) {
            this.n = i4;
        } else {
            z = z2;
        }
        if (z) {
            this.q.invalidate();
        }
    }

    public final void u(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "30139496")) {
            iSurgeon.surgeon$dispatch("30139496", new Object[]{this, Integer.valueOf(i)});
        } else {
            t(this.k, this.l, this.m, i);
        }
    }

    public final void v(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1263674790")) {
            iSurgeon.surgeon$dispatch("-1263674790", new Object[]{this, Integer.valueOf(i)});
        } else {
            t(this.k, this.l, i, this.n);
        }
    }

    public final void w(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-541666719")) {
            iSurgeon.surgeon$dispatch("-541666719", new Object[]{this, Integer.valueOf(i)});
        } else {
            t(i, this.l, i, this.n);
        }
    }

    public final void x(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1382610399")) {
            iSurgeon.surgeon$dispatch("-1382610399", new Object[]{this, Integer.valueOf(i)});
        } else {
            t(i, this.l, this.m, this.n);
        }
    }

    public final void y(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-796310060")) {
            iSurgeon.surgeon$dispatch("-796310060", new Object[]{this, Integer.valueOf(i)});
        } else {
            t(this.k, i, this.m, this.n);
        }
    }

    public final void z(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2119242637")) {
            iSurgeon.surgeon$dispatch("-2119242637", new Object[]{this, Integer.valueOf(i)});
        } else {
            t(this.k, i, this.m, i);
        }
    }
}
