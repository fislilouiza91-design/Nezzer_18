package mtopsdk.mtop.common;

import mtopsdk.mtop.domain.MtopResponse;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MtopFinishEvent extends a {
    public MtopResponse mtopResponse;
    public String seqNo;

    public MtopFinishEvent(MtopResponse mtopResponse) {
        this.mtopResponse = mtopResponse;
    }

    public MtopResponse getMtopResponse() {
        return this.mtopResponse;
    }

    public String toString() {
        StringBuilder sbA = androidx.fragment.app.a.a(128, "MtopFinishEvent [seqNo=");
        sbA.append(this.seqNo);
        sbA.append(", mtopResponse");
        sbA.append(this.mtopResponse);
        sbA.append("]");
        return sbA.toString();
    }
}
