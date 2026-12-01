package u;

import java.util.ArrayList;
import java.util.HashMap;
import org.apache.http.Header;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f70155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f70156b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f70157c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList<Header> f70158d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public HashMap f70159e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f70160f;

    public final void a(String str, String str2) {
        if (this.f70159e == null) {
            this.f70159e = new HashMap();
        }
        this.f70159e.put(str, str2);
    }

    public final boolean b() {
        return this.f70160f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || g.class != obj.getClass()) {
            return false;
        }
        g gVar = (g) obj;
        byte[] bArr = this.f70156b;
        if (bArr == null) {
            if (gVar.f70156b != null) {
                return false;
            }
        } else if (!bArr.equals(gVar.f70156b)) {
            return false;
        }
        String str = gVar.f70155a;
        String str2 = this.f70155a;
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
        HashMap map = this.f70159e;
        int iHashCode = ((map == null || !map.containsKey("id")) ? 1 : ((String) this.f70159e.get("id")).hashCode() + 31) * 31;
        String str = this.f70155a;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return String.format("Url : %s,HttpHeader: %s", this.f70155a, this.f70158d);
    }
}
