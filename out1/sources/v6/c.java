package v6;

import android.net.Uri;
import android.text.TextUtils;
import com.aidc.netdetect.detect.DetectConfig;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c extends DetectConfig {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f16586h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f16587i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f16588j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f16589k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f16590l = 2;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public d f16591m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f16592n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f16593o;

    public c(String str, String str2, String str3, com.aidc.netdetect.k.a aVar, com.aidc.netdetect.g gVar) {
        this.f6329a = str;
        try {
            Uri uri = Uri.parse(str2);
            String host = uri.getHost();
            int port = uri.getPort();
            if (w6.c.f16754c.matcher(host).matches()) {
                this.f16587i = host;
                if (TextUtils.isEmpty(str3)) {
                    this.f16586h = str2;
                } else {
                    this.f16588j = str3;
                    Uri.Builder builderBuildUpon = uri.buildUpon();
                    if (port > 0) {
                        builderBuildUpon.encodedAuthority(str3 + ":" + port);
                    } else {
                        builderBuildUpon.authority(str3);
                    }
                    this.f16586h = builderBuildUpon.build().toString();
                }
            } else {
                this.f16588j = TextUtils.isEmpty(str3) ? host : str3;
                this.f16586h = str2;
            }
            fh.b.c("HttpConfig", "oriUrl:" + str2 + ", currUrl:" + this.f16586h);
        } catch (Throwable unused) {
        }
        this.f6335g = aVar;
        this.f6334f = gVar;
        this.f16592n = 10000;
        this.f16593o = 131072;
    }
}
