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
import com.aliexpress.component.photopickerv2.bean.ImageItem;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;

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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f26815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f26816b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Paint f26817c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Paint f26818d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Paint f26819e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Paint f26820f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public RectF f26821g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Paint f26822h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Bitmap f26823i;
    protected int imageType;

    public ShowTypeImageView(Context context) {
        super(context);
        this.imageType = 3;
        this.f26815a = "";
        this.f26816b = false;
        a();
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1182777853")) {
            iSurgeon.surgeon$dispatch("-1182777853", new Object[]{this});
            return;
        }
        Paint paint = new Paint();
        this.f26817c = paint;
        paint.setAntiAlias(true);
        this.f26817c.setColor(Color.parseColor("#ffffff"));
        this.f26817c.setAlpha(200);
        Paint paint2 = new Paint();
        this.f26818d = paint2;
        paint2.setAntiAlias(true);
        this.f26818d.setColor(Color.parseColor("#40000000"));
        Paint paint3 = new Paint();
        this.f26819e = paint3;
        paint3.setAntiAlias(true);
        Paint paint4 = new Paint();
        this.f26820f = paint4;
        paint4.setAntiAlias(true);
        this.f26820f.setColor(Color.parseColor("#90000000"));
        this.f26820f.setTextSize(sp(12.0f));
        this.f26820f.setTypeface(Typeface.DEFAULT_BOLD);
        this.f26821g = new RectF();
        Paint paint5 = new Paint();
        this.f26822h = paint5;
        paint5.setAntiAlias(true);
        this.f26822h.setStrokeWidth(dp(4.0f));
        this.f26822h.setStyle(Paint.Style.STROKE);
        try {
            this.f26823i = ((BitmapDrawable) getResources().getDrawable(2131689489)).getBitmap();
        } catch (Exception unused) {
        }
    }

    public int dp(float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2035323916") ? ((Integer) iSurgeon.surgeon$dispatch("2035323916", new Object[]{this, Float.valueOf(f12)})).intValue() : (int) TypedValue.applyDimension(1, f12, getResources().getDisplayMetrics());
    }

    public int getScreenHeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2107400383")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-2107400383", new Object[]{this})).intValue();
        }
        WindowManager windowManager = (WindowManager) getContext().getSystemService(AKPopConfig.ATTACH_MODE_WINDOW);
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
        if (this.f26816b) {
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.f26822h);
        }
        if (this.imageType == 3) {
            return;
        }
        int width = getWidth();
        int height = getHeight();
        int i12 = this.imageType;
        if (i12 == 1) {
            int i13 = width >> 1;
            int i14 = height >> 1;
            canvas.drawCircle(i13, i14, width * 0.18f, this.f26817c);
            canvas.drawText("GIF", i13 - dp(10.0f), dp(5.0f) + i14, this.f26820f);
            return;
        }
        if (i12 == 2) {
            this.f26821g.left = width - dp(30.0f);
            this.f26821g.top = height - dp(20.0f);
            this.f26821g.right = dp(3.0f) + width;
            RectF rectF = this.f26821g;
            rectF.bottom = height;
            canvas.drawRoundRect(rectF, dp(3.0f), dp(3.0f), this.f26817c);
            canvas.drawText("长图", width - dp(27.0f), height - dp(6.0f), this.f26820f);
            return;
        }
        if (i12 != 4) {
            if (i12 == 5 && this.f26823i != null) {
                canvas.drawRect(0.0f, 0.0f, width, height, this.f26818d);
                Bitmap bitmap = this.f26823i;
                canvas.drawBitmap(bitmap, (width - bitmap.getWidth()) >> 1, (height - this.f26823i.getHeight()) >> 1, this.f26819e);
                return;
            }
            return;
        }
        this.f26821g.left = width - dp(30.0f);
        this.f26821g.top = height - dp(20.0f);
        this.f26821g.right = dp(3.0f) + width;
        RectF rectF2 = this.f26821g;
        rectF2.bottom = height;
        canvas.drawRoundRect(rectF2, dp(3.0f), dp(3.0f), this.f26817c);
        canvas.drawText(this.f26815a, width - dp(27.0f), height - dp(6.0f), this.f26820f);
    }

    public void setImageCountTip(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1386305032")) {
            iSurgeon.surgeon$dispatch("-1386305032", new Object[]{this, str});
            return;
        }
        this.f26815a = str;
        this.imageType = 4;
        invalidate();
    }

    public void setSelect(boolean z12, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1093312584")) {
            iSurgeon.surgeon$dispatch("1093312584", new Object[]{this, Boolean.valueOf(z12), Integer.valueOf(i12)});
            return;
        }
        this.f26816b = z12;
        this.f26822h.setColor(i12);
        invalidate();
    }

    public void setType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "929573256")) {
            iSurgeon.surgeon$dispatch("929573256", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.imageType = i12;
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

    public int sp(float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1830206115") ? ((Integer) iSurgeon.surgeon$dispatch("-1830206115", new Object[]{this, Float.valueOf(f12)})).intValue() : (int) ((f12 * getContext().getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    public ShowTypeImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.imageType = 3;
        this.f26815a = "";
        this.f26816b = false;
        a();
    }

    public ShowTypeImageView(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.imageType = 3;
        this.f26815a = "";
        this.f26816b = false;
        a();
    }
}
