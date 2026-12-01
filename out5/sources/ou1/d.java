package ou1;

import java.lang.ref.WeakReference;
import org.android.spdy.SessionInfo;
import org.android.spdy.SpdyErrorException;
import org.android.spdy.SpdyProtocol;
import org.android.spdy.SpdySession;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d extends ou1.a {
    public final c d;

    public static class a {
        public final WeakReference<d> a;

        public a(d dVar) {
            this.a = new WeakReference<>(dVar);
        }
    }

    public d(iu1.c cVar, g gVar) {
        super(gVar);
        c cVar2 = new c(cVar, gVar);
        this.d = cVar2;
        cVar2.f = new a(this);
    }

    @Override // nu1.d
    public final void b() {
        if (iu1.b.b(2)) {
            iu1.b.a(2, "LongLivedConnection", com.alibaba.fastjson.serializer.b.c(this.c, " connectAsync", new StringBuilder()), null);
        }
        c cVar = this.d;
        if (!cVar.c()) {
            if (iu1.b.b(8)) {
                StringBuilder sb = new StringBuilder();
                sb.append(cVar.i);
                sb.append(" CustomizedSession already connected,mSession:");
                SpdySession spdySession = cVar.c;
                sb.append(spdySession != null ? Integer.valueOf(spdySession.hashCode()) : "");
                iu1.b.a(8, "CustomizedSession", sb.toString(), null);
                return;
            }
            return;
        }
        try {
            cVar.g = "CONNECTING";
            g gVar = cVar.e;
            SessionInfo sessionInfo = new SessionInfo(gVar.a, gVar.b, Integer.toString(cVar.i), null, 0, null, cVar, gVar.d ? SpdyProtocol.SSSL_0RTT_CUSTOM : 16);
            sessionInfo.setConnectionTimeoutMs(10000);
            if (cVar.e.d) {
                if (2 == cVar.a.b.a().a) {
                    sessionInfo.setPubKeySeqNum(0);
                } else {
                    sessionInfo.setPubKeySeqNum(6);
                }
            }
            if (cVar.b == null) {
                cVar.d();
            }
            cVar.c = cVar.b.createSession(sessionInfo);
            if (iu1.b.b(4)) {
                iu1.b.a(4, "CustomizedSession", cVar.i + " CustomizedSession createSession,mSession:" + cVar.c.hashCode() + " getRefCount:" + cVar.c.getRefCount(), null);
            }
        } catch (SpdyErrorException e) {
            cVar.g = "CONNECTFAILED";
            if (iu1.b.b(16)) {
                iu1.b.a(16, "CustomizedSession", com.alibaba.fastjson.serializer.b.c(cVar.i, "CustomizedSession connect failed", new StringBuilder()), e);
            }
            cVar.a(e.SpdyErrorGetCode());
        }
    }

    @Override // nu1.d
    public final void c() {
        if (iu1.b.b(2)) {
            iu1.b.a(2, "LongLivedConnection", com.alibaba.fastjson.serializer.b.c(this.c, " closeAsync", new StringBuilder()), null);
        }
        c cVar = this.d;
        SpdySession spdySession = cVar.c;
        if (spdySession != null) {
            spdySession.closeSession();
            if (iu1.b.b(4)) {
                iu1.b.a(4, "CustomizedSession", cVar.i + " CustomizedSession closeSession,session:" + cVar.c.hashCode(), null);
            }
        }
        cVar.g = "DISCONNECTED";
    }

    @Override // nu1.d
    public final boolean d() {
        return this.d.c();
    }

    @Override // nu1.d
    public final void b(nu1.e eVar, int i) {
        byte[] bArr;
        int i2 = eVar.d;
        int i3 = eVar.c;
        if (i3 != 0) {
            bArr = new byte[i2];
            System.arraycopy(eVar.b, i3, bArr, 0, i2);
        } else {
            bArr = eVar.b;
        }
        nu1.b bVarE = e();
        if (bVarE != null) {
            bVarE.f(this, i);
        }
        this.d.b(i, i2, bArr);
    }
}
