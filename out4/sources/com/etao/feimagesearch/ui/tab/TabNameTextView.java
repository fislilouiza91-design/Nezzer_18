package com.etao.feimagesearch.ui.tab;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.Shader;
import android.text.TextPaint;
import androidx.annotation.ColorInt;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import xf1.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class TabNameTextView extends AppCompatTextView {
    public boolean a;
    public LinearGradient b;
    public TextPaint c;
    public final Rect d;
    public int e;
    public int f;
    public int g;

    public TabNameTextView(Context context) {
        super(context);
        this.a = false;
        this.d = new Rect();
        this.e = -1;
        this.f = -1;
        this.g = -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDraw(Canvas canvas) {
        Rect rect = this.d;
        try {
            this.c = getPaint();
            String string = getText().toString();
            this.c.getTextBounds(string, 0, string.length(), rect);
            if (this.a) {
                if (this.b == null) {
                    this.b = new LinearGradient(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, getMeasuredWidth(), BitmapDescriptorFactory.HUE_RED, new int[]{this.e, this.f}, (float[]) null, Shader.TileMode.REPEAT);
                }
                this.c.setShader(this.b);
            } else {
                this.c.setShader(null);
                this.c.setColor(this.g);
            }
            canvas.drawText(string, (getMeasuredWidth() / 2) - (rect.width() / 2), (getMeasuredHeight() / 2) + (rect.height() / 2), this.c);
        } catch (Throwable unused) {
            e.b("com.etao.feimagesearch.ui.tab.TabNameTextView", "TabNameTextView draw error");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTabSelected(boolean z) {
        if (this.a != z) {
            this.a = z;
            invalidate();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void updateColors(@ColorInt int i, @ColorInt int i2, @ColorInt int i3) {
        this.e = i;
        this.f = i2;
        this.g = i3;
        this.b = null;
        invalidate();
    }
}
