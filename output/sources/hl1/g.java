package hl1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f55094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f55095b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f55096c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f55097d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f55098e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f55099f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f55100g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f55101h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f55102i;

    public g(float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, float f22) {
        this.f55094a = f12;
        this.f55095b = f15;
        this.f55096c = f18;
        this.f55097d = f13;
        this.f55098e = f16;
        this.f55099f = f19;
        this.f55100g = f14;
        this.f55101h = f17;
        this.f55102i = f22;
    }

    public static g a(float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19) {
        float f22 = ((f12 - f14) + f16) - f18;
        float f23 = ((f13 - f15) + f17) - f19;
        if (f22 == 0.0f && f23 == 0.0f) {
            return new g(f14 - f12, f16 - f14, f12, f15 - f13, f17 - f15, f13, 0.0f, 0.0f, 1.0f);
        }
        float f24 = f14 - f16;
        float f25 = f18 - f16;
        float f26 = f15 - f17;
        float f27 = f19 - f17;
        float f28 = (f24 * f27) - (f25 * f26);
        float f29 = ((f27 * f22) - (f25 * f23)) / f28;
        float f32 = ((f24 * f23) - (f22 * f26)) / f28;
        return new g((f29 * f14) + (f14 - f12), (f32 * f18) + (f18 - f12), f12, (f29 * f15) + (f15 - f13), (f32 * f19) + (f19 - f13), f13, f29, f32, 1.0f);
    }
}
