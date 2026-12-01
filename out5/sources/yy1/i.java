package yy1;

import com.taobao.powermsg.common.protocol.MsgSubType;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.List;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;
import kotlin.collections.EmptyList;
import kotlin.l;
import kotlin.text.Regex;
import okhttp3.CertificatePinner;
import okhttp3.d0;
import okhttp3.e0;
import okhttp3.g0;
import okhttp3.internal.connection.RouteException;
import okhttp3.internal.connection.k;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.t;
import okhttp3.u;
import okhttp3.x;
import okhttp3.y;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class i implements u {
    public final x a;

    public i(@NotNull x client) {
        kotlin.jvm.internal.i.f(client, "client");
        this.a = client;
    }

    public static int d(d0 d0Var, int i) {
        String strA = d0Var.g.a("Retry-After");
        if (strA == null) {
            strA = null;
        }
        if (strA == null) {
            return i;
        }
        if (!new Regex("\\d+").matches(strA)) {
            return Integer.MAX_VALUE;
        }
        Integer numValueOf = Integer.valueOf(strA);
        kotlin.jvm.internal.i.e(numValueOf, "Integer.valueOf(header)");
        return numValueOf.intValue();
    }

    @Override // okhttp3.u
    @NotNull
    public final d0 a(@NotNull g gVar) throws IOException {
        d0 d0VarC;
        SSLSocketFactory sSLSocketFactory;
        HostnameVerifier hostnameVerifier;
        CertificatePinner certificatePinner;
        y yVar = gVar.f;
        okhttp3.internal.connection.e eVar = gVar.b;
        List listW = EmptyList.INSTANCE;
        d0 d0Var = null;
        int i = 0;
        y request = yVar;
        while (true) {
            boolean z = true;
            while (true) {
                eVar.getClass();
                kotlin.jvm.internal.i.f(request, "request");
                if (eVar.h != null) {
                    throw new IllegalStateException("Check failed.");
                }
                synchronized (eVar) {
                    if (eVar.j) {
                        throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()");
                    }
                    if (eVar.i) {
                        throw new IllegalStateException("Check failed.");
                    }
                    l lVar = l.a;
                }
                if (z) {
                    okhttp3.internal.connection.i iVar = eVar.a;
                    t tVar = request.b;
                    boolean z2 = tVar.a;
                    x xVar = eVar.o;
                    if (z2) {
                        SSLSocketFactory sSLSocketFactory2 = xVar.q;
                        if (sSLSocketFactory2 == null) {
                            throw new IllegalStateException("CLEARTEXT-only client");
                        }
                        HostnameVerifier hostnameVerifier2 = xVar.u;
                        certificatePinner = xVar.v;
                        sSLSocketFactory = sSLSocketFactory2;
                        hostnameVerifier = hostnameVerifier2;
                    } else {
                        sSLSocketFactory = null;
                        hostnameVerifier = null;
                        certificatePinner = null;
                    }
                    eVar.f = new okhttp3.internal.connection.d(iVar, new okhttp3.a(tVar.e, tVar.f, xVar.l, xVar.p, sSLSocketFactory, hostnameVerifier, certificatePinner, xVar.o, xVar.m, xVar.t, xVar.s, xVar.n), eVar, eVar.b);
                }
                try {
                    if (eVar.l) {
                        throw new IOException("Canceled");
                    }
                    try {
                        try {
                            d0VarC = gVar.c(request);
                        } catch (RouteException e) {
                            if (!c(e.getLastConnectException(), eVar, request, false)) {
                                IOException firstConnectException = e.getFirstConnectException();
                                wy1.d.z(firstConnectException, listW);
                                throw firstConnectException;
                            }
                            listW = kotlin.collections.y.W(listW, e.getFirstConnectException());
                            eVar.c(true);
                            z = false;
                        }
                    } catch (IOException e2) {
                        if (!c(e2, eVar, request, !(e2 instanceof ConnectionShutdownException))) {
                            wy1.d.z(e2, listW);
                            throw e2;
                        }
                        listW = kotlin.collections.y.W(listW, e2);
                        eVar.c(true);
                        z = false;
                    }
                } catch (Throwable th) {
                    eVar.c(true);
                    throw th;
                }
                z = false;
            }
            if (d0Var != null) {
                d0.a aVarI = d0VarC.i();
                d0.a aVarI2 = d0Var.i();
                aVarI2.g = null;
                d0 d0VarA = aVarI2.a();
                if (d0VarA.h != null) {
                    throw new IllegalArgumentException("priorResponse.body != null");
                }
                aVarI.j = d0VarA;
                d0VarC = aVarI.a();
            }
            d0Var = d0VarC;
            request = b(d0Var, eVar.h);
            if (request == null) {
                eVar.c(false);
                return d0Var;
            }
            e0 e0Var = d0Var.h;
            if (e0Var != null) {
                wy1.d.c(e0Var);
            }
            i++;
            if (i > 20) {
                throw new ProtocolException("Too many follow-up requests: " + i);
            }
            eVar.c(true);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0123  */
    /* JADX WARN: Code duplicated, block: B:103:0x0140  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:77:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:86:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:90:0x0109  */
    /* JADX WARN: Code duplicated, block: B:96:0x011a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x011c  */
    public final y b(d0 d0Var, okhttp3.internal.connection.c cVar) throws IOException {
        x xVar;
        String strA;
        y yVar;
        t.a aVarG;
        t tVarB;
        y.a aVarA;
        boolean z;
        d0 d0Var2;
        okhttp3.internal.connection.h hVar;
        g0 g0Var = (cVar == null || (hVar = cVar.a) == null) ? null : hVar.r;
        int i = d0Var.e;
        String str = d0Var.b.c;
        if (i == 307 || i == 308) {
            xVar = this.a;
            if (xVar.h) {
                strA = d0Var.g.a("Location");
                if (strA == null) {
                    strA = null;
                }
                if (strA != null) {
                    yVar = d0Var.b;
                    t tVar = yVar.b;
                    tVar.getClass();
                    aVarG = tVar.g(strA);
                    if (aVarG != null) {
                        tVarB = aVarG.b();
                    } else {
                        tVarB = null;
                    }
                    if (tVarB != null) {
                        if (!kotlin.jvm.internal.i.a(tVarB.b, yVar.b.b) || xVar.i) {
                            aVarA = yVar.a();
                            if (f.a(str)) {
                                boolean zEquals = str.equals("PROPFIND");
                                int i2 = d0Var.e;
                                z = !zEquals || i2 == 308 || i2 == 307;
                                if (!str.equals("PROPFIND") || i2 == 308 || i2 == 307) {
                                    aVarA.e(str, z ? yVar.e : null);
                                } else {
                                    aVarA.e("GET", null);
                                }
                                if (!z) {
                                    aVarA.c.f("Transfer-Encoding");
                                    aVarA.c.f("Content-Length");
                                    aVarA.c.f("Content-Type");
                                }
                            }
                            if (!wy1.d.a(yVar.b, tVarB)) {
                                aVarA.c.f("Authorization");
                            }
                            aVarA.a = tVarB;
                            return aVarA.b();
                        }
                    }
                }
            }
        } else {
            if (i == 401) {
                return this.a.g.a(g0Var, d0Var);
            }
            if (i != 421) {
                if (i == 503) {
                    d0 d0Var3 = d0Var.k;
                    if ((d0Var3 == null || d0Var3.e != 503) && d(d0Var, Integer.MAX_VALUE) == 0) {
                        return d0Var.b;
                    }
                } else {
                    if (i == 407) {
                        kotlin.jvm.internal.i.c(g0Var);
                        if (g0Var.b.type() != Proxy.Type.HTTP) {
                            throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                        }
                        this.a.o.getClass();
                        return null;
                    }
                    if (i != 408) {
                        switch (i) {
                            case 300:
                            case MsgSubType.addBlackList /* 301 */:
                            case MsgSubType.removeBlackList /* 302 */:
                            case MsgSubType.flowLimit /* 303 */:
                                xVar = this.a;
                                if (xVar.h) {
                                    strA = d0Var.g.a("Location");
                                    if (strA == null) {
                                        strA = null;
                                    }
                                    if (strA != null) {
                                        yVar = d0Var.b;
                                        t tVar2 = yVar.b;
                                        tVar2.getClass();
                                        aVarG = tVar2.g(strA);
                                        if (aVarG != null) {
                                            tVarB = aVarG.b();
                                        } else {
                                            tVarB = null;
                                        }
                                        if (tVarB != null) {
                                            if (!kotlin.jvm.internal.i.a(tVarB.b, yVar.b.b)) {
                                                break;
                                            }
                                            aVarA = yVar.a();
                                            if (f.a(str)) {
                                                boolean zEquals2 = str.equals("PROPFIND");
                                                int i3 = d0Var.e;
                                                if (zEquals2) {
                                                }
                                                if (str.equals("PROPFIND")) {
                                                    aVarA.e(str, z ? yVar.e : null);
                                                } else {
                                                    aVarA.e(str, z ? yVar.e : null);
                                                }
                                                if (!z) {
                                                    aVarA.c.f("Transfer-Encoding");
                                                    aVarA.c.f("Content-Length");
                                                    aVarA.c.f("Content-Type");
                                                }
                                            }
                                            if (!wy1.d.a(yVar.b, tVarB)) {
                                                aVarA.c.f("Authorization");
                                            }
                                            aVarA.a = tVarB;
                                            return aVarA.b();
                                        }
                                    }
                                }
                            default:
                                return null;
                        }
                    } else if (this.a.f && (((d0Var2 = d0Var.k) == null || d0Var2.e != 408) && d(d0Var, 0) <= 0)) {
                        return d0Var.b;
                    }
                }
            } else if (cVar != null && !kotlin.jvm.internal.i.a(cVar.d.h.a.e, cVar.a.r.a.a.e)) {
                okhttp3.internal.connection.h hVar2 = cVar.a;
                synchronized (hVar2) {
                    hVar2.j = true;
                }
                return d0Var.b;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0047  */
    /* JADX WARN: Code duplicated, block: B:36:0x004c  */
    /* JADX WARN: Code duplicated, block: B:38:0x004f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0063 A[ADDED_TO_REGION, DONT_GENERATE, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:50:0x0065 A[Catch: all -> 0x007b, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:46:0x005f, B:50:0x0065, B:54:0x0077), top: B:74:0x005f }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0080  */
    /* JADX WARN: Code duplicated, block: B:62:0x0082  */
    /* JADX WARN: Code duplicated, block: B:63:0x0084  */
    /* JADX WARN: Code duplicated, block: B:65:0x0088  */
    /* JADX WARN: Code duplicated, block: B:68:0x008f  */
    /* JADX WARN: Code duplicated, block: B:73:0x009a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:74:0x005f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final boolean c(IOException iOException, okhttp3.internal.connection.e eVar, y yVar, boolean z) {
        okhttp3.internal.connection.d dVar;
        int i;
        boolean zA;
        g0 g0Var;
        k.a aVar;
        k kVar;
        okhttp3.internal.connection.h hVar;
        if (!this.a.f || ((z && (iOException instanceof FileNotFoundException)) || (iOException instanceof ProtocolException))) {
            return false;
        }
        if (!(iOException instanceof InterruptedIOException)) {
            if (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) {
                return false;
            }
            dVar = eVar.f;
            kotlin.jvm.internal.i.c(dVar);
            i = dVar.c;
            if (i != 0) {
                if (dVar.f != null) {
                    zA = true;
                } else {
                    g0Var = null;
                    if (i <= 1) {
                        synchronized (hVar) {
                            if (hVar.k != 0) {
                                g0Var = hVar.r;
                            }
                        }
                    }
                    if (g0Var != null) {
                        dVar.f = g0Var;
                    } else {
                        aVar = dVar.a;
                        zA = aVar != null ? kVar.a() : kVar.a();
                    }
                    zA = true;
                }
            } else if (dVar.f != null) {
                zA = true;
            } else {
                g0Var = null;
                if (i <= 1) {
                    synchronized (hVar) {
                        if (hVar.k != 0) {
                            g0Var = hVar.r;
                        }
                    }
                }
                if (g0Var != null) {
                    dVar.f = g0Var;
                } else {
                    aVar = dVar.a;
                    if (aVar != null) {
                    }
                }
                zA = true;
            }
            if (!zA) {
                return true;
            }
        } else if ((iOException instanceof SocketTimeoutException) && !z) {
            dVar = eVar.f;
            kotlin.jvm.internal.i.c(dVar);
            i = dVar.c;
            if (i != 0 && dVar.d == 0 && dVar.e == 0) {
                zA = false;
            } else if (dVar.f != null) {
                zA = true;
            } else {
                g0Var = null;
                if (i <= 1 && dVar.d <= 1 && dVar.e <= 0 && (hVar = dVar.i.g) != null) {
                    synchronized (hVar) {
                        if (hVar.k != 0 && wy1.d.a(hVar.r.a.a, dVar.h.a)) {
                            g0Var = hVar.r;
                        }
                    }
                }
                if (g0Var != null) {
                    dVar.f = g0Var;
                } else {
                    aVar = dVar.a;
                    if ((aVar != null || !aVar.a()) && (kVar = dVar.b) != null) {
                    }
                }
                zA = true;
            }
            if (!zA) {
                return true;
            }
        }
        return false;
    }
}
