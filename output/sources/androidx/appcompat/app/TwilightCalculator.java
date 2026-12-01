package androidx.appcompat.app;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
class TwilightCalculator {
    private static final float ALTIDUTE_CORRECTION_CIVIL_TWILIGHT = -0.10471976f;
    private static final float C1 = 0.0334196f;
    private static final float C2 = 3.49066E-4f;
    private static final float C3 = 5.236E-6f;
    public static final int DAY = 0;
    private static final float DEGREES_TO_RADIANS = 0.017453292f;
    private static final float J0 = 9.0E-4f;
    public static final int NIGHT = 1;
    private static final float OBLIQUITY = 0.4092797f;
    private static final long UTC_2000 = 946728000000L;
    private static TwilightCalculator sInstance;
    public int state;
    public long sunrise;
    public long sunset;

    public static TwilightCalculator getInstance() {
        if (sInstance == null) {
            sInstance = new TwilightCalculator();
        }
        return sInstance;
    }

    public void calculateTwilight(long j12, double d12, double d13) {
        float f12 = (j12 - UTC_2000) / 8.64E7f;
        float f13 = (0.01720197f * f12) + 6.24006f;
        double d14 = f13;
        double dSin = (Math.sin(f13 * 3.0f) * 5.236000106378924E-6d) + (Math.sin(2.0f * f13) * 3.4906598739326E-4d) + (Math.sin(d14) * 0.03341960161924362d) + d14 + 1.796593063d + 3.141592653589793d;
        double d15 = (-d13) / 360.0d;
        double dSin2 = (Math.sin(2.0d * dSin) * (-0.0069d)) + (Math.sin(d14) * 0.0053d) + ((double) (Math.round(((double) (f12 - J0)) - d15) + J0)) + d15;
        double dAsin = Math.asin(Math.sin(0.4092797040939331d) * Math.sin(dSin));
        double d16 = 0.01745329238474369d * d12;
        double dSin3 = (Math.sin(-0.10471975803375244d) - (Math.sin(dAsin) * Math.sin(d16))) / (Math.cos(dAsin) * Math.cos(d16));
        if (dSin3 >= 1.0d) {
            this.state = 1;
            this.sunset = -1L;
            this.sunrise = -1L;
        } else {
            if (dSin3 <= -1.0d) {
                this.state = 0;
                this.sunset = -1L;
                this.sunrise = -1L;
                return;
            }
            double dAcos = (float) (Math.acos(dSin3) / 6.283185307179586d);
            this.sunset = Math.round((dSin2 + dAcos) * 8.64E7d) + UTC_2000;
            long jRound = Math.round((dSin2 - dAcos) * 8.64E7d) + UTC_2000;
            this.sunrise = jRound;
            if (jRound >= j12 || this.sunset <= j12) {
                this.state = 1;
            } else {
                this.state = 0;
            }
        }
    }
}
