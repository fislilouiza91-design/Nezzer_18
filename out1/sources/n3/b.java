package n3;

import android.taobao.windvane.jsbridge.WVPluginManager;
import android.text.TextUtils;
import android.util.Log;
import anet.channel.session.d;
import anet.channel.session.i;
import anet.channel.session.okhttp.CommonDnsResolver;
import anet.channel.session.okhttp.OkHttpDnsResolver;
import anet.channel.statist.ExceptionStatistic;
import anet.channel.statist.OkHttpAvailableStat;
import anet.channel.statist.RequestStatistic;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.util.ALog;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.android.okhttp.Call;
import com.android.okhttp.Callback;
import com.android.okhttp.Dns;
import com.android.okhttp.Headers;
import com.android.okhttp.MediaType;
import com.android.okhttp.Protocol;
import com.android.okhttp.Request;
import com.android.okhttp.RequestBody;
import com.android.okhttp.Response;
import com.android.okhttp.ResponseBody;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import u3.e;
import u3.g;
import u3.h;
import u3.q;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    public static Object A = null;
    public static volatile boolean B = false;
    public static final AtomicBoolean C = new AtomicBoolean(false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Class f14824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Method f14825b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Method f14826c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Method f14827d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Object f14828e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Object f14829f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Object f14830g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static Method f14831h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Method f14832i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static Method f14833j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static Class f14834k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static Constructor f14835l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static Method f14836m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static Method f14837n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static Method f14838o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static Method f14839p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static Method f14840q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static Method f14841r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static Method f14842s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static Method f14843t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static Method f14844u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static Method f14845v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static Method f14846w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static Method f14847x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static Method f14848y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static Method f14849z;

    public static boolean a() {
        if (C.compareAndSet(false, true)) {
            try {
                Class<?> cls = Class.forName("com.android.okhttp.OkHttpClient");
                f14824a = cls;
                f14825b = c.b(cls, "setDns", Dns.class);
                f14826c = c.b(f14824a, "setProtocols", List.class);
                f14831h = c.b(f14824a, "setFollowRedirects", Boolean.TYPE);
                f14832i = c.b(f14824a, "clone", new Class[0]);
                f14833j = c.b(f14824a, "getDns", new Class[0]);
                f14828e = Class.forName("com.android.okhttp.Protocol").getEnumConstants()[3];
                f14829f = Class.forName("com.android.okhttp.Protocol").getEnumConstants()[1];
                Class<?> cls2 = Class.forName("com.android.okhttp.Request$Builder");
                f14834k = cls2;
                f14835l = c.a(cls2, new Class[0]);
                f14836m = c.b(f14834k, "url", String.class);
                f14837n = c.b(f14834k, "addHeader", String.class, String.class);
                f14838o = c.b(f14834k, WVPluginManager.KEY_METHOD, String.class, RequestBody.class);
                f14839p = c.b(f14834k, "build", new Class[0]);
                f14840q = c.b(Request.class, "headers", new Class[0]);
                f14827d = c.b(f14824a, "newCall", Request.class);
                c.b(Call.class, "enqueue", Callback.class);
                c.b(Call.class, "cancel", new Class[0]);
                f14843t = c.b(Call.class, "execute", new Class[0]);
                f14846w = c.b(Response.class, "code", new Class[0]);
                f14844u = c.b(Response.class, "protocol", new Class[0]);
                f14845v = c.b(Response.class, "headers", new Class[0]);
                f14847x = c.b(Response.class, "body", new Class[0]);
                f14848y = c.b(ResponseBody.class, "byteStream", new Class[0]);
                f14842s = c.b(Headers.class, "toMultimap", new Class[0]);
                f14849z = c.c(MediaType.class, "parse", String.class);
                f14841r = c.c(RequestBody.class, "create", MediaType.class, byte[].class);
                Object objNewInstance = f14824a.newInstance();
                f14830g = objNewInstance;
                f14825b.invoke(objNewInstance, new OkHttpDnsResolver());
                ArrayList arrayList = new ArrayList();
                arrayList.add((Protocol) f14828e);
                arrayList.add((Protocol) f14829f);
                f14826c.invoke(f14830g, arrayList);
                f14831h.invoke(f14830g, Boolean.FALSE);
                Object objInvoke = f14832i.invoke(f14830g, new Object[0]);
                A = objInvoke;
                f14825b.invoke(objInvoke, new CommonDnsResolver(null));
                B = true;
                ALog.e("awcn.OkHttpConnector", "[checkEnvAvailable success]", null, new Object[0]);
                y2.a.f17057a.commitStat(new OkHttpAvailableStat(1));
            } catch (Throwable th2) {
                B = false;
                ALog.d("awcn.OkHttpConnector", "[checkEnvAvailable error]", null, th2, new Object[0]);
                OkHttpAvailableStat okHttpAvailableStat = new OkHttpAvailableStat(0);
                okHttpAvailableStat.error = th2.getMessage();
                y2.a.f17057a.commitStat(okHttpAvailableStat);
            }
        }
        return B;
    }

    public static int b(l3.c cVar) {
        if (!anet.channel.b.S0() || !anet.channel.b.j0() || !a() || cVar.e() == null) {
            ALog.e("awcn.OkHttpConnector", "[connect]okhttp disable.", null, new Object[0]);
            return 0;
        }
        try {
            ALog.e("awcn.OkHttpConnector", "[connect] start", cVar.f14523l, new Object[0]);
            Object obj = A;
            CommonDnsResolver commonDnsResolver = (CommonDnsResolver) f14833j.invoke(obj, new Object[0]);
            ArrayList arrayList = new ArrayList();
            arrayList.add(cVar.e().getHost());
            commonDnsResolver.setIps(arrayList);
            Object objNewInstance = f14835l.newInstance(new Object[0]);
            f14836m.invoke(objNewInstance, cVar.f14513b.f16359e);
            Map mapUnmodifiableMap = Collections.unmodifiableMap(cVar.f14517f);
            for (Map.Entry entry : mapUnmodifiableMap.entrySet()) {
                f14837n.invoke(objNewInstance, entry.getKey(), entry.getValue());
            }
            String str = (String) mapUnmodifiableMap.get("Host");
            if (str == null) {
                str = cVar.f14513b.f16356b;
            }
            String strB = cVar.f14513b.a() ? q.b(str, ":", String.valueOf(cVar.f14513b.f16358d)) : str;
            f14837n.invoke(objNewInstance, "Host", strB);
            boolean z10 = NetworkStatusHelper.f3968a;
            if (anet.channel.status.b.f3976e.equals("cmwap")) {
                f14837n.invoke(objNewInstance, "x-online-host", strB);
            }
            f14838o.invoke(objNewInstance, cVar.f14516e, null);
            Response response = (Response) f14843t.invoke((Call) f14827d.invoke(obj, (Request) f14839p.invoke(objNewInstance, new Object[0])), new Object[0]);
            cVar.f14529r.useOkHttp = 1;
            Integer num = (Integer) f14846w.invoke(response, new Object[0]);
            int iIntValue = num.intValue();
            ALog.e("awcn.OkHttpConnector", "[connect]", cVar.f14523l, "host", str, "httpCode", num, "protocol", f14844u.invoke(response, new Object[0]).toString());
            return iIntValue;
        } catch (Exception e10) {
            ALog.e("awcn.OkHttpConnector", "connect fail: exception", cVar.f14523l, Log.getStackTraceString(e10));
            return -1;
        }
    }

    public static void c(String str) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        if (!anet.channel.b.S0() || !a()) {
            ALog.e("awcn.OkHttpConnector", "[preBuildConnection]okhttp disable.", null, new Object[0]);
            return;
        }
        Object objNewInstance = f14835l.newInstance(new Object[0]);
        f14836m.invoke(objNewInstance, android.taobao.windvane.embed.a.c("https://", str));
        Response response = (Response) f14843t.invoke((Call) f14827d.invoke(f14830g, (Request) f14839p.invoke(objNewInstance, new Object[0])), new Object[0]);
        if (response == null) {
            return;
        }
        Integer num = (Integer) f14846w.invoke(response, new Object[0]);
        num.getClass();
        ALog.e("awcn.OkHttpConnector", "[preBuildConnection]", null, "host", str, "httpCode", num, "protocol", f14844u.invoke(response, new Object[0]).toString());
    }

    public static void d(Response response, l3.c cVar, i.b bVar) throws Exception {
        Throwable th2;
        boolean zF;
        boolean z10 = true;
        try {
            try {
                Integer num = (Integer) f14846w.invoke(response, new Object[0]);
                int iIntValue = num.intValue();
                Map<String, List<String>> map = (Map) f14842s.invoke((Headers) f14845v.invoke(response, new Object[0]), new Object[0]);
                ALog.f("awcn.OkHttpConnector", CodeInputView.EMPTY_TEXT, cVar.f14523l, "response code", num);
                ALog.f("awcn.OkHttpConnector", CodeInputView.EMPTY_TEXT, cVar.f14523l, "response headers", map);
                cVar.f14529r.contentEncoding = h.c("Content-Encoding", map);
                cVar.f14529r.contentType = h.c("Content-Type", map);
                try {
                    if ("HEAD".equals(cVar.f14516e) || iIntValue == 304 || iIntValue == 204 || (iIntValue >= 100 && iIntValue < 200)) {
                        bVar.onResponseCode(iIntValue, map);
                        cVar.f14529r.rspStart = System.currentTimeMillis();
                        zF = true;
                    } else {
                        int iE = h.e(map);
                        cVar.f14529r.contentLength = iE;
                        RequestStatistic requestStatistic = cVar.f14529r;
                        requestStatistic.bodyDeflatedType = d.b(requestStatistic.contentEncoding);
                        RequestStatistic requestStatistic2 = cVar.f14529r;
                        requestStatistic2.bodyDeflatedRefer = 0;
                        String str = requestStatistic2.contentEncoding;
                        boolean z11 = str != null && (str.equalsIgnoreCase("zstd") || str.equalsIgnoreCase("gzip"));
                        if (z11) {
                            map.remove("Content-Encoding");
                            map.remove("Content-Length");
                        }
                        String string = f14844u.invoke(response, new Object[0]).toString();
                        if ("h2".equalsIgnoreCase(string) && !"h2_cdn".equals(cVar.f14529r.protocolType)) {
                            cVar.f14529r.protocolType = string;
                        }
                        bVar.onResponseCode(iIntValue, map);
                        cVar.f14529r.rspStart = System.currentTimeMillis();
                        try {
                            zF = f((InputStream) f14848y.invoke((ResponseBody) f14847x.invoke(response, new Object[0]), new Object[0]), cVar, bVar, str, z11, iE);
                            try {
                                try {
                                    cVar.f14529r.bodyDeflatedRet = 1;
                                } catch (IOException e10) {
                                    e = e10;
                                    cVar.f14529r.bodyDeflatedRet = 0;
                                    e(cVar, bVar, -100, e);
                                    ALog.e("awcn.OkHttpConnector", "decompress error ", cVar.f14523l, "bodyDeflatedType", str, e);
                                    NetworkStatusHelper.f();
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                z10 = zF;
                                th2 = th;
                                if (z10) {
                                    e(cVar, bVar, -500, th2);
                                    return;
                                } else {
                                    ALog.d("awcn.OkHttpConnector", "OKHTTP Exception", cVar.f14523l, th2, new Object[0]);
                                    throw th2;
                                }
                            }
                        } catch (IOException e11) {
                            e = e11;
                            zF = true;
                        }
                    }
                    RequestStatistic requestStatistic3 = cVar.f14529r;
                    requestStatistic3.firstDataTime = requestStatistic3.rspStart - cVar.f14529r.sendEnd;
                    cVar.f14529r.rspHeadDeflateSize = map.toString().length();
                    RequestStatistic requestStatistic4 = cVar.f14529r;
                    requestStatistic4.rspHeadInflateSize = requestStatistic4.rspHeadDeflateSize;
                    if (!cVar.f14529r.isDone.get()) {
                        cVar.f14529r.ret = 1;
                        cVar.f14529r.statusCode = iIntValue;
                        cVar.f14529r.netErrorCode = iIntValue;
                        cVar.f14529r.msg = "SUCCESS";
                        cVar.f14529r.rspEnd = System.currentTimeMillis();
                        g3.a.f13434b.a(cVar.f14529r.span, "netRspRecvEnd", null);
                    }
                    bVar.onFinish(iIntValue, "SUCCESS", cVar.f14529r);
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th2 = th5;
                z10 = false;
            }
        } catch (IllegalAccessException unused) {
            throw new Exception("OKHTTP-IllegalAccessException");
        } catch (InvocationTargetException unused2) {
            throw new Exception("OKHTTP-InvocationTargetException");
        }
    }

    public static void e(l3.c cVar, i.b bVar, int i10, Throwable th2) {
        String strA = g.a(i10);
        String str = cVar.f14523l;
        Integer numValueOf = Integer.valueOf(i10);
        u3.i iVar = cVar.f14513b;
        ALog.e("awcn.OkHttpConnector", "onException", str, "errorCode", numValueOf, "errMsg", strA, "url", iVar.f16359e, "host", iVar.f16356b, th2);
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

    public static boolean f(InputStream inputStream, l3.c cVar, i.b bVar, String str, boolean z10, int i10) throws Throwable {
        InputStream inputStreamC;
        e eVar = null;
        if (inputStream == null) {
            e(cVar, bVar, -404, null);
            return false;
        }
        try {
            e eVar2 = new e(inputStream);
            if (z10) {
                try {
                    inputStreamC = d.c(str, eVar2);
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

    public static void g() {
        List<String> listI = anet.channel.b.i();
        if (listI == null || listI.isEmpty()) {
            return;
        }
        for (String str : listI) {
            if (!TextUtils.isEmpty(str)) {
                t3.b.f(1, new a(str));
            }
        }
    }

    public static void h(l3.c cVar, i.b bVar) throws Exception {
        Object obj;
        if (cVar.e() == null) {
            bVar.onFinish(-102, g.a(-102), new RequestStatistic(null, null));
            return;
        }
        if ("h2_cdn".equalsIgnoreCase(cVar.f14529r.protocolType)) {
            obj = A;
            CommonDnsResolver commonDnsResolver = (CommonDnsResolver) f14833j.invoke(obj, new Object[0]);
            ArrayList arrayList = new ArrayList();
            arrayList.add(cVar.e().getHost());
            commonDnsResolver.setIps(arrayList);
        } else {
            obj = f14830g;
        }
        Object objNewInstance = f14835l.newInstance(new Object[0]);
        f14836m.invoke(objNewInstance, cVar.f14513b.f16359e);
        Map mapUnmodifiableMap = Collections.unmodifiableMap(cVar.f14517f);
        for (Map.Entry entry : mapUnmodifiableMap.entrySet()) {
            f14837n.invoke(objNewInstance, entry.getKey(), entry.getValue());
        }
        String strB = (String) mapUnmodifiableMap.get("Host");
        if (strB == null) {
            strB = cVar.f14513b.f16356b;
        }
        if (cVar.f14513b.a()) {
            strB = q.b(strB, ":", String.valueOf(cVar.f14513b.f16358d));
        }
        f14837n.invoke(objNewInstance, "Host", strB);
        boolean z10 = NetworkStatusHelper.f3968a;
        if (anet.channel.status.b.f3976e.equals("cmwap")) {
            f14837n.invoke(objNewInstance, "x-online-host", strB);
        }
        if (!mapUnmodifiableMap.containsKey("Accept-Encoding")) {
            f14837n.invoke(objNewInstance, "Accept-Encoding", "gzip");
        }
        cVar.f14529r.sendStart = System.currentTimeMillis();
        RequestStatistic requestStatistic = cVar.f14529r;
        requestStatistic.processTime = requestStatistic.sendStart - cVar.f14529r.start;
        byte[] bArrA = cVar.a();
        if (bArrA != null) {
            int length = bArrA.length;
            f14838o.invoke(objNewInstance, cVar.f14516e, (RequestBody) f14841r.invoke(RequestBody.class, (MediaType) f14849z.invoke(MediaType.class, Charset.defaultCharset().toString()), cVar.a()));
            long j10 = length;
            cVar.f14529r.reqBodyInflateSize = j10;
            cVar.f14529r.reqBodyDeflateSize = j10;
            cVar.f14529r.sendDataSize = j10;
        } else {
            f14838o.invoke(objNewInstance, cVar.f14516e, null);
        }
        cVar.f14529r.sendEnd = System.currentTimeMillis();
        RequestStatistic requestStatistic2 = cVar.f14529r;
        requestStatistic2.sendDataTime = requestStatistic2.sendEnd - cVar.f14529r.sendStart;
        Request request = (Request) f14839p.invoke(objNewInstance, new Object[0]);
        Map map = (Map) f14842s.invoke(f14840q.invoke(request, new Object[0]), new Object[0]);
        ALog.f("awcn.OkHttpConnector", CodeInputView.EMPTY_TEXT, cVar.f14523l, "request URL", cVar.f14513b.f16359e);
        ALog.f("awcn.OkHttpConnector", CodeInputView.EMPTY_TEXT, cVar.f14523l, "request Method", cVar.f14516e);
        ALog.f("awcn.OkHttpConnector", CodeInputView.EMPTY_TEXT, cVar.f14523l, "request headers", map);
        cVar.f14529r.reqHeadDeflateSize = map.toString().length();
        RequestStatistic requestStatistic3 = cVar.f14529r;
        requestStatistic3.reqHeadInflateSize = requestStatistic3.reqHeadDeflateSize;
        Call call = (Call) f14827d.invoke(obj, request);
        cVar.f14529r.useOkHttp = 1;
        d((Response) f14843t.invoke(call, new Object[0]), cVar, bVar);
    }
}
