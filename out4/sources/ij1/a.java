package ij1;

import android.content.Context;
import android.graphics.Color;
import android.util.TypedValue;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import lj1.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    public final boolean a;
    public final int b;
    public final int c;
    public final float d;

    public a(@NonNull Context context) {
        TypedValue typedValueA = b.a(2130969238, context);
        this.a = (typedValueA == null || typedValueA.type != 18 || typedValueA.data == 0) ? false : true;
        this.b = fj1.a.c(context, 2130969237, 0);
        this.c = fj1.a.c(context, 2130968962, 0);
        this.d = context.getResources().getDisplayMetrics().density;
    }

    @ColorInt
    public final int a(float f, @ColorInt int i) {
        if (!this.a || o1.a.e(i, 255) != this.c) {
            return i;
        }
        float f2 = this.d;
        float fMin = BitmapDescriptorFactory.HUE_RED;
        if (f2 > BitmapDescriptorFactory.HUE_RED && f > BitmapDescriptorFactory.HUE_RED) {
            fMin = Math.min(((((float) Math.log1p(f / f2)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
        }
        return o1.a.e(fj1.a.e(fMin, o1.a.e(i, 255), this.b), Color.alpha(i));
    }
}
