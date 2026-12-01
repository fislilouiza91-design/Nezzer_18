package anet.channel.session;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.android.spdy.SpdySession;
import org.android.spdy.Spdycb;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class c implements Spdycb {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void spdyDataRecvCallback(SpdySession spdySession, boolean z10, long j10, int i10, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-45950173")) {
            iSurgeon.surgeon$dispatch("-45950173", new Object[]{this, spdySession, Boolean.valueOf(z10), Long.valueOf(j10), Integer.valueOf(i10), obj});
        }
    }

    public final void spdyDataSendCallback(SpdySession spdySession, boolean z10, long j10, int i10, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1249492667")) {
            iSurgeon.surgeon$dispatch("-1249492667", new Object[]{this, spdySession, Boolean.valueOf(z10), Long.valueOf(j10), Integer.valueOf(i10), obj});
        }
    }

    public final void spdyRequestRecvCallback(SpdySession spdySession, long j10, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "978789687")) {
            iSurgeon.surgeon$dispatch("978789687", new Object[]{this, spdySession, Long.valueOf(j10), obj});
        }
    }
}
