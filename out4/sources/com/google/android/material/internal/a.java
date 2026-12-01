package com.google.android.material.internal;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class a {
    public lj1.a A;

    @Nullable
    public CharSequence B;

    @Nullable
    public CharSequence C;
    public boolean D;

    @Nullable
    public Bitmap F;
    public float G;
    public float H;
    public int[] I;
    public boolean J;

    @NonNull
    public final TextPaint K;

    @NonNull
    public final TextPaint L;
    public LinearInterpolator M;
    public TimeInterpolator N;
    public float O;
    public float P;
    public float Q;
    public ColorStateList R;
    public float S;
    public float T;
    public float U;
    public ColorStateList V;
    public float W;
    public float X;
    public StaticLayout Y;
    public float Z;
    public final ViewGroup a;
    public float a0;
    public boolean b;
    public float b0;
    public float c;
    public CharSequence c0;
    public boolean d;
    public float e;
    public float f;
    public int g;

    @NonNull
    public final Rect h;

    @NonNull
    public final Rect i;

    @NonNull
    public final RectF j;
    public ColorStateList o;
    public ColorStateList p;
    public float q;
    public float r;
    public float s;
    public float t;
    public float u;
    public float v;
    public Typeface w;
    public Typeface x;
    public Typeface y;
    public lj1.a z;
    public int k = 16;
    public int l = 16;
    public float m = 15.0f;
    public float n = 15.0f;
    public boolean E = true;
    public int d0 = 1;
    public float e0 = BitmapDescriptorFactory.HUE_RED;
    public float f0 = 1.0f;
    public int g0 = StaticLayoutBuilderCompat.m;

    /* JADX INFO: renamed from: com.google.android.material.internal.a$a, reason: collision with other inner class name */
    public class C0030a implements lj1.a.InterfaceC0098a {
        public C0030a() {
        }

        @Override // lj1.a.InterfaceC0098a
        public final void a(Typeface typeface) {
            a aVar = a.this;
            lj1.a aVar2 = aVar.A;
            if (aVar2 != null) {
                aVar2.c = true;
            }
            if (aVar.w != typeface) {
                aVar.w = typeface;
                aVar.i(false);
            }
        }
    }

    public class b implements lj1.a.InterfaceC0098a {
        public b() {
        }

        @Override // lj1.a.InterfaceC0098a
        public final void a(Typeface typeface) {
            a aVar = a.this;
            lj1.a aVar2 = aVar.z;
            if (aVar2 != null) {
                aVar2.c = true;
            }
            if (aVar.x != typeface) {
                aVar.x = typeface;
                aVar.i(false);
            }
        }
    }

    public a(ViewGroup viewGroup) {
        this.a = viewGroup;
        TextPaint textPaint = new TextPaint(129);
        this.K = textPaint;
        this.L = new TextPaint(textPaint);
        this.i = new Rect();
        this.h = new Rect();
        this.j = new RectF();
        float f = this.e;
        this.f = androidx.appcompat.graphics.drawable.a.a(1.0f, f, 0.5f, f);
    }

    public static int a(float f, int i, int i2) {
        float f2 = 1.0f - f;
        return Color.argb((int) ((Color.alpha(i2) * f) + (Color.alpha(i) * f2)), (int) ((Color.red(i2) * f) + (Color.red(i) * f2)), (int) ((Color.green(i2) * f) + (Color.green(i) * f2)), (int) ((Color.blue(i2) * f) + (Color.blue(i) * f2)));
    }

    public static float g(float f, float f2, float f3, @Nullable TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f3 = timeInterpolator.getInterpolation(f3);
        }
        return aj1.a.a(f, f2, f3);
    }

    public final float b() {
        if (this.B == null) {
            return BitmapDescriptorFactory.HUE_RED;
        }
        TextPaint textPaint = this.L;
        textPaint.setTextSize(this.n);
        textPaint.setTypeface(this.w);
        textPaint.setLetterSpacing(this.W);
        CharSequence charSequence = this.B;
        return textPaint.measureText(charSequence, 0, charSequence.length());
    }

    public final boolean c(@NonNull CharSequence charSequence) {
        WeakHashMap weakHashMap = ViewCompat.a;
        boolean z = ViewCompat.e.d(this.a) == 1;
        if (this.E) {
            return (z ? u1.j.d : u1.j.c).b(charSequence.length(), charSequence);
        }
        return z;
    }

    public final void d(float f, boolean z) {
        boolean z2;
        float f2;
        boolean z3;
        StaticLayout staticLayoutA;
        if (this.B == null) {
            return;
        }
        float fWidth = this.i.width();
        float fWidth2 = this.h.width();
        int i = 1;
        if (Math.abs(f - this.n) < 0.001f) {
            f2 = this.n;
            this.G = 1.0f;
            Typeface typeface = this.y;
            Typeface typeface2 = this.w;
            if (typeface != typeface2) {
                this.y = typeface2;
                z3 = true;
            } else {
                z3 = false;
            }
        } else {
            float f3 = this.m;
            Typeface typeface3 = this.y;
            Typeface typeface4 = this.x;
            if (typeface3 != typeface4) {
                this.y = typeface4;
                z2 = true;
            } else {
                z2 = false;
            }
            if (Math.abs(f - f3) < 0.001f) {
                this.G = 1.0f;
            } else {
                this.G = f / this.m;
            }
            float f4 = this.n / this.m;
            fWidth = (!z && fWidth2 * f4 > fWidth) ? Math.min(fWidth / f4, fWidth2) : fWidth2;
            f2 = f3;
            z3 = z2;
        }
        if (fWidth > BitmapDescriptorFactory.HUE_RED) {
            z3 = this.H != f2 || this.J || z3;
            this.H = f2;
            this.J = false;
        }
        if (this.C == null || z3) {
            TextPaint textPaint = this.K;
            textPaint.setTextSize(this.H);
            textPaint.setTypeface(this.y);
            textPaint.setLinearText(this.G != 1.0f);
            boolean zC = c(this.B);
            this.D = zC;
            int i2 = this.d0;
            if (i2 > 1 && (!zC || this.d)) {
                i = i2;
            }
            try {
                StaticLayoutBuilderCompat staticLayoutBuilderCompat = new StaticLayoutBuilderCompat(this.B, textPaint, (int) fWidth);
                staticLayoutBuilderCompat.l = TextUtils.TruncateAt.END;
                staticLayoutBuilderCompat.k = zC;
                staticLayoutBuilderCompat.e = Layout.Alignment.ALIGN_NORMAL;
                staticLayoutBuilderCompat.j = false;
                staticLayoutBuilderCompat.f = i;
                float f5 = this.e0;
                float f6 = this.f0;
                staticLayoutBuilderCompat.g = f5;
                staticLayoutBuilderCompat.h = f6;
                staticLayoutBuilderCompat.i = this.g0;
                staticLayoutA = staticLayoutBuilderCompat.a();
            } catch (StaticLayoutBuilderCompat.StaticLayoutBuilderCompatException e) {
                e.getCause().getMessage();
                staticLayoutA = null;
            }
            staticLayoutA.getClass();
            this.Y = staticLayoutA;
            this.C = staticLayoutA.getText();
        }
    }

    public final void e(@NonNull Canvas canvas) {
        int iSave = canvas.save();
        if (this.C == null || !this.b) {
            return;
        }
        float lineStart = (this.u + (this.d0 > 1 ? this.Y.getLineStart(0) : this.Y.getLineLeft(0))) - (this.b0 * 2.0f);
        TextPaint textPaint = this.K;
        textPaint.setTextSize(this.H);
        float f = this.u;
        float f2 = this.v;
        float f3 = this.G;
        if (f3 != 1.0f && !this.d) {
            canvas.scale(f3, f3, f, f2);
        }
        if (this.d0 <= 1 || ((this.D && !this.d) || (this.d && this.c <= this.f))) {
            canvas.translate(f, f2);
            this.Y.draw(canvas);
        } else {
            int alpha = textPaint.getAlpha();
            canvas.translate(lineStart, f2);
            float f4 = alpha;
            textPaint.setAlpha((int) (this.a0 * f4));
            this.Y.draw(canvas);
            textPaint.setAlpha((int) (this.Z * f4));
            int lineBaseline = this.Y.getLineBaseline(0);
            CharSequence charSequence = this.c0;
            float f5 = lineBaseline;
            canvas.drawText(charSequence, 0, charSequence.length(), BitmapDescriptorFactory.HUE_RED, f5, textPaint);
            if (!this.d) {
                String strTrim = this.c0.toString().trim();
                if (strTrim.endsWith("…")) {
                    strTrim = anet.channel.session.h.b(1, 0, strTrim);
                }
                String str = strTrim;
                textPaint.setAlpha(alpha);
                canvas.drawText(str, 0, Math.min(this.Y.getLineEnd(0), str.length()), BitmapDescriptorFactory.HUE_RED, f5, (Paint) textPaint);
            }
            canvas = canvas;
        }
        canvas.restoreToCount(iSave);
    }

    @ColorInt
    public final int f(@Nullable ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.I;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001e  */
    public final void h() {
        boolean z;
        Rect rect = this.i;
        if (rect.width() <= 0 || rect.height() <= 0) {
            z = false;
        } else {
            Rect rect2 = this.h;
            if (rect2.width() <= 0 || rect2.height() <= 0) {
                z = false;
            } else {
                z = true;
            }
        }
        this.b = z;
    }

    public final void i(boolean z) {
        float lineStart;
        float f;
        StaticLayout staticLayout;
        ViewGroup viewGroup = this.a;
        if ((viewGroup.getHeight() <= 0 || viewGroup.getWidth() <= 0) && !z) {
            return;
        }
        float f2 = this.H;
        d(this.n, z);
        CharSequence charSequence = this.C;
        TextPaint textPaint = this.K;
        if (charSequence != null && (staticLayout = this.Y) != null) {
            this.c0 = TextUtils.ellipsize(charSequence, textPaint, staticLayout.getWidth(), TextUtils.TruncateAt.END);
        }
        CharSequence charSequence2 = this.c0;
        float fMeasureText = charSequence2 != null ? textPaint.measureText(charSequence2, 0, charSequence2.length()) : BitmapDescriptorFactory.HUE_RED;
        int absoluteGravity = Gravity.getAbsoluteGravity(this.l, this.D ? 1 : 0);
        int i = absoluteGravity & 112;
        Rect rect = this.i;
        if (i == 48) {
            this.r = rect.top;
        } else if (i != 80) {
            this.r = rect.centerY() - ((textPaint.descent() - textPaint.ascent()) / 2.0f);
        } else {
            this.r = textPaint.ascent() + rect.bottom;
        }
        int i2 = absoluteGravity & 8388615;
        if (i2 == 1) {
            this.t = rect.centerX() - (fMeasureText / 2.0f);
        } else if (i2 != 5) {
            this.t = rect.left;
        } else {
            this.t = rect.right - fMeasureText;
        }
        d(this.m, z);
        StaticLayout staticLayout2 = this.Y;
        float height = staticLayout2 != null ? staticLayout2.getHeight() : BitmapDescriptorFactory.HUE_RED;
        CharSequence charSequence3 = this.C;
        float fMeasureText2 = charSequence3 != null ? textPaint.measureText(charSequence3, 0, charSequence3.length()) : BitmapDescriptorFactory.HUE_RED;
        StaticLayout staticLayout3 = this.Y;
        if (staticLayout3 != null && this.d0 > 1) {
            fMeasureText2 = staticLayout3.getWidth();
        }
        StaticLayout staticLayout4 = this.Y;
        if (staticLayout4 != null) {
            lineStart = this.d0 > 1 ? staticLayout4.getLineStart(0) : staticLayout4.getLineLeft(0);
        } else {
            lineStart = BitmapDescriptorFactory.HUE_RED;
        }
        this.b0 = lineStart;
        int absoluteGravity2 = Gravity.getAbsoluteGravity(this.k, this.D ? 1 : 0);
        int i3 = absoluteGravity2 & 112;
        Rect rect2 = this.h;
        if (i3 == 48) {
            this.q = rect2.top;
        } else if (i3 != 80) {
            this.q = rect2.centerY() - (height / 2.0f);
        } else {
            this.q = textPaint.descent() + (rect2.bottom - height);
        }
        int i4 = absoluteGravity2 & 8388615;
        if (i4 == 1) {
            this.s = rect2.centerX() - (fMeasureText2 / 2.0f);
        } else if (i4 != 5) {
            this.s = rect2.left;
        } else {
            this.s = rect2.right - fMeasureText2;
        }
        Bitmap bitmap = this.F;
        if (bitmap != null) {
            bitmap.recycle();
            this.F = null;
        }
        o(f2);
        float f3 = this.c;
        boolean z2 = this.d;
        RectF rectF = this.j;
        if (z2) {
            if (f3 < this.f) {
                rect = rect2;
            }
            rectF.set(rect);
        } else {
            rectF.left = g(rect2.left, rect.left, f3, this.M);
            rectF.top = g(this.q, this.r, f3, this.M);
            rectF.right = g(rect2.right, rect.right, f3, this.M);
            rectF.bottom = g(rect2.bottom, rect.bottom, f3, this.M);
        }
        if (!this.d) {
            this.u = g(this.s, this.t, f3, this.M);
            this.v = g(this.q, this.r, f3, this.M);
            o(g(this.m, this.n, f3, this.N));
            f = f3;
        } else if (f3 < this.f) {
            this.u = this.s;
            this.v = this.q;
            o(this.m);
            f = BitmapDescriptorFactory.HUE_RED;
        } else {
            this.u = this.t;
            this.v = this.r - Math.max(0, this.g);
            o(this.n);
            f = 1.0f;
        }
        h2.b bVar = aj1.a.b;
        this.Z = 1.0f - g(BitmapDescriptorFactory.HUE_RED, 1.0f, 1.0f - f3, bVar);
        WeakHashMap weakHashMap = ViewCompat.a;
        ViewCompat.d.k(viewGroup);
        this.a0 = g(1.0f, BitmapDescriptorFactory.HUE_RED, f3, bVar);
        ViewCompat.d.k(viewGroup);
        ColorStateList colorStateList = this.p;
        ColorStateList colorStateList2 = this.o;
        if (colorStateList != colorStateList2) {
            textPaint.setColor(a(f, f(colorStateList2), f(this.p)));
        } else {
            textPaint.setColor(f(colorStateList));
        }
        float f4 = this.W;
        float f5 = this.X;
        if (f4 != f5) {
            textPaint.setLetterSpacing(g(f5, f4, f3, bVar));
        } else {
            textPaint.setLetterSpacing(f4);
        }
        textPaint.setShadowLayer(aj1.a.a(this.S, this.O, f3), aj1.a.a(this.T, this.P, f3), aj1.a.a(this.U, this.Q, f3), a(f3, f(this.V), f(this.R)));
        if (this.d) {
            float f6 = this.f;
            textPaint.setAlpha((int) ((f3 <= f6 ? aj1.a.b(1.0f, BitmapDescriptorFactory.HUE_RED, this.e, f6, f3) : aj1.a.b(BitmapDescriptorFactory.HUE_RED, 1.0f, f6, 1.0f, f3)) * 255.0f));
        }
        ViewCompat.d.k(viewGroup);
    }

    public final void j(int i) {
        ViewGroup viewGroup = this.a;
        lj1.d dVar = new lj1.d(viewGroup.getContext(), i);
        ColorStateList colorStateList = dVar.a;
        if (colorStateList != null) {
            this.p = colorStateList;
        }
        float f = dVar.k;
        if (f != BitmapDescriptorFactory.HUE_RED) {
            this.n = f;
        }
        ColorStateList colorStateList2 = dVar.b;
        if (colorStateList2 != null) {
            this.R = colorStateList2;
        }
        this.P = dVar.f;
        this.Q = dVar.g;
        this.O = dVar.h;
        this.W = dVar.j;
        lj1.a aVar = this.A;
        if (aVar != null) {
            aVar.c = true;
        }
        C0030a c0030a = new C0030a();
        dVar.a();
        this.A = new lj1.a(c0030a, dVar.n);
        dVar.c(viewGroup.getContext(), this.A);
        i(false);
    }

    public final void k(ColorStateList colorStateList) {
        if (this.p != colorStateList) {
            this.p = colorStateList;
            i(false);
        }
    }

    public final void l(int i) {
        if (this.l != i) {
            this.l = i;
            i(false);
        }
    }

    public final void m(int i) {
        ViewGroup viewGroup = this.a;
        lj1.d dVar = new lj1.d(viewGroup.getContext(), i);
        ColorStateList colorStateList = dVar.a;
        if (colorStateList != null) {
            this.o = colorStateList;
        }
        float f = dVar.k;
        if (f != BitmapDescriptorFactory.HUE_RED) {
            this.m = f;
        }
        ColorStateList colorStateList2 = dVar.b;
        if (colorStateList2 != null) {
            this.V = colorStateList2;
        }
        this.T = dVar.f;
        this.U = dVar.g;
        this.S = dVar.h;
        this.X = dVar.j;
        lj1.a aVar = this.z;
        if (aVar != null) {
            aVar.c = true;
        }
        b bVar = new b();
        dVar.a();
        this.z = new lj1.a(bVar, dVar.n);
        dVar.c(viewGroup.getContext(), this.z);
        i(false);
    }

    public final void n(float f) {
        float f2;
        if (f < BitmapDescriptorFactory.HUE_RED) {
            f = BitmapDescriptorFactory.HUE_RED;
        } else if (f > 1.0f) {
            f = 1.0f;
        }
        if (f != this.c) {
            this.c = f;
            boolean z = this.d;
            RectF rectF = this.j;
            Rect rect = this.i;
            Rect rect2 = this.h;
            if (z) {
                if (f < this.f) {
                    rect = rect2;
                }
                rectF.set(rect);
            } else {
                rectF.left = g(rect2.left, rect.left, f, this.M);
                rectF.top = g(this.q, this.r, f, this.M);
                rectF.right = g(rect2.right, rect.right, f, this.M);
                rectF.bottom = g(rect2.bottom, rect.bottom, f, this.M);
            }
            if (!this.d) {
                this.u = g(this.s, this.t, f, this.M);
                this.v = g(this.q, this.r, f, this.M);
                o(g(this.m, this.n, f, this.N));
                f2 = f;
            } else if (f < this.f) {
                this.u = this.s;
                this.v = this.q;
                o(this.m);
                f2 = BitmapDescriptorFactory.HUE_RED;
            } else {
                this.u = this.t;
                this.v = this.r - Math.max(0, this.g);
                o(this.n);
                f2 = 1.0f;
            }
            h2.b bVar = aj1.a.b;
            this.Z = 1.0f - g(BitmapDescriptorFactory.HUE_RED, 1.0f, 1.0f - f, bVar);
            WeakHashMap weakHashMap = ViewCompat.a;
            ViewGroup viewGroup = this.a;
            ViewCompat.d.k(viewGroup);
            this.a0 = g(1.0f, BitmapDescriptorFactory.HUE_RED, f, bVar);
            ViewCompat.d.k(viewGroup);
            ColorStateList colorStateList = this.p;
            ColorStateList colorStateList2 = this.o;
            TextPaint textPaint = this.K;
            if (colorStateList != colorStateList2) {
                textPaint.setColor(a(f2, f(colorStateList2), f(this.p)));
            } else {
                textPaint.setColor(f(colorStateList));
            }
            float f3 = this.W;
            float f4 = this.X;
            if (f3 != f4) {
                textPaint.setLetterSpacing(g(f4, f3, f, bVar));
            } else {
                textPaint.setLetterSpacing(f3);
            }
            textPaint.setShadowLayer(aj1.a.a(this.S, this.O, f), aj1.a.a(this.T, this.P, f), aj1.a.a(this.U, this.Q, f), a(f, f(this.V), f(this.R)));
            if (this.d) {
                float f5 = this.f;
                textPaint.setAlpha((int) ((f <= f5 ? aj1.a.b(1.0f, BitmapDescriptorFactory.HUE_RED, this.e, f5, f) : aj1.a.b(BitmapDescriptorFactory.HUE_RED, 1.0f, f5, 1.0f, f)) * 255.0f));
            }
            ViewCompat.d.k(viewGroup);
        }
    }

    public final void o(float f) {
        d(f, false);
        WeakHashMap weakHashMap = ViewCompat.a;
        ViewCompat.d.k(this.a);
    }
}
