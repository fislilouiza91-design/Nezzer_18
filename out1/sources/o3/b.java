package o3;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import anet.channel.statist.RequestStatistic;
import anet.channel.util.ALog;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.facebook.m;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.SSLSocket;
import okhttp3.Handshake;
import okhttp3.Protocol;
import okhttp3.d0;
import okhttp3.f;
import okhttp3.i;
import okhttp3.internal.connection.e;
import okhttp3.q;
import okhttp3.y;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b extends q {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RequestStatistic f14971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f14972c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f14975f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f14976g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f14977h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f14978i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f14979j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f14980k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f14981l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f14982m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f14983n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f14984o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f14985p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f14986q;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f14973d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f14987r = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final JSONObject f14974e = new JSONObject();

    static {
        new AtomicInteger(0);
    }

    public b(RequestStatistic requestStatistic, String str) {
        this.f14971b = requestStatistic;
        this.f14972c = str;
    }

    public final void a(f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1174238527")) {
            iSurgeon.surgeon$dispatch("1174238527", new Object[]{this, fVar});
            return;
        }
        super.a(fVar);
        if (this.f14973d.compareAndSet(false, true)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f14986q = jCurrentTimeMillis - this.f14975f;
            ALog.c("awcn.OkHttpSDKEventListener", "callEnd: allTime " + this.f14986q, this.f14972c, new Object[0]);
            this.f14976g = jCurrentTimeMillis;
        }
    }

    public final void b(e eVar, IOException iOException) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-259937569")) {
            iSurgeon.surgeon$dispatch("-259937569", new Object[]{this, eVar, iOException});
            return;
        }
        this.f14986q = System.currentTimeMillis() - this.f14975f;
        ALog.c("awcn.OkHttpSDKEventListener", "callFailed: allTime " + this.f14986q, this.f14972c, new Object[0]);
    }

    public final void c(e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1496449944")) {
            iSurgeon.surgeon$dispatch("1496449944", new Object[]{this, eVar});
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ALog.c("awcn.OkHttpSDKEventListener", "callStart", this.f14972c, new Object[0]);
        this.f14976g = jCurrentTimeMillis;
        this.f14975f = System.currentTimeMillis();
    }

    public final void d(f fVar, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "608705623")) {
            iSurgeon.surgeon$dispatch("608705623", new Object[]{this, fVar, inetSocketAddress, proxy, protocol});
            return;
        }
        super.d(fVar, inetSocketAddress, proxy, protocol);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.f14981l == 0) {
            this.f14980k = jCurrentTimeMillis - this.f14976g;
            ALog.c("awcn.OkHttpSDKEventListener", "connectEnd: tcpTime " + this.f14980k, this.f14972c, new Object[0]);
            RequestStatistic requestStatistic = this.f14971b;
            if (requestStatistic != null) {
                requestStatistic.okhttpTcpTime = this.f14980k;
            }
        } else {
            ALog.c("awcn.OkHttpSDKEventListener", "connectEnd", this.f14972c, new Object[0]);
        }
        this.f14976g = jCurrentTimeMillis;
    }

    public final void e(f fVar, InetSocketAddress inetSocketAddress, Proxy proxy, IOException iOException) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1094600327")) {
            iSurgeon.surgeon$dispatch("1094600327", new Object[]{this, fVar, inetSocketAddress, proxy, null, iOException});
            return;
        }
        super.e(fVar, inetSocketAddress, proxy, iOException);
        this.f14987r++;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j10 = jCurrentTimeMillis - this.f14976g;
        this.f14979j += j10;
        ALog.c("awcn.OkHttpSDKEventListener", "connectFailed", this.f14972c, "connFailCnt ", Integer.valueOf(this.f14987r), "currConnectTime", Long.valueOf(j10), "connRetryTime", Long.valueOf(this.f14979j));
        RequestStatistic requestStatistic = this.f14971b;
        if (requestStatistic != null) {
            requestStatistic.okhttpConnRetryTime = this.f14979j;
            this.f14971b.okhttpConnFailCnt = this.f14987r;
        }
        this.f14976g = jCurrentTimeMillis;
    }

    @SuppressLint({"NewApi"})
    public final void f(f fVar, InetSocketAddress inetSocketAddress, Proxy proxy) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1654838855")) {
            iSurgeon.surgeon$dispatch("-1654838855", new Object[]{this, fVar, inetSocketAddress, proxy});
            return;
        }
        super.f(fVar, inetSocketAddress, proxy);
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f14978i = jCurrentTimeMillis - this.f14976g;
        ALog.c("awcn.OkHttpSDKEventListener", "connectStart: waitConnectTime " + this.f14978i, this.f14972c, new Object[0]);
        this.f14976g = jCurrentTimeMillis;
    }

    public final void g(f fVar, i iVar) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1199306443")) {
            iSurgeon.surgeon$dispatch("-1199306443", new Object[]{this, fVar, iVar});
            return;
        }
        super.g(fVar, iVar);
        Socket socketA = iVar.a();
        if (socketA instanceof SSLSocket) {
            SSLSocket sSLSocket = (SSLSocket) socketA;
            if (sSLSocket.getSession() != null) {
                if (this.f14971b == null || socketA.getInetAddress() == null || TextUtils.isEmpty(socketA.getInetAddress().getHostAddress())) {
                    str = CodeInputView.EMPTY_TEXT;
                } else {
                    this.f14971b.ip = socketA.getInetAddress().getHostAddress();
                    str = this.f14971b.ip;
                }
                ALog.c("awcn.OkHttpSDKEventListener", "connectionAcquired: " + sSLSocket.getSession().toString(), this.f14972c, "ip", str);
            }
        }
        this.f14976g = System.currentTimeMillis();
    }

    public final void h(f fVar, i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2071207002")) {
            iSurgeon.surgeon$dispatch("-2071207002", new Object[]{this, fVar, iVar});
            return;
        }
        super.h(fVar, iVar);
        Socket socketA = iVar.a();
        if (socketA instanceof SSLSocket) {
            SSLSocket sSLSocket = (SSLSocket) socketA;
            if (sSLSocket.getSession() != null) {
                ALog.c("awcn.OkHttpSDKEventListener", "connectionReleased: " + sSLSocket.getSession().toString(), this.f14972c, new Object[0]);
            }
        }
    }

    public final void i(f fVar, String str, List<InetAddress> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-202976551")) {
            iSurgeon.surgeon$dispatch("-202976551", new Object[]{this, fVar, str, list});
            return;
        }
        super.i(fVar, str, list);
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f14977h = jCurrentTimeMillis - this.f14976g;
        ALog.c("awcn.OkHttpSDKEventListener", "dnsEnd: dnsTime " + this.f14977h, this.f14972c, new Object[0]);
        RequestStatistic requestStatistic = this.f14971b;
        if (requestStatistic != null) {
            requestStatistic.okhttpDNSTime = this.f14977h;
        }
        this.f14976g = jCurrentTimeMillis;
    }

    public final void j(f fVar, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1412592705")) {
            iSurgeon.surgeon$dispatch("1412592705", new Object[]{this, fVar, str});
            return;
        }
        super.j(fVar, str);
        long jCurrentTimeMillis = System.currentTimeMillis();
        ALog.c("awcn.OkHttpSDKEventListener", m.a(jCurrentTimeMillis, this.f14976g, new StringBuilder("dnsStart: waitDns ")), this.f14972c, new Object[0]);
        this.f14976g = jCurrentTimeMillis;
    }

    public final void k(f fVar, long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1983464898")) {
            iSurgeon.surgeon$dispatch("-1983464898", new Object[]{this, fVar, Long.valueOf(j10)});
            return;
        }
        super.k(fVar, j10);
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            this.f14974e.put("sendBytes", (Object) Long.valueOf(j10 + ((long) this.f14974e.getIntValue("sendBytes"))));
        } catch (Throwable unused) {
        }
        this.f14983n = jCurrentTimeMillis - this.f14976g;
        ALog.c("awcn.OkHttpSDKEventListener", "requestBodyEnd: requestBodyTime " + this.f14983n, this.f14972c, new Object[0]);
        RequestStatistic requestStatistic = this.f14971b;
        if (requestStatistic != null) {
            requestStatistic.okhttpRequestBodyTime = this.f14983n;
        }
        this.f14976g = jCurrentTimeMillis;
    }

    public final void l(f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1270812127")) {
            iSurgeon.surgeon$dispatch("1270812127", new Object[]{this, fVar});
        } else {
            super.l(fVar);
            ALog.c("awcn.OkHttpSDKEventListener", "requestBodyStart", this.f14972c, new Object[0]);
        }
    }

    public final void m(f fVar, y yVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1975623974")) {
            iSurgeon.surgeon$dispatch("-1975623974", new Object[]{this, fVar, yVar});
            return;
        }
        super.m(fVar, yVar);
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = this.f14974e;
        String[] strArr = yVar.d.a;
        long length = strArr.length * 2;
        for (String str : strArr) {
            length += (long) str.length();
        }
        jSONObject.put("sendBytes", (Object) Long.valueOf(length));
        this.f14982m = jCurrentTimeMillis - this.f14976g;
        ALog.c("awcn.OkHttpSDKEventListener", "requestHeadersEnd: requestHeaderTime " + this.f14982m, this.f14972c, new Object[0]);
        RequestStatistic requestStatistic = this.f14971b;
        if (requestStatistic != null) {
            requestStatistic.okhttpRequestHeaderTime = this.f14982m;
        }
        this.f14976g = jCurrentTimeMillis;
    }

    public final void n(f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "466141937")) {
            iSurgeon.surgeon$dispatch("466141937", new Object[]{this, fVar});
            return;
        }
        super.n(fVar);
        this.f14976g = System.currentTimeMillis();
        ALog.c("awcn.OkHttpSDKEventListener", "requestHeadersStart", this.f14972c, new Object[0]);
    }

    public final void o(f fVar, long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1920108192")) {
            iSurgeon.surgeon$dispatch("-1920108192", new Object[]{this, fVar, Long.valueOf(j10)});
            return;
        }
        super.o(fVar, j10);
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f14985p = jCurrentTimeMillis - this.f14976g;
        StringBuilder sbA = androidx.concurrent.futures.a.a(j10, "responseBodyEnd: byteCount ", ", allByteTime ");
        sbA.append(this.f14985p);
        ALog.c("awcn.OkHttpSDKEventListener", sbA.toString(), this.f14972c, new Object[0]);
        this.f14974e.put("bandwidth", (Object) Float.valueOf((j10 * 1000.0f) / (jCurrentTimeMillis - this.f14976g)));
        RequestStatistic requestStatistic = this.f14971b;
        if (requestStatistic != null) {
            requestStatistic.okhttpAllByteTime = this.f14985p;
            this.f14971b.rspEnd = System.currentTimeMillis();
        }
        this.f14976g = jCurrentTimeMillis;
    }

    public final void p(f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1060097283")) {
            iSurgeon.surgeon$dispatch("-1060097283", new Object[]{this, fVar});
        } else {
            super.p(fVar);
            ALog.c("awcn.OkHttpSDKEventListener", "responseBodyStart", this.f14972c, new Object[0]);
        }
    }

    public final void q(f fVar, d0 d0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "393062440")) {
            iSurgeon.surgeon$dispatch("393062440", new Object[]{this, fVar, d0Var});
            return;
        }
        super.q(fVar, d0Var);
        String strA = d0Var.g.a("eagleeye-traceid");
        if (strA == null) {
            strA = CodeInputView.EMPTY_TEXT;
        }
        ALog.c("awcn.OkHttpSDKEventListener", "responseHeadersEnd", this.f14972c, "code", Integer.valueOf(d0Var.e), "protocol", d0Var.c, "traceId", strA);
    }

    public final void r(f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1375150355")) {
            iSurgeon.surgeon$dispatch("1375150355", new Object[]{this, fVar});
            return;
        }
        super.r(fVar);
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f14984o = jCurrentTimeMillis - this.f14976g;
        ALog.c("awcn.OkHttpSDKEventListener", "responseHeadersStart: firstByteTime " + this.f14984o, this.f14972c, new Object[0]);
        RequestStatistic requestStatistic = this.f14971b;
        if (requestStatistic != null) {
            requestStatistic.okhttpFirstByteTime = this.f14984o;
            this.f14971b.rspStart = System.currentTimeMillis();
            RequestStatistic requestStatistic2 = this.f14971b;
            requestStatistic2.firstDataTime = requestStatistic2.rspStart - this.f14971b.sendEnd;
        }
        this.f14976g = jCurrentTimeMillis;
    }

    public final void s(f fVar, Handshake handshake) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-422289758")) {
            iSurgeon.surgeon$dispatch("-422289758", new Object[]{this, fVar, handshake});
            return;
        }
        super.s(fVar, handshake);
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f14981l = jCurrentTimeMillis - this.f14976g;
        ALog.c("awcn.OkHttpSDKEventListener", "secureConnectEnd: sslTime " + this.f14981l, this.f14972c, new Object[0]);
        RequestStatistic requestStatistic = this.f14971b;
        if (requestStatistic != null) {
            requestStatistic.okhttpSlsTime = this.f14981l;
        }
        this.f14976g = jCurrentTimeMillis;
    }

    public final void t(f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-819054975")) {
            iSurgeon.surgeon$dispatch("-819054975", new Object[]{this, fVar});
            return;
        }
        super.t(fVar);
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f14980k = jCurrentTimeMillis - this.f14976g;
        ALog.c("awcn.OkHttpSDKEventListener", "secureConnectStart: tcpTime " + this.f14980k, this.f14972c, new Object[0]);
        RequestStatistic requestStatistic = this.f14971b;
        if (requestStatistic != null) {
            requestStatistic.okhttpTcpTime = this.f14980k;
        }
        this.f14976g = jCurrentTimeMillis;
    }
}
