package nu1;

import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e {
    public HashMap a;
    public byte[] b;
    public int c;
    public int d;

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProtocolData[");
        sb.append(hashCode());
        sb.append("] header==null:");
        sb.append(this.a == null);
        sb.append(" offset:");
        sb.append(this.c);
        sb.append(" length:");
        sb.append(this.d);
        return sb.toString();
    }
}
