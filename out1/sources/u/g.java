package u;

import java.util.ArrayList;
import java.util.HashMap;
import org.apache.http.Header;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f16252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f16253b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f16254c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList<Header> f16255d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public HashMap f16256e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f16257f;

    public final void a(String str, String str2) {
        if (this.f16256e == null) {
            this.f16256e = new HashMap();
        }
        this.f16256e.put(str, str2);
    }

    public final boolean b() {
        return this.f16257f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || g.class != obj.getClass()) {
            return false;
        }
        g gVar = (g) obj;
        byte[] bArr = this.f16253b;
        if (bArr == null) {
            if (gVar.f16253b != null) {
                return false;
            }
        } else if (!bArr.equals(gVar.f16253b)) {
            return false;
        }
        String str = gVar.f16252a;
        String str2 = this.f16252a;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        HashMap map = this.f16256e;
        int iHashCode = ((map == null || !map.containsKey("id")) ? 1 : ((String) this.f16256e.get("id")).hashCode() + 31) * 31;
        String str = this.f16252a;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return String.format("Url : %s,HttpHeader: %s", this.f16252a, this.f16255d);
    }
}
