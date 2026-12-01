package e2;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f51860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f51861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f51862c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f51863d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f51864e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double f51865f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public double f51866g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public double f51867h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public double f51868i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b.g f51869j;

    public e() {
        this.f51860a = Math.sqrt(1500.0d);
        this.f51861b = 0.5d;
        this.f51862c = false;
        this.f51868i = Double.MAX_VALUE;
        this.f51869j = new b.g();
    }

    public final b.g a(long j12, double d12, double d13) {
        double dSin;
        double dCos;
        if (!this.f51862c) {
            if (this.f51868i == Double.MAX_VALUE) {
                throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
            }
            double d14 = this.f51861b;
            if (d14 > 1.0d) {
                double d15 = this.f51860a;
                this.f51865f = (Math.sqrt((d14 * d14) - 1.0d) * d15) + ((-d14) * d15);
                double d16 = this.f51861b;
                double d17 = this.f51860a;
                this.f51866g = ((-d16) * d17) - (Math.sqrt((d16 * d16) - 1.0d) * d17);
            } else if (d14 >= 0.0d && d14 < 1.0d) {
                this.f51867h = Math.sqrt(1.0d - (d14 * d14)) * this.f51860a;
            }
            this.f51862c = true;
        }
        double d18 = j12 / 1000.0d;
        double d19 = d12 - this.f51868i;
        double d22 = this.f51861b;
        if (d22 > 1.0d) {
            double d23 = this.f51866g;
            double d24 = ((d23 * d19) - d13) / (d23 - this.f51865f);
            double d25 = d19 - d24;
            dSin = (Math.pow(2.718281828459045d, this.f51865f * d18) * d24) + (Math.pow(2.718281828459045d, d23 * d18) * d25);
            double d26 = this.f51866g;
            double dPow = Math.pow(2.718281828459045d, d26 * d18) * d25 * d26;
            double d27 = this.f51865f;
            dCos = (Math.pow(2.718281828459045d, d27 * d18) * d24 * d27) + dPow;
        } else if (d22 == 1.0d) {
            double d28 = this.f51860a;
            double d29 = (d28 * d19) + d13;
            double d32 = (d29 * d18) + d19;
            double dPow2 = Math.pow(2.718281828459045d, (-d28) * d18) * d32;
            double dPow3 = Math.pow(2.718281828459045d, (-this.f51860a) * d18) * d32;
            double d33 = -this.f51860a;
            dCos = (Math.pow(2.718281828459045d, d33 * d18) * d29) + (dPow3 * d33);
            dSin = dPow2;
        } else {
            double d34 = 1.0d / this.f51867h;
            double d35 = this.f51860a;
            double d36 = ((d22 * d35 * d19) + d13) * d34;
            dSin = ((Math.sin(this.f51867h * d18) * d36) + (Math.cos(this.f51867h * d18) * d19)) * Math.pow(2.718281828459045d, (-d22) * d35 * d18);
            double d37 = this.f51860a;
            double d38 = this.f51861b;
            double d39 = (-d37) * dSin * d38;
            double dPow4 = Math.pow(2.718281828459045d, (-d38) * d37 * d18);
            double d42 = this.f51867h;
            double dSin2 = Math.sin(d42 * d18) * (-d42) * d19;
            double d43 = this.f51867h;
            dCos = (((Math.cos(d43 * d18) * d36 * d43) + dSin2) * dPow4) + d39;
        }
        float f12 = (float) (dSin + this.f51868i);
        b.g gVar = this.f51869j;
        gVar.f51856a = f12;
        gVar.f51857b = (float) dCos;
        return gVar;
    }

    public e(float f12) {
        this.f51860a = Math.sqrt(1500.0d);
        this.f51861b = 0.5d;
        this.f51862c = false;
        this.f51869j = new b.g();
        this.f51868i = f12;
    }
}
