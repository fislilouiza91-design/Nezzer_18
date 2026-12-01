package z4;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.room.j;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u5.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b extends Canvas {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f17379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f17380b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f17381c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f17382d;

    public final int a(Paint paint, float f10, float f11) {
        boolean zBooleanValue = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "380017776")) {
            return ((Integer) iSurgeon.surgeon$dispatch("380017776", new Object[]{this, paint, Float.valueOf(f10), Float.valueOf(f11)})).intValue();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        float fFloatValue = InstrumentAPI.support(iSurgeon2, "1781579971") ? ((Float) iSurgeon2.surgeon$dispatch("1781579971", new Object[]{this, Float.valueOf(f10), Float.valueOf(f11)})).floatValue() : Math.abs(f10) * Math.abs(f11);
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1603713017")) {
            zBooleanValue = ((Boolean) iSurgeon3.surgeon$dispatch("1603713017", new Object[]{this, Float.valueOf(fFloatValue)})).booleanValue();
        } else if (fFloatValue <= 40000.0f) {
            zBooleanValue = false;
        }
        if (!zBooleanValue) {
            return b(paint.getColor());
        }
        if (!f.f16403a.d()) {
            return -16777216;
        }
        StringBuilder sb2 = new StringBuilder("AHE_Snapshot_: ");
        sb2.append("AHESnapshotCanvas: Large block (" + Math.abs(f10) + 'x' + Math.abs(f11) + ") black color preserved");
        System.out.println((Object) sb2.toString());
        return -16777216;
    }

    public final int b(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1508564900") ? ((Integer) iSurgeon.surgeon$dispatch("1508564900", new Object[]{this, Integer.valueOf(i10)})).intValue() : a.f17375a.c(i10);
    }

    public final void c(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1266080015")) {
            iSurgeon.surgeon$dispatch("1266080015", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.f17379a = z10;
        }
    }

    @Override // android.graphics.Canvas
    public final void concat(@Nullable Matrix matrix) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1788699063")) {
            iSurgeon.surgeon$dispatch("-1788699063", new Object[]{this, matrix});
            return;
        }
        if (f.f16403a.d()) {
            StringBuilder sb2 = new StringBuilder("AHE_Snapshot_: ");
            StringBuilder sb3 = new StringBuilder("AHESnapshotCanvas ignored concat ");
            sb3.append(matrix);
            sb3.append(" :");
            ISurgeon iSurgeon2 = $surgeonFlag;
            System.out.println((Object) a8.a.b(sb3, InstrumentAPI.support(iSurgeon2, "1914300149") ? ((Boolean) iSurgeon2.surgeon$dispatch("1914300149", new Object[]{this})).booleanValue() : this.f17379a, sb2));
        }
        if (this.f17379a) {
            return;
        }
        super.concat(matrix);
    }

    public final boolean d(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-202299586") ? ((Boolean) iSurgeon.surgeon$dispatch("-202299586", new Object[]{this, Integer.valueOf(i10)})).booleanValue() : a.f17375a.f(i10);
    }

    @Override // android.graphics.Canvas
    public final void drawRect(float f10, float f11, float f12, float f13, @NotNull Paint paint) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-592813100")) {
            iSurgeon.surgeon$dispatch("-592813100", new Object[]{this, Float.valueOf(f10), Float.valueOf(f11), Float.valueOf(f12), Float.valueOf(f13), paint});
            return;
        }
        i.f(paint, "paint");
        if (!this.f17381c || !d(paint.getColor())) {
            super.drawRect(f10, f11, f12, f13, paint);
            return;
        }
        Paint paint2 = new Paint(paint);
        if (this.f17380b) {
            paint2.setColor(-16777216);
        } else {
            paint2.setColor(a(paint, f12 - f10, f13 - f11));
        }
        if (f.f16403a.d()) {
            StringBuilder sb2 = new StringBuilder("AHE_Snapshot_: ");
            sb2.append("AHESnapshotCanvas: Applied color inversion for drawRect, paint = " + paint + " , original: #" + ((Object) Integer.toHexString(paint.getColor())) + " -> inverted: #" + ((Object) Integer.toHexString(paint2.getColor())));
            System.out.println((Object) sb2.toString());
        }
        super.drawRect(f10, f11, f12, f13, paint2);
    }

    @Override // android.graphics.Canvas
    public final void drawRoundRect(float f10, float f11, float f12, float f13, float f14, float f15, @NotNull Paint paint) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "152582794")) {
            iSurgeon.surgeon$dispatch("152582794", new Object[]{this, Float.valueOf(f10), Float.valueOf(f11), Float.valueOf(f12), Float.valueOf(f13), Float.valueOf(f14), Float.valueOf(f15), paint});
            return;
        }
        i.f(paint, "paint");
        if (!this.f17381c || !d(paint.getColor())) {
            super.drawRoundRect(f10, f11, f12, f13, f14, f15, paint);
            return;
        }
        Paint paint2 = new Paint(paint);
        if (this.f17380b) {
            paint2.setColor(-16777216);
        } else {
            paint2.setColor(a(paint, f12 - f10, f13 - f11));
        }
        if (f.f16403a.d()) {
            StringBuilder sb2 = new StringBuilder("AHE_Snapshot_: ");
            sb2.append("AHESnapshotCanvas: Applied color inversion for drawRoundRect, paint = " + paint + " , original: #" + ((Object) Integer.toHexString(paint.getColor())) + " -> inverted: #" + ((Object) Integer.toHexString(paint2.getColor())));
            System.out.println((Object) sb2.toString());
        }
        super.drawRoundRect(f10, f11, f12, f13, f14, f15, paint2);
    }

    @Override // android.graphics.Canvas
    public final void drawText(@NotNull char[] cArr, int i10, int i11, float f10, float f11, @NotNull Paint paint) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "739204819")) {
            iSurgeon.surgeon$dispatch("739204819", new Object[]{this, cArr, Integer.valueOf(i10), Integer.valueOf(i11), Float.valueOf(f10), Float.valueOf(f11), paint});
            return;
        }
        i.f(cArr, "text");
        i.f(paint, "paint");
        if (f.f16403a.d()) {
            System.out.println((Object) ("AHE_Snapshot_: " + i.l(cArr, "AHESnapshotCanvas: Applied drawText(CharArray)， text = ")));
        }
        if (!this.f17381c || !this.f17382d || !d(paint.getColor())) {
            super.drawText(cArr, i10, i11, f10, f11, paint);
            return;
        }
        Paint paint2 = new Paint(paint);
        paint2.setColor(b(paint.getColor()));
        super.drawText(cArr, i10, i11, f10, f11, paint2);
    }

    @Override // android.graphics.Canvas
    public final void drawText(@NotNull String str, float f10, float f11, @NotNull Paint paint) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-193655627")) {
            iSurgeon.surgeon$dispatch("-193655627", new Object[]{this, str, Float.valueOf(f10), Float.valueOf(f11), paint});
            return;
        }
        i.f(str, "text");
        i.f(paint, "paint");
        f fVar = f.f16403a;
        if (fVar.d()) {
            System.out.println((Object) j.e(new StringBuilder("AHE_Snapshot_: "), "AHESnapshotCanvas: Applied drawText(，，)， text = ", str));
        }
        if (this.f17381c && this.f17382d && d(paint.getColor())) {
            Paint paint2 = new Paint(paint);
            paint2.setColor(b(paint.getColor()));
            if (fVar.d()) {
                System.out.println((Object) "AHE_Snapshot_: AHESnapshotCanvas: Applied color inversion for drawText(String)");
            }
            super.drawText(str, f10, f11, paint2);
            return;
        }
        super.drawText(str, f10, f11, paint);
    }

    @Override // android.graphics.Canvas
    public final void drawRect(@NotNull RectF rectF, @NotNull Paint paint) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1776720485")) {
            iSurgeon.surgeon$dispatch("1776720485", new Object[]{this, rectF, paint});
            return;
        }
        i.f(rectF, "rect");
        i.f(paint, "paint");
        if (this.f17381c && d(paint.getColor())) {
            Paint paint2 = new Paint(paint);
            if (this.f17380b) {
                paint2.setColor(-16777216);
            } else {
                paint2.setColor(a(paint, rectF.right - rectF.left, rectF.bottom - rectF.top));
            }
            if (f.f16403a.d()) {
                StringBuilder sb2 = new StringBuilder("AHE_Snapshot_: ");
                sb2.append("AHESnapshotCanvas: Applied color inversion for drawRect(RectF), paint = " + paint + " , original: #" + ((Object) Integer.toHexString(paint.getColor())) + " -> inverted: #" + ((Object) Integer.toHexString(paint2.getColor())));
                System.out.println((Object) sb2.toString());
            }
            super.drawRect(rectF, paint2);
            return;
        }
        super.drawRect(rectF, paint);
    }

    @Override // android.graphics.Canvas
    public final void drawRoundRect(@NotNull RectF rectF, float f10, float f11, @NotNull Paint paint) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1207617061")) {
            iSurgeon.surgeon$dispatch("-1207617061", new Object[]{this, rectF, Float.valueOf(f10), Float.valueOf(f11), paint});
            return;
        }
        i.f(rectF, "rect");
        i.f(paint, "paint");
        if (this.f17381c && d(paint.getColor())) {
            Paint paint2 = new Paint(paint);
            if (this.f17380b) {
                paint2.setColor(-16777216);
            } else {
                paint2.setColor(a(paint, rectF.right - rectF.left, rectF.bottom - rectF.top));
            }
            if (f.f16403a.d()) {
                StringBuilder sb2 = new StringBuilder("AHE_Snapshot_: ");
                sb2.append("AHESnapshotCanvas: Applied color inversion for drawRoundRect(RectF), paint = " + paint + " , original: #" + ((Object) Integer.toHexString(paint.getColor())) + " -> inverted: #" + ((Object) Integer.toHexString(paint2.getColor())));
                System.out.println((Object) sb2.toString());
            }
            super.drawRoundRect(rectF, f10, f11, paint2);
            return;
        }
        super.drawRoundRect(rectF, f10, f11, paint);
    }

    @Override // android.graphics.Canvas
    public final void drawRect(@NotNull Rect rect, @NotNull Paint paint) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-202971761")) {
            iSurgeon.surgeon$dispatch("-202971761", new Object[]{this, rect, paint});
            return;
        }
        i.f(rect, "rect");
        i.f(paint, "paint");
        if (this.f17381c && d(paint.getColor())) {
            Paint paint2 = new Paint(paint);
            paint2.setColor(a(paint, rect.right - rect.left, rect.bottom - rect.top));
            if (f.f16403a.d()) {
                StringBuilder sb2 = new StringBuilder("AHE_Snapshot_: ");
                sb2.append("AHESnapshotCanvas: Applied color inversion for drawRect(Rect), paint = " + paint + " , original: #" + ((Object) Integer.toHexString(paint.getColor())) + " -> inverted: #" + ((Object) Integer.toHexString(paint2.getColor())));
                System.out.println((Object) sb2.toString());
            }
            super.drawRect(rect, paint2);
            return;
        }
        super.drawRect(rect, paint);
    }

    @Override // android.graphics.Canvas
    public final void drawText(@NotNull String str, int i10, int i11, float f10, float f11, @NotNull Paint paint) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-142537451")) {
            iSurgeon.surgeon$dispatch("-142537451", new Object[]{this, str, Integer.valueOf(i10), Integer.valueOf(i11), Float.valueOf(f10), Float.valueOf(f11), paint});
            return;
        }
        i.f(str, "text");
        i.f(paint, "paint");
        f fVar = f.f16403a;
        if (fVar.d()) {
            System.out.println((Object) j.e(new StringBuilder("AHE_Snapshot_: "), "AHESnapshotCanvas: Applied drawText(，，，，，)， text = ", str));
        }
        if (this.f17381c && this.f17382d && d(paint.getColor())) {
            Paint paint2 = new Paint(paint);
            paint2.setColor(b(paint.getColor()));
            if (fVar.d()) {
                System.out.println((Object) "AHE_Snapshot_: AHESnapshotCanvas: Applied color inversion for drawText(String, start, end)");
            }
            super.drawText(str, i10, i11, f10, f11, paint2);
            return;
        }
        super.drawText(str, i10, i11, f10, f11, paint);
    }

    @Override // android.graphics.Canvas
    public final void drawText(@NotNull CharSequence charSequence, int i10, int i11, float f10, float f11, @NotNull Paint paint) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1059136623")) {
            iSurgeon.surgeon$dispatch("1059136623", new Object[]{this, charSequence, Integer.valueOf(i10), Integer.valueOf(i11), Float.valueOf(f10), Float.valueOf(f11), paint});
            return;
        }
        i.f(charSequence, "text");
        i.f(paint, "paint");
        f fVar = f.f16403a;
        if (fVar.d()) {
            System.out.println((Object) ("AHE_Snapshot_: " + i.l(charSequence, "AHESnapshotCanvas: Applied drawText(，，，，，)， text = ")));
        }
        if (this.f17381c && this.f17382d && d(paint.getColor())) {
            Paint paint2 = new Paint(paint);
            paint2.setColor(b(paint.getColor()));
            if (fVar.d()) {
                StringBuilder sb2 = new StringBuilder("AHE_Snapshot_: ");
                sb2.append("AHESnapshotCanvas: Applied color drawText, paint.color = " + paint.getColor() + " , darkPaint.color = " + paint2.getColor());
                System.out.println((Object) sb2.toString());
            }
            super.drawText(charSequence, i10, i11, f10, f11, paint2);
            return;
        }
        super.drawText(charSequence, i10, i11, f10, f11, paint);
    }
}
