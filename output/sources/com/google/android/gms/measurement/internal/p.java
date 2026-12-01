package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f44387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f44388b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f44389c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f44390d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f44391e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f44392f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f44393g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Long f44394h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Long f44395i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Long f44396j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Boolean f44397k;

    public p(String str, String str2, long j12, long j13, long j14, long j15, long j16, Long l12, Long l13, Long l14, Boolean bool) {
        com.google.android.gms.common.internal.g.e(str);
        com.google.android.gms.common.internal.g.e(str2);
        com.google.android.gms.common.internal.g.b(j12 >= 0);
        com.google.android.gms.common.internal.g.b(j13 >= 0);
        com.google.android.gms.common.internal.g.b(j14 >= 0);
        com.google.android.gms.common.internal.g.b(j16 >= 0);
        this.f44387a = str;
        this.f44388b = str2;
        this.f44389c = j12;
        this.f44390d = j13;
        this.f44391e = j14;
        this.f44392f = j15;
        this.f44393g = j16;
        this.f44394h = l12;
        this.f44395i = l13;
        this.f44396j = l14;
        this.f44397k = bool;
    }

    public final p a(Long l12, Long l13, Boolean bool) {
        return new p(this.f44387a, this.f44388b, this.f44389c, this.f44390d, this.f44391e, this.f44392f, this.f44393g, this.f44394h, l12, l13, bool);
    }

    public final p b(long j12) {
        return new p(this.f44387a, this.f44388b, this.f44389c, this.f44390d, this.f44391e, j12, this.f44393g, this.f44394h, this.f44395i, this.f44396j, this.f44397k);
    }
}
