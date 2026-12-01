package anet.channel.session;

import android.net.Network;
import android.os.Build;
import android.util.Pair;
import anet.channel.request.BodyEntry;
import anet.channel.statist.ExceptionStatistic;
import anet.channel.statist.RequestStatistic;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.util.ALog;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import org.apache.http.conn.ConnectTimeoutException;
import u3.q;
import u3.r;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3922a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Map<String, List<String>> f3923b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f3924c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f3925d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f3926e;
    }

    public static a a(l3.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1190791292") ? (a) iSurgeon.surgeon$dispatch("-1190791292", new Object[]{cVar}) : d(cVar, null, false);
    }

    public static void b(l3.c cVar, i.b bVar, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-126167063")) {
            iSurgeon.surgeon$dispatch("-126167063", new Object[]{cVar, bVar, Boolean.valueOf(z10)});
        } else {
            d(cVar, bVar, z10);
        }
    }

    public static void c(l3.c cVar, anetwork.channel.unified.b.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1104307275")) {
            iSurgeon.surgeon$dispatch("1104307275", new Object[]{cVar, aVar});
        } else {
            d(cVar, aVar, false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:188:0x0401 A[Catch: all -> 0x03f5, TryCatch #41 {all -> 0x03f5, blocks: (B:15:0x005a, B:186:0x03fb, B:188:0x0401, B:189:0x0405, B:191:0x040e, B:193:0x0424, B:192:0x041f, B:202:0x0444, B:211:0x047b, B:240:0x0580, B:249:0x05a7, B:258:0x05ce, B:267:0x05f3), top: B:303:0x005a }] */
    /* JADX WARN: Code duplicated, block: B:191:0x040e A[Catch: all -> 0x03f5, TryCatch #41 {all -> 0x03f5, blocks: (B:15:0x005a, B:186:0x03fb, B:188:0x0401, B:189:0x0405, B:191:0x040e, B:193:0x0424, B:192:0x041f, B:202:0x0444, B:211:0x047b, B:240:0x0580, B:249:0x05a7, B:258:0x05ce, B:267:0x05f3), top: B:303:0x005a }] */
    /* JADX WARN: Code duplicated, block: B:192:0x041f A[Catch: all -> 0x03f5, TryCatch #41 {all -> 0x03f5, blocks: (B:15:0x005a, B:186:0x03fb, B:188:0x0401, B:189:0x0405, B:191:0x040e, B:193:0x0424, B:192:0x041f, B:202:0x0444, B:211:0x047b, B:240:0x0580, B:249:0x05a7, B:258:0x05ce, B:267:0x05f3), top: B:303:0x005a }] */
    /* JADX WARN: Code duplicated, block: B:221:0x04d2 A[Catch: all -> 0x00e4, TRY_LEAVE, TryCatch #34 {all -> 0x00e4, blocks: (B:16:0x005e, B:18:0x006c, B:19:0x0075, B:20:0x0080, B:21:0x0089, B:22:0x0098, B:23:0x00a1, B:25:0x00b4, B:28:0x00c9, B:53:0x0130, B:55:0x0138, B:56:0x014e, B:58:0x0190, B:60:0x019a, B:62:0x01a0, B:64:0x01b0, B:65:0x01db, B:219:0x04a2, B:221:0x04d2, B:229:0x0513, B:231:0x0543, B:98:0x0244, B:100:0x025f, B:102:0x0281, B:111:0x0295, B:113:0x02b5, B:115:0x02be, B:119:0x02cb, B:121:0x02cf, B:123:0x02dd, B:124:0x02e4, B:125:0x02ec, B:136:0x033f, B:139:0x036b, B:141:0x0397, B:128:0x02f6, B:134:0x0330, B:135:0x0337, B:52:0x0124), top: B:296:0x005e }] */
    /* JADX WARN: Code duplicated, block: B:231:0x0543 A[Catch: all -> 0x00e4, TRY_LEAVE, TryCatch #34 {all -> 0x00e4, blocks: (B:16:0x005e, B:18:0x006c, B:19:0x0075, B:20:0x0080, B:21:0x0089, B:22:0x0098, B:23:0x00a1, B:25:0x00b4, B:28:0x00c9, B:53:0x0130, B:55:0x0138, B:56:0x014e, B:58:0x0190, B:60:0x019a, B:62:0x01a0, B:64:0x01b0, B:65:0x01db, B:219:0x04a2, B:221:0x04d2, B:229:0x0513, B:231:0x0543, B:98:0x0244, B:100:0x025f, B:102:0x0281, B:111:0x0295, B:113:0x02b5, B:115:0x02be, B:119:0x02cb, B:121:0x02cf, B:123:0x02dd, B:124:0x02e4, B:125:0x02ec, B:136:0x033f, B:139:0x036b, B:141:0x0397, B:128:0x02f6, B:134:0x0330, B:135:0x0337, B:52:0x0124), top: B:296:0x005e }] */
    /* JADX WARN: Code duplicated, block: B:284:0x0468 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:288:0x056d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:290:0x05e2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:292:0x048c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:294:0x04fc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:299:0x0432 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:301:0x0617 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:304:0x0594 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:310:0x05bb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static a d(l3.c cVar, anet.channel.j jVar, boolean z10) throws Throwable {
        String str;
        String str2;
        HttpURLConnection httpURLConnectionE;
        Throwable th2;
        l3.c cVar2;
        int i10;
        String strC;
        boolean z11 = z10;
        int i11 = 2;
        String str3 = "hostnameVerifier";
        String str4 = "sslSocketFactory";
        String message = CodeInputView.EMPTY_TEXT;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1991175486")) {
            return (a) iSurgeon.surgeon$dispatch("-1991175486", new Object[]{cVar, jVar, Boolean.valueOf(z11)});
        }
        a aVar = new a();
        Exception exc = null;
        if (cVar != null && cVar.e() != null) {
            l3.c cVarB = cVar;
            HttpURLConnection httpURLConnection = null;
            while (true) {
                if (NetworkStatusHelper.d()) {
                    try {
                        try {
                            httpURLConnectionE = e(cVarB, z11);
                            try {
                                try {
                                    String strD = cVarB.d();
                                    String string = httpURLConnectionE.getURL().toString();
                                    try {
                                        Object[] objArr = new Object[i11];
                                        objArr[0] = "request URL";
                                        objArr[1] = string;
                                        ALog.f("awcn.HttpConnector", CodeInputView.EMPTY_TEXT, strD, objArr);
                                        String strD2 = cVarB.d();
                                        String requestMethod = httpURLConnectionE.getRequestMethod();
                                        Object[] objArr2 = new Object[i11];
                                        objArr2[0] = "request Method";
                                        objArr2[1] = requestMethod;
                                        ALog.f("awcn.HttpConnector", CodeInputView.EMPTY_TEXT, strD2, objArr2);
                                        String strD3 = cVarB.d();
                                        String string2 = httpURLConnectionE.getRequestProperties().toString();
                                        Object[] objArr3 = new Object[i11];
                                        objArr3[0] = "request headers";
                                        objArr3[1] = string2;
                                        ALog.f("awcn.HttpConnector", CodeInputView.EMPTY_TEXT, strD3, objArr3);
                                        cVar2 = cVarB;
                                        try {
                                            try {
                                                try {
                                                    cVarB.f14529r.reqHeadDeflateSize = httpURLConnectionE.getRequestProperties().toString().length();
                                                    RequestStatistic requestStatistic = cVar2.f14529r;
                                                    requestStatistic.reqHeadInflateSize = requestStatistic.reqHeadDeflateSize;
                                                    cVar2.f14529r.sendStart = System.currentTimeMillis();
                                                    if (z10) {
                                                        g3.a.f13434b.a(cVar2.f14529r.span, "netReqSendStart", "send multi path request by cellular");
                                                    } else {
                                                        try {
                                                            g3.a.f13434b.a(cVar2.f14529r.span, "netReqSendStart", "type=HttpURLConnection");
                                                            RequestStatistic requestStatistic2 = cVar2.f14529r;
                                                            requestStatistic2.processTime = requestStatistic2.sendStart - cVar2.f14529r.start;
                                                        } catch (SSLHandshakeException e10) {
                                                            e = e10;
                                                            cVarB = cVar2;
                                                            str = str3;
                                                            str2 = str4;
                                                            anet.channel.strategy.m.a().c(cVarB.b());
                                                            f(cVarB, aVar, jVar, -402, e);
                                                            ALog.e("awcn.HttpConnector", "HTTP Connect SSLHandshakeException", cVarB.d(), "host", cVarB.b(), e);
                                                            if (httpURLConnectionE instanceof HttpsURLConnection) {
                                                                ALog.e("awcn.HttpConnector", "SSL Error Info.", cVarB.d(), str2, ((HttpsURLConnection) httpURLConnectionE).getSSLSocketFactory(), str, ((HttpsURLConnection) httpURLConnectionE).getHostnameVerifier());
                                                            }
                                                            if (httpURLConnectionE != null) {
                                                                try {
                                                                    httpURLConnectionE.disconnect();
                                                                } catch (Exception e11) {
                                                                    ALog.d("awcn.HttpConnector", "http disconnect", null, e11, new Object[0]);
                                                                }
                                                            }
                                                            return aVar;
                                                        } catch (SSLException e12) {
                                                            e = e12;
                                                            cVarB = cVar2;
                                                            str = str3;
                                                            str2 = str4;
                                                            anet.channel.strategy.m.a().c(cVarB.b());
                                                            f(cVarB, aVar, jVar, -402, e);
                                                            ALog.e("awcn.HttpConnector", "connect SSLException", cVarB.d(), "host", cVarB.b(), e);
                                                            if (httpURLConnectionE instanceof HttpsURLConnection) {
                                                                ALog.e("awcn.HttpConnector", "SSL Error Info.", cVarB.d(), str2, ((HttpsURLConnection) httpURLConnectionE).getSSLSocketFactory(), str, ((HttpsURLConnection) httpURLConnectionE).getHostnameVerifier());
                                                            }
                                                            if (httpURLConnectionE != null) {
                                                                try {
                                                                    httpURLConnectionE.disconnect();
                                                                } catch (Exception e13) {
                                                                    ALog.d("awcn.HttpConnector", "http disconnect", null, e13, new Object[0]);
                                                                }
                                                            }
                                                            return aVar;
                                                        }
                                                    }
                                                    httpURLConnectionE.connect();
                                                    h(httpURLConnectionE, cVar2);
                                                    if (!z10) {
                                                        cVar2.f14529r.sendEnd = System.currentTimeMillis();
                                                        RequestStatistic requestStatistic3 = cVar2.f14529r;
                                                        requestStatistic3.sendDataTime = requestStatistic3.sendEnd - cVar2.f14529r.sendStart;
                                                    }
                                                    aVar.f3922a = httpURLConnectionE.getResponseCode();
                                                    aVar.f3923b = u3.h.b(httpURLConnectionE.getHeaderFields());
                                                    ALog.f("awcn.HttpConnector", CodeInputView.EMPTY_TEXT, cVar2.d(), "response code", Integer.valueOf(aVar.f3922a));
                                                    ALog.f("awcn.HttpConnector", CodeInputView.EMPTY_TEXT, cVar2.d(), "response headers", aVar.f3923b);
                                                    if (u3.h.a(cVar2, aVar.f3922a) && (strC = u3.h.c("Location", aVar.f3923b)) != null) {
                                                        u3.i iVarB = u3.i.b(strC);
                                                        if (iVarB == null) {
                                                            ALog.e("awcn.HttpConnector", "redirect url is invalid!", cVar2.d(), "redirect url", strC);
                                                            break;
                                                        }
                                                        str = str3;
                                                        str2 = str4;
                                                        try {
                                                            ALog.f("awcn.HttpConnector", "redirect", cVar2.d(), "to url", iVarB.toString());
                                                            l3.c.a aVarF = cVar2.f();
                                                            aVarF.d("GET");
                                                            aVarF.c();
                                                            aVarF.h(iVarB);
                                                            aVarF.e(cVar2.c() + 1);
                                                            aVarF.f();
                                                            cVarB = aVarF.b();
                                                            try {
                                                                cVarB.f14529r.recordRedirect(aVar.f3922a, iVarB.d());
                                                                cVarB.f14529r.locationUrl = strC;
                                                                try {
                                                                    httpURLConnectionE.disconnect();
                                                                } catch (Exception e14) {
                                                                    ALog.d("awcn.HttpConnector", "http disconnect", null, e14, new Object[0]);
                                                                }
                                                                z11 = z10;
                                                                httpURLConnection = httpURLConnectionE;
                                                                str3 = str;
                                                                str4 = str2;
                                                                exc = null;
                                                                i11 = 2;
                                                            } catch (ConnectException e15) {
                                                                e = e15;
                                                                httpURLConnection = httpURLConnectionE;
                                                                f(cVarB, aVar, jVar, -406, e);
                                                                ALog.d("awcn.HttpConnector", "HTTP Connect Exception", cVarB.d(), e, new Object[0]);
                                                                NetworkStatusHelper.f();
                                                                if (httpURLConnection != null) {
                                                                    try {
                                                                        httpURLConnection.disconnect();
                                                                    } catch (Exception e16) {
                                                                        ALog.d("awcn.HttpConnector", "http disconnect", null, e16, new Object[0]);
                                                                    }
                                                                }
                                                                return aVar;
                                                            } catch (SocketTimeoutException e17) {
                                                                e = e17;
                                                                httpURLConnection = httpURLConnectionE;
                                                                f(cVarB, aVar, jVar, -401, e);
                                                                ALog.d("awcn.HttpConnector", "HTTP Socket Timeout", cVarB.d(), e, new Object[0]);
                                                                NetworkStatusHelper.f();
                                                                if (httpURLConnection != null) {
                                                                    try {
                                                                        httpURLConnection.disconnect();
                                                                    } catch (Exception e18) {
                                                                        ALog.d("awcn.HttpConnector", "http disconnect", null, e18, new Object[0]);
                                                                    }
                                                                }
                                                                return aVar;
                                                            } catch (UnknownHostException e19) {
                                                                e = e19;
                                                                httpURLConnection = httpURLConnectionE;
                                                                f(cVarB, aVar, jVar, -405, e);
                                                                ALog.e("awcn.HttpConnector", "Unknown Host Exception", cVarB.d(), "host", cVarB.b(), e);
                                                                NetworkStatusHelper.f();
                                                                if (httpURLConnection != null) {
                                                                    try {
                                                                        httpURLConnection.disconnect();
                                                                    } catch (Exception e20) {
                                                                        ALog.d("awcn.HttpConnector", "http disconnect", null, e20, new Object[0]);
                                                                    }
                                                                }
                                                                return aVar;
                                                            } catch (CancellationException e21) {
                                                                e = e21;
                                                                httpURLConnection = httpURLConnectionE;
                                                                f(cVarB, aVar, jVar, -204, e);
                                                                ALog.d("awcn.HttpConnector", "HTTP Request Cancel", cVarB.d(), e, new Object[0]);
                                                                if (httpURLConnection != null) {
                                                                    try {
                                                                        httpURLConnection.disconnect();
                                                                    } catch (Exception e22) {
                                                                        ALog.d("awcn.HttpConnector", "http disconnect", null, e22, new Object[0]);
                                                                    }
                                                                }
                                                                return aVar;
                                                            } catch (SSLHandshakeException e23) {
                                                                e = e23;
                                                                anet.channel.strategy.m.a().c(cVarB.b());
                                                                f(cVarB, aVar, jVar, -402, e);
                                                                ALog.e("awcn.HttpConnector", "HTTP Connect SSLHandshakeException", cVarB.d(), "host", cVarB.b(), e);
                                                                if (httpURLConnectionE instanceof HttpsURLConnection) {
                                                                    ALog.e("awcn.HttpConnector", "SSL Error Info.", cVarB.d(), str2, ((HttpsURLConnection) httpURLConnectionE).getSSLSocketFactory(), str, ((HttpsURLConnection) httpURLConnectionE).getHostnameVerifier());
                                                                }
                                                                if (httpURLConnectionE != null) {
                                                                    httpURLConnectionE.disconnect();
                                                                }
                                                                return aVar;
                                                            } catch (SSLException e24) {
                                                                e = e24;
                                                                anet.channel.strategy.m.a().c(cVarB.b());
                                                                f(cVarB, aVar, jVar, -402, e);
                                                                ALog.e("awcn.HttpConnector", "connect SSLException", cVarB.d(), "host", cVarB.b(), e);
                                                                if (httpURLConnectionE instanceof HttpsURLConnection) {
                                                                    ALog.e("awcn.HttpConnector", "SSL Error Info.", cVarB.d(), str2, ((HttpsURLConnection) httpURLConnectionE).getSSLSocketFactory(), str, ((HttpsURLConnection) httpURLConnectionE).getHostnameVerifier());
                                                                }
                                                                if (httpURLConnectionE != null) {
                                                                    httpURLConnectionE.disconnect();
                                                                }
                                                                return aVar;
                                                            } catch (ConnectTimeoutException e25) {
                                                                e = e25;
                                                                httpURLConnection = httpURLConnectionE;
                                                                f(cVarB, aVar, jVar, -400, e);
                                                                ALog.d("awcn.HttpConnector", "HTTP Connect Timeout", cVarB.d(), e, new Object[0]);
                                                                NetworkStatusHelper.f();
                                                                if (httpURLConnection != null) {
                                                                    try {
                                                                        httpURLConnection.disconnect();
                                                                    } catch (Exception e26) {
                                                                        ALog.d("awcn.HttpConnector", "http disconnect", null, e26, new Object[0]);
                                                                    }
                                                                }
                                                                return aVar;
                                                            } catch (IOException e27) {
                                                                e = e27;
                                                                httpURLConnection = httpURLConnectionE;
                                                                f(cVarB, aVar, jVar, -404, e);
                                                                ALog.e("awcn.HttpConnector", "IO Exception", cVarB.d(), "host", cVarB.b(), e);
                                                                NetworkStatusHelper.f();
                                                                if (httpURLConnection != null) {
                                                                    try {
                                                                        httpURLConnection.disconnect();
                                                                    } catch (Exception e28) {
                                                                        ALog.d("awcn.HttpConnector", "http disconnect", null, e28, new Object[0]);
                                                                    }
                                                                }
                                                                return aVar;
                                                            } catch (Exception e29) {
                                                                e = e29;
                                                                httpURLConnection = httpURLConnectionE;
                                                                if (e.getMessage() != null) {
                                                                    message = e.getMessage();
                                                                }
                                                                if (message.contains("not verified")) {
                                                                    anet.channel.strategy.m.a().c(cVarB.b());
                                                                    f(cVarB, aVar, jVar, -403, e);
                                                                } else {
                                                                    f(cVarB, aVar, jVar, -101, e);
                                                                }
                                                                ALog.d("awcn.HttpConnector", "HTTP Exception", cVarB.d(), e, new Object[0]);
                                                                if (httpURLConnection != null) {
                                                                    try {
                                                                        httpURLConnection.disconnect();
                                                                    } catch (Exception e30) {
                                                                        ALog.d("awcn.HttpConnector", "http disconnect", null, e30, new Object[0]);
                                                                    }
                                                                }
                                                                return aVar;
                                                            }
                                                        } catch (SSLHandshakeException e31) {
                                                            e = e31;
                                                            cVarB = cVar2;
                                                            anet.channel.strategy.m.a().c(cVarB.b());
                                                            f(cVarB, aVar, jVar, -402, e);
                                                            ALog.e("awcn.HttpConnector", "HTTP Connect SSLHandshakeException", cVarB.d(), "host", cVarB.b(), e);
                                                            if (httpURLConnectionE instanceof HttpsURLConnection) {
                                                                ALog.e("awcn.HttpConnector", "SSL Error Info.", cVarB.d(), str2, ((HttpsURLConnection) httpURLConnectionE).getSSLSocketFactory(), str, ((HttpsURLConnection) httpURLConnectionE).getHostnameVerifier());
                                                            }
                                                            if (httpURLConnectionE != null) {
                                                                httpURLConnectionE.disconnect();
                                                            }
                                                            return aVar;
                                                        } catch (SSLException e32) {
                                                            e = e32;
                                                            cVarB = cVar2;
                                                            anet.channel.strategy.m.a().c(cVarB.b());
                                                            f(cVarB, aVar, jVar, -402, e);
                                                            ALog.e("awcn.HttpConnector", "connect SSLException", cVarB.d(), "host", cVarB.b(), e);
                                                            if (httpURLConnectionE instanceof HttpsURLConnection) {
                                                                ALog.e("awcn.HttpConnector", "SSL Error Info.", cVarB.d(), str2, ((HttpsURLConnection) httpURLConnectionE).getSSLSocketFactory(), str, ((HttpsURLConnection) httpURLConnectionE).getHostnameVerifier());
                                                            }
                                                            if (httpURLConnectionE != null) {
                                                                httpURLConnectionE.disconnect();
                                                            }
                                                            return aVar;
                                                        }
                                                    } else {
                                                        break;
                                                    }
                                                } catch (CancellationException e33) {
                                                    e = e33;
                                                    httpURLConnection = httpURLConnectionE;
                                                    cVarB = cVar2;
                                                    f(cVarB, aVar, jVar, -204, e);
                                                    ALog.d("awcn.HttpConnector", "HTTP Request Cancel", cVarB.d(), e, new Object[0]);
                                                    if (httpURLConnection != null) {
                                                        httpURLConnection.disconnect();
                                                    }
                                                } catch (Exception e34) {
                                                    e = e34;
                                                    httpURLConnection = httpURLConnectionE;
                                                    cVarB = cVar2;
                                                    if (e.getMessage() != null) {
                                                        message = e.getMessage();
                                                    }
                                                    if (message.contains("not verified")) {
                                                        anet.channel.strategy.m.a().c(cVarB.b());
                                                        f(cVarB, aVar, jVar, -403, e);
                                                    } else {
                                                        f(cVarB, aVar, jVar, -101, e);
                                                    }
                                                    ALog.d("awcn.HttpConnector", "HTTP Exception", cVarB.d(), e, new Object[0]);
                                                    if (httpURLConnection != null) {
                                                        httpURLConnection.disconnect();
                                                    }
                                                }
                                            } catch (SSLHandshakeException e35) {
                                                e = e35;
                                                str = str3;
                                                str2 = str4;
                                                cVarB = cVar2;
                                                anet.channel.strategy.m.a().c(cVarB.b());
                                                f(cVarB, aVar, jVar, -402, e);
                                                ALog.e("awcn.HttpConnector", "HTTP Connect SSLHandshakeException", cVarB.d(), "host", cVarB.b(), e);
                                                if (httpURLConnectionE instanceof HttpsURLConnection) {
                                                    ALog.e("awcn.HttpConnector", "SSL Error Info.", cVarB.d(), str2, ((HttpsURLConnection) httpURLConnectionE).getSSLSocketFactory(), str, ((HttpsURLConnection) httpURLConnectionE).getHostnameVerifier());
                                                }
                                                if (httpURLConnectionE != null) {
                                                    httpURLConnectionE.disconnect();
                                                }
                                                return aVar;
                                            } catch (SSLException e36) {
                                                e = e36;
                                                str = str3;
                                                str2 = str4;
                                                cVarB = cVar2;
                                                anet.channel.strategy.m.a().c(cVarB.b());
                                                f(cVarB, aVar, jVar, -402, e);
                                                ALog.e("awcn.HttpConnector", "connect SSLException", cVarB.d(), "host", cVarB.b(), e);
                                                if (httpURLConnectionE instanceof HttpsURLConnection) {
                                                    ALog.e("awcn.HttpConnector", "SSL Error Info.", cVarB.d(), str2, ((HttpsURLConnection) httpURLConnectionE).getSSLSocketFactory(), str, ((HttpsURLConnection) httpURLConnectionE).getHostnameVerifier());
                                                }
                                                if (httpURLConnectionE != null) {
                                                    httpURLConnectionE.disconnect();
                                                }
                                                return aVar;
                                            }
                                        } catch (ConnectException e37) {
                                            e = e37;
                                            httpURLConnection = httpURLConnectionE;
                                            cVarB = cVar2;
                                            f(cVarB, aVar, jVar, -406, e);
                                            ALog.d("awcn.HttpConnector", "HTTP Connect Exception", cVarB.d(), e, new Object[0]);
                                            NetworkStatusHelper.f();
                                            if (httpURLConnection != null) {
                                                httpURLConnection.disconnect();
                                            }
                                        } catch (SocketTimeoutException e38) {
                                            e = e38;
                                            httpURLConnection = httpURLConnectionE;
                                            cVarB = cVar2;
                                            f(cVarB, aVar, jVar, -401, e);
                                            ALog.d("awcn.HttpConnector", "HTTP Socket Timeout", cVarB.d(), e, new Object[0]);
                                            NetworkStatusHelper.f();
                                            if (httpURLConnection != null) {
                                                httpURLConnection.disconnect();
                                            }
                                        } catch (UnknownHostException e39) {
                                            e = e39;
                                            httpURLConnection = httpURLConnectionE;
                                            cVarB = cVar2;
                                            f(cVarB, aVar, jVar, -405, e);
                                            ALog.e("awcn.HttpConnector", "Unknown Host Exception", cVarB.d(), "host", cVarB.b(), e);
                                            NetworkStatusHelper.f();
                                            if (httpURLConnection != null) {
                                                httpURLConnection.disconnect();
                                            }
                                        } catch (ConnectTimeoutException e40) {
                                            e = e40;
                                            httpURLConnection = httpURLConnectionE;
                                            cVarB = cVar2;
                                            f(cVarB, aVar, jVar, -400, e);
                                            ALog.d("awcn.HttpConnector", "HTTP Connect Timeout", cVarB.d(), e, new Object[0]);
                                            NetworkStatusHelper.f();
                                            if (httpURLConnection != null) {
                                                httpURLConnection.disconnect();
                                            }
                                        } catch (IOException e41) {
                                            e = e41;
                                            httpURLConnection = httpURLConnectionE;
                                            cVarB = cVar2;
                                            f(cVarB, aVar, jVar, -404, e);
                                            ALog.e("awcn.HttpConnector", "IO Exception", cVarB.d(), "host", cVarB.b(), e);
                                            NetworkStatusHelper.f();
                                            if (httpURLConnection != null) {
                                                httpURLConnection.disconnect();
                                            }
                                        }
                                    } catch (ConnectException e42) {
                                        e = e42;
                                        cVar2 = cVarB;
                                    } catch (SocketTimeoutException e43) {
                                        e = e43;
                                        cVar2 = cVarB;
                                    } catch (UnknownHostException e44) {
                                        e = e44;
                                        cVar2 = cVarB;
                                    } catch (CancellationException e45) {
                                        e = e45;
                                        cVar2 = cVarB;
                                    } catch (SSLHandshakeException e46) {
                                        e = e46;
                                        cVar2 = cVarB;
                                    } catch (SSLException e47) {
                                        e = e47;
                                        cVar2 = cVarB;
                                    } catch (ConnectTimeoutException e48) {
                                        e = e48;
                                        cVar2 = cVarB;
                                    } catch (IOException e49) {
                                        e = e49;
                                        cVar2 = cVarB;
                                    } catch (Exception e50) {
                                        e = e50;
                                        cVar2 = cVarB;
                                    }
                                } catch (Throwable th3) {
                                    th2 = th3;
                                    httpURLConnection = httpURLConnectionE;
                                    if (httpURLConnection == null) {
                                        throw th2;
                                    }
                                    try {
                                        httpURLConnection.disconnect();
                                        throw th2;
                                    } catch (Exception e51) {
                                        ALog.d("awcn.HttpConnector", "http disconnect", null, e51, new Object[0]);
                                        throw th2;
                                    }
                                }
                            } catch (ConnectException e52) {
                                e = e52;
                            } catch (SocketTimeoutException e53) {
                                e = e53;
                            } catch (UnknownHostException e54) {
                                e = e54;
                            } catch (CancellationException e55) {
                                e = e55;
                            } catch (SSLHandshakeException e56) {
                                e = e56;
                            } catch (SSLException e57) {
                                e = e57;
                            } catch (ConnectTimeoutException e58) {
                                e = e58;
                            } catch (IOException e59) {
                                e = e59;
                            } catch (Exception e60) {
                                e = e60;
                            }
                        } catch (Throwable th4) {
                            th2 = th4;
                        }
                    } catch (ConnectException e61) {
                        e = e61;
                    } catch (SocketTimeoutException e62) {
                        e = e62;
                    } catch (UnknownHostException e63) {
                        e = e63;
                    } catch (CancellationException e64) {
                        e = e64;
                    } catch (SSLHandshakeException e65) {
                        e = e65;
                        str = str3;
                        str2 = str4;
                        httpURLConnectionE = httpURLConnection;
                    } catch (SSLException e66) {
                        e = e66;
                        str = str3;
                        str2 = str4;
                        httpURLConnectionE = httpURLConnection;
                    } catch (ConnectTimeoutException e67) {
                        e = e67;
                    } catch (IOException e68) {
                        e = e68;
                    } catch (Exception e69) {
                        e = e69;
                    }
                } else {
                    f(cVarB, aVar, jVar, -200, exc);
                }
            }
            String strC2 = u3.h.c("Content-Encoding", aVar.f3923b);
            aVar.f3925d = strC2;
            cVar2.f14529r.contentEncoding = strC2;
            cVar2.f14529r.contentType = u3.h.c("Content-Type", aVar.f3923b);
            if ("HEAD".equals(cVar2.f14516e) || (i10 = aVar.f3922a) == 304 || i10 == 204 || (i10 >= 100 && i10 < 200)) {
                if (jVar != null) {
                    jVar.onResponseCode(aVar.f3922a, aVar.f3923b);
                }
                cVar2.f14529r.rspStart = System.currentTimeMillis();
            } else {
                int iE = u3.h.e(aVar.f3923b);
                aVar.f3924c = iE;
                cVar2.f14529r.contentLength = iE;
                RequestStatistic requestStatistic4 = cVar2.f14529r;
                requestStatistic4.bodyDeflatedType = d.b(requestStatistic4.contentEncoding);
                cVar2.f14529r.bodyDeflatedRefer = 0;
                String str5 = aVar.f3925d;
                boolean z12 = str5 != null && (str5.equalsIgnoreCase("zstd") || aVar.f3925d.equalsIgnoreCase("gzip"));
                aVar.f3926e = z12;
                if (z12) {
                    aVar.f3923b.remove("Content-Encoding");
                    aVar.f3923b.remove("Content-Length");
                }
                if (jVar != null) {
                    jVar.onResponseCode(aVar.f3922a, aVar.f3923b);
                }
                cVar2.f14529r.rspStart = System.currentTimeMillis();
                try {
                    g(httpURLConnectionE, cVar2, aVar, jVar);
                    cVar2.f14529r.bodyDeflatedRet = 1;
                } catch (IOException e70) {
                    cVar2.f14529r.bodyDeflatedRet = 0;
                    f(cVar2, aVar, jVar, -100, e70);
                    ALog.e("awcn.HttpConnector", "decompress error ", cVar2.d(), "bodyDeflatedType", aVar.f3925d, e70);
                    NetworkStatusHelper.f();
                    try {
                        httpURLConnectionE.disconnect();
                    } catch (Exception e71) {
                        ALog.d("awcn.HttpConnector", "http disconnect", null, e71, new Object[0]);
                    }
                }
            }
            RequestStatistic requestStatistic5 = cVar2.f14529r;
            requestStatistic5.firstDataTime = requestStatistic5.rspStart - cVar2.f14529r.sendEnd;
            cVar2.f14529r.rspHeadDeflateSize = aVar.f3923b.toString().length();
            RequestStatistic requestStatistic6 = cVar2.f14529r;
            requestStatistic6.rspHeadInflateSize = requestStatistic6.rspHeadDeflateSize;
            if (!cVar2.f14529r.isDone.get()) {
                cVar2.f14529r.ret = 1;
                cVar2.f14529r.statusCode = aVar.f3922a;
                cVar2.f14529r.netErrorCode = aVar.f3922a;
                cVar2.f14529r.msg = "SUCCESS";
                cVar2.f14529r.rspEnd = System.currentTimeMillis();
                g3.a.f13434b.a(cVar2.f14529r.span, "netRspRecvEnd", null);
            }
            if (jVar != null) {
                jVar.onFinish(aVar.f3922a, "SUCCESS", cVar2.f14529r);
            }
            try {
                httpURLConnectionE.disconnect();
            } catch (Exception e72) {
                ALog.d("awcn.HttpConnector", "http disconnect", null, e72, new Object[0]);
            }
        } else if (jVar != null) {
            jVar.onFinish(-102, u3.g.a(-102), new RequestStatistic(null, null));
        }
        return aVar;
    }

    public static HttpURLConnection e(l3.c cVar, boolean z10) throws IOException {
        HttpURLConnection httpURLConnection;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-746803540")) {
            return (HttpURLConnection) iSurgeon.surgeon$dispatch("-746803540", new Object[]{cVar, Boolean.valueOf(z10)});
        }
        boolean z11 = NetworkStatusHelper.f3968a;
        NetworkStatusHelper.NetworkStatus networkStatus = anet.channel.status.b.f3974c;
        NetworkStatusHelper.NetworkStatus networkStatus2 = NetworkStatusHelper.NetworkStatus.WIFI;
        Pair<String, Integer> pair = networkStatus != networkStatus2 ? null : anet.channel.status.b.f3982k;
        Proxy proxy = pair != null ? new Proxy(Proxy.Type.HTTP, new InetSocketAddress((String) pair.first, ((Integer) pair.second).intValue())) : null;
        anet.channel.status.b.f3974c.isMobile();
        URL urlE = cVar.e();
        Network network = anet.channel.status.b.f3974c == networkStatus2 ? anet.channel.status.b.f3992u : null;
        if (!z10 || network == null || Build.VERSION.SDK_INT < 23) {
            httpURLConnection = proxy != null ? (HttpURLConnection) urlE.openConnection(proxy) : (HttpURLConnection) urlE.openConnection();
        } else {
            ALog.e("awcn.HttpConnector", "openConnection by cellular", cVar.f14523l, new Object[0]);
            httpURLConnection = proxy != null ? (HttpURLConnection) network.openConnection(urlE, proxy) : (HttpURLConnection) network.openConnection(urlE);
        }
        httpURLConnection.setConnectTimeout(cVar.f14525n);
        httpURLConnection.setReadTimeout(cVar.f14526o);
        httpURLConnection.setRequestMethod(cVar.f14516e);
        if (cVar.f14520i != null) {
            httpURLConnection.setDoOutput(true);
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(cVar.f14517f);
        for (Map.Entry entry : mapUnmodifiableMap.entrySet()) {
            httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        String str = (String) mapUnmodifiableMap.get("Host");
        if (str == null) {
            str = cVar.f14513b.f16356b;
        }
        String strB = cVar.f14513b.a() ? q.b(str, ":", String.valueOf(cVar.f14513b.f16358d)) : str;
        httpURLConnection.setRequestProperty("Host", strB);
        if (anet.channel.status.b.f3976e.equals("cmwap")) {
            httpURLConnection.setRequestProperty("x-online-host", strB);
        }
        if (!mapUnmodifiableMap.containsKey("Accept-Encoding")) {
            httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        }
        if (urlE.getProtocol().equalsIgnoreCase("https")) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1372891338")) {
                iSurgeon2.surgeon$dispatch("1372891338", new Object[]{httpURLConnection, cVar, str});
            } else if (Integer.parseInt(Build.VERSION.SDK) < 8) {
                ALog.e("awcn.HttpConnector", "supportHttps", "[supportHttps]Froyo 以下版本不支持https", new Object[0]);
            } else {
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) httpURLConnection;
                r rVar = cVar.f14528q;
                if (rVar != null) {
                    httpsURLConnection.setSSLSocketFactory(rVar);
                }
                httpsURLConnection.setHostnameVerifier(new f(str));
            }
        }
        httpURLConnection.setInstanceFollowRedirects(false);
        return httpURLConnection;
    }

    public static void f(l3.c cVar, a aVar, anet.channel.j jVar, int i10, Exception exc) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1154757610")) {
            iSurgeon.surgeon$dispatch("-1154757610", new Object[]{cVar, aVar, jVar, Integer.valueOf(i10), exc});
            return;
        }
        String strA = u3.g.a(i10);
        String str = cVar.f14523l;
        Integer numValueOf = Integer.valueOf(i10);
        u3.i iVar = cVar.f14513b;
        ALog.e("awcn.HttpConnector", "onException", str, "errorCode", numValueOf, "errMsg", strA, "url", iVar.f16359e, "host", iVar.f16356b);
        aVar.f3922a = i10;
        if (!cVar.f14529r.isDone.get()) {
            cVar.f14529r.statusCode = i10;
            cVar.f14529r.netErrorCode = i10;
            cVar.f14529r.msg = strA;
            cVar.f14529r.rspEnd = System.currentTimeMillis();
            g3.a.f13434b.a(cVar.f14529r.span, "netRspRecvEnd", null);
            if (i10 != -204) {
                y2.a.f17057a.commitStat(new ExceptionStatistic(i10, strA, cVar.f14529r, exc));
            }
        }
        if (jVar != null) {
            jVar.onFinish(i10, strA, cVar.f14529r);
        }
    }

    public static void g(HttpURLConnection httpURLConnection, l3.c cVar, a aVar, anet.channel.j jVar) throws Throwable {
        InputStream errorStream;
        ByteArrayOutputStream byteArrayOutputStream;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-924210112")) {
            iSurgeon.surgeon$dispatch("-924210112", new Object[]{httpURLConnection, cVar, aVar, jVar});
            return;
        }
        httpURLConnection.getURL().toString();
        u3.e eVar = null;
        try {
            errorStream = httpURLConnection.getInputStream();
        } catch (IOException e10) {
            if (e10 instanceof FileNotFoundException) {
                ALog.h("awcn.HttpConnector", "File not found", cVar.f14523l, "url", cVar.f14513b.f16359e);
            }
            try {
                errorStream = httpURLConnection.getErrorStream();
            } catch (Exception e11) {
                ALog.d("awcn.HttpConnector", "get error stream failed.", cVar.f14523l, e11, new Object[0]);
                errorStream = null;
            }
        }
        if (errorStream == null) {
            f(cVar, aVar, jVar, -404, null);
            return;
        }
        if (jVar == null) {
            int i10 = aVar.f3924c;
            if (i10 <= 0) {
                i10 = 1024;
            } else if (aVar.f3926e) {
                i10 *= 2;
            }
            byteArrayOutputStream = new ByteArrayOutputStream(i10);
        } else {
            byteArrayOutputStream = null;
        }
        try {
            u3.e eVar2 = new u3.e(errorStream);
            try {
                InputStream inputStreamC = aVar.f3926e ? d.c(aVar.f3925d, eVar2) : eVar2;
                a3.a aVarA = null;
                while (!Thread.currentThread().isInterrupted()) {
                    if (aVarA == null) {
                        aVarA = a3.b.a.f21a.a(2048);
                    }
                    int i11 = inputStreamC.read(aVarA.f14a, 0, aVarA.f15b);
                    int i12 = i11 != -1 ? i11 : 0;
                    aVarA.f16c = i12;
                    if (i11 == -1) {
                        if (byteArrayOutputStream != null) {
                            aVarA.a();
                        } else {
                            jVar.onDataReceive(aVarA, true);
                        }
                        if (byteArrayOutputStream != null) {
                            byteArrayOutputStream.toByteArray();
                        }
                        cVar.f14529r.recDataTime = System.currentTimeMillis() - cVar.f14529r.rspStart;
                        cVar.f14529r.rspBodyDeflateSize = eVar2.f16353b;
                        try {
                            inputStreamC.close();
                            return;
                        } catch (IOException unused) {
                            return;
                        }
                    }
                    if (byteArrayOutputStream != null) {
                        byteArrayOutputStream.write(aVarA.f14a, 0, i12);
                    } else {
                        jVar.onDataReceive(aVarA, false);
                        aVarA = null;
                    }
                    long j10 = i11;
                    cVar.f14529r.recDataSize += j10;
                    cVar.f14529r.rspBodyInflateSize += j10;
                }
                throw new CancellationException("task cancelled");
            } catch (Throwable th2) {
                th = th2;
                eVar = eVar2;
                cVar.f14529r.recDataTime = System.currentTimeMillis() - cVar.f14529r.rspStart;
                cVar.f14529r.rspBodyDeflateSize = eVar.f16353b;
                if (errorStream != null) {
                    try {
                        errorStream.close();
                    } catch (IOException unused2) {
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static void h(HttpURLConnection httpURLConnection, l3.c cVar) {
        int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1205651237")) {
            ((Integer) iSurgeon.surgeon$dispatch("1205651237", new Object[]{httpURLConnection, cVar})).getClass();
            return;
        }
        if (cVar.f14520i != null) {
            OutputStream outputStream = null;
            try {
                try {
                    outputStream = httpURLConnection.getOutputStream();
                    BodyEntry bodyEntry = cVar.f14520i;
                    int iWriteTo = bodyEntry != null ? bodyEntry.writeTo(outputStream) : 0;
                    if (outputStream != null) {
                        try {
                            outputStream.flush();
                            outputStream.close();
                        } catch (IOException e10) {
                            ALog.d("awcn.HttpConnector", "postData", cVar.f14523l, e10, new Object[0]);
                        }
                    }
                    i10 = iWriteTo;
                } catch (Exception e11) {
                    ALog.d("awcn.HttpConnector", "postData error", cVar.f14523l, e11, new Object[0]);
                    if (outputStream != null) {
                        try {
                            outputStream.flush();
                            outputStream.close();
                        } catch (IOException e12) {
                            ALog.d("awcn.HttpConnector", "postData", cVar.f14523l, e12, new Object[0]);
                        }
                    }
                }
                long j10 = i10;
                cVar.f14529r.reqBodyInflateSize = j10;
                cVar.f14529r.reqBodyDeflateSize = j10;
                cVar.f14529r.sendDataSize = j10;
            } catch (Throwable th2) {
                if (outputStream != null) {
                    try {
                        outputStream.flush();
                        outputStream.close();
                    } catch (IOException e13) {
                        ALog.d("awcn.HttpConnector", "postData", cVar.f14523l, e13, new Object[0]);
                    }
                }
                throw th2;
            }
        }
    }
}
