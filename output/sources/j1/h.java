package j1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f56863a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f56864b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f56865c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f56866d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f56867e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f56868f;

    public final void a(float f12, float f13, int i12, int i13, float[] fArr) {
        float f14 = fArr[0];
        float f15 = fArr[1];
        float f16 = (f12 - 0.5f) * 2.0f;
        float f17 = (f13 - 0.5f) * 2.0f;
        float f18 = f14 + this.f56865c;
        float f19 = f15 + this.f56866d;
        float f22 = (this.f56863a * f16) + f18;
        float f23 = (this.f56864b * f17) + f19;
        float radians = (float) Math.toRadians(this.f56868f);
        float radians2 = (float) Math.toRadians(this.f56867e);
        double d12 = radians;
        double d13 = i13 * f17;
        float fSin = (((float) ((Math.sin(d12) * ((double) ((-i12) * f16))) - (Math.cos(d12) * d13))) * radians2) + f22;
        float fCos = (radians2 * ((float) ((Math.cos(d12) * ((double) (i12 * f16))) - (Math.sin(d12) * d13)))) + f23;
        fArr[0] = fSin;
        fArr[1] = fCos;
    }
}
