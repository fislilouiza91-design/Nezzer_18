package android.taobao.windvane.connect;

import android.net.Uri;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Uri f273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f274b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f275c = "GET";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f276d = true;

    public d(String str) {
        if (str == null) {
            throw new NullPointerException("HttpRequest init error, url is null.");
        }
        this.f273a = Uri.parse(str);
    }

    public final String a() {
        return this.f275c;
    }

    public final Uri b() {
        return this.f273a;
    }

    public final boolean c() {
        return this.f276d;
    }

    public final void d(Uri uri) {
        if (uri != null) {
            this.f273a = uri;
        }
    }
}
