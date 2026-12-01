package com.squareup.picasso;

import java.io.PrintWriter;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f48815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f48816b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f48817c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f48818d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f48819e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f48820f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f48821g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f48822h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f48823i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f48824j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f48825k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f48826l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f48827m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final long f48828n;

    public t(int i12, int i13, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, int i14, int i15, int i16, long j22) {
        this.f48815a = i12;
        this.f48816b = i13;
        this.f48817c = j12;
        this.f48818d = j13;
        this.f48819e = j14;
        this.f48820f = j15;
        this.f48821g = j16;
        this.f48822h = j17;
        this.f48823i = j18;
        this.f48824j = j19;
        this.f48825k = i14;
        this.f48826l = i15;
        this.f48827m = i16;
        this.f48828n = j22;
    }

    public final void a(PrintWriter printWriter) {
        printWriter.println("===============BEGIN PICASSO STATS ===============");
        printWriter.println("Memory Cache Stats");
        printWriter.print("  Max Cache Size: ");
        int i12 = this.f48815a;
        printWriter.println(i12);
        printWriter.print("  Cache Size: ");
        int i13 = this.f48816b;
        printWriter.println(i13);
        printWriter.print("  Cache % Full: ");
        printWriter.println((int) Math.ceil((i13 / i12) * 100.0f));
        printWriter.print("  Cache Hits: ");
        printWriter.println(this.f48817c);
        printWriter.print("  Cache Misses: ");
        printWriter.println(this.f48818d);
        printWriter.println("Network Stats");
        printWriter.print("  Download Count: ");
        printWriter.println(this.f48825k);
        printWriter.print("  Total Download Size: ");
        printWriter.println(this.f48819e);
        printWriter.print("  Average Download Size: ");
        printWriter.println(this.f48822h);
        printWriter.println("Bitmap Stats");
        printWriter.print("  Total Bitmaps Decoded: ");
        printWriter.println(this.f48826l);
        printWriter.print("  Total Bitmap Size: ");
        printWriter.println(this.f48820f);
        printWriter.print("  Total Transformed Bitmaps: ");
        printWriter.println(this.f48827m);
        printWriter.print("  Total Transformed Bitmap Size: ");
        printWriter.println(this.f48821g);
        printWriter.print("  Average Bitmap Size: ");
        printWriter.println(this.f48823i);
        printWriter.print("  Average Transformed Bitmap Size: ");
        printWriter.println(this.f48824j);
        printWriter.println("===============END PICASSO STATS ===============");
        printWriter.flush();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("StatsSnapshot{maxSize=");
        sb2.append(this.f48815a);
        sb2.append(", size=");
        sb2.append(this.f48816b);
        sb2.append(", cacheHits=");
        sb2.append(this.f48817c);
        sb2.append(", cacheMisses=");
        sb2.append(this.f48818d);
        sb2.append(", downloadCount=");
        sb2.append(this.f48825k);
        sb2.append(", totalDownloadSize=");
        sb2.append(this.f48819e);
        sb2.append(", averageDownloadSize=");
        sb2.append(this.f48822h);
        sb2.append(", totalOriginalBitmapSize=");
        sb2.append(this.f48820f);
        sb2.append(", totalTransformedBitmapSize=");
        sb2.append(this.f48821g);
        sb2.append(", averageOriginalBitmapSize=");
        sb2.append(this.f48823i);
        sb2.append(", averageTransformedBitmapSize=");
        sb2.append(this.f48824j);
        sb2.append(", originalBitmapCount=");
        sb2.append(this.f48826l);
        sb2.append(", transformedBitmapCount=");
        sb2.append(this.f48827m);
        sb2.append(", timeStamp=");
        return androidx.appcompat.view.menu.a.b(sb2, this.f48828n, '}');
    }
}
