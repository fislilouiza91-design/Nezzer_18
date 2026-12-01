package com.aliexpress.component.photopickerv2.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.WindowManager;
import android.widget.ImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.photopickerv2.bean.ImageItem;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SuppressLint({"AppCompatCustomView"})
public class ShowTypeImageView extends ImageView {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int TYPE_GIF = 1;
    public static final int TYPE_IMAGECOUNT = 4;
    public static final int TYPE_LONG = 2;
    public static final int TYPE_NONE = 3;
    public static final int TYPE_VIDEO = 5;
    public String a;
    public boolean b;
    public Paint c;
    public Paint d;
    public Paint e;
    public Paint f;
    public RectF g;
    public Paint h;
    public Bitmap i;
    protected int imageType;

    public ShowTypeImageView(Context context) {
        super(context);
        this.imageType = 3;
        this.a = InitSecurityBridge.BLANK_STRING;
        this.b = false;
        a();
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1182777853")) {
            iSurgeon.surgeon$dispatch("-1182777853", new Object[]{this});
            return;
        }
        Paint paint = new Paint();
        this.c = paint;
        paint.setAntiAlias(true);
        this.c.setColor(Color.parseColor("#ffffff"));
        this.c.setAlpha(200);
        Paint paint2 = new Paint();
        this.d = paint2;
        paint2.setAntiAlias(true);
        this.d.setColor(Color.parseColor("#40000000"));
        Paint paint3 = new Paint();
        this.e = paint3;
        paint3.setAntiAlias(true);
        Paint paint4 = new Paint();
        this.f = paint4;
        paint4.setAntiAlias(true);
        this.f.setColor(Color.parseColor("#90000000"));
        this.f.setTextSize(sp(12.0f));
        this.f.setTypeface(Typeface.DEFAULT_BOLD);
        this.g = new RectF();
        Paint paint5 = new Paint();
        this.h = paint5;
        paint5.setAntiAlias(true);
        this.h.setStrokeWidth(dp(4.0f));
        this.h.setStyle(Paint.Style.STROKE);
        try {
            this.i = ((BitmapDrawable) getResources().getDrawable(2131689489)).getBitmap();
        } catch (Exception unused) {
        }
    }

    public int dp(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2035323916") ? ((Integer) iSurgeon.surgeon$dispatch("2035323916", new Object[]{this, Float.valueOf(f)})).intValue() : (int) TypedValue.applyDimension(1, f, getResources().getDisplayMetrics());
    }

    public int getScreenHeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2107400383")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-2107400383", new Object[]{this})).intValue();
        }
        WindowManager windowManager = (WindowManager) getContext().getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1533852789")) {
            iSurgeon.surgeon$dispatch("1533852789", new Object[]{this, canvas});
            return;
        }
        super.onDraw(canvas);
        if (this.b) {
            canvas.drawRect(CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, getWidth(), getHeight(), this.h);
        }
        if (this.imageType == 3) {
            return;
        }
        int width = getWidth();
        int height = getHeight();
        int i = this.imageType;
        if (i == 1) {
            int i2 = width >> 1;
            int i3 = height >> 1;
            canvas.drawCircle(i2, i3, width * 0.18f, this.c);
            canvas.drawText("GIF", i2 - dp(10.0f), dp(5.0f) + i3, this.f);
            return;
        }
        if (i == 2) {
            this.g.left = width - dp(30.0f);
            this.g.top = height - dp(20.0f);
            this.g.right = dp(3.0f) + width;
            RectF rectF = this.g;
            rectF.bottom = height;
            canvas.drawRoundRect(rectF, dp(3.0f), dp(3.0f), this.c);
            canvas.drawText("长图", width - dp(27.0f), height - dp(6.0f), this.f);
            return;
        }
        if (i != 4) {
            if (i == 5 && this.i != null) {
                canvas.drawRect(CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, width, height, this.d);
                Bitmap bitmap = this.i;
                canvas.drawBitmap(bitmap, (width - bitmap.getWidth()) >> 1, (height - this.i.getHeight()) >> 1, this.e);
                return;
            }
            return;
        }
        this.g.left = width - dp(30.0f);
        this.g.top = height - dp(20.0f);
        this.g.right = dp(3.0f) + width;
        RectF rectF2 = this.g;
        rectF2.bottom = height;
        canvas.drawRoundRect(rectF2, dp(3.0f), dp(3.0f), this.c);
        canvas.drawText(this.a, width - dp(27.0f), height - dp(6.0f), this.f);
    }

    public void setImageCountTip(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1386305032")) {
            iSurgeon.surgeon$dispatch("-1386305032", new Object[]{this, str});
            return;
        }
        this.a = str;
        this.imageType = 4;
        invalidate();
    }

    public void setSelect(boolean z, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1093312584")) {
            iSurgeon.surgeon$dispatch("1093312584", new Object[]{this, Boolean.valueOf(z), Integer.valueOf(i)});
            return;
        }
        this.b = z;
        this.h.setColor(i);
        invalidate();
    }

    public void setType(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "929573256")) {
            iSurgeon.surgeon$dispatch("929573256", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.imageType = i;
            invalidate();
        }
    }

    public void setTypeFromImage(ImageItem imageItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-998569600")) {
            iSurgeon.surgeon$dispatch("-998569600", new Object[]{this, imageItem});
            return;
        }
        if (this.imageType == 4) {
            return;
        }
        if (imageItem.isVideo()) {
            setType(5);
            return;
        }
        if (imageItem.isGif()) {
            setType(1);
        } else if (imageItem.isLongImage()) {
            setType(2);
        } else {
            setType(3);
        }
    }

    public int sp(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1830206115") ? ((Integer) iSurgeon.surgeon$dispatch("-1830206115", new Object[]{this, Float.valueOf(f)})).intValue() : (int) ((f * getContext().getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    public ShowTypeImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.imageType = 3;
        this.a = InitSecurityBridge.BLANK_STRING;
        this.b = false;
        a();
    }

    public ShowTypeImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.imageType = 3;
        this.a = InitSecurityBridge.BLANK_STRING;
        this.b = false;
        a();
    }
}
