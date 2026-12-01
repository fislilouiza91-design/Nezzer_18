package v6;

import android.text.TextUtils;
import com.aidc.netdetect.detect.DetectConfig;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import java.net.URI;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k extends DetectConfig {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final ConcurrentHashMap f16611w = new ConcurrentHashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f16612h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f16613i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f16614j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f16615k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f16616l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f16617m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f16618n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final String f16619o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final String f16620p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final String f16621q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f16622r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f16623s = 2;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f16624t = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f16625u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ReentrantLock f16626v;

    public k(String str, String str2, String str3, com.aidc.netdetect.k.a aVar, com.aidc.netdetect.g gVar) {
        this.f6329a = str;
        this.f16612h = str2;
        try {
            JSONObject object = JSON.parseObject(str3);
            String string = object.getString("url");
            this.f16614j = string;
            try {
                this.f16613i = URI.create(string).getHost();
            } catch (Throwable unused) {
            }
            if (TextUtils.isEmpty(this.f16612h)) {
                this.f16612h = this.f16613i;
            }
            this.f16615k = object.getString("ip");
            try {
                this.f16616l = Integer.parseInt(object.getString("port"));
            } catch (Throwable unused2) {
                this.f16616l = 443;
            }
            this.f16617m = object.getString("protocol");
            this.f16618n = object.getString("publickey");
            this.f16619o = object.getString("rtt");
            this.f16620p = object.getString("cdnType");
            this.f16621q = object.getString("addonHeaders");
        } catch (Throwable unused3) {
        }
        this.f6335g = aVar;
        this.f6334f = gVar;
        this.f16625u = 10000;
    }
}
