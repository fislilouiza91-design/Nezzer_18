package qf;

import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.view.ViewGroup;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RectF f15454a = new RectF();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f15455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f15456c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ViewGroup f15457d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f15458e;

    public a(ViewGroup viewGroup) {
        Paint paint = new Paint();
        this.f15455b = paint;
        Paint paint2 = new Paint();
        this.f15456c = paint2;
        this.f15458e = 12.0f;
        this.f15457d = viewGroup;
        paint.setAntiAlias(true);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        paint2.setAntiAlias(true);
        paint2.setColor(-1);
    }
}
