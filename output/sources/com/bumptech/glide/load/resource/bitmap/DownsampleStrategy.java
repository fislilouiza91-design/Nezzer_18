package com.bumptech.glide.load.resource.bitmap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class DownsampleStrategy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f41699a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f41700b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f41701c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f f41702d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d f41703e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ef1.e<DownsampleStrategy> f41704f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final boolean f41705g;

    public enum SampleSizeRounding {
        MEMORY,
        QUALITY
    }

    public static class a extends DownsampleStrategy {
        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public final SampleSizeRounding a(int i12, int i13, int i14, int i15) {
            return SampleSizeRounding.QUALITY;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public final float b(int i12, int i13, int i14, int i15) {
            int iMin = Math.min(i13 / i15, i12 / i14);
            if (iMin == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(iMin);
        }
    }

    public static class b extends DownsampleStrategy {
        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public final SampleSizeRounding a(int i12, int i13, int i14, int i15) {
            return SampleSizeRounding.MEMORY;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public final float b(int i12, int i13, int i14, int i15) {
            int iCeil = (int) Math.ceil(Math.max(i13 / i15, i12 / i14));
            int iMax = Math.max(1, Integer.highestOneBit(iCeil));
            return 1.0f / (iMax << (iMax >= iCeil ? 0 : 1));
        }
    }

    public static class c extends DownsampleStrategy {
        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public final SampleSizeRounding a(int i12, int i13, int i14, int i15) {
            return b(i12, i13, i14, i15) == 1.0f ? SampleSizeRounding.QUALITY : DownsampleStrategy.f41699a.a(i12, i13, i14, i15);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public final float b(int i12, int i13, int i14, int i15) {
            return Math.min(1.0f, DownsampleStrategy.f41699a.b(i12, i13, i14, i15));
        }
    }

    public static class d extends DownsampleStrategy {
        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public final SampleSizeRounding a(int i12, int i13, int i14, int i15) {
            return SampleSizeRounding.QUALITY;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public final float b(int i12, int i13, int i14, int i15) {
            return Math.max(i14 / i12, i15 / i13);
        }
    }

    public static class e extends DownsampleStrategy {
        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public final SampleSizeRounding a(int i12, int i13, int i14, int i15) {
            return DownsampleStrategy.f41705g ? SampleSizeRounding.QUALITY : SampleSizeRounding.MEMORY;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public final float b(int i12, int i13, int i14, int i15) {
            if (DownsampleStrategy.f41705g) {
                return Math.min(i14 / i12, i15 / i13);
            }
            int iMax = Math.max(i13 / i15, i12 / i14);
            if (iMax == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(iMax);
        }
    }

    public static class f extends DownsampleStrategy {
        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public final SampleSizeRounding a(int i12, int i13, int i14, int i15) {
            return SampleSizeRounding.QUALITY;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public final float b(int i12, int i13, int i14, int i15) {
            return 1.0f;
        }
    }

    static {
        new a();
        new b();
        f41699a = new e();
        f41700b = new c();
        d dVar = new d();
        f41701c = dVar;
        f41702d = new f();
        f41703e = dVar;
        f41704f = ef1.e.a(dVar, "com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy");
        f41705g = true;
    }

    public abstract SampleSizeRounding a(int i12, int i13, int i14, int i15);

    public abstract float b(int i12, int i13, int i14, int i15);
}
