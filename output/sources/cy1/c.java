package cy1;

import by1.f;
import java.util.List;
import java.util.Map;
import mtopsdk.network.domain.NetworkStats;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final cy1.a f50580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f50581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f50582c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f50583d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map<String, List<String>> f50584e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f50585f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final NetworkStats f50586g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final byte[] f50587h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final f f50588i;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public cy1.a f50589a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f50590b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f50591c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f50592d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Map<String, List<String>> f50593e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public d f50594f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public NetworkStats f50595g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public byte[] f50596h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public f f50597i;

        public final c a() {
            if (this.f50589a != null) {
                return new c(this);
            }
            throw new IllegalStateException("request == null");
        }
    }

    public c(a aVar) {
        this.f50580a = aVar.f50589a;
        this.f50581b = aVar.f50590b;
        this.f50582c = aVar.f50591c;
        this.f50583d = aVar.f50592d;
        this.f50584e = aVar.f50593e;
        this.f50585f = aVar.f50594f;
        this.f50586g = aVar.f50595g;
        this.f50587h = aVar.f50596h;
        this.f50588i = aVar.f50597i;
    }

    public final String toString() {
        StringBuilder sbA = androidx.fragment.app.a.a(64, "Response{ code=");
        sbA.append(this.f50581b);
        sbA.append(", netErrorCode=");
        sbA.append(this.f50582c);
        sbA.append(", message=");
        sbA.append(this.f50583d);
        sbA.append(", headers");
        sbA.append(this.f50584e);
        sbA.append(", body");
        sbA.append(this.f50585f);
        sbA.append(", request");
        sbA.append(this.f50580a);
        sbA.append(", stat");
        sbA.append(this.f50586g);
        sbA.append("}");
        return sbA.toString();
    }
}
