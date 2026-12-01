package com.t.u.dialog;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import g.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class Button extends CustomView {
    static final String ANDROIDXML = "http://schemas.android.com/apk/res/android";
    int background;
    int backgroundColor;
    boolean clickAfterRipple;
    int minHeight;
    int minWidth;
    View.OnClickListener onClickListener;
    float radius;
    Integer rippleColor;
    int rippleSize;
    float rippleSpeed;
    TextView textButton;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    float f48831x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    float f48832y;

    public Button(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.rippleSpeed = 12.0f;
        this.rippleSize = 3;
        this.clickAfterRipple = true;
        this.backgroundColor = Color.parseColor("#1E88E5");
        this.f48831x = -1.0f;
        this.f48832y = -1.0f;
        this.radius = -1.0f;
        setDefaultProperties();
        this.clickAfterRipple = attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res-auto", "animate", true);
        setAttributes(attributeSet);
        this.beforeBackground = this.backgroundColor;
        if (this.rippleColor == null) {
            this.rippleColor = Integer.valueOf(makePressColor());
        }
    }

    public float getRippleSpeed() {
        return this.rippleSpeed;
    }

    public String getText() {
        return this.textButton.getText().toString();
    }

    public TextView getTextView() {
        return this.textButton;
    }

    public Bitmap makeCircle() {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getWidth() - b.a(6.0f, getResources()), getHeight() - b.a(7.0f, getResources()), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawARGB(0, 0, 0, 0);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(this.rippleColor.intValue());
        canvas.drawCircle(this.f48831x, this.f48832y, this.radius, paint);
        if (this.radius > getHeight() / this.rippleSize) {
            this.radius += this.rippleSpeed;
        }
        if (this.radius >= getWidth()) {
            this.f48831x = -1.0f;
            this.f48832y = -1.0f;
            this.radius = getHeight() / this.rippleSize;
            View.OnClickListener onClickListener = this.onClickListener;
            if (onClickListener != null && this.clickAfterRipple) {
                onClickListener.onClick(this);
            }
        }
        return bitmapCreateBitmap;
    }

    public int makePressColor() {
        int i12 = this.backgroundColor;
        int i13 = (i12 >> 16) & CommonSearchBar.STROKE_ALPHA_OPAQUE;
        int i14 = (i12 >> 8) & CommonSearchBar.STROKE_ALPHA_OPAQUE;
        int i15 = i12 & CommonSearchBar.STROKE_ALPHA_OPAQUE;
        int i16 = i13 - 30;
        if (i16 < 0) {
            i16 = 0;
        }
        int i17 = i14 - 30;
        if (i17 < 0) {
            i17 = 0;
        }
        int i18 = i15 - 30;
        return Color.rgb(i16, i17, i18 >= 0 ? i18 : 0);
    }

    @Override // android.view.View
    public void onFocusChanged(boolean z12, int i12, Rect rect) {
        if (z12) {
            return;
        }
        this.f48831x = -1.0f;
        this.f48832y = -1.0f;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        View.OnClickListener onClickListener;
        invalidate();
        if (isEnabled()) {
            this.isLastTouch = true;
            if (motionEvent.getAction() == 0) {
                this.radius = getHeight() / this.rippleSize;
                this.f48831x = motionEvent.getX();
                this.f48832y = motionEvent.getY();
            } else if (motionEvent.getAction() == 2) {
                this.radius = getHeight() / this.rippleSize;
                this.f48831x = motionEvent.getX();
                this.f48832y = motionEvent.getY();
                if (motionEvent.getX() > getWidth() || motionEvent.getX() < 0.0f || motionEvent.getY() > getHeight() || motionEvent.getY() < 0.0f) {
                    this.isLastTouch = false;
                    this.f48831x = -1.0f;
                    this.f48832y = -1.0f;
                }
            } else if (motionEvent.getAction() == 1) {
                if (motionEvent.getX() > getWidth() || motionEvent.getX() < 0.0f || motionEvent.getY() > getHeight() || motionEvent.getY() < 0.0f) {
                    this.isLastTouch = false;
                    this.f48831x = -1.0f;
                    this.f48832y = -1.0f;
                } else {
                    this.radius += 1.0f;
                    if (!this.clickAfterRipple && (onClickListener = this.onClickListener) != null) {
                        onClickListener.onClick(this);
                    }
                }
            } else if (motionEvent.getAction() == 3) {
                this.isLastTouch = false;
                this.f48831x = -1.0f;
                this.f48832y = -1.0f;
            }
        }
        return true;
    }

    public abstract void setAttributes(AttributeSet attributeSet);

    @Override // android.view.View
    public void setBackgroundColor(int i12) {
        this.backgroundColor = i12;
        if (isEnabled()) {
            this.beforeBackground = this.backgroundColor;
        }
        try {
            ((GradientDrawable) ((LayerDrawable) getBackground()).findDrawableByLayerId(2131366358)).setColor(this.backgroundColor);
            this.rippleColor = Integer.valueOf(makePressColor());
        } catch (Exception unused) {
        }
    }

    public void setDefaultProperties() {
        setMinimumHeight(b.a(this.minHeight, getResources()));
        setMinimumWidth(b.a(this.minWidth, getResources()));
        setBackgroundResource(this.background);
        setBackgroundColor(this.backgroundColor);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.onClickListener = onClickListener;
    }

    public void setRippleSpeed(float f12) {
        this.rippleSpeed = f12;
    }

    public void setText(String str) {
        this.textButton.setText(str);
    }

    public void setTextColor(int i12) {
        this.textButton.setTextColor(i12);
    }
}
