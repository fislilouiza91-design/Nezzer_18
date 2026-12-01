package mh0;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b extends BitmapDrawable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public Drawable f61843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f61844b;

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public final void draw(@NotNull Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1227495963")) {
            iSurgeon.surgeon$dispatch("1227495963", new Object[]{this, canvas});
            return;
        }
        i.f(canvas, "canvas");
        Drawable drawable = this.f61843a;
        if (drawable == null) {
            return;
        }
        canvas.save();
        canvas.translate(0.0f, getCanvasTranslateY());
        drawable.draw(canvas);
        canvas.restore();
    }

    public final float getCanvasTranslateY() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-767881965") ? ((Float) iSurgeon.surgeon$dispatch("-767881965", new Object[]{this})).floatValue() : this.f61844b;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(int i12, int i13, int i14, int i15) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "81253733")) {
            iSurgeon.surgeon$dispatch("81253733", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15)});
            return;
        }
        Drawable drawable = this.f61843a;
        if (drawable != null) {
            drawable.setBounds(i12, i13, i14, i15);
        }
        super.setBounds(i12, i13, i14, i15);
    }

    public final void setCanvasTranslateY(float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-277205495")) {
            iSurgeon.surgeon$dispatch("-277205495", new Object[]{this, Float.valueOf(f12)});
        } else {
            this.f61844b = f12;
        }
    }

    public final void setDrawable(@NotNull Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1595432832")) {
            iSurgeon.surgeon$dispatch("-1595432832", new Object[]{this, drawable});
        } else {
            i.f(drawable, "drawable");
            this.f61843a = drawable;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(@NotNull Rect bounds) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2121085396")) {
            iSurgeon.surgeon$dispatch("2121085396", new Object[]{this, bounds});
            return;
        }
        i.f(bounds, "bounds");
        Drawable drawable = this.f61843a;
        if (drawable != null) {
            drawable.setBounds(bounds);
        }
        super.setBounds(bounds);
    }
}
