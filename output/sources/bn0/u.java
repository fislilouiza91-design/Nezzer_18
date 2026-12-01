package bn0;

import android.graphics.Camera;
import android.graphics.Matrix;
import android.view.animation.Animation;
import android.view.animation.Transformation;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class u extends Animation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f6045a = 360.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f6046b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f6047c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Camera f6048d;

    public u(float f12, float f13) {
        this.f6046b = f12;
        this.f6047c = f13;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f12, Transformation transformation) {
        float fA = androidx.appcompat.graphics.drawable.a.a(this.f6045a, 0.0f, f12, 0.0f);
        Camera camera = this.f6048d;
        Matrix matrix = transformation.getMatrix();
        camera.save();
        camera.rotateY(fA);
        camera.getMatrix(matrix);
        camera.restore();
        float f13 = this.f6046b;
        float f14 = this.f6047c;
        matrix.preTranslate(-f13, -f14);
        matrix.postTranslate(f13, f14);
    }

    @Override // android.view.animation.Animation
    public final void initialize(int i12, int i13, int i14, int i15) {
        super.initialize(i12, i13, i14, i15);
        this.f6048d = new Camera();
    }
}
