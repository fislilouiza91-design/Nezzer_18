package com.alibaba.felin.optional.draweetext;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.style.DynamicDrawableSpan;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashSet;
import jj.c;
import te.d;
import te.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class DraweeSpan extends DynamicDrawableSpan implements com.alibaba.felin.optional.draweetext.a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.alibaba.felin.optional.draweetext.a f12662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f12663b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BitmapDrawable f12664c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ColorDrawable f12665d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TextView f12666e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f12667f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f12668g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Rect f12669h;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Alignment {
    }

    public class a extends d<Bitmap> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Context f12670b;

        public a(Context context) {
            this.f12670b = context;
        }

        @Override // qe.e
        public final void c(Object obj) {
            try {
                DraweeSpan.this.c(new BitmapDrawable(this.f12670b.getResources(), (Bitmap) obj));
            } catch (Exception unused) {
            }
        }

        @Override // te.d, qe.e
        public final Context getContext() {
            return this.f12670b;
        }
    }

    public DraweeSpan(String str, int i12, int i13) {
        com.alibaba.felin.optional.draweetext.a aVar;
        ColorDrawable colorDrawable = new ColorDrawable(0);
        colorDrawable.setBounds(0, 0, i12, i13);
        super(4);
        this.f12669h = new Rect();
        new Point();
        this.f12667f = str;
        synchronized (com.alibaba.felin.optional.draweetext.a.class) {
            try {
                if (com.alibaba.felin.optional.draweetext.a.f12674d == null) {
                    com.alibaba.felin.optional.draweetext.a.f12674d = new com.alibaba.felin.optional.draweetext.a();
                }
                aVar = com.alibaba.felin.optional.draweetext.a.f12674d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f12662a = aVar;
        this.f12665d = colorDrawable;
        c cVar = new c(colorDrawable);
        this.f12663b = cVar;
        Rect bounds = colorDrawable.getBounds();
        if (bounds.right == 0 || bounds.bottom == 0) {
            cVar.setBounds(0, 0, colorDrawable.getIntrinsicWidth(), colorDrawable.getIntrinsicHeight());
        } else {
            cVar.setBounds(bounds);
        }
    }

    public final void a(@NonNull TextView textView) {
        this.f12668g = true;
        if (this.f12666e != textView) {
            c cVar = this.f12663b;
            cVar.setCallback(null);
            if (this.f12666e != null) {
                throw new IllegalStateException("has been attached to view:" + this.f12666e);
            }
            this.f12666e = textView;
            cVar.setCallback(textView);
        }
        com.alibaba.felin.optional.draweetext.a aVar = this.f12662a;
        aVar.getClass();
        com.alibaba.felin.optional.draweetext.a.a();
        aVar.f12675a.remove(this);
        g.n().q(new a(this.f12666e.getContext()), RequestParams.p().O0(this.f12667f).e(true));
    }

    public final void b() {
        if (this.f12668g) {
            c cVar = this.f12663b;
            cVar.setCallback(null);
            this.f12666e = null;
            cVar.a(this.f12665d);
            com.alibaba.felin.optional.draweetext.a aVar = this.f12662a;
            aVar.getClass();
            com.alibaba.felin.optional.draweetext.a.a();
            HashSet hashSet = aVar.f12675a;
            if (hashSet.add(this) && hashSet.size() == 1) {
                aVar.f12676b.post(aVar.f12677c);
            }
        }
    }

    public void c(BitmapDrawable bitmapDrawable) {
        if (this.f12664c != bitmapDrawable) {
            this.f12663b.a(bitmapDrawable);
            this.f12664c = bitmapDrawable;
        }
    }

    public final void d(int i12, int i13) {
        this.f12663b.setBounds(0, 0, i12, i13);
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i12, int i13, float f12, int i14, int i15, int i16, Paint paint) {
        float fHeight;
        try {
            c cVar = this.f12663b;
            Rect bounds = cVar.getBounds();
            int i17 = ((DynamicDrawableSpan) this).mVerticalAlignment;
            if (i17 == 1) {
                fHeight = i15 - bounds.height();
            } else if (i17 != 3) {
                fHeight = i17 != 4 ? i16 - bounds.height() : (((i16 - i14) - cVar.getBounds().bottom) / 2) + i14;
            } else {
                fHeight = i14;
            }
            canvas.save();
            canvas.translate(f12 + this.f12669h.left, fHeight);
            cVar.draw(canvas);
            canvas.restore();
        } catch (Exception unused) {
        }
    }

    @Override // android.text.style.DynamicDrawableSpan
    public final Drawable getDrawable() {
        return this.f12663b;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i12, int i13, Paint.FontMetricsInt fontMetricsInt) {
        Rect bounds = this.f12663b.getBounds();
        if (fontMetricsInt != null) {
            try {
                Paint.FontMetrics fontMetrics = paint.getFontMetrics();
                float f12 = fontMetrics.top - fontMetrics.ascent;
                float f13 = fontMetrics.bottom - fontMetrics.descent;
                int iHeight = bounds.height();
                int i14 = ((DynamicDrawableSpan) this).mVerticalAlignment;
                if (i14 == 1) {
                    int i15 = -iHeight;
                    fontMetricsInt.ascent = i15;
                    fontMetricsInt.top = (int) (i15 + f12);
                } else if (i14 == 3) {
                    float f14 = iHeight + fontMetrics.ascent;
                    fontMetricsInt.descent = (int) f14;
                    fontMetricsInt.bottom = (int) (f14 + f13);
                } else if (i14 != 4) {
                    float f15 = fontMetrics.descent - iHeight;
                    fontMetricsInt.ascent = (int) f15;
                    fontMetricsInt.top = (int) (f15 + f12);
                } else {
                    float f16 = fontMetrics.descent;
                    float f17 = f16 - ((f16 - fontMetrics.ascent) / 2.0f);
                    float f18 = f17 - (iHeight / 2);
                    float f19 = f17 + (iHeight / 2);
                    fontMetricsInt.ascent = (int) f18;
                    fontMetricsInt.top = (int) (f18 + f12);
                    fontMetricsInt.descent = (int) f19;
                    fontMetricsInt.bottom = (int) (f19 + f13);
                }
            } catch (Exception unused) {
            }
        }
        int i16 = bounds.right;
        Rect rect = this.f12669h;
        return i16 + rect.left + rect.right;
    }

    @Override // com.alibaba.felin.optional.draweetext.a.b
    public final void release() {
        this.f12668g = false;
        this.f12666e = null;
        this.f12664c = null;
    }
}
