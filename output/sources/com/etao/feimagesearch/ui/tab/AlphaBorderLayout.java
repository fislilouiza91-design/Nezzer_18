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
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import xf1.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AlphaBorderLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LinearGradient f42199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f42200b;

    public AlphaBorderLayout(@NonNull Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        try {
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), CommonSearchBar.STROKE_ALPHA_OPAQUE, 31);
            super.dispatchDraw(canvas);
            LinearGradient linearGradient = this.f42199a;
            Paint paint = this.f42200b;
            if (linearGradient == null) {
                LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, getWidth() / 2, 0.0f, new int[]{0, -16777216}, new float[]{0.0f, 0.229f}, Shader.TileMode.MIRROR);
                this.f42199a = linearGradient2;
                paint.setShader(linearGradient2);
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            }
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
            canvas.restore();
        } catch (Throwable unused) {
            e.b("com.etao.feimagesearch.ui.tab.AlphaBorderLayout", "AlphaBorderLayout draw error");
        }
    }

    public AlphaBorderLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public AlphaBorderLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f42200b = new Paint(1);
    }
}
