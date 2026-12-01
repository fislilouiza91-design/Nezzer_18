package nj1;

import android.graphics.Paint;
import android.graphics.Path;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class a {
    public static final int[] i = new int[3];
    public static final float[] j = {BitmapDescriptorFactory.HUE_RED, 0.5f, 1.0f};
    public static final int[] k = new int[4];
    public static final float[] l = {BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 0.5f, 1.0f};

    @NonNull
    public final Paint a;

    @NonNull
    public final Paint b;

    @NonNull
    public final Paint c;
    public int d;
    public int e;
    public int f;
    public final Path g = new Path();
    public final Paint h;

    public a() {
        Paint paint = new Paint();
        this.h = paint;
        this.a = new Paint();
        a(-16777216);
        paint.setColor(0);
        Paint paint2 = new Paint(4);
        this.b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.c = new Paint(paint2);
    }

    public final void a(int i2) {
        this.d = o1.a.e(i2, 68);
        this.e = o1.a.e(i2, 20);
        this.f = o1.a.e(i2, 0);
        this.a.setColor(this.d);
    }
}
