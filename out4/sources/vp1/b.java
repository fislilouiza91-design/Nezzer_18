package vp1;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.style.ImageSpan;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b extends ImageSpan {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Px
    public final int a;
    public WeakReference<Drawable> b;
    public int c;

    public b(@NonNull Drawable drawable, @Px int i) {
        super(drawable, 6);
        this.c = 0;
        this.a = i;
    }

    public final void a(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1342856842")) {
            iSurgeon.surgeon$dispatch("-1342856842", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.c = i;
        }
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final void draw(@NonNull Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, @NonNull Paint paint) {
        Drawable drawable;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1616322733")) {
            iSurgeon.surgeon$dispatch("-1616322733", new Object[]{this, canvas, charSequence, Integer.valueOf(i), Integer.valueOf(i2), Float.valueOf(f), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), paint});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-561694888")) {
            drawable = (Drawable) iSurgeon2.surgeon$dispatch("-561694888", new Object[]{this});
        } else {
            WeakReference<Drawable> weakReference = this.b;
            drawable = weakReference != null ? weakReference.get() : null;
            if (drawable == null) {
                drawable = getDrawable();
            }
        }
        boolean z = p1.a.b(drawable) == 1;
        int i6 = this.a;
        float f2 = z ? f + i6 : f;
        int i7 = ((ImageSpan) this).mVerticalAlignment;
        if (i7 == 6) {
            canvas.save();
            Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
            canvas.translate(f2, ((((fontMetricsInt.descent + fontMetricsInt.ascent) / 2) + i4) - (drawable.getBounds().bottom / 2)) + this.c);
            drawable.draw(canvas);
            canvas.restore();
            return;
        }
        if (i7 == 1) {
            canvas.save();
            canvas.translate(f2, (i4 - drawable.getBounds().bottom) + this.c);
            drawable.draw(canvas);
            canvas.restore();
            return;
        }
        if (this.c == 0 && (!z || i6 == 0)) {
            super.draw(canvas, charSequence, i, i2, f, i3, i4, i5, paint);
            return;
        }
        canvas.save();
        int iA = (i5 - drawable.getBounds().bottom) + this.c;
        if (((ImageSpan) this).mVerticalAlignment == 2) {
            iA = this.c + (androidx.appcompat.widget.a.a(i5, i3, 2, i3) - (drawable.getBounds().height() / 2));
        }
        canvas.translate(f2, iA);
        drawable.draw(canvas);
        canvas.restore();
    }

    @Override // android.text.style.ImageSpan, android.text.style.DynamicDrawableSpan
    public final Drawable getDrawable() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1898745814")) {
            return (Drawable) iSurgeon.surgeon$dispatch("1898745814", new Object[]{this});
        }
        Drawable drawable = super.getDrawable();
        this.b = new WeakReference<>(drawable);
        return drawable;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final int getSize(@NonNull Paint paint, CharSequence charSequence, int i, int i2, @Nullable Paint.FontMetricsInt fontMetricsInt) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "569604053") ? ((Integer) iSurgeon.surgeon$dispatch("569604053", new Object[]{this, paint, charSequence, Integer.valueOf(i), Integer.valueOf(i2), fontMetricsInt})).intValue() : super.getSize(paint, charSequence, i, i2, fontMetricsInt) + this.a;
    }
}
