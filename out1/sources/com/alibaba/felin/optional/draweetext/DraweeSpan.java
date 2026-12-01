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
    public final com.alibaba.felin.optional.draweetext.a f10553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f10554b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BitmapDrawable f10555c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ColorDrawable f10556d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TextView f10557e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f10558f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f10559g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Rect f10560h;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Alignment {
    }

    public class a extends d<Bitmap> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Context f10561b;

        public a(Context context) {
            this.f10561b = context;
        }

        @Override // qe.e
        public final void c(Object obj) {
            try {
                DraweeSpan.this.c(new BitmapDrawable(this.f10561b.getResources(), (Bitmap) obj));
            } catch (Exception unused) {
            }
        }

        @Override // te.d, qe.e
        public final Context getContext() {
            return this.f10561b;
        }
    }

    public DraweeSpan(String str, int i10, int i11) {
        com.alibaba.felin.optional.draweetext.a aVar;
        ColorDrawable colorDrawable = new ColorDrawable(0);
        colorDrawable.setBounds(0, 0, i10, i11);
        super(4);
        this.f10560h = new Rect();
        new Point();
        this.f10558f = str;
        synchronized (com.alibaba.felin.optional.draweetext.a.class) {
            try {
                if (com.alibaba.felin.optional.draweetext.a.f10565d == null) {
                    com.alibaba.felin.optional.draweetext.a.f10565d = new com.alibaba.felin.optional.draweetext.a();
                }
                aVar = com.alibaba.felin.optional.draweetext.a.f10565d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f10553a = aVar;
        this.f10556d = colorDrawable;
        c cVar = new c(colorDrawable);
        this.f10554b = cVar;
        Rect bounds = colorDrawable.getBounds();
        if (bounds.right == 0 || bounds.bottom == 0) {
            cVar.setBounds(0, 0, colorDrawable.getIntrinsicWidth(), colorDrawable.getIntrinsicHeight());
        } else {
            cVar.setBounds(bounds);
        }
    }

    public final void a(@NonNull TextView textView) {
        this.f10559g = true;
        if (this.f10557e != textView) {
            c cVar = this.f10554b;
            cVar.setCallback(null);
            if (this.f10557e != null) {
                throw new IllegalStateException("has been attached to view:" + this.f10557e);
            }
            this.f10557e = textView;
            cVar.setCallback(textView);
        }
        com.alibaba.felin.optional.draweetext.a aVar = this.f10553a;
        aVar.getClass();
        com.alibaba.felin.optional.draweetext.a.a();
        aVar.f10566a.remove(this);
        g.n().q(new a(this.f10557e.getContext()), RequestParams.p().O0(this.f10558f).e(true));
    }

    public final void b() {
        if (this.f10559g) {
            c cVar = this.f10554b;
            cVar.setCallback(null);
            this.f10557e = null;
            cVar.a(this.f10556d);
            com.alibaba.felin.optional.draweetext.a aVar = this.f10553a;
            aVar.getClass();
            com.alibaba.felin.optional.draweetext.a.a();
            HashSet hashSet = aVar.f10566a;
            if (hashSet.add(this) && hashSet.size() == 1) {
                aVar.f10567b.post(aVar.f10568c);
            }
        }
    }

    public void c(BitmapDrawable bitmapDrawable) {
        if (this.f10555c != bitmapDrawable) {
            this.f10554b.a(bitmapDrawable);
            this.f10555c = bitmapDrawable;
        }
    }

    public final void d(int i10, int i11) {
        this.f10554b.setBounds(0, 0, i10, i11);
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i10, int i11, float f10, int i12, int i13, int i14, Paint paint) {
        float fHeight;
        try {
            c cVar = this.f10554b;
            Rect bounds = cVar.getBounds();
            int i15 = ((DynamicDrawableSpan) this).mVerticalAlignment;
            if (i15 == 1) {
                fHeight = i13 - bounds.height();
            } else if (i15 != 3) {
                fHeight = i15 != 4 ? i14 - bounds.height() : (((i14 - i12) - cVar.getBounds().bottom) / 2) + i12;
            } else {
                fHeight = i12;
            }
            canvas.save();
            canvas.translate(f10 + this.f10560h.left, fHeight);
            cVar.draw(canvas);
            canvas.restore();
        } catch (Exception unused) {
        }
    }

    @Override // android.text.style.DynamicDrawableSpan
    public final Drawable getDrawable() {
        return this.f10554b;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i10, int i11, Paint.FontMetricsInt fontMetricsInt) {
        Rect bounds = this.f10554b.getBounds();
        if (fontMetricsInt != null) {
            try {
                Paint.FontMetrics fontMetrics = paint.getFontMetrics();
                float f10 = fontMetrics.top - fontMetrics.ascent;
                float f11 = fontMetrics.bottom - fontMetrics.descent;
                int iHeight = bounds.height();
                int i12 = ((DynamicDrawableSpan) this).mVerticalAlignment;
                if (i12 == 1) {
                    int i13 = -iHeight;
                    fontMetricsInt.ascent = i13;
                    fontMetricsInt.top = (int) (i13 + f10);
                } else if (i12 == 3) {
                    float f12 = iHeight + fontMetrics.ascent;
                    fontMetricsInt.descent = (int) f12;
                    fontMetricsInt.bottom = (int) (f12 + f11);
                } else if (i12 != 4) {
                    float f13 = fontMetrics.descent - iHeight;
                    fontMetricsInt.ascent = (int) f13;
                    fontMetricsInt.top = (int) (f13 + f10);
                } else {
                    float f14 = fontMetrics.descent;
                    float f15 = f14 - ((f14 - fontMetrics.ascent) / 2.0f);
                    float f16 = f15 - (iHeight / 2);
                    float f17 = f15 + (iHeight / 2);
                    fontMetricsInt.ascent = (int) f16;
                    fontMetricsInt.top = (int) (f16 + f10);
                    fontMetricsInt.descent = (int) f17;
                    fontMetricsInt.bottom = (int) (f17 + f11);
                }
            } catch (Exception unused) {
            }
        }
        int i14 = bounds.right;
        Rect rect = this.f10560h;
        return i14 + rect.left + rect.right;
    }

    @Override // com.alibaba.felin.optional.draweetext.a.b
    public final void release() {
        this.f10559g = false;
        this.f10557e = null;
        this.f10555c = null;
    }
}
