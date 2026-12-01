package com.alibaba.felin.core.badge;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.aliexpress.app.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class FelinLabelViewHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f11490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f11491b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f11492c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f11493d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f11494e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f11495f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f11496g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f11497h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f11498i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f11499j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f11500k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f11501l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f11502m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f11503n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f11504o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final LABEL_STYLE f11505p = LABEL_STYLE.TRIANGLE_STYLE;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final LABEL_POS f11506q = LABEL_POS.LEFT_TOP;

    public enum LABEL_POS {
        LEFT_TOP,
        RIGHT_TOP,
        LEFT_BOTTOM,
        RIGHT_BOTTOM
    }

    public enum LABEL_STYLE {
        TRIANGLE_STYLE,
        CIRCLR_STYLE
    }

    public FelinLabelViewHelper(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.P0);
        this.f11495f = typedArrayObtainStyledAttributes.getDimension(5, context.getResources().getDimensionPixelSize(2131165514));
        this.f11497h = typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
        this.f11496g = typedArrayObtainStyledAttributes.getDimension(2, context.getResources().getDimensionPixelSize(2131165511));
        this.f11498i = typedArrayObtainStyledAttributes.getDimension(4, 0.0f);
        int color = typedArrayObtainStyledAttributes.getColor(1, -16776961);
        int color2 = typedArrayObtainStyledAttributes.getColor(11, -1);
        int color3 = typedArrayObtainStyledAttributes.getColor(7, -1);
        float dimension = typedArrayObtainStyledAttributes.getDimension(12, context.getResources().getDimensionPixelSize(2131165513));
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(8, context.getResources().getDimensionPixelSize(2131165512));
        this.f11503n = typedArrayObtainStyledAttributes.getString(10);
        this.f11504o = typedArrayObtainStyledAttributes.getString(6);
        int i12 = typedArrayObtainStyledAttributes.getInt(13, 0);
        int i13 = typedArrayObtainStyledAttributes.getInt(9, 0);
        this.f11499j = typedArrayObtainStyledAttributes.getInt(0, -45);
        typedArrayObtainStyledAttributes.recycle();
        this.f11491b = new Rect();
        this.f11493d = new Rect();
        Paint paint = new Paint(1);
        this.f11490a = paint;
        paint.setColor(color2);
        Paint paint2 = this.f11490a;
        Paint.Align align = Paint.Align.CENTER;
        paint2.setTextAlign(align);
        this.f11490a.setTextSize(dimension);
        if (i12 == 1) {
            this.f11490a.setTypeface(Typeface.SANS_SERIF);
        } else if (i12 == 2) {
            this.f11490a.setTypeface(Typeface.DEFAULT_BOLD);
        }
        Paint paint3 = new Paint(1);
        this.f11492c = paint3;
        paint3.setColor(color3);
        this.f11492c.setTextAlign(align);
        this.f11492c.setTextSize(dimension2);
        if (i13 == 1) {
            this.f11492c.setTypeface(Typeface.SANS_SERIF);
        } else if (i13 == 2) {
            this.f11492c.setTypeface(Typeface.DEFAULT_BOLD);
        }
        Paint paint4 = new Paint(1);
        this.f11494e = paint4;
        paint4.setColor(color);
        a();
    }

    public final void a() {
        if (!TextUtils.isEmpty(this.f11503n)) {
            Paint paint = this.f11490a;
            String str = this.f11503n;
            paint.getTextBounds(str, 0, str.length(), this.f11491b);
        }
        if (!TextUtils.isEmpty(this.f11504o)) {
            Paint paint2 = this.f11492c;
            String str2 = this.f11504o;
            paint2.getTextBounds(str2, 0, str2.length(), this.f11493d);
        }
        LABEL_STYLE label_style = LABEL_STYLE.TRIANGLE_STYLE;
        LABEL_STYLE label_style2 = this.f11505p;
        if (label_style2 == label_style) {
            int iHeight = (int) (this.f11498i + this.f11495f + this.f11497h + this.f11496g + this.f11491b.height() + this.f11493d.height());
            this.f11501l = iHeight;
            this.f11500k = iHeight * 2;
        } else if (label_style2 == LABEL_STYLE.CIRCLR_STYLE) {
            this.f11502m = (this.f11493d.width() / 2) + 15;
        }
    }
}
