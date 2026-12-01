package anet.channel;

import anet.channel.session.TnetSpdySession;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.accs.net.InAppConnection;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class n implements d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InAppConnection f3860a;

    public n(InAppConnection inAppConnection) {
        this.f3860a = inAppConnection;
    }

    @Override // anet.channel.d
    public final void a(TnetSpdySession tnetSpdySession, byte[] bArr, int i10, int i11, int i12, HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-746852395")) {
            iSurgeon.surgeon$dispatch("-746852395", new Object[]{this, tnetSpdySession, bArr, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), map});
        } else {
            this.f3860a.onDataReceive(tnetSpdySession, bArr, i10, i11);
        }
    }

    @Override // anet.channel.d
    public final void onException(int i10, int i11, boolean z10, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1608176879")) {
            iSurgeon.surgeon$dispatch("-1608176879", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), Boolean.valueOf(z10), str, null});
        } else {
            this.f3860a.onException(i10, i11, z10, str);
        }
    }
}
