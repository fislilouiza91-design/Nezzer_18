package android.taobao.windvane.connect;

import android.net.Uri;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Uri f793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f794b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f795c = "GET";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f796d = true;

    public d(String str) {
        if (str == null) {
            throw new NullPointerException("HttpRequest init error, url is null.");
        }
        this.f793a = Uri.parse(str);
    }

    public final String a() {
        return this.f795c;
    }

    public final Uri b() {
        return this.f793a;
    }

    public final boolean c() {
        return this.f796d;
    }

    public final void d(Uri uri) {
        if (uri != null) {
            this.f793a = uri;
        }
    }
}
