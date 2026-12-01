package com.uc.webview.internal.setup.component;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class r extends t {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f49587c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f49588d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f49589e;

    public r(boolean z12, boolean z13, boolean z14, int i12, boolean z15) {
        super("", null);
        this.f49587c = z13;
        this.f49588d = z14;
        this.f49589e = i12;
        this.f49630a[0] = Long.toString(z12 ? 1L : 0L);
        this.f49630a[1] = Long.toString(z13 ? 1L : 0L);
        this.f49630a[2] = Long.toString(z14 ? 1L : 0L);
        this.f49630a[3] = Long.toString(z15 ? 1L : 0L);
        this.f49630a[4] = Long.toString(i12);
        this.f49630a[5] = Long.toString(1L);
    }

    @Override // com.uc.webview.internal.setup.component.t
    public final String toString() {
        StringBuilder sb2 = new StringBuilder(this.f49630a[0]);
        for (int i12 = 1; i12 < this.f49630a.length; i12++) {
            sb2.append(',');
            sb2.append(this.f49630a[i12]);
        }
        return sb2.toString();
    }
}
