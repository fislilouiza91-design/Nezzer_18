package l3;

import anet.channel.util.ALog;
import org.android.spdy.SpdyErrorException;
import org.android.spdy.SpdySession;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d implements a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d f14548d = new d(null, 0, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f14549a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SpdySession f14550b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f14551c;

    public d(SpdySession spdySession, int i10, String str) {
        this.f14550b = spdySession;
        this.f14549a = i10;
        this.f14551c = str;
    }

    @Override // l3.a
    public final void cancel() {
        int i10;
        String str = this.f14551c;
        SpdySession spdySession = this.f14550b;
        if (spdySession == null || (i10 = this.f14549a) == 0) {
            return;
        }
        try {
            ALog.f("awcn.TnetCancelable", "cancel tnet request", str, "streamId", Integer.valueOf(i10));
            spdySession.streamReset(i10, 5);
        } catch (SpdyErrorException e10) {
            ALog.d("awcn.TnetCancelable", "request cancel failed.", str, e10, "errorCode", Integer.valueOf(e10.SpdyErrorGetCode()));
        }
    }
}
