package com.alibaba.felin.core.quickscroll;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class HoloPin extends RelativeLayout implements b {
    public static final int GREY_LIGHT = Color.parseColor("#f0888888");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f12044a;

    public HoloPin(Context context) {
        super(context);
        setVisibility(4);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(11);
        setLayoutParams(layoutParams);
        this.f12044a = new TextView(context);
        this.f12044a.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        this.f12044a.setTextColor(-1);
        this.f12044a.setGravity(17);
        this.f12044a.setBackgroundColor(GREY_LIGHT);
        this.f12044a.setTextSize(1, 32.0f);
        addView(this.f12044a);
        View holoPinIndicatorView = new HoloPinIndicatorView(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(d.a(context, 10.0f), -2);
        layoutParams2.addRule(6, 200);
        layoutParams2.addRule(8, 200);
        layoutParams2.addRule(1, 200);
        holoPinIndicatorView.setLayoutParams(layoutParams2);
        addView(holoPinIndicatorView);
    }

    @Override // com.alibaba.felin.core.quickscroll.b
    public TextView getTextView() {
        return this.f12044a;
    }

    public class HoloPinIndicatorView extends View {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f12045a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Paint f12046b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Path f12047c;

        public HoloPinIndicatorView(Context context) {
            super(context);
            this.f12045a = Color.argb(224, 66, 66, 66);
            a();
        }

        public final void a() {
            this.f12047c = new Path();
            Paint paint = new Paint();
            this.f12046b = paint;
            paint.setAntiAlias(true);
            this.f12046b.setStyle(Paint.Style.FILL);
            setColor(this.f12045a);
        }

        @Override // android.view.View
        public void onDraw(Canvas canvas) {
            canvas.drawPath(this.f12047c, this.f12046b);
            super.onDraw(canvas);
        }

        @Override // android.view.View
        public void onLayout(boolean z12, int i12, int i13, int i14, int i15) {
            if (z12) {
                this.f12047c.reset();
                this.f12047c.moveTo(0.0f, getHeight());
                this.f12047c.lineTo(getWidth(), getHeight() / 2);
                this.f12047c.lineTo(0.0f, 0.0f);
                this.f12047c.close();
            }
            super.onLayout(z12, i12, i13, i14, i15);
        }

        public void setColor(int i12) {
            this.f12046b.setColor(i12);
        }

        public HoloPinIndicatorView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f12045a = Color.argb(224, 66, 66, 66);
            a();
        }

        public HoloPinIndicatorView(Context context, AttributeSet attributeSet, int i12) {
            super(context, attributeSet, i12);
            this.f12045a = Color.argb(224, 66, 66, 66);
            a();
        }
    }

    public HoloPin(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
