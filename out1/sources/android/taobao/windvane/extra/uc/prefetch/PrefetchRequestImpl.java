package android.taobao.windvane.extra.uc.prefetch;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.taobao.windvane.extra.uc.WVUCWebView;
import android.taobao.windvane.extra.uc.interfaces.EventHandler;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import anetwork.channel.entity.j;
import anetwork.channel.k;
import c1.n;
import com.alibaba.analytics.core.model.Log;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.riverlogger.RVLLevel;
import com.taobao.android.riverlogger.RVLLog;
import com.taobao.mtop.IssrService;
import com.taobao.mtop.SsrRequest;
import com.taobao.mtop.SsrResponse;
import com.uc.webview.export.WebResourceResponse;
import com.uc.webview.export.WebView;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import k0.f;
import k0.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class PrefetchRequestImpl {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f408a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile j0.c f409b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile long f414g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public volatile EventHandler f415h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public volatile String f418k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public volatile String f419l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public volatile ByteArrayOutputStream f420m;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CountDownLatch f410c = new CountDownLatch(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f411d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f412e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f413f = new AtomicBoolean(false);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f416i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile boolean f417j = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final b f421n = new b();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final g f422o = new g();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    public g f423p = null;

    public @interface EventType {
        public static final int ON_DATA_RECEIVED = 1;
        public static final int ON_ERROR = 2;
        public static final int ON_FINISHED = 3;
        public static final int ON_RESPONSE = 0;
    }

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ j0.c f424a;

        public a(j0.c cVar) {
            this.f424a = cVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1101478776")) {
                iSurgeon.surgeon$dispatch("-1101478776", new Object[]{this});
            } else {
                PrefetchRequestImpl.a(PrefetchRequestImpl.this, this.f424a);
            }
        }
    }

    public class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        public final void a(int i10, String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1949252251")) {
                iSurgeon.surgeon$dispatch("-1949252251", new Object[]{this, Integer.valueOf(i10), str});
                return;
            }
            PrefetchRequestImpl.this.b("PFSource", "CallbackCacheAdapter: cacheError:" + PrefetchRequestImpl.this.f417j + "/" + i10);
            synchronized (PrefetchRequestImpl.this.f411d) {
                try {
                    if (PrefetchRequestImpl.this.f417j) {
                        PrefetchRequestImpl.this.g(i10, str);
                    } else {
                        PrefetchRequestImpl.this.f408a.add(new d(2, Integer.valueOf(i10), str));
                        PrefetchRequestImpl.this.f410c.countDown();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "761817639")) {
                iSurgeon.surgeon$dispatch("761817639", new Object[]{this});
                return;
            }
            synchronized (PrefetchRequestImpl.this.f411d) {
                try {
                    if (PrefetchRequestImpl.this.f417j) {
                        PrefetchRequestImpl.this.h();
                    } else {
                        PrefetchRequestImpl.this.f408a.add(new d(3, new Object[0]));
                        PrefetchRequestImpl.this.f410c.countDown();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public final void c(int i10, byte[] bArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "772060697")) {
                iSurgeon.surgeon$dispatch("772060697", new Object[]{this, bArr, Integer.valueOf(i10)});
                return;
            }
            if (bArr == null) {
                return;
            }
            synchronized (PrefetchRequestImpl.this.f411d) {
                try {
                    if (PrefetchRequestImpl.this.f417j) {
                        PrefetchRequestImpl.this.i(i10, bArr);
                    } else {
                        PrefetchRequestImpl.this.f408a.add(new d(1, Arrays.copyOf(bArr, i10), Integer.valueOf(i10)));
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public final void d(int i10, Map<String, List<String>> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1562921317")) {
                iSurgeon.surgeon$dispatch("-1562921317", new Object[]{this, Integer.valueOf(i10), map});
                return;
            }
            PrefetchRequestImpl.this.b("PFSource", "CallbackCacheAdapter:" + PrefetchRequestImpl.this.f417j + "/" + i10);
            synchronized (PrefetchRequestImpl.this.f411d) {
                try {
                    if (PrefetchRequestImpl.this.f417j) {
                        PrefetchRequestImpl.this.j(i10, map);
                    } else {
                        PrefetchRequestImpl.this.f408a.add(new d(0, Integer.valueOf(i10), map));
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public static class c extends g0.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final b f427b;

        public c(b bVar, g gVar) {
            super(gVar);
            this.f427b = bVar;
        }

        public final void onError(SsrRequest ssrRequest, SsrResponse ssrResponse) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-124269850")) {
                iSurgeon.surgeon$dispatch("-124269850", new Object[]{this, ssrRequest, ssrResponse});
            } else if (ssrResponse != null) {
                this.f427b.a(ssrResponse.code, ssrResponse.message);
            }
        }

        public final void onFinish(SsrRequest ssrRequest) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1967299791")) {
                iSurgeon.surgeon$dispatch("1967299791", new Object[]{this, ssrRequest});
            } else {
                this.f427b.b();
            }
        }

        public final void onReceiveData(SsrRequest ssrRequest, byte[] bArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1225299394")) {
                iSurgeon.surgeon$dispatch("-1225299394", new Object[]{this, ssrRequest, bArr});
            } else {
                if (bArr == null) {
                    return;
                }
                this.f427b.c(bArr.length, bArr);
            }
        }

        public final void onResponse(SsrRequest ssrRequest, int i10, Map<String, List<String>> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-780486717")) {
                iSurgeon.surgeon$dispatch("-780486717", new Object[]{this, ssrRequest, Integer.valueOf(i10), map});
            } else {
                this.f427b.d(i10, map);
            }
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @EventType
        public final int f428a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object[] f429b;

        public d(@EventType int i10, Object... objArr) {
            this.f428a = i10;
            this.f429b = objArr;
        }
    }

    public static void a(PrefetchRequestImpl prefetchRequestImpl, j0.c cVar) {
        prefetchRequestImpl.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2146634826")) {
            iSurgeon.surgeon$dispatch("2146634826", new Object[]{prefetchRequestImpl, cVar});
            return;
        }
        if (cVar == null) {
            return;
        }
        if (prefetchRequestImpl.f412e) {
            RVLLog.log(RVLLevel.Error, "WindVane/Prefetch", "prefetch has been sent");
            return;
        }
        prefetchRequestImpl.f412e = true;
        prefetchRequestImpl.f408a = new ArrayList();
        prefetchRequestImpl.f409b = cVar;
        String str = cVar.f14084a;
        if (!f.b(str)) {
            prefetchRequestImpl.l(cVar, false);
            return;
        }
        IssrService issrServiceC = k0.c.d().c();
        if (issrServiceC == null) {
            RVLLog.log(RVLLevel.Error, "WindVane/Prefetch", "service is null");
            prefetchRequestImpl.b("PFReqValid", "service is null / false");
            prefetchRequestImpl.l(cVar, true);
        } else {
            SsrRequest ssrRequestBuild = new SsrRequest.Builder().url(str).headers(cVar.f14085b).method("GET").build();
            prefetchRequestImpl.b("PFReqValid", "StreamSsr/true");
            if (y.a.a().f16961k) {
                issrServiceC.asyncSend(ssrRequestBuild, new c(prefetchRequestImpl.f421n, prefetchRequestImpl.f422o), j0.a.a());
            } else {
                issrServiceC.asyncSend(ssrRequestBuild, new c(prefetchRequestImpl.f421n, prefetchRequestImpl.f422o), (Handler) null);
            }
        }
    }

    @Nullable
    public static String e(@NonNull String str, Map<String, List<String>> map) {
        List<String> list;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1988292219")) {
            return (String) iSurgeon.surgeon$dispatch("1988292219", new Object[]{str, map});
        }
        try {
            for (String str2 : map.keySet()) {
                if (str.equalsIgnoreCase(str2) && (list = map.get(str2)) != null && list.size() > 0) {
                    return list.get(0);
                }
            }
            return CodeInputView.EMPTY_TEXT;
        } catch (Throwable unused) {
            return CodeInputView.EMPTY_TEXT;
        }
    }

    public final void b(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1885001941")) {
            iSurgeon.surgeon$dispatch("-1885001941", new Object[]{this, str, str2});
            return;
        }
        try {
            this.f422o.f14297a.put(str, (Object) str2);
            g gVar = this.f423p;
            if (gVar != null) {
                gVar.f14297a.put(str, (Object) str2);
            }
        } catch (Throwable unused) {
        }
    }

    public final boolean c(EventHandler eventHandler, g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1468298144")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1468298144", new Object[]{this, eventHandler, gVar})).booleanValue();
        }
        if (!this.f413f.compareAndSet(false, true)) {
            RVLLog.log(RVLLevel.Error, "WindVane/Prefetch", "bindUCEventHandler prefetch has been used, can't use it more than once.");
            return false;
        }
        this.f423p = gVar;
        d();
        if (this.f409b != null) {
            RVLLog.build(RVLLevel.Info, "WindVane/Prefetch").event("webViewFetch", (String) null).append("url", this.f409b.f14084a).append(Log.FIELD_NAME_TIME, Long.valueOf(SystemClock.uptimeMillis() - this.f414g)).done();
        }
        b("PFSource", "bindUCEventHandler");
        synchronized (this.f411d) {
            try {
                this.f415h = eventHandler;
                for (d dVar : this.f408a) {
                    if (dVar != null) {
                        int i10 = dVar.f428a;
                        if (i10 == 0) {
                            int iIntValue = ((Integer) dVar.f429b[0]).intValue();
                            Object obj = dVar.f429b[1];
                            j(iIntValue, obj != null ? (Map) obj : null);
                        } else if (i10 == 1) {
                            Object[] objArr = dVar.f429b;
                            i(((Integer) objArr[1]).intValue(), (byte[]) objArr[0]);
                        } else if (i10 == 2) {
                            int iIntValue2 = ((Integer) dVar.f429b[0]).intValue();
                            Object obj2 = dVar.f429b[1];
                            g(iIntValue2, obj2 != null ? (String) obj2 : null);
                        } else if (i10 == 3) {
                            h();
                        }
                    }
                }
                this.f408a.clear();
                this.f417j = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1229940609")) {
            iSurgeon.surgeon$dispatch("1229940609", new Object[]{this});
            return;
        }
        g gVar = this.f423p;
        if (gVar != null) {
            gVar.a(this.f422o);
        }
    }

    public final boolean f(@NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-187173403")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-187173403", new Object[]{this, str})).booleanValue();
        }
        j0.c cVar = this.f409b;
        if (cVar == null) {
            return false;
        }
        return TextUtils.equals(str, cVar.f14084a);
    }

    public final void g(int i10, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1201711088")) {
            iSurgeon.surgeon$dispatch("-1201711088", new Object[]{this, Integer.valueOf(i10), str});
            return;
        }
        b("PFError", i10 + "/" + str);
        if (this.f416i) {
            ByteArrayOutputStream byteArrayOutputStream = this.f420m;
            if (byteArrayOutputStream != null) {
                try {
                    byteArrayOutputStream.close();
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
        } else {
            EventHandler eventHandler = this.f415h;
            if (eventHandler != null) {
                eventHandler.error(i10, str);
            }
        }
        if (this.f409b != null) {
            RVLLog.build(RVLLevel.Info, "WindVane/Prefetch").event("onError", (String) null).append("url", this.f409b.f14084a).append("code", Integer.valueOf(i10)).append("msg", str).append(Log.FIELD_NAME_TIME, Long.valueOf(SystemClock.uptimeMillis() - this.f414g)).done();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "770847063")) {
            iSurgeon2.surgeon$dispatch("770847063", new Object[]{this});
            return;
        }
        d();
        this.f415h = null;
        this.f409b = null;
    }

    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-334503534")) {
            iSurgeon.surgeon$dispatch("-334503534", new Object[]{this});
            return;
        }
        b("PFFinish", "finish");
        if (this.f416i) {
            ByteArrayOutputStream byteArrayOutputStream = this.f420m;
            if (byteArrayOutputStream != null) {
                try {
                    byteArrayOutputStream.close();
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
        } else {
            EventHandler eventHandler = this.f415h;
            if (eventHandler != null) {
                eventHandler.endData();
            }
        }
        if (this.f409b != null) {
            RVLLog.build(RVLLevel.Info, "WindVane/Prefetch").event("onFinish", (String) null).append("url", this.f409b.f14084a).append(Log.FIELD_NAME_TIME, Long.valueOf(SystemClock.uptimeMillis() - this.f414g)).done();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "770847063")) {
            iSurgeon2.surgeon$dispatch("770847063", new Object[]{this});
            return;
        }
        d();
        this.f415h = null;
        this.f409b = null;
    }

    public final void i(int i10, byte[] bArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "501191300")) {
            iSurgeon.surgeon$dispatch("501191300", new Object[]{this, bArr, Integer.valueOf(i10)});
            return;
        }
        if (bArr == null) {
            return;
        }
        if (!this.f416i) {
            EventHandler eventHandler = this.f415h;
            if (eventHandler != null) {
                eventHandler.data(bArr, i10);
                return;
            }
            return;
        }
        ByteArrayOutputStream byteArrayOutputStream = this.f420m;
        if (byteArrayOutputStream != null) {
            try {
                byteArrayOutputStream.write(bArr, 0, i10);
            } catch (Exception unused) {
            }
        }
    }

    public final void j(int i10, Map<String, List<String>> map) {
        char c10;
        String str;
        String str2;
        String str3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-815380154")) {
            iSurgeon.surgeon$dispatch("-815380154", new Object[]{this, Integer.valueOf(i10), map});
            return;
        }
        if (this.f416i) {
            Iterator<Map.Entry<String, List<String>>> it = map.entrySet().iterator();
            while (true) {
                if (it.hasNext()) {
                    Map.Entry<String, List<String>> next = it.next();
                    if (next != null) {
                        String key = next.getKey();
                        if (key != null && key.equalsIgnoreCase("Content-Type")) {
                            List<String> value = next.getValue();
                            if (value != null && value.size() > 0) {
                                str2 = value.get(0);
                                if (TextUtils.isEmpty(str2)) {
                                    str = null;
                                    str3 = null;
                                    c10 = 1;
                                } else {
                                    try {
                                        String[] strArrSplit = str2.split(";");
                                        str3 = strArrSplit[0];
                                        int i11 = 1;
                                        while (true) {
                                            try {
                                                if (i11 < strArrSplit.length) {
                                                    String[] strArrSplit2 = strArrSplit[i11].trim().split("=");
                                                    if (strArrSplit2.length == 2) {
                                                        c10 = 1;
                                                        try {
                                                            if (strArrSplit2[0].equals("charset")) {
                                                                str = strArrSplit2[1];
                                                            }
                                                        } catch (Exception unused) {
                                                            str = null;
                                                        }
                                                    }
                                                    i11++;
                                                } else {
                                                    c10 = 1;
                                                    str = null;
                                                }
                                            } catch (Exception unused2) {
                                            }
                                        }
                                    } catch (Exception unused3) {
                                        c10 = 1;
                                        str3 = null;
                                    }
                                }
                            }
                            RVLLog.build(RVLLevel.Info, "WindVane/Prefetch").event("parseContentType", (String) null).append("mimeType", str3).append("encoding", str).append("contentType", str2).done();
                            this.f418k = str3;
                            this.f419l = str;
                        }
                    }
                }
                c10 = 1;
                str = null;
                str2 = null;
                str3 = null;
                RVLLog.build(RVLLevel.Info, "WindVane/Prefetch").event("parseContentType", (String) null).append("mimeType", str3).append("encoding", str).append("contentType", str2).done();
                this.f418k = str3;
                this.f419l = str;
            }
        } else {
            c10 = 1;
            EventHandler eventHandler = this.f415h;
            if (map != null && eventHandler != null) {
                if (map.containsKey("x-protocol") && map.get("x-protocol").size() != 0) {
                    String str4 = map.get("x-protocol").get(0);
                    if (str4.equals("http") || str4.equals("https")) {
                        eventHandler.status(0, 0, i10, CodeInputView.EMPTY_TEXT);
                    } else {
                        eventHandler.status(2, 0, i10, CodeInputView.EMPTY_TEXT);
                    }
                } else if (map.containsKey(":status")) {
                    eventHandler.status(2, 0, i10, CodeInputView.EMPTY_TEXT);
                } else {
                    eventHandler.status(0, 0, i10, CodeInputView.EMPTY_TEXT);
                }
                b("PFResponse", i10 + "/protocol");
                eventHandler.headers(map);
                d();
            }
        }
        if (this.f409b != null) {
            JSONObject jSONObject = new JSONObject();
            if (map != null) {
                for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                    String key2 = entry.getKey();
                    List<String> value2 = entry.getValue();
                    if (value2 == null || value2.size() <= 0) {
                        jSONObject.put(key2, (Object) null);
                    } else {
                        jSONObject.put(key2, (Object) value2.get(0));
                    }
                }
            }
            RVLLog.build(RVLLevel.Info, "WindVane/Prefetch").event("onResponse", (String) null).append("code", Integer.valueOf(i10)).append("headers", jSONObject.toJSONString()).append("url", this.f409b.f14084a).append(Log.FIELD_NAME_TIME, Long.valueOf(SystemClock.uptimeMillis() - this.f414g)).done();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1362493491")) {
            Integer numValueOf = Integer.valueOf(i10);
            Object[] objArr = new Object[3];
            objArr[0] = this;
            objArr[c10] = numValueOf;
            objArr[2] = map;
            iSurgeon2.surgeon$dispatch("1362493491", objArr);
            return;
        }
        try {
            String strE = e("eagleeye-traceid", map);
            String strE2 = e("x-protocol", map);
            b("traceId", strE);
            b("connectType", strE2);
            b("respCode", String.valueOf(i10));
        } catch (Throwable unused4) {
        }
    }

    public final boolean k(j0.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-815309263")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-815309263", new Object[]{this, cVar})).booleanValue();
        }
        if (cVar == null) {
            return false;
        }
        if (this.f412e) {
            n.g();
            return false;
        }
        this.f414g = SystemClock.uptimeMillis();
        RVLLog.build(RVLLevel.Info, "WindVane/Prefetch").event("prefetch", (String) null).append("url", cVar.f14084a).append(hc.a.HEADER_KEY, cVar.f14085b).append("timestamp", Long.valueOf(this.f414g)).done();
        a aVar = new a(cVar);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1373401460")) {
            iSurgeon2.surgeon$dispatch("-1373401460", new Object[]{this, aVar});
        } else if (Looper.getMainLooper() == Looper.myLooper()) {
            a1.b.b().a(aVar);
        } else {
            try {
                aVar.run();
            } catch (Throwable unused) {
            }
        }
        return true;
    }

    public final void l(j0.c cVar, boolean z10) {
        k kVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "672318574")) {
            iSurgeon.surgeon$dispatch("672318574", new Object[]{this, cVar, Boolean.valueOf(z10)});
            return;
        }
        String str = cVar.f14084a;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-319199084")) {
            kVar = (k) iSurgeon2.surgeon$dispatch("-319199084", new Object[]{cVar});
        } else {
            String str2 = cVar.f14084a;
            j jVar = new j(str2);
            jVar.f4347b = false;
            jVar.f4356k = cVar.f14088e;
            jVar.f4351f = 1;
            jVar.f4354i = 10000;
            jVar.f4355j = 10000;
            jVar.c("EnableCookie", WVUCWebView.isNeedCookie(str2) ? "true" : "false");
            jVar.f4349d = "GET";
            HashMap map = cVar.f14085b;
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    jVar.addHeader((String) entry.getKey(), (String) entry.getValue());
                }
            }
            kVar = jVar;
        }
        k0.a aVarB = k0.c.d().b();
        h0.c cVar2 = new h0.c(kVar, this.f421n, this.f422o);
        if (z10) {
            b("PFReqValid", "Streaming degrade");
        } else {
            b("PFReqValid", "ssr/true");
        }
        if (((aVarB == null || !f.c(str)) ? null : aVarB.a(kVar, cVar2)) == null) {
            new y3.a(y.a.f16949n, 1).a(kVar, str, cVar2);
        }
    }

    public final WebResourceResponse m(WebView webView, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "28556224")) {
            return (WebResourceResponse) iSurgeon.surgeon$dispatch("28556224", new Object[]{this, webView, str});
        }
        if (webView instanceof WVUCWebView) {
            this.f416i = webView.getCurrentViewCoreType() != 3;
        } else {
            RVLLog.log(RVLLevel.Error, "WindVane/Prefetch", "request isn't from WVUCWebView.");
        }
        if (!this.f416i) {
            RVLLog.log(RVLLevel.Error, "WindVane/Prefetch", "intercept at network delegate stage.");
            return null;
        }
        RVLLevel rVLLevel = RVLLevel.Error;
        RVLLog.log(rVLLevel, "WindVane/Prefetch", "intercept at shouldInterceptRequest stage.");
        if (!this.f413f.compareAndSet(false, true)) {
            RVLLog.log(rVLLevel, "WindVane/Prefetch", "shouldInterceptRequest prefetch has been used, can't use it more than once.");
            return null;
        }
        RVLLog.log(rVLLevel, "WindVane/Prefetch", "start to wait for response");
        try {
            boolean zAwait = this.f410c.await(10L, TimeUnit.SECONDS);
            RVLLog.log(rVLLevel, "WindVane/Prefetch", "downloadFinished " + zAwait);
            b("PFSource", "shouldInterceptRequest");
            if (zAwait) {
                this.f420m = new ByteArrayOutputStream();
                synchronized (this.f411d) {
                    try {
                        for (d dVar : this.f408a) {
                            if (dVar != null) {
                                int i10 = dVar.f428a;
                                if (i10 == 0) {
                                    int iIntValue = ((Integer) dVar.f429b[0]).intValue();
                                    Object obj = dVar.f429b[1];
                                    j(iIntValue, obj != null ? (Map) obj : null);
                                } else if (i10 == 1) {
                                    Object[] objArr = dVar.f429b;
                                    i(((Integer) objArr[1]).intValue(), (byte[]) objArr[0]);
                                } else if (i10 == 2) {
                                    int iIntValue2 = ((Integer) dVar.f429b[0]).intValue();
                                    Object obj2 = dVar.f429b[1];
                                    g(iIntValue2, obj2 != null ? (String) obj2 : null);
                                } else if (i10 == 3) {
                                    h();
                                }
                            }
                        }
                        this.f408a.clear();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                this.f417j = false;
                ByteArrayOutputStream byteArrayOutputStream = this.f420m;
                if (byteArrayOutputStream != null) {
                    RVLLog.log(RVLLevel.Error, "WindVane/Prefetch", "succeed to intercept preloaded resource.");
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    return new WebResourceResponse(this.f418k, this.f419l, new ByteArrayInputStream(byteArray, 0, byteArray.length));
                }
            }
            RVLLog.log(RVLLevel.Error, "WindVane/Prefetch", "fail to intercept preloaded resource.");
            return null;
        } catch (InterruptedException unused) {
            RVLLog.log(RVLLevel.Error, "WindVane/Prefetch", "response timeout");
            return null;
        }
    }
}
