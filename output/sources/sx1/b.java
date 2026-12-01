package sx1;

import aa0.z0;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f68604a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f68605b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public HashMap f68606c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f68607d;

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MockResponse{api='");
        sb2.append(this.f68604a);
        sb2.append("', statusCode=");
        sb2.append(this.f68605b);
        sb2.append(", headers=");
        sb2.append(this.f68606c);
        sb2.append(", byteData=");
        return z0.b(sb2, new String(this.f68607d), '}');
    }
}
