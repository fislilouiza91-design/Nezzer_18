package h6;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.style.DynamicDrawableSpan;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c extends DynamicDrawableSpan implements Cloneable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f54392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f54393b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f54394c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public BitmapDrawable f54395d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f54396e;

    public static class a extends Drawable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.graphics.drawable.Drawable
        public final void draw(@NonNull Canvas canvas) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-299419580")) {
                iSurgeon.surgeon$dispatch("-299419580", new Object[]{this, canvas});
            }
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-827354109")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-827354109", new Object[]{this})).intValue();
            }
            return 0;
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1712635834")) {
                iSurgeon.surgeon$dispatch("1712635834", new Object[]{this, Integer.valueOf(i12)});
            }
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(@Nullable ColorFilter colorFilter) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1999755324")) {
                iSurgeon.surgeon$dispatch("-1999755324", new Object[]{this, colorFilter});
            }
        }
    }

    public c(int i12, int i13) {
        this.f54392a = i12;
        this.f54393b = i13;
    }

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-142613360") ? ((Integer) iSurgeon.surgeon$dispatch("-142613360", new Object[]{this})).intValue() : this.f54396e;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-406045036") ? ((Integer) iSurgeon.surgeon$dispatch("-406045036", new Object[]{this})).intValue() : this.f54393b;
    }

    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1976939471") ? ((Integer) iSurgeon.surgeon$dispatch("1976939471", new Object[]{this})).intValue() : this.f54392a;
    }

    @NonNull
    public final Object clone() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "329304945")) {
            return iSurgeon.surgeon$dispatch("329304945", new Object[]{this});
        }
        c cVar = new c(this.f54392a, this.f54393b);
        cVar.f54394c = this.f54394c;
        cVar.f54395d = this.f54395d;
        return cVar;
    }

    public final void d(Bitmap bitmap, int i12) {
        Bitmap bitmap2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1118729158")) {
            iSurgeon.surgeon$dispatch("-1118729158", new Object[]{this, bitmap, Integer.valueOf(i12)});
            return;
        }
        int i13 = this.f54393b;
        int i14 = this.f54392a;
        if (i12 >= 0) {
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i14, i13, false);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1975155708")) {
                bitmap2 = (Bitmap) iSurgeon2.surgeon$dispatch("-1975155708", new Object[]{this, bitmapCreateScaledBitmap, Integer.valueOf(i12)});
            } else {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateScaledBitmap.getWidth(), bitmapCreateScaledBitmap.getHeight(), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                Paint paint = new Paint();
                paint.setAntiAlias(true);
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                paint.setShader(new BitmapShader(bitmapCreateScaledBitmap, tileMode, tileMode));
                float f12 = i12;
                canvas.drawRoundRect(new RectF(0.0f, 0.0f, bitmapCreateScaledBitmap.getWidth(), bitmapCreateScaledBitmap.getHeight()), f12, f12, paint);
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                canvas.drawBitmap(bitmapCreateScaledBitmap, 0.0f, 0.0f, paint);
                bitmap2 = bitmapCreateBitmap;
            }
            this.f54395d = new BitmapDrawable(bitmap2);
        } else {
            this.f54395d = new BitmapDrawable(Bitmap.createScaledBitmap(bitmap, i14, i13, false));
        }
        this.f54395d.setBounds(0, 0, i14, i13);
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final void draw(@NonNull Canvas canvas, CharSequence charSequence, int i12, int i13, float f12, int i14, int i15, int i16, @NonNull Paint paint) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "834851065")) {
            iSurgeon.surgeon$dispatch("834851065", new Object[]{this, canvas, charSequence, Integer.valueOf(i12), Integer.valueOf(i13), Float.valueOf(f12), Integer.valueOf(i14), Integer.valueOf(i15), Integer.valueOf(i16), paint});
            return;
        }
        Drawable drawable = getDrawable();
        canvas.save();
        int iHeight = i16 - drawable.getBounds().bottom;
        int i17 = ((DynamicDrawableSpan) this).mVerticalAlignment;
        if (i17 == 1) {
            iHeight -= paint.getFontMetricsInt().descent;
        } else if (i17 == 2) {
            iHeight = ((i16 - i14) / 2) - (drawable.getBounds().height() / 2);
        }
        canvas.translate(f12 + 0, iHeight + this.f54396e);
        drawable.draw(canvas);
        canvas.restore();
    }

    public final void e(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1669744878")) {
            iSurgeon.surgeon$dispatch("-1669744878", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f54396e = i12;
        }
    }

    @Override // android.text.style.DynamicDrawableSpan
    public final Drawable getDrawable() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "619746928")) {
            return (Drawable) iSurgeon.surgeon$dispatch("619746928", new Object[]{this});
        }
        BitmapDrawable bitmapDrawable = this.f54395d;
        if (bitmapDrawable != null) {
            this.f54394c = null;
            return bitmapDrawable;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1959297513")) {
            return (Drawable) iSurgeon2.surgeon$dispatch("-1959297513", new Object[]{this});
        }
        if (this.f54394c == null) {
            a aVar = new a();
            aVar.setBounds(0, 0, this.f54392a, this.f54393b);
            this.f54394c = aVar;
        }
        return this.f54394c;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final int getSize(@NonNull Paint paint, CharSequence charSequence, int i12, int i13, @Nullable Paint.FontMetricsInt fontMetricsInt) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1055267857")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1055267857", new Object[]{this, paint, charSequence, Integer.valueOf(i12), Integer.valueOf(i13), fontMetricsInt})).intValue();
        }
        Rect bounds = getDrawable().getBounds();
        if (fontMetricsInt != null) {
            int i14 = -bounds.bottom;
            fontMetricsInt.ascent = i14;
            fontMetricsInt.descent = 0;
            fontMetricsInt.top = i14;
            fontMetricsInt.bottom = 0;
        }
        return bounds.right;
    }
}
