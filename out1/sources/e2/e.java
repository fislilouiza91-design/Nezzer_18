package e2;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f13006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f13007b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f13008c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f13009d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f13010e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double f13011f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public double f13012g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public double f13013h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public double f13014i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b.g f13015j;

    public e() {
        this.f13006a = Math.sqrt(1500.0d);
        this.f13007b = 0.5d;
        this.f13008c = false;
        this.f13014i = Double.MAX_VALUE;
        this.f13015j = new b.g();
    }

    public final b.g a(long j10, double d10, double d11) {
        double dSin;
        double dCos;
        if (!this.f13008c) {
            if (this.f13014i == Double.MAX_VALUE) {
                throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
            }
            double d12 = this.f13007b;
            if (d12 > 1.0d) {
                double d13 = this.f13006a;
                this.f13011f = (Math.sqrt((d12 * d12) - 1.0d) * d13) + ((-d12) * d13);
                double d14 = this.f13007b;
                double d15 = this.f13006a;
                this.f13012g = ((-d14) * d15) - (Math.sqrt((d14 * d14) - 1.0d) * d15);
            } else if (d12 >= 0.0d && d12 < 1.0d) {
                this.f13013h = Math.sqrt(1.0d - (d12 * d12)) * this.f13006a;
            }
            this.f13008c = true;
        }
        double d16 = j10 / 1000.0d;
        double d17 = d10 - this.f13014i;
        double d18 = this.f13007b;
        if (d18 > 1.0d) {
            double d19 = this.f13012g;
            double d20 = ((d19 * d17) - d11) / (d19 - this.f13011f);
            double d21 = d17 - d20;
            dSin = (Math.pow(2.718281828459045d, this.f13011f * d16) * d20) + (Math.pow(2.718281828459045d, d19 * d16) * d21);
            double d22 = this.f13012g;
            double dPow = Math.pow(2.718281828459045d, d22 * d16) * d21 * d22;
            double d23 = this.f13011f;
            dCos = (Math.pow(2.718281828459045d, d23 * d16) * d20 * d23) + dPow;
        } else if (d18 == 1.0d) {
            double d24 = this.f13006a;
            double d25 = (d24 * d17) + d11;
            double d26 = (d25 * d16) + d17;
            double dPow2 = Math.pow(2.718281828459045d, (-d24) * d16) * d26;
            double dPow3 = Math.pow(2.718281828459045d, (-this.f13006a) * d16) * d26;
            double d27 = -this.f13006a;
            dCos = (Math.pow(2.718281828459045d, d27 * d16) * d25) + (dPow3 * d27);
            dSin = dPow2;
        } else {
            double d28 = 1.0d / this.f13013h;
            double d29 = this.f13006a;
            double d30 = ((d18 * d29 * d17) + d11) * d28;
            dSin = ((Math.sin(this.f13013h * d16) * d30) + (Math.cos(this.f13013h * d16) * d17)) * Math.pow(2.718281828459045d, (-d18) * d29 * d16);
            double d31 = this.f13006a;
            double d32 = this.f13007b;
            double d33 = (-d31) * dSin * d32;
            double dPow4 = Math.pow(2.718281828459045d, (-d32) * d31 * d16);
            double d34 = this.f13013h;
            double dSin2 = Math.sin(d34 * d16) * (-d34) * d17;
            double d35 = this.f13013h;
            dCos = (((Math.cos(d35 * d16) * d30 * d35) + dSin2) * dPow4) + d33;
        }
        float f10 = (float) (dSin + this.f13014i);
        b.g gVar = this.f13015j;
        gVar.f13002a = f10;
        gVar.f13003b = (float) dCos;
        return gVar;
    }

    public e(float f10) {
        this.f13006a = Math.sqrt(1500.0d);
        this.f13007b = 0.5d;
        this.f13008c = false;
        this.f13015j = new b.g();
        this.f13014i = f10;
    }
}
