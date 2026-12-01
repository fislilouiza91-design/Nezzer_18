package qf;

import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.view.ViewGroup;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RectF f66425a = new RectF();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f66426b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f66427c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ViewGroup f66428d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f66429e;

    public a(ViewGroup viewGroup) {
        Paint paint = new Paint();
        this.f66426b = paint;
        Paint paint2 = new Paint();
        this.f66427c = paint2;
        this.f66429e = 12.0f;
        this.f66428d = viewGroup;
        paint.setAntiAlias(true);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        paint2.setAntiAlias(true);
        paint2.setColor(-1);
    }
}
