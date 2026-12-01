package com.etao.feimagesearch.ui.tab;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import xf1.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AlphaBorderLayout extends FrameLayout {
    public LinearGradient a;
    public final Paint b;

    public AlphaBorderLayout(@NonNull Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        try {
            canvas.saveLayerAlpha(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, getWidth(), getHeight(), 255, 31);
            super.dispatchDraw(canvas);
            LinearGradient linearGradient = this.a;
            Paint paint = this.b;
            if (linearGradient == null) {
                LinearGradient linearGradient2 = new LinearGradient(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, getWidth() / 2, BitmapDescriptorFactory.HUE_RED, new int[]{0, -16777216}, new float[]{BitmapDescriptorFactory.HUE_RED, 0.229f}, Shader.TileMode.MIRROR);
                this.a = linearGradient2;
                paint.setShader(linearGradient2);
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            }
            canvas.drawRect(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, getWidth(), getHeight(), paint);
            canvas.restore();
        } catch (Throwable unused) {
            e.b("com.etao.feimagesearch.ui.tab.AlphaBorderLayout", "AlphaBorderLayout draw error");
        }
    }

    public AlphaBorderLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public AlphaBorderLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b = new Paint(1);
    }
}
