package mtopsdk.ssrcore.callback;

import aq0.a0;
import com.taobao.mtop.SsrResponse;
import gy1.b;
import mtopsdk.mtop.common.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SsrFinishEvent extends a {
    public String seqNo;
    private SsrResponse ssrResponse;
    public b statistics;

    public SsrFinishEvent(SsrResponse ssrResponse) {
        this.ssrResponse = ssrResponse;
    }

    public SsrResponse getSsrResponse() {
        return this.ssrResponse;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("SsrFinishEvent{ssrResponse=");
        sb2.append(this.ssrResponse);
        sb2.append(", seqNo='");
        return a0.b(sb2, this.seqNo, "'}");
    }
}
