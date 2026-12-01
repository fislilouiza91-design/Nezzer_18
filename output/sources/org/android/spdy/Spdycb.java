package org.android.spdy;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface Spdycb {
    void spdyDataChunkRecvCB(SpdySession spdySession, boolean z12, long j12, SpdyByteArray spdyByteArray, Object obj);

    void spdyDataRecvCallback(SpdySession spdySession, boolean z12, long j12, int i12, Object obj);

    void spdyDataSendCallback(SpdySession spdySession, boolean z12, long j12, int i12, Object obj);

    void spdyOnStreamResponse(SpdySession spdySession, long j12, Map<String, List<String>> map, Object obj);

    void spdyRequestRecvCallback(SpdySession spdySession, long j12, Object obj);

    void spdyStreamCloseCallback(SpdySession spdySession, long j12, int i12, Object obj, SuperviseData superviseData);
}
