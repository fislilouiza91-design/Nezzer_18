package nj1;

import android.graphics.Paint;
import android.graphics.Path;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f63113i = new int[3];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final float[] f63114j = {0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f63115k = new int[4];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final float[] f63116l = {0.0f, 0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Paint f63117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final Paint f63118b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final Paint f63119c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f63120d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f63121e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f63122f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Path f63123g = new Path();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f63124h;

    public a() {
        Paint paint = new Paint();
        this.f63124h = paint;
        this.f63117a = new Paint();
        a(-16777216);
        paint.setColor(0);
        Paint paint2 = new Paint(4);
        this.f63118b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.f63119c = new Paint(paint2);
    }

    public final void a(int i12) {
        this.f63120d = o1.a.e(i12, 68);
        this.f63121e = o1.a.e(i12, 20);
        this.f63122f = o1.a.e(i12, 0);
        this.f63117a.setColor(this.f63120d);
    }
}
