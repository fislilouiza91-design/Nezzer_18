package ec;

import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.text.TextUtils;
import com.alibaba.aliexpress.gundam.netengine.Method;
import com.alibaba.aliexpress.gundam.netengine.NameValuePair;
import com.alibaba.aliexpress.gundam.netengine.config.GdmEngineMode;
import com.alibaba.felin.core.countdown.FelinCountDownView;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.IOException;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import okhttp3.Protocol;
import okhttp3.b0;
import okhttp3.c0;
import okhttp3.d0;
import okhttp3.e0;
import okhttp3.r;
import okhttp3.s;
import okhttp3.u;
import okhttp3.v;
import okhttp3.w;
import okhttp3.x;
import okhttp3.y;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h extends k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static h f13142c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public x f13143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public x f13144b;

    public class a implements HostnameVerifier {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // javax.net.ssl.HostnameVerifier
        public final boolean verify(String str, SSLSession sSLSession) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "790113225")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("790113225", new Object[]{this, str, sSLSession})).booleanValue();
            }
            return true;
        }
    }

    public class b implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final d0 a(yy1.g gVar) throws IOException {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-983422223")) {
                return (d0) iSurgeon.surgeon$dispatch("-983422223", new Object[]{this, gVar});
            }
            okhttp3.internal.connection.h hVarA = gVar.a();
            y yVar = gVar.f;
            if (Object.class.cast(yVar.f.get(Object.class)) != null) {
                Map map = yVar.f;
                if (Object.class.cast(map.get(Object.class)) instanceof ec.a) {
                    ((ec.a) Object.class.cast(map.get(Object.class))).f13108e = hVarA.r.c.getAddress().getHostAddress();
                }
            }
            return gVar.c(yVar);
        }
    }

    public class c implements HostnameVerifier {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // javax.net.ssl.HostnameVerifier
        public final boolean verify(String str, SSLSession sSLSession) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "830787975")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("830787975", new Object[]{this, str, sSLSession})).booleanValue();
            }
            return true;
        }
    }

    public final class d implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final d0 a(yy1.g gVar) throws IOException {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2029811011")) {
                return (d0) iSurgeon.surgeon$dispatch("2029811011", new Object[]{this, gVar});
            }
            y yVar = gVar.f;
            if (yVar.e == null || yVar.d.a("Content-Encoding") != null) {
                return gVar.c(yVar);
            }
            y.a aVarA = yVar.a();
            aVarA.c("Content-Encoding", "gzip");
            ISurgeon iSurgeon2 = $surgeonFlag;
            boolean zSupport = InstrumentAPI.support(iSurgeon2, "-1504969792");
            c0 c0Var = yVar.e;
            aVarA.e(yVar.c, zSupport ? (c0) iSurgeon2.surgeon$dispatch("-1504969792", new Object[]{this, c0Var}) : new i(c0Var));
            return gVar.c(aVarA.b());
        }
    }

    static {
        v.f.getClass();
        v.a.b("application/json; charset=utf-8");
    }

    public static h e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1537942733")) {
            return (h) iSurgeon.surgeon$dispatch("-1537942733", new Object[0]);
        }
        if (f13142c == null) {
            synchronized (h.class) {
                try {
                    if (f13142c == null) {
                        f13142c = new h();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f13142c;
    }

    @Override // ec.k
    public final f a(e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-46981240") ? (f) iSurgeon.surgeon$dispatch("-46981240", new Object[]{this, eVar}) : c(eVar, CodeInputView.EMPTY_TEXT);
    }

    public final f c(e eVar, String str) {
        char c10;
        String string;
        int i10;
        e0 e0Var;
        boolean z10;
        int i11;
        long j10;
        String string2;
        int i12;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1226811070")) {
            return (f) iSurgeon.surgeon$dispatch("1226811070", new Object[]{this, eVar, str});
        }
        ec.a aVarA = eVar.a();
        ArrayList<NameValuePair> arrayListI = eVar.i();
        long jCurrentTimeMillis = System.currentTimeMillis();
        y.a aVar = new y.a();
        String host = aVarA.f13104a;
        URL url = aVarA.f13107d;
        aVarA.f13110g = false;
        if (!aVarA.f13106c || aVarA.f13108e == null || !ec.d.b().e()) {
            c10 = 0;
            string = host;
            break;
        }
        Iterator<String> it = ec.d.b().h().iterator();
        while (true) {
            if (!it.hasNext()) {
                c10 = 0;
                string = host;
                break;
            }
            String next = it.next();
            if (host.contains(next)) {
                string = host.replace(next, aVarA.f13108e);
                aVarA.f13110g = true;
                c10 = 0;
                if (!aVarA.f13108e.contains(".com")) {
                    aVar.a("Host", next);
                    break;
                }
                aVar.a("Host", aVarA.f13108e);
                break;
            }
        }
        if (eVar.c() != null) {
            g gVarC = eVar.c();
            for (int i13 = 0; i13 < gVarC.g(); i13++) {
                aVar.a(gVarC.b(i13), gVarC.h(i13));
            }
        }
        if (eVar.h() != null) {
            g.a aVar2 = new g.a();
            eVar.h().a(this, eVar, aVar2);
            g gVarC2 = aVar2.c();
            int i14 = 0;
            while (i14 < gVarC2.g()) {
                if (gVarC2.h(i14) != null) {
                    String strB = gVarC2.b(i14);
                    String strH = gVarC2.h(i14);
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1177145392")) {
                        i11 = i14;
                        j10 = jCurrentTimeMillis;
                        Object[] objArr = new Object[1];
                        objArr[c10] = strH;
                        string2 = (String) iSurgeon2.surgeon$dispatch("1177145392", objArr);
                    } else {
                        i11 = i14;
                        j10 = jCurrentTimeMillis;
                        if (strH == null || strH.length() == 0) {
                            string2 = CodeInputView.EMPTY_TEXT;
                        } else {
                            StringBuffer stringBuffer = new StringBuffer();
                            int i15 = 0;
                            for (int length = strH.length(); i15 < length; length = length) {
                                char cCharAt = strH.charAt(i15);
                                if (cCharAt <= 31 || cCharAt >= 127) {
                                    i12 = 1;
                                    Object[] objArr2 = new Object[1];
                                    objArr2[c10] = Integer.valueOf(cCharAt);
                                    stringBuffer.append(String.format("\\u%04x", objArr2));
                                } else {
                                    stringBuffer.append(cCharAt);
                                    i12 = 1;
                                }
                                i15 += i12;
                            }
                            string2 = stringBuffer.toString();
                        }
                    }
                    aVar.a(strB, string2);
                } else {
                    i11 = i14;
                    j10 = jCurrentTimeMillis;
                }
                i14 = i11 + 1;
                gVarC2 = gVarC2;
                jCurrentTimeMillis = j10;
            }
        }
        long j11 = jCurrentTimeMillis;
        aVar.f(Object.class, aVarA);
        d0 d0Var = null;
        try {
            if (eVar.e() != Method.POST) {
                if (arrayListI != null) {
                    StringBuilder sb2 = new StringBuilder(string);
                    if (!string.contains(WVUtils.URL_DATA_CHAR)) {
                        sb2.append(WVUtils.URL_DATA_CHAR);
                    } else if (!string.endsWith("&")) {
                        sb2.append("&");
                    }
                    for (NameValuePair nameValuePair : arrayListI) {
                        sb2.append(nameValuePair.getName());
                        sb2.append("=");
                        sb2.append(nameValuePair.getValue());
                        sb2.append("&");
                    }
                    string = sb2.toString();
                }
                try {
                    aVar.g(string);
                    aVar.e("GET", (c0) null);
                } catch (IllegalArgumentException e10) {
                    z10 = false;
                    com.aliexpress.service.utils.l.d("Network.HttpEngine", e10, new Object[0]);
                }
            } else if (TextUtils.isEmpty(eVar.d())) {
                r.a aVar3 = new r.a();
                if (arrayListI != null) {
                    for (NameValuePair nameValuePair2 : arrayListI) {
                        aVar3.a(nameValuePair2.getName(), nameValuePair2.getValue());
                    }
                }
                r rVar = new r(aVar3.a, aVar3.b);
                try {
                    aVar.g(string);
                    aVar.e("POST", rVar);
                    aVar.c("Content-Type", "application/json");
                } catch (IllegalArgumentException e11) {
                    com.aliexpress.service.utils.l.d("Network.HttpEngine", e11, new Object[0]);
                }
            } else {
                b0 b0VarC = c0.c(eVar.d(), w.g);
                try {
                    aVar.g(string);
                    aVar.e("POST", b0VarC);
                } catch (Exception e12) {
                    com.aliexpress.service.utils.l.d("Network.HttpEngine", e12, new Object[0]);
                }
            }
            z10 = false;
            y yVarB = aVar.b();
            aVarA.f13106c = z10;
            d0 d0VarExecute = (eVar.f() != null ? eVar.f() : aVarA.f13106c ? f() : d()).a(yVarB).execute();
            Protocol protocol = d0VarExecute.c;
            f fVar = new f(1, d0VarExecute.e, 0, aVarA.f13110g ? aVarA.f13108e : url.getHost());
            String strA = ec.c.a(eVar.e(), aVarA, arrayListI);
            eVar.l(strA);
            com.aliexpress.service.utils.l.h("Network.HttpEngine", strA, new Object[0]);
            com.aliexpress.service.utils.l.e("Network.HttpEngine", "Headers begin:=====================", new Object[0]);
            com.aliexpress.service.utils.l.h("Network.HttpEngine", yVarB.d.toString(), new Object[0]);
            com.aliexpress.service.utils.l.e("Network.HttpEngine", "Headers end:=====================", new Object[0]);
            boolean zH = d0VarExecute.h();
            s sVar = d0VarExecute.g;
            e0 e0Var2 = d0VarExecute.h;
            if (zH) {
                com.aliexpress.service.utils.l.e("Network.HttpEngine", aVarA.f13105b + " response as below: ", new Object[0]);
                com.aliexpress.service.utils.l.e("Network.HttpEngine", "response protocol:" + protocol, new Object[0]);
                l lVar = new l();
                fVar.f13128c = lVar;
                lVar.f13152e = System.currentTimeMillis() - j11;
                fVar.f13128c.f13148a = aVarA.b();
                fVar.f13128c.getClass();
                fVar.f13128c.f13150c = protocol.toString();
                l lVar2 = fVar.f13128c;
                lVar2.f13151d = GdmEngineMode.HttpEngine;
                fVar.f13134i = sVar;
                fVar.f13135j = d0VarExecute.b.b.j;
                lVar2.f13158k = e0Var2.h();
                fVar.f13127b = aVarA.f13108e;
                if (eVar.j()) {
                    e0Var2.f();
                } else {
                    fVar.f13133h = e0Var2.r();
                }
            } else {
                com.aliexpress.service.utils.l.c("Network.HttpEngine", "Server status Error==" + d0VarExecute.toString(), new Object[0]);
                fVar.f13134i = sVar;
                fVar.f13132g = d0VarExecute.toString();
            }
            e0Var2.close();
            return fVar;
        } catch (IOException e13) {
            com.aliexpress.service.utils.l.c("Network.HttpEngine", "Server IO Error==" + e13.toString(), new Object[0]);
            if (0 != 0 && (e0Var = d0Var.h) != null) {
                e0Var.close();
            }
            if (e13 instanceof SSLHandshakeException) {
                i10 = -19999;
            } else if (e13 instanceof ConnectException) {
                i10 = -20000;
            } else {
                i10 = e13 instanceof SocketTimeoutException ? -19998 : -20001;
            }
            f fVar2 = new f(1, 0, i10, aVarA.f13110g ? aVarA.f13108e : url.getHost());
            fVar2.f13132g = e13.toString();
            return fVar2;
        } catch (Exception e14) {
            com.aliexpress.service.utils.l.b("Network.HttpEngine", "Engine other error: ", e14, new Object[0]);
            if (aVarA.f13110g) {
                host = aVarA.f13108e;
            } else if (url != null) {
                host = url.getHost();
            }
            f fVar3 = new f(1, 0, -20002, host);
            fVar3.f13132g = e14.toString();
            return fVar3;
        }
    }

    public final x d() {
        x xVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1496669284")) {
            return (x) iSurgeon.surgeon$dispatch("1496669284", new Object[]{this});
        }
        x xVar2 = this.f13144b;
        if (xVar2 != null) {
            return xVar2;
        }
        synchronized (this) {
            try {
                x.a aVar = new x.a();
                if (ec.d.b().f()) {
                    aVar.g(gc.a.b().a(), new gc.b());
                }
                if (ec.d.b().g()) {
                    aVar.e(Arrays.asList(Protocol.HTTP_1_1));
                }
                if (ec.d.b().b()) {
                    aVar.a(new d());
                }
                long jC = ec.d.b().c();
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                aVar.b(jC, timeUnit);
                aVar.f(ec.d.b().d(), timeUnit);
                aVar.d(new c());
                aVar.d.add(new b());
                xVar = new x(aVar);
                this.f13144b = xVar;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return xVar;
    }

    public final x f() {
        x xVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "994231163")) {
            return (x) iSurgeon.surgeon$dispatch("994231163", new Object[]{this});
        }
        x xVar2 = this.f13143a;
        if (xVar2 != null) {
            return xVar2;
        }
        synchronized (this) {
            try {
                x.a aVar = new x.a();
                SSLSocketFactory sSLSocketFactoryA = ec.d.b().f() ? gc.a.b().a() : null;
                if (ec.d.b().g()) {
                    aVar.e(Arrays.asList(Protocol.HTTP_1_1));
                }
                if (ec.d.b().b()) {
                    aVar.a(new d());
                }
                if (sSLSocketFactoryA != null) {
                    aVar.g(sSLSocketFactoryA, new gc.b());
                }
                long jC = ec.d.b().c();
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                aVar.b(jC, timeUnit);
                aVar.f(ec.d.b().d(), timeUnit);
                aVar.d(new a());
                aVar.b = new okhttp3.j(10, FelinCountDownView.HOURS_MILL, timeUnit);
                xVar = new x(aVar);
                this.f13143a = xVar;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return xVar;
    }
}
