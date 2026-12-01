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
    public final Paint f9381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f9382b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f9383c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f9384d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f9385e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f9386f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f9387g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f9388h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f9389i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f9390j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f9391k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f9392l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f9393m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f9394n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f9395o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final LABEL_STYLE f9396p = LABEL_STYLE.TRIANGLE_STYLE;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final LABEL_POS f9397q = LABEL_POS.LEFT_TOP;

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
        this.f9386f = typedArrayObtainStyledAttributes.getDimension(5, context.getResources().getDimensionPixelSize(2131165514));
        this.f9388h = typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
        this.f9387g = typedArrayObtainStyledAttributes.getDimension(2, context.getResources().getDimensionPixelSize(2131165511));
        this.f9389i = typedArrayObtainStyledAttributes.getDimension(4, 0.0f);
        int color = typedArrayObtainStyledAttributes.getColor(1, -16776961);
        int color2 = typedArrayObtainStyledAttributes.getColor(11, -1);
        int color3 = typedArrayObtainStyledAttributes.getColor(7, -1);
        float dimension = typedArrayObtainStyledAttributes.getDimension(12, context.getResources().getDimensionPixelSize(2131165513));
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(8, context.getResources().getDimensionPixelSize(2131165512));
        this.f9394n = typedArrayObtainStyledAttributes.getString(10);
        this.f9395o = typedArrayObtainStyledAttributes.getString(6);
        int i10 = typedArrayObtainStyledAttributes.getInt(13, 0);
        int i11 = typedArrayObtainStyledAttributes.getInt(9, 0);
        this.f9390j = typedArrayObtainStyledAttributes.getInt(0, -45);
        typedArrayObtainStyledAttributes.recycle();
        this.f9382b = new Rect();
        this.f9384d = new Rect();
        Paint paint = new Paint(1);
        this.f9381a = paint;
        paint.setColor(color2);
        Paint paint2 = this.f9381a;
        Paint.Align align = Paint.Align.CENTER;
        paint2.setTextAlign(align);
        this.f9381a.setTextSize(dimension);
        if (i10 == 1) {
            this.f9381a.setTypeface(Typeface.SANS_SERIF);
        } else if (i10 == 2) {
            this.f9381a.setTypeface(Typeface.DEFAULT_BOLD);
        }
        Paint paint3 = new Paint(1);
        this.f9383c = paint3;
        paint3.setColor(color3);
        this.f9383c.setTextAlign(align);
        this.f9383c.setTextSize(dimension2);
        if (i11 == 1) {
            this.f9383c.setTypeface(Typeface.SANS_SERIF);
        } else if (i11 == 2) {
            this.f9383c.setTypeface(Typeface.DEFAULT_BOLD);
        }
        Paint paint4 = new Paint(1);
        this.f9385e = paint4;
        paint4.setColor(color);
        a();
    }

    public final void a() {
        if (!TextUtils.isEmpty(this.f9394n)) {
            Paint paint = this.f9381a;
            String str = this.f9394n;
            paint.getTextBounds(str, 0, str.length(), this.f9382b);
        }
        if (!TextUtils.isEmpty(this.f9395o)) {
            Paint paint2 = this.f9383c;
            String str2 = this.f9395o;
            paint2.getTextBounds(str2, 0, str2.length(), this.f9384d);
        }
        LABEL_STYLE label_style = LABEL_STYLE.TRIANGLE_STYLE;
        LABEL_STYLE label_style2 = this.f9396p;
        if (label_style2 == label_style) {
            int iHeight = (int) (this.f9389i + this.f9386f + this.f9388h + this.f9387g + this.f9382b.height() + this.f9384d.height());
            this.f9392l = iHeight;
            this.f9391k = iHeight * 2;
        } else if (label_style2 == LABEL_STYLE.CIRCLR_STYLE) {
            this.f9393m = (this.f9384d.width() / 2) + 15;
        }
    }
}
