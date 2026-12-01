package anet.channel;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.accs.net.InAppConnection;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class o {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f3862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f3863c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final InAppConnection.Auth f3864d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h3.d f3865e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final n f3866f;

    public o(String str, boolean z10, boolean z11, InAppConnection.Auth auth, h3.d dVar, InAppConnection inAppConnection, n nVar) {
        this.f3861a = str;
        this.f3863c = z11;
        this.f3864d = auth;
        this.f3862b = z10;
        this.f3865e = dVar;
        this.f3866f = nVar;
    }

    public static o a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-464065297") ? (o) iSurgeon.surgeon$dispatch("-464065297", new Object[]{str, Boolean.TRUE, Boolean.FALSE, null, null, null}) : new o(str, true, false, null, null, null, null);
    }

    @Deprecated
    public static o b(String str, boolean z10, boolean z11, InAppConnection.Auth auth, h3.d dVar, InAppConnection inAppConnection) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "7336480")) {
            return (o) iSurgeon.surgeon$dispatch("7336480", new Object[]{str, Boolean.valueOf(z10), Boolean.valueOf(z11), auth, dVar, inAppConnection});
        }
        return new o(str, z10, z11, auth, dVar, inAppConnection, inAppConnection == null ? null : new n(inAppConnection));
    }

    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1605827921")) {
            return (String) iSurgeon.surgeon$dispatch("-1605827921", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("SessionInfo{host='");
        sb2.append(this.f3861a);
        sb2.append("', isKeepAlive='");
        sb2.append(this.f3862b);
        sb2.append("', isAccs='");
        return z0.c(sb2, "'}", this.f3863c);
    }
}
