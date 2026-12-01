package mtopsdk.mtop.common;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MtopHeaderEvent extends a {
    private int code;
    private Map<String, List<String>> headers;
    public String seqNo;

    public MtopHeaderEvent(int i12, Map<String, List<String>> map) {
        this.code = i12;
        this.headers = map;
    }

    public int getCode() {
        return this.code;
    }

    public Map<String, List<String>> getHeader() {
        return this.headers;
    }

    public String toString() {
        StringBuilder sbA = androidx.fragment.app.a.a(128, "MtopHeaderEvent [seqNo=");
        sbA.append(this.seqNo);
        sbA.append(", code=");
        sbA.append(this.code);
        sbA.append(", headers=");
        sbA.append(this.headers);
        sbA.append("]");
        return sbA.toString();
    }
}
