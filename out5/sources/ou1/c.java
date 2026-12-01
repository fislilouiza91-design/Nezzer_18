package ou1;

import android.content.Context;
import java.util.LinkedList;
import org.android.agoo.message.MessageService;
import org.android.spdy.AccsSSLCallback;
import org.android.spdy.SessionCb;
import org.android.spdy.SessionExtraCb;
import org.android.spdy.SpdyAgent;
import org.android.spdy.SpdyErrorException;
import org.android.spdy.SpdyProtocol;
import org.android.spdy.SpdySession;
import org.android.spdy.SpdySessionKind;
import org.android.spdy.SpdyVersion;
import org.android.spdy.SuperviseConnectInfo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c implements SessionCb, SessionExtraCb {
    public final iu1.c a;
    public SpdyAgent b;
    public SpdySession c;
    public final Context d;
    public final g e;
    public volatile d.a f;
    public volatile String g = "DISCONNECTED";
    public final LinkedList h = new LinkedList();
    public final int i = hashCode();

    public class a implements AccsSSLCallback {
        public a() {
        }

        @Override // org.android.spdy.AccsSSLCallback
        public final byte[] getSSLPublicKey(int i, byte[] bArr) {
            try {
                c cVar = c.this;
                return cVar.a.b.decrypt(cVar.d, SpdyProtocol.TNET_PUBKEY_SG_KEY, bArr);
            } catch (Exception e) {
                if (!iu1.b.b(16)) {
                    return null;
                }
                iu1.b.a(16, "CustomizedSession", "call config.decrypt error.", e);
                return null;
            }
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ C0143c a;

        public b(C0143c c0143c) {
            this.a = c0143c;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C0143c c0143c = this.a;
            int i = c0143c.c;
            byte[] bArr = c0143c.a;
            c.this.b(i, c0143c.b, bArr);
        }
    }

    /* JADX INFO: renamed from: ou1.c$c, reason: collision with other inner class name */
    public static class C0143c {
        public byte[] a;
        public int b;
        public int c;

        public final String toString() {
            StringBuilder sb = new StringBuilder(32);
            sb.append(hashCode());
            sb.append(" WaitingData{ length=");
            sb.append(this.b);
            sb.append(", sendSequence=");
            return com.alibaba.fastjson.serializer.b.c(this.c, "}", sb);
        }
    }

    public c(iu1.c cVar, g gVar) {
        this.a = cVar;
        this.d = cVar.c;
        this.e = gVar;
    }

    public final void a(int i) {
        d dVar;
        nu1.b bVarE;
        pu1.a aVar;
        synchronized (this.h) {
            this.h.clear();
        }
        if (iu1.b.b(8)) {
            iu1.b.a(8, "CustomizedSession", this.i + " CustomizedSession onClose, error:" + i, null);
        }
        if (this.f == null || (dVar = this.f.a.get()) == null || (bVarE = dVar.e()) == null) {
            return;
        }
        if (i == -2032) {
            aVar = new pu1.a("300", Integer.toString(i), androidx.appcompat.view.menu.c.a(i, "error="), true);
        } else {
            aVar = new pu1.a(MessageService.MSG_DB_COMPLETE, (i == -2601 || i == -2613 || i == -2413) ? "-1" : Integer.toString(i), androidx.appcompat.view.menu.c.a(i, "error="), true);
        }
        bVarE.a(dVar, aVar);
    }

    public final void b(int i, int i2, byte[] bArr) {
        int i3;
        int i4;
        byte[] bArr2;
        d dVar;
        nu1.b bVarE;
        d dVar2;
        nu1.b bVarE2;
        try {
            if (c()) {
                if (iu1.b.b(16)) {
                    StringBuilder sb = new StringBuilder(64);
                    sb.append(this.i);
                    sb.append(" send failed, needConnect and return, sequence:");
                    sb.append(i);
                    sb.append(", length=");
                    sb.append(i2);
                    sb.append(", mSession:");
                    SpdySession spdySession = this.c;
                    sb.append(spdySession != null ? Integer.valueOf(spdySession.hashCode()) : "");
                    iu1.b.a(16, "CustomizedSession", sb.toString(), null);
                    return;
                }
                return;
            }
            i3 = i;
            i4 = i2;
            bArr2 = bArr;
            try {
                this.c.sendCustomControlFrame(i3, -1, -1, i4, bArr2);
                if (iu1.b.b(4)) {
                    StringBuilder sb2 = new StringBuilder(64);
                    sb2.append(this.i);
                    sb2.append(" send sendCustomControlFrame. sequence=");
                    sb2.append(i3);
                    sb2.append(", length=");
                    sb2.append(i4);
                    sb2.append(", mSession:");
                    sb2.append(this.c.hashCode());
                    iu1.b.a(4, "CustomizedSession", sb2.toString(), null);
                }
                if (this.f == null || (dVar2 = this.f.a.get()) == null || (bVarE2 = dVar2.e()) == null) {
                    return;
                }
                bVarE2.d(dVar2, i3);
            } catch (SpdyErrorException e) {
                e = e;
                int iSpdyErrorGetCode = e.SpdyErrorGetCode();
                if (-3848 != iSpdyErrorGetCode) {
                    if (iu1.b.b(16)) {
                        iu1.b.a(16, "CustomizedSession", com.alibaba.fastjson.serializer.b.c(this.i, " send sendCustomControlFrame failed", new StringBuilder()), e);
                    }
                    if (this.f == null || (dVar = this.f.a.get()) == null || (bVarE = dVar.e()) == null) {
                        return;
                    }
                    bVarE.a(dVar, new pu1.a(MessageService.MSG_DB_COMPLETE, Integer.toString(iSpdyErrorGetCode), androidx.appcompat.view.menu.c.a(iSpdyErrorGetCode, "onSendFailed"), false));
                    return;
                }
                C0143c c0143c = new C0143c();
                c0143c.a = bArr2;
                c0143c.b = i4;
                c0143c.c = i3;
                synchronized (this.h) {
                    try {
                        this.h.add(c0143c);
                        if (iu1.b.b(8)) {
                            StringBuilder sb3 = new StringBuilder(64);
                            sb3.append(this.i);
                            sb3.append(" [addWaitingData] ");
                            sb3.append(c0143c);
                            sb3.append(", mSession:");
                            SpdySession spdySession2 = this.c;
                            sb3.append(spdySession2 != null ? Integer.valueOf(spdySession2.hashCode()) : "");
                            iu1.b.a(8, "CustomizedSession", sb3.toString(), null);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        } catch (SpdyErrorException e2) {
            e = e2;
            i3 = i;
            i4 = i2;
            bArr2 = bArr;
        }
    }

    public final boolean c() {
        String str = this.g;
        return ("CONNECTED".equals(str) || "CONNECTING".equals(str)) ? false : true;
    }

    public final void d() {
        try {
            SpdyAgent.enableDebug = false;
            SpdyAgent spdyAgent = SpdyAgent.getInstance(this.d, SpdyVersion.SPDY3, SpdySessionKind.NONE_SESSION);
            this.b = spdyAgent;
            if (this.e.d) {
                spdyAgent.setAccsSslCallback(new a());
            }
            if (iu1.b.b(4)) {
                iu1.b.a(4, "CustomizedSession", this.i + " initSpdyAgent", null);
            }
        } catch (Exception e) {
            if (iu1.b.b(16)) {
                iu1.b.a(16, "CustomizedSession", com.alibaba.fastjson.serializer.b.c(this.i, " init SpdyAgent failed.", new StringBuilder()), e);
            }
        }
    }

    public final void e() {
        synchronized (this.h) {
            try {
                if (this.h.isEmpty()) {
                    return;
                }
                C0143c c0143c = (C0143c) this.h.remove(0);
                if (c0143c != null) {
                    try {
                        ru1.a.a().submit(new b(c0143c));
                    } catch (Throwable unused) {
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // org.android.spdy.SessionCb
    public final byte[] getSSLMeta(SpdySession spdySession) {
        try {
            return this.a.b.getSslTicket(this.d, "ARUP_SSL_TICKET_KEY");
        } catch (Exception e) {
            if (!iu1.b.b(16)) {
                return null;
            }
            iu1.b.a(16, "CustomizedSession", "CustomizedSession call config.getSslTicket error.", e);
            return null;
        }
    }

    @Override // org.android.spdy.SessionCb
    public final int putSSLMeta(SpdySession spdySession, byte[] bArr) {
        try {
            return this.a.b.putSslTicket(this.d, "ARUP_SSL_TICKET_KEY", bArr);
        } catch (Exception e) {
            if (!iu1.b.b(16)) {
                return -1;
            }
            iu1.b.a(16, "CustomizedSession", "CustomizedSession call config.putSslTicket error.", e);
            return -1;
        }
    }

    @Override // org.android.spdy.SessionCb
    public final void spdyCustomControlFrameFailCallback(SpdySession spdySession, Object obj, int i, int i2) {
        if (iu1.b.b(4)) {
            iu1.b.a(4, "CustomizedSession", this.i + " CustomizedSession spdyCustomControlFrameFailCallback, session:" + spdySession.hashCode() + ", id:" + i + ", error:" + i2, null);
        }
    }

    @Override // org.android.spdy.SessionCb
    public final void spdyCustomControlFrameRecvCallback(SpdySession spdySession, Object obj, int i, int i2, int i3, int i4, byte[] bArr) {
        d dVar;
        nu1.b bVarE;
        if (this.f == null || (dVar = this.f.a.get()) == null || (bVarE = dVar.e()) == null) {
            return;
        }
        nu1.e eVar = new nu1.e();
        eVar.b = bArr;
        eVar.c = 0;
        eVar.d = i4;
        bVarE.e(dVar, eVar);
    }

    @Override // org.android.spdy.SessionCb
    public final void spdySessionCloseCallback(SpdySession spdySession, Object obj, SuperviseConnectInfo superviseConnectInfo, int i) {
        if (spdySession != null) {
            try {
                spdySession.cleanUp();
                spdySession.clearAllStreamCb();
            } catch (Throwable unused) {
            }
        }
        this.g = "DISCONNECTED";
        if (iu1.b.b(2)) {
            StringBuilder sb = new StringBuilder();
            sb.append(this.i);
            sb.append(" CustomizedSession spdySessionCloseCallback,session:");
            sb.append(spdySession != null ? Integer.valueOf(spdySession.hashCode()) : "");
            sb.append(", error:");
            sb.append(i);
            iu1.b.a(2, "CustomizedSession", sb.toString(), null);
        }
        a(i);
    }

    @Override // org.android.spdy.SessionCb
    public final void spdySessionConnectCB(SpdySession spdySession, SuperviseConnectInfo superviseConnectInfo) {
        d dVar;
        nu1.b bVarE;
        this.g = "CONNECTED";
        if (iu1.b.b(4)) {
            iu1.b.a(4, "CustomizedSession", this.i + " CustomizedSession spdySessionConnectCB,session:" + spdySession.hashCode(), null);
        }
        if (this.f != null && (dVar = this.f.a.get()) != null && (bVarE = dVar.e()) != null) {
            bVarE.c(dVar);
        }
        e();
    }

    @Override // org.android.spdy.SessionCb
    public final void spdySessionFailedError(SpdySession spdySession, int i, Object obj) {
        if (spdySession != null) {
            spdySession.cleanUp();
        }
        this.g = "CONNECTFAILED";
        if (iu1.b.b(4)) {
            iu1.b.a(4, "CustomizedSession", this.i + " CustomizedSession spdySessionFailedError,session:" + spdySession + ", error:" + i, null);
        }
        a(i);
    }

    @Override // org.android.spdy.SessionExtraCb
    public final void spdySessionOnWritable(SpdySession spdySession, Object obj, int i) {
        if (iu1.b.b(8)) {
            iu1.b.a(8, "CustomizedSession", this.i + " CustomizedSession spdySessionOnWritable session:" + spdySession.hashCode() + ",size:" + i, null);
        }
        e();
    }

    @Override // org.android.spdy.SessionCb
    public final void bioPingRecvCallback(SpdySession spdySession, int i) {
    }

    @Override // org.android.spdy.SessionCb
    public final void spdyPingRecvCallback(SpdySession spdySession, long j, Object obj) {
    }
}
