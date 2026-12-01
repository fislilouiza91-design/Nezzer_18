package cy1;

import by1.f;
import java.util.List;
import java.util.Map;
import mtopsdk.network.domain.NetworkStats;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c {
    public final cy1.a a;
    public final int b;
    public final int c;
    public final String d;
    public final Map<String, List<String>> e;
    public final d f;
    public final NetworkStats g;
    public final byte[] h;
    public final f i;

    public static class a {
        public cy1.a a;
        public int b = -1;
        public int c = -1;
        public String d;
        public Map<String, List<String>> e;
        public d f;
        public NetworkStats g;
        public byte[] h;
        public f i;

        public final c a() {
            if (this.a != null) {
                return new c(this);
            }
            throw new IllegalStateException("request == null");
        }
    }

    public c(a aVar) {
        this.a = aVar.a;
        this.b = aVar.b;
        this.c = aVar.c;
        this.d = aVar.d;
        this.e = aVar.e;
        this.f = aVar.f;
        this.g = aVar.g;
        this.h = aVar.h;
        this.i = aVar.i;
    }

    public final String toString() {
        StringBuilder sbA = androidx.fragment.app.a.a(64, "Response{ code=");
        sbA.append(this.b);
        sbA.append(", netErrorCode=");
        sbA.append(this.c);
        sbA.append(", message=");
        sbA.append(this.d);
        sbA.append(", headers");
        sbA.append(this.e);
        sbA.append(", body");
        sbA.append(this.f);
        sbA.append(", request");
        sbA.append(this.a);
        sbA.append(", stat");
        sbA.append(this.g);
        sbA.append("}");
        return sbA.toString();
    }
}
