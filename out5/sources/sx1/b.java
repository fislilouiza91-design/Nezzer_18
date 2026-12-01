package sx1;

import aa0.z0;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b {
    public String a;
    public int b;
    public HashMap c;
    public byte[] d;

    public final String toString() {
        StringBuilder sb = new StringBuilder("MockResponse{api='");
        sb.append(this.a);
        sb.append("', statusCode=");
        sb.append(this.b);
        sb.append(", headers=");
        sb.append(this.c);
        sb.append(", byteData=");
        return z0.b(sb, new String(this.d), '}');
    }
}
