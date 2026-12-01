package mtopsdk.mtop.common;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Deprecated
public class MtopProgressEvent extends a {
    String desc;
    public String seqNo;
    int size;
    int total;

    public MtopProgressEvent(String str, int i12, int i13) {
        this.desc = str;
        this.size = i12;
        this.total = i13;
    }

    public String getDesc() {
        return this.desc;
    }

    public int getSize() {
        return this.size;
    }

    public int getTotal() {
        return this.total;
    }

    public String toString() {
        StringBuilder sbA = androidx.fragment.app.a.a(32, "MtopProgressEvent [seqNo=");
        sbA.append(this.seqNo);
        sbA.append(", desc=");
        sbA.append(this.desc);
        sbA.append(", size=");
        sbA.append(this.size);
        sbA.append(", total=");
        return com.alibaba.fastjson.serializer.b.c(this.total, "]", sbA);
    }
}
