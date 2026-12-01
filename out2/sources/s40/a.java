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
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends Drawable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public Paint a;
    public Path b;
    public int c;
    public int d;

    @Override // android.graphics.drawable.Drawable
    public final void draw(@NonNull Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1357417480")) {
            iSurgeon.surgeon$dispatch("1357417480", new Object[]{this, canvas});
        } else {
            canvas.clipPath(this.b);
            canvas.drawRect(CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, this.c, this.d, this.a);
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
    public void setAlpha(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1145740670")) {
            iSurgeon.surgeon$dispatch("1145740670", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.a.setAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "713708416")) {
            iSurgeon.surgeon$dispatch("713708416", new Object[]{this, colorFilter});
        } else {
            this.a.setColorFilter(colorFilter);
            invalidateSelf();
        }
    }
}
