package o3;

import android.util.Log;
import anet.channel.session.okhttpsdk.OkHttpSDKCommonDns;
import anet.channel.session.okhttpsdk.OkHttpSDKDnsResolver;
import anet.channel.statist.ExceptionStatistic;
import anet.channel.statist.OkHttpAvailableStat;
import anet.channel.statist.RequestStatistic;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.util.ALog;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.IOException;
import java.io.InputStream;
import java.net.Proxy;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.i;
import l3.c;
import okhttp3.Protocol;
import okhttp3.c0;
import okhttp3.d0;
import okhttp3.internal.connection.e;
import okhttp3.p;
import okhttp3.v;
import okhttp3.x;
import okhttp3.y;
import u3.g;
import u3.h;
import u3.q;
import wy1.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicBoolean f14967a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile boolean f14968b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile x f14969c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile x f14970d;

    public static boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1474936662")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1474936662", new Object[0])).booleanValue();
        }
        if (!anet.channel.b.R0()) {
            ALog.f("awcn.OkHttpSDKConnector", "okhttpsdk 开关关闭", null, new Object[0]);
            return false;
        }
        if (f14967a.compareAndSet(false, true)) {
            ALog.f("awcn.OkHttpSDKConnector", "okhttpsdk 开关开启", null, new Object[0]);
            try {
                x.a aVarB = new x().b();
                aVarB.c(new OkHttpSDKDnsResolver());
                ArrayList arrayList = new ArrayList();
                arrayList.add(Protocol.HTTP_2);
                arrayList.add(Protocol.HTTP_1_1);
                aVarB.e(arrayList);
                aVarB.h = false;
                f14969c = new x(aVarB);
                aVarB.c(new OkHttpSDKCommonDns(null));
                f14970d = new x(aVarB);
                f14968b = true;
                ALog.e("awcn.OkHttpSDKConnector", "[checkEnvAvailable success]", null, new Object[0]);
                y2.a.f17057a.commitStat(new OkHttpAvailableStat(1));
            } catch (Throwable th2) {
                f14968b = false;
                ALog.d("awcn.OkHttpSDKConnector", "[checkEnvAvailable error]", null, th2, new Object[0]);
                OkHttpAvailableStat okHttpAvailableStat = new OkHttpAvailableStat(0);
                okHttpAvailableStat.error = th2.getMessage();
                y2.a.f17057a.commitStat(okHttpAvailableStat);
            }
        }
        return f14968b;
    }

    public static int b(c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2103305806")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-2103305806", new Object[]{cVar})).intValue();
        }
        if (!f14968b || !anet.channel.b.R0() || !anet.channel.b.j0() || cVar.e() == null) {
            ALog.e("awcn.OkHttpSDKConnector", "[connect]okhttp disable.", null, new Object[0]);
            return 0;
        }
        try {
            ALog.e("awcn.OkHttpSDKConnector", "[connect] start", cVar.f14523l, new Object[0]);
            y.a aVar = new y.a();
            aVar.g(cVar.f14513b.f16359e);
            Map mapUnmodifiableMap = Collections.unmodifiableMap(cVar.f14517f);
            for (Map.Entry entry : mapUnmodifiableMap.entrySet()) {
                aVar.a((String) entry.getKey(), (String) entry.getValue());
            }
            String str = (String) mapUnmodifiableMap.get("Host");
            if (str == null) {
                str = cVar.f14513b.f16356b;
            }
            String strB = cVar.f14513b.a() ? q.b(str, ":", String.valueOf(cVar.f14513b.f16358d)) : str;
            aVar.a("Host", strB);
            boolean z10 = NetworkStatusHelper.f3968a;
            if (anet.channel.status.b.f3976e.equals("cmwap")) {
                aVar.a("x-online-host", strB);
            }
            aVar.e(cVar.f14516e, (c0) null);
            y yVarB = aVar.b();
            TreeMap treeMapH = yVarB.d.h();
            ALog.f("awcn.OkHttpSDKConnector", CodeInputView.EMPTY_TEXT, cVar.f14523l, "request URL", cVar.f14513b.f16359e);
            ALog.f("awcn.OkHttpSDKConnector", CodeInputView.EMPTY_TEXT, cVar.f14523l, "request Method", cVar.f14516e);
            ALog.f("awcn.OkHttpSDKConnector", CodeInputView.EMPTY_TEXT, cVar.f14523l, "request headers", treeMapH);
            x xVar = f14970d;
            x.a aVarB = f14970d.b();
            b bVar = new b(cVar.f14529r, cVar.f14523l);
            ArrayList arrayList = new ArrayList();
            arrayList.add(cVar.e().getHost());
            h(arrayList, xVar, aVarB);
            Proxy proxy = Proxy.NO_PROXY;
            if (!i.a(proxy, aVarB.m)) {
                aVarB.B = null;
            }
            aVarB.m = proxy;
            byte[] bArr = d.a;
            aVarB.e = new wy1.b(bVar);
            e eVarA = new x(aVarB).a(yVarB);
            cVar.f14529r.useOkHttp = 2;
            d0 d0VarExecute = eVarA.execute();
            int i10 = d0VarExecute.e;
            ALog.e("awcn.OkHttpSDKConnector", "[connect]", cVar.f14523l, "host", str, "httpCode", Integer.valueOf(i10), "protocol", d0VarExecute.c.toString());
            return i10;
        } catch (Exception e10) {
            ALog.e("awcn.OkHttpSDKConnector", "connect fail: exception", cVar.f14523l, Log.getStackTraceString(e10));
            return -1;
        }
    }

    public static boolean c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1886171223")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1886171223", new Object[]{str})).booleanValue();
        }
        return a() && anet.channel.b.S0() && anet.channel.b.z0(str);
    }

    public static boolean d(u3.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "526428593")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("526428593", new Object[]{iVar})).booleanValue();
        }
        return a() && anet.channel.b.S0() && iVar != null && anet.channel.b.z0(iVar.f16356b);
    }

    public static void e(c cVar, anet.channel.session.i.b bVar, int i10, Throwable th2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "124495019")) {
            iSurgeon.surgeon$dispatch("124495019", new Object[]{cVar, bVar, Integer.valueOf(i10), th2});
            return;
        }
        String strA = g.a(i10);
        String str = cVar.f14523l;
        Integer numValueOf = Integer.valueOf(i10);
        u3.i iVar = cVar.f14513b;
        ALog.e("awcn.OkHttpSDKConnector", "onException", str, "errorCode", numValueOf, "errMsg", strA, "url", iVar.f16359e, "host", iVar.f16356b, th2);
        if (!cVar.f14529r.isDone.get()) {
            cVar.f14529r.statusCode = i10;
            cVar.f14529r.netErrorCode = i10;
            cVar.f14529r.msg = strA;
            cVar.f14529r.rspEnd = System.currentTimeMillis();
            g3.a.f13434b.a(cVar.f14529r.span, "netRspRecvEnd", null);
            if (i10 != -204) {
                y2.a.f17057a.commitStat(new ExceptionStatistic(i10, strA, cVar.f14529r, th2));
            }
        }
        bVar.onFinish(i10, strA, cVar.f14529r);
    }

    public static boolean f(InputStream inputStream, c cVar, anet.channel.session.i.b bVar, String str, boolean z10, int i10) throws Throwable {
        InputStream inputStreamC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-979534598")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-979534598", new Object[]{inputStream, cVar, bVar, str, Boolean.valueOf(z10), Integer.valueOf(i10)})).booleanValue();
        }
        u3.e eVar = null;
        if (inputStream == null) {
            e(cVar, bVar, -404, null);
            return false;
        }
        try {
            u3.e eVar2 = new u3.e(inputStream);
            if (z10) {
                try {
                    inputStreamC = anet.channel.session.d.c(str, eVar2);
                } catch (Throwable th2) {
                    th = th2;
                    eVar = eVar2;
                    cVar.f14529r.recDataTime = System.currentTimeMillis() - cVar.f14529r.rspStart;
                    cVar.f14529r.rspBodyDeflateSize = eVar.f16353b;
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException unused) {
                        }
                    }
                    throw th;
                }
            } else {
                inputStreamC = eVar2;
            }
            while (!Thread.currentThread().isInterrupted()) {
                a3.a aVarA = a3.b.a.f21a.a(2048);
                int i11 = inputStreamC.read(aVarA.f14a, 0, aVarA.f15b);
                aVarA.f16c = i11 != -1 ? i11 : 0;
                if (i11 == -1) {
                    bVar.onDataReceive(aVarA, true);
                    cVar.f14529r.recDataTime = System.currentTimeMillis() - cVar.f14529r.rspStart;
                    cVar.f14529r.rspBodyDeflateSize = eVar2.f16353b;
                    try {
                        inputStreamC.close();
                    } catch (IOException unused2) {
                    }
                    return true;
                }
                bVar.onDataReceive(aVarA, false);
                long j10 = i11;
                cVar.f14529r.recDataSize += j10;
                cVar.f14529r.rspBodyInflateSize += j10;
            }
            throw new CancellationException("task cancelled");
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0316 A[Catch: all -> 0x02da, TryCatch #2 {all -> 0x02da, blocks: (B:89:0x02d4, B:102:0x030e, B:104:0x0316, B:105:0x0321, B:108:0x0340, B:110:0x0359, B:111:0x0361, B:112:0x036e, B:97:0x02e2), top: B:125:0x023c }] */
    /* JADX WARN: Code duplicated, block: B:108:0x0340 A[Catch: all -> 0x02da, TRY_ENTER, TryCatch #2 {all -> 0x02da, blocks: (B:89:0x02d4, B:102:0x030e, B:104:0x0316, B:105:0x0321, B:108:0x0340, B:110:0x0359, B:111:0x0361, B:112:0x036e, B:97:0x02e2), top: B:125:0x023c }] */
    /* JADX WARN: Code duplicated, block: B:110:0x0359 A[Catch: all -> 0x02da, TryCatch #2 {all -> 0x02da, blocks: (B:89:0x02d4, B:102:0x030e, B:104:0x0316, B:105:0x0321, B:108:0x0340, B:110:0x0359, B:111:0x0361, B:112:0x036e, B:97:0x02e2), top: B:125:0x023c }] */
    /* JADX WARN: Code duplicated, block: B:117:0x037a  */
    /* JADX WARN: Code duplicated, block: B:119:0x0380  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v27 */
    /* JADX WARN: Type inference failed for: r10v28 */
    /* JADX WARN: Type inference failed for: r10v29 */
    /* JADX WARN: Type inference failed for: r10v30 */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    public static void g(c cVar, anet.channel.session.i.b bVar) throws Throwable {
        char c10;
        ?? r10;
        long j10;
        boolean zF;
        ?? r6 = "gzip";
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "400533176")) {
            return;
        }
        if (f14968b) {
            if (cVar.e() == null) {
                bVar.onFinish(-102, g.a(-102), new RequestStatistic(null, null));
                return;
            }
            y.a aVar = new y.a();
            aVar.g(cVar.f14513b.f16359e);
            Map mapUnmodifiableMap = Collections.unmodifiableMap(cVar.f14517f);
            for (Map.Entry entry : mapUnmodifiableMap.entrySet()) {
                aVar.a((String) entry.getKey(), (String) entry.getValue());
            }
            String strB = (String) mapUnmodifiableMap.get("Host");
            if (strB == null) {
                strB = cVar.f14513b.f16356b;
            }
            if (cVar.f14513b.a()) {
                c10 = 1;
                strB = q.b(strB, ":", String.valueOf(cVar.f14513b.f16358d));
            } else {
                c10 = 1;
            }
            aVar.a("Host", strB);
            boolean z10 = NetworkStatusHelper.f3968a;
            if (anet.channel.status.b.f3976e.equals("cmwap")) {
                aVar.a("x-online-host", strB);
            }
            if (!mapUnmodifiableMap.containsKey("Accept-Encoding")) {
                aVar.a("Accept-Encoding", "gzip");
            }
            cVar.f14529r.sendStart = System.currentTimeMillis();
            RequestStatistic requestStatistic = cVar.f14529r;
            requestStatistic.processTime = requestStatistic.sendStart - cVar.f14529r.start;
            byte[] bArrA = cVar.a();
            if (bArrA != null) {
                int length = bArrA.length;
                String string = Charset.defaultCharset().toString();
                v.f.getClass();
                v vVarB = v.a.b(string);
                byte[] bArrA2 = cVar.a();
                int length2 = bArrA2.length;
                c0.a.getClass();
                aVar.e(cVar.f14516e, c0.a.b(bArrA2, vVarB, length2));
                long j11 = length;
                cVar.f14529r.reqBodyInflateSize = j11;
                cVar.f14529r.reqBodyDeflateSize = j11;
                cVar.f14529r.sendDataSize = j11;
            } else {
                aVar.e(cVar.f14516e, (c0) null);
            }
            cVar.f14529r.sendEnd = System.currentTimeMillis();
            RequestStatistic requestStatistic2 = cVar.f14529r;
            requestStatistic2.sendDataTime = requestStatistic2.sendEnd - cVar.f14529r.sendStart;
            y yVarB = aVar.b();
            TreeMap treeMapH = yVarB.d.h();
            String str = cVar.f14523l;
            String str2 = cVar.f14513b.f16359e;
            Object[] objArr = new Object[2];
            objArr[0] = "request URL";
            objArr[c10] = str2;
            ALog.f("awcn.OkHttpSDKConnector", CodeInputView.EMPTY_TEXT, str, objArr);
            String str3 = cVar.f14523l;
            String str4 = cVar.f14516e;
            Object[] objArr2 = new Object[2];
            objArr2[0] = "request Method";
            objArr2[c10] = str4;
            ALog.f("awcn.OkHttpSDKConnector", CodeInputView.EMPTY_TEXT, str3, objArr2);
            String str5 = cVar.f14523l;
            Object[] objArr3 = new Object[2];
            objArr3[0] = "request headers";
            objArr3[c10] = treeMapH;
            ALog.f("awcn.OkHttpSDKConnector", CodeInputView.EMPTY_TEXT, str5, objArr3);
            cVar.f14529r.reqHeadDeflateSize = treeMapH.toString().length();
            RequestStatistic requestStatistic3 = cVar.f14529r;
            requestStatistic3.reqHeadInflateSize = requestStatistic3.reqHeadDeflateSize;
            x xVar = "h2_cdn".equalsIgnoreCase(cVar.f14529r.protocolType) ? f14970d : f14969c;
            if (xVar == null) {
                return;
            }
            x.a aVarB = xVar.b();
            b bVar2 = new b(cVar.f14529r, cVar.f14523l);
            if ("h2_cdn".equalsIgnoreCase(cVar.f14529r.protocolType) || cVar.f14529r.okhttpUseHostIp) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(cVar.e().getHost());
                h(arrayList, xVar, aVarB);
                Proxy proxy = Proxy.NO_PROXY;
                if (!i.a(proxy, aVarB.m)) {
                    aVarB.B = null;
                }
                aVarB.m = proxy;
            }
            byte[] bArr = d.a;
            aVarB.e = new wy1.b(bVar2);
            e eVarA = new x(aVarB).a(yVarB);
            cVar.f14529r.useOkHttp = 2;
            d0 d0VarExecute = eVarA.execute();
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1554816276")) {
                Object[] objArr4 = new Object[3];
                objArr4[0] = d0VarExecute;
                objArr4[c10] = cVar;
                objArr4[2] = bVar;
                iSurgeon2.surgeon$dispatch("-1554816276", objArr4);
                return;
            }
            try {
                int i10 = d0VarExecute.e;
                TreeMap treeMapH2 = d0VarExecute.g.h();
                String str6 = cVar.f14523l;
                Integer numValueOf = Integer.valueOf(i10);
                Object[] objArr5 = new Object[2];
                objArr5[0] = "response code";
                objArr5[c10] = numValueOf;
                ALog.f("awcn.OkHttpSDKConnector", CodeInputView.EMPTY_TEXT, str6, objArr5);
                String str7 = cVar.f14523l;
                Object[] objArr6 = new Object[2];
                objArr6[0] = "response headers";
                objArr6[c10] = treeMapH2;
                ALog.f("awcn.OkHttpSDKConnector", CodeInputView.EMPTY_TEXT, str7, objArr6);
                cVar.f14529r.contentEncoding = h.c("Content-Encoding", treeMapH2);
                cVar.f14529r.contentType = h.c("Content-Type", treeMapH2);
                try {
                    if ("HEAD".equals(cVar.f14516e) || i10 == 304 || i10 == 204 || (i10 >= 100 && i10 < 200)) {
                        j10 = 0;
                        bVar.onResponseCode(i10, treeMapH2);
                        try {
                            cVar.f14529r.rspStart = System.currentTimeMillis();
                            r6 = 1;
                            if (cVar.f14529r.firstDataTime == j10) {
                                RequestStatistic requestStatistic4 = cVar.f14529r;
                                requestStatistic4.firstDataTime = requestStatistic4.rspStart - cVar.f14529r.sendEnd;
                            }
                            cVar.f14529r.rspHeadDeflateSize = treeMapH2.toString().length();
                            RequestStatistic requestStatistic5 = cVar.f14529r;
                            requestStatistic5.rspHeadInflateSize = requestStatistic5.rspHeadDeflateSize;
                            if (!cVar.f14529r.isDone.get()) {
                                cVar.f14529r.ret = 1;
                                cVar.f14529r.statusCode = i10;
                                cVar.f14529r.netErrorCode = i10;
                                cVar.f14529r.msg = "SUCCESS";
                                if (cVar.f14529r.rspEnd == j10) {
                                    cVar.f14529r.rspEnd = System.currentTimeMillis();
                                }
                                g3.a.f13434b.a(cVar.f14529r.span, "netRspRecvEnd", null);
                            }
                            bVar.onFinish(i10, "SUCCESS", cVar.f14529r);
                            return;
                        } catch (Throwable th2) {
                            th = th2;
                            r10 = 1;
                            if (r10 == 0) {
                                ALog.d("awcn.OkHttpSDKConnector", "OKHTTPSDK Exception", cVar.f14523l, th, new Object[0]);
                                throw th;
                            }
                            e(cVar, bVar, -510, th);
                        }
                    }
                    int iE = h.e(treeMapH2);
                    j10 = 0;
                    cVar.f14529r.contentLength = iE;
                    RequestStatistic requestStatistic6 = cVar.f14529r;
                    requestStatistic6.bodyDeflatedType = anet.channel.session.d.b(requestStatistic6.contentEncoding);
                    RequestStatistic requestStatistic7 = cVar.f14529r;
                    requestStatistic7.bodyDeflatedRefer = 0;
                    String str8 = requestStatistic7.contentEncoding;
                    boolean z11 = str8 != null && (str8.equalsIgnoreCase("zstd") || str8.equalsIgnoreCase("gzip"));
                    if (z11) {
                        treeMapH2.remove("Content-Encoding");
                        treeMapH2.remove("Content-Length");
                    }
                    String string2 = d0VarExecute.c.toString();
                    if ("h2".equalsIgnoreCase(string2) && !"h2_cdn".equals(cVar.f14529r.protocolType)) {
                        cVar.f14529r.protocolType = string2;
                    }
                    bVar.onResponseCode(i10, treeMapH2);
                    try {
                        if (cVar.f14529r.rspStart == 0) {
                            cVar.f14529r.rspStart = System.currentTimeMillis();
                        }
                        try {
                            zF = f(d0VarExecute.h.n().i0(), cVar, bVar, str8, z11, iE);
                            try {
                                cVar.f14529r.bodyDeflatedRet = 1;
                                r6 = zF;
                            } catch (IOException e10) {
                                e = e10;
                                cVar.f14529r.bodyDeflatedRet = 0;
                                e(cVar, bVar, -100, e);
                                ALog.e("awcn.OkHttpSDKConnector", "decompress error ", cVar.f14523l, "bodyDeflatedType", str8, e);
                                NetworkStatusHelper.f();
                                r6 = zF;
                            }
                        } catch (IOException e11) {
                            e = e11;
                            zF = true;
                        }
                        if (cVar.f14529r.firstDataTime == j10) {
                            RequestStatistic requestStatistic8 = cVar.f14529r;
                            requestStatistic8.firstDataTime = requestStatistic8.rspStart - cVar.f14529r.sendEnd;
                        }
                        cVar.f14529r.rspHeadDeflateSize = treeMapH2.toString().length();
                        RequestStatistic requestStatistic9 = cVar.f14529r;
                        requestStatistic9.rspHeadInflateSize = requestStatistic9.rspHeadDeflateSize;
                        if (!cVar.f14529r.isDone.get()) {
                            cVar.f14529r.ret = 1;
                            cVar.f14529r.statusCode = i10;
                            cVar.f14529r.netErrorCode = i10;
                            cVar.f14529r.msg = "SUCCESS";
                            if (cVar.f14529r.rspEnd == j10) {
                                cVar.f14529r.rspEnd = System.currentTimeMillis();
                            }
                            g3.a.f13434b.a(cVar.f14529r.span, "netRspRecvEnd", null);
                        }
                        bVar.onFinish(i10, "SUCCESS", cVar.f14529r);
                        return;
                    } catch (Throwable th3) {
                        th = th3;
                        r10 = 1;
                        if (r10 == 0) {
                            ALog.d("awcn.OkHttpSDKConnector", "OKHTTPSDK Exception", cVar.f14523l, th, new Object[0]);
                            throw th;
                        }
                        e(cVar, bVar, -510, th);
                    }
                } catch (Throwable th4) {
                    th = th4;
                    r10 = r6;
                }
            } catch (Throwable th5) {
                th = th5;
                r10 = 0;
            }
            if (r10 == 0) {
                ALog.d("awcn.OkHttpSDKConnector", "OKHTTPSDK Exception", cVar.f14523l, th, new Object[0]);
                throw th;
            }
            e(cVar, bVar, -510, th);
        }
    }

    public static void h(ArrayList arrayList, x xVar, x.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1096369720")) {
            iSurgeon.surgeon$dispatch("-1096369720", new Object[]{arrayList, xVar, aVar});
            return;
        }
        p pVar = xVar.l;
        if (pVar instanceof OkHttpSDKCommonDns) {
            ((OkHttpSDKCommonDns) pVar).a(arrayList);
        } else {
            aVar.c(new OkHttpSDKCommonDns(arrayList));
        }
    }
}
