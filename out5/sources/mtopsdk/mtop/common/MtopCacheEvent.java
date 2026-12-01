package mtopsdk.mtop.common;

import mtopsdk.mtop.domain.MtopResponse;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MtopCacheEvent extends MtopFinishEvent {
    public MtopCacheEvent(MtopResponse mtopResponse) {
        super(mtopResponse);
    }

    @Override // mtopsdk.mtop.common.MtopFinishEvent
    public String toString() {
        StringBuilder sbA = androidx.fragment.app.a.a(128, "MtopCacheEvent [seqNo=");
        sbA.append(this.seqNo);
        sbA.append(", mtopResponse=");
        sbA.append(this.mtopResponse);
        sbA.append("]");
        return sbA.toString();
    }
}
