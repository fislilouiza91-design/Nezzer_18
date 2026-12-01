package s40;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends Drawable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Paint f67943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Path f67944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f67945c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f67946d;

    @Override // android.graphics.drawable.Drawable
    public final void draw(@NonNull Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1357417480")) {
            iSurgeon.surgeon$dispatch("1357417480", new Object[]{this, canvas});
        } else {
            canvas.clipPath(this.f67944b);
            canvas.drawRect(0.0f, 0.0f, this.f67945c, this.f67946d, this.f67943a);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1221235009")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1221235009", new Object[]{this})).intValue();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1145740670")) {
            iSurgeon.surgeon$dispatch("1145740670", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f67943a.setAlpha(i12);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "713708416")) {
            iSurgeon.surgeon$dispatch("713708416", new Object[]{this, colorFilter});
        } else {
            this.f67943a.setColorFilter(colorFilter);
            invalidateSelf();
        }
    }
}
