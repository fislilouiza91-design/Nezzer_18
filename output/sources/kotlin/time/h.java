package kotlin.time;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@ExperimentalTime
public final class h {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public static final a f59802h = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f59803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f59804b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f59805c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f59806d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f59807e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f59808f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f59809g;

    public static final class a {
    }

    public h(int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        this.f59803a = i12;
        this.f59804b = i13;
        this.f59805c = i14;
        this.f59806d = i15;
        this.f59807e = i16;
        this.f59808f = i17;
        this.f59809g = i18;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("UnboundLocalDateTime(");
        sb2.append(this.f59803a);
        sb2.append('-');
        sb2.append(this.f59804b);
        sb2.append('-');
        sb2.append(this.f59805c);
        sb2.append(' ');
        sb2.append(this.f59806d);
        sb2.append(':');
        sb2.append(this.f59807e);
        sb2.append(':');
        sb2.append(this.f59808f);
        sb2.append('.');
        return android.taobao.windvane.webview.c.a(sb2, this.f59809g, ')');
    }
}
