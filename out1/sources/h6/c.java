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
    public final int f13656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13657b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f13658c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public BitmapDrawable f13659d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f13660e;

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
        public void setAlpha(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1712635834")) {
                iSurgeon.surgeon$dispatch("1712635834", new Object[]{this, Integer.valueOf(i10)});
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

    public c(int i10, int i11) {
        this.f13656a = i10;
        this.f13657b = i11;
    }

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-142613360") ? ((Integer) iSurgeon.surgeon$dispatch("-142613360", new Object[]{this})).intValue() : this.f13660e;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-406045036") ? ((Integer) iSurgeon.surgeon$dispatch("-406045036", new Object[]{this})).intValue() : this.f13657b;
    }

    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1976939471") ? ((Integer) iSurgeon.surgeon$dispatch("1976939471", new Object[]{this})).intValue() : this.f13656a;
    }

    @NonNull
    public final Object clone() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "329304945")) {
            return iSurgeon.surgeon$dispatch("329304945", new Object[]{this});
        }
        c cVar = new c(this.f13656a, this.f13657b);
        cVar.f13658c = this.f13658c;
        cVar.f13659d = this.f13659d;
        return cVar;
    }

    public final void d(Bitmap bitmap, int i10) {
        Bitmap bitmap2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1118729158")) {
            iSurgeon.surgeon$dispatch("-1118729158", new Object[]{this, bitmap, Integer.valueOf(i10)});
            return;
        }
        int i11 = this.f13657b;
        int i12 = this.f13656a;
        if (i10 >= 0) {
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i12, i11, false);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1975155708")) {
                bitmap2 = (Bitmap) iSurgeon2.surgeon$dispatch("-1975155708", new Object[]{this, bitmapCreateScaledBitmap, Integer.valueOf(i10)});
            } else {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateScaledBitmap.getWidth(), bitmapCreateScaledBitmap.getHeight(), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                Paint paint = new Paint();
                paint.setAntiAlias(true);
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                paint.setShader(new BitmapShader(bitmapCreateScaledBitmap, tileMode, tileMode));
                float f10 = i10;
                canvas.drawRoundRect(new RectF(0.0f, 0.0f, bitmapCreateScaledBitmap.getWidth(), bitmapCreateScaledBitmap.getHeight()), f10, f10, paint);
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                canvas.drawBitmap(bitmapCreateScaledBitmap, 0.0f, 0.0f, paint);
                bitmap2 = bitmapCreateBitmap;
            }
            this.f13659d = new BitmapDrawable(bitmap2);
        } else {
            this.f13659d = new BitmapDrawable(Bitmap.createScaledBitmap(bitmap, i12, i11, false));
        }
        this.f13659d.setBounds(0, 0, i12, i11);
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final void draw(@NonNull Canvas canvas, CharSequence charSequence, int i10, int i11, float f10, int i12, int i13, int i14, @NonNull Paint paint) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "834851065")) {
            iSurgeon.surgeon$dispatch("834851065", new Object[]{this, canvas, charSequence, Integer.valueOf(i10), Integer.valueOf(i11), Float.valueOf(f10), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), paint});
            return;
        }
        Drawable drawable = getDrawable();
        canvas.save();
        int iHeight = i14 - drawable.getBounds().bottom;
        int i15 = ((DynamicDrawableSpan) this).mVerticalAlignment;
        if (i15 == 1) {
            iHeight -= paint.getFontMetricsInt().descent;
        } else if (i15 == 2) {
            iHeight = ((i14 - i12) / 2) - (drawable.getBounds().height() / 2);
        }
        canvas.translate(f10 + 0, iHeight + this.f13660e);
        drawable.draw(canvas);
        canvas.restore();
    }

    public final void e(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1669744878")) {
            iSurgeon.surgeon$dispatch("-1669744878", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f13660e = i10;
        }
    }

    @Override // android.text.style.DynamicDrawableSpan
    public final Drawable getDrawable() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "619746928")) {
            return (Drawable) iSurgeon.surgeon$dispatch("619746928", new Object[]{this});
        }
        BitmapDrawable bitmapDrawable = this.f13659d;
        if (bitmapDrawable != null) {
            this.f13658c = null;
            return bitmapDrawable;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1959297513")) {
            return (Drawable) iSurgeon2.surgeon$dispatch("-1959297513", new Object[]{this});
        }
        if (this.f13658c == null) {
            a aVar = new a();
            aVar.setBounds(0, 0, this.f13656a, this.f13657b);
            this.f13658c = aVar;
        }
        return this.f13658c;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final int getSize(@NonNull Paint paint, CharSequence charSequence, int i10, int i11, @Nullable Paint.FontMetricsInt fontMetricsInt) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1055267857")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1055267857", new Object[]{this, paint, charSequence, Integer.valueOf(i10), Integer.valueOf(i11), fontMetricsInt})).intValue();
        }
        Rect bounds = getDrawable().getBounds();
        if (fontMetricsInt != null) {
            int i12 = -bounds.bottom;
            fontMetricsInt.ascent = i12;
            fontMetricsInt.descent = 0;
            fontMetricsInt.top = i12;
            fontMetricsInt.bottom = 0;
        }
        return bounds.right;
    }
}
