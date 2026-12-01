package com.t.u.dialog;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.felin.optional.gestrueimageview.GestureImageView;
import g.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ButtonFlat extends Button {
    TextView textButton;

    public ButtonFlat(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.t.u.dialog.Button
    public String getText() {
        return this.textButton.getText().toString();
    }

    @Override // com.t.u.dialog.Button
    public TextView getTextView() {
        return this.textButton;
    }

    @Override // com.t.u.dialog.Button
    public int makePressColor() {
        return Color.parseColor("#88DDDDDD");
    }

    @Override // com.t.u.dialog.CustomView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f48831x != -1.0f) {
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            paint.setColor(makePressColor());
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
            invalidate();
        }
    }

    @Override // com.t.u.dialog.Button
    public void setAttributes(AttributeSet attributeSet) {
        int attributeResourceValue = attributeSet.getAttributeResourceValue(GestureImageView.GLOBAL_NS, "text", -1);
        String string = attributeResourceValue != -1 ? getResources().getString(attributeResourceValue) : attributeSet.getAttributeValue(GestureImageView.GLOBAL_NS, "text");
        if (string != null) {
            TextView textView = new TextView(getContext());
            this.textButton = textView;
            textView.setText(string.toUpperCase());
            this.textButton.setTextColor(this.backgroundColor);
            this.textButton.setTypeface(null, 1);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13, -1);
            this.textButton.setLayoutParams(layoutParams);
            addView(this.textButton);
        }
        int attributeResourceValue2 = attributeSet.getAttributeResourceValue(GestureImageView.GLOBAL_NS, "background", -1);
        if (attributeResourceValue2 != -1) {
            setBackgroundColor(getResources().getColor(attributeResourceValue2));
            return;
        }
        int attributeIntValue = attributeSet.getAttributeIntValue(GestureImageView.GLOBAL_NS, "background", -1);
        this.background = attributeIntValue;
        if (attributeIntValue != -1) {
            setBackgroundColor(attributeIntValue);
        }
    }

    @Override // com.t.u.dialog.Button, android.view.View
    public void setBackgroundColor(int i12) {
        this.backgroundColor = i12;
        if (isEnabled()) {
            this.beforeBackground = this.backgroundColor;
        }
        this.textButton.setTextColor(i12);
    }

    @Override // com.t.u.dialog.Button
    public void setDefaultProperties() {
        this.minHeight = 36;
        this.minWidth = 88;
        this.rippleSize = 3;
        setMinimumHeight(b.a(36, getResources()));
        setMinimumWidth(b.a(this.minWidth, getResources()));
        setBackgroundResource(2131231056);
    }

    @Override // com.t.u.dialog.Button
    public void setText(String str) {
        this.textButton.setText(str.toUpperCase());
    }
}
