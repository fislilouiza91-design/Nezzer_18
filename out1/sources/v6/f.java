package v6;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import com.aidc.netdetect.NetDetectInner;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import okhttp3.Handshake;
import okhttp3.Protocol;
import okhttp3.d0;
import okhttp3.q;
import okhttp3.s;
import okhttp3.y;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f extends q {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final AtomicLong f16597i = new AtomicLong(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AtomicBoolean f16598b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public JSONObject f16599c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f16600d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f16601e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public JSONObject f16602f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f16603g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f16604h;

    public static String u(long j10) {
        return new SimpleDateFormat("yyy-MM-dd HH:mm:ss.SSS").format(new Date(j10));
    }

    public final void a(okhttp3.f fVar) {
        JSONObject jSONObject = this.f16599c;
        super.a(fVar);
        if (this.f16598b.compareAndSet(false, true)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            fh.b.c("netd.HttpEventListener", com.facebook.m.a(jCurrentTimeMillis, this.f16600d, new StringBuilder("callEnd: allTime ")));
            try {
                jSONObject.put("requestTime", (Object) Long.valueOf(jCurrentTimeMillis - this.f16600d));
                this.f16602f.put("callEnd", (Object) u(jCurrentTimeMillis));
            } catch (Throwable th2) {
                fh.b.b("netd.HttpEventListener", CodeInputView.EMPTY_TEXT + th2.getMessage());
            }
            NetDetectInner.notify(this.f16603g, this.f16604h, jSONObject.toString());
            this.f16601e = jCurrentTimeMillis;
        }
    }

    public final void b(okhttp3.internal.connection.e eVar, IOException iOException) {
        JSONObject jSONObject = this.f16599c;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            jSONObject.put("errCode", (Object) (-10001));
            jSONObject.put("errMessage", (Object) iOException.getMessage());
            this.f16602f.put("callFailed", (Object) u(jCurrentTimeMillis));
        } catch (Throwable th2) {
            fh.b.b("netd.HttpEventListener", CodeInputView.EMPTY_TEXT + th2.getMessage());
        }
        NetDetectInner.notify(this.f16603g, this.f16604h, jSONObject.toString());
        fh.b.a("netd.HttpEventListener", "callFailed: " + iOException.getMessage());
    }

    public final void c(okhttp3.internal.connection.e eVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            this.f16602f.put("callStart", (Object) u(jCurrentTimeMillis));
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        fh.b.a("netd.HttpEventListener", "callStart");
        this.f16601e = jCurrentTimeMillis;
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        this.f16600d = jCurrentTimeMillis2;
        this.f16599c.put("startDate", (Object) Long.valueOf(jCurrentTimeMillis2));
    }

    public final void d(okhttp3.f fVar, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol) {
        super.d(fVar, inetSocketAddress, proxy, protocol);
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = this.f16599c;
        try {
            Long l10 = jSONObject.getLong("sslTime");
            if (l10 == null || l10.longValue() == 0) {
                jSONObject.put("tcpTime", (Object) Long.valueOf(jCurrentTimeMillis - this.f16601e));
                this.f16602f.put("connectEnd", (Object) u(jCurrentTimeMillis));
            }
        } catch (Throwable th2) {
            fh.b.b("netd.HttpEventListener", CodeInputView.EMPTY_TEXT + th2.getMessage());
        }
        this.f16601e = jCurrentTimeMillis;
    }

    public final void e(okhttp3.f fVar, InetSocketAddress inetSocketAddress, Proxy proxy, IOException iOException) {
        JSONObject jSONObject = this.f16599c;
        super.e(fVar, inetSocketAddress, proxy, iOException);
        long jCurrentTimeMillis = System.currentTimeMillis();
        fh.b.a("netd.HttpEventListener", "connectFailed: " + jCurrentTimeMillis);
        try {
            jSONObject.put("errCode", (Object) (-10002));
            jSONObject.put("errMessage", (Object) iOException.getMessage());
            this.f16602f.put("connectFailed", (Object) u(jCurrentTimeMillis));
        } catch (Throwable th2) {
            fh.b.b("netd.HttpEventListener", CodeInputView.EMPTY_TEXT + th2.getMessage());
        }
        NetDetectInner.notify(this.f16603g, this.f16604h, jSONObject.toString());
    }

    @SuppressLint({"NewApi"})
    public final void f(okhttp3.f fVar, InetSocketAddress inetSocketAddress, Proxy proxy) {
        super.f(fVar, inetSocketAddress, proxy);
        long jCurrentTimeMillis = System.currentTimeMillis();
        String hostName = inetSocketAddress.getHostName();
        String hostAddress = inetSocketAddress.getAddress().getHostAddress();
        JSONObject jSONObject = this.f16599c;
        try {
            jSONObject.put("domain", (Object) hostName);
            jSONObject.put("remoteAddr", (Object) hostAddress);
            this.f16602f.put("connectStart", (Object) u(jCurrentTimeMillis));
        } catch (Throwable th2) {
            fh.b.b("netd.HttpEventListener", CodeInputView.EMPTY_TEXT + th2.getMessage());
        }
        fh.b.a("netd.HttpEventListener", com.facebook.m.a(jCurrentTimeMillis, this.f16601e, androidx.appcompat.view.a.a("connectStart: address ", hostAddress, ", waitConnect ")));
        this.f16601e = jCurrentTimeMillis;
    }

    public final void g(okhttp3.f fVar, okhttp3.i iVar) {
        super.g(fVar, iVar);
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            this.f16602f.put("connectionAcquired", (Object) u(jCurrentTimeMillis));
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        this.f16601e = jCurrentTimeMillis;
    }

    public final void h(okhttp3.f fVar, okhttp3.i iVar) {
        super.h(fVar, iVar);
        try {
            this.f16602f.put("connectionReleased", (Object) u(System.currentTimeMillis()));
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    public final void i(okhttp3.f fVar, String str, List<InetAddress> list) {
        super.i(fVar, str, list);
        long jCurrentTimeMillis = System.currentTimeMillis();
        fh.b.a("netd.HttpEventListener", com.facebook.m.a(jCurrentTimeMillis, this.f16601e, new StringBuilder("dnsEnd: dns ")));
        try {
            this.f16599c.put("dnsTime", (Object) Long.valueOf(jCurrentTimeMillis - this.f16601e));
            this.f16602f.put("dnsEnd", (Object) u(jCurrentTimeMillis));
        } catch (Throwable th2) {
            fh.b.b("netd.HttpEventListener", CodeInputView.EMPTY_TEXT + th2.getMessage());
        }
        this.f16601e = jCurrentTimeMillis;
    }

    public final void j(okhttp3.f fVar, String str) {
        JSONObject jSONObject = this.f16599c;
        super.j(fVar, str);
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            fh.b.a("netd.HttpEventListener", "dnsStart: waitDns " + (jCurrentTimeMillis - this.f16601e) + " for: " + jSONObject.getString("url"));
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        try {
            jSONObject.put("waitDnsTime", (Object) Long.valueOf(jCurrentTimeMillis - this.f16601e));
            this.f16602f.put("dnsStart", (Object) u(jCurrentTimeMillis));
        } catch (Throwable th2) {
            fh.b.b("netd.HttpEventListener", CodeInputView.EMPTY_TEXT + th2.getMessage());
        }
        this.f16601e = jCurrentTimeMillis;
    }

    public final void k(okhttp3.f fVar, long j10) {
        super.k(fVar, j10);
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = this.f16599c;
        try {
            jSONObject.put("sendBytes", (Object) Long.valueOf(j10 + ((long) jSONObject.getIntValue("sendBytes"))));
            this.f16602f.put("requestBodyEnd", (Object) u(jCurrentTimeMillis));
        } catch (Throwable th2) {
            fh.b.b("netd.HttpEventListener", CodeInputView.EMPTY_TEXT + th2.getMessage());
        }
    }

    public final void l(okhttp3.f fVar) {
        super.l(fVar);
        try {
            this.f16602f.put("requestBodyStart", (Object) u(System.currentTimeMillis()));
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    public final void m(okhttp3.f fVar, y yVar) {
        super.m(fVar, yVar);
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f16601e = jCurrentTimeMillis;
        try {
            JSONObject jSONObject = this.f16599c;
            String[] strArr = yVar.d.a;
            long length = strArr.length * 2;
            for (String str : strArr) {
                length += (long) str.length();
            }
            jSONObject.put("sendBytes", (Object) Long.valueOf(length));
            this.f16602f.put("requestHeaderEnd", (Object) u(jCurrentTimeMillis));
        } catch (Throwable th2) {
            fh.b.b("netd.HttpEventListener", CodeInputView.EMPTY_TEXT + th2.getMessage());
        }
    }

    public final void n(okhttp3.f fVar) {
        super.n(fVar);
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f16601e = jCurrentTimeMillis;
        try {
            this.f16602f.put("requestHeaderStart", (Object) u(jCurrentTimeMillis));
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    public final void o(okhttp3.f fVar, long j10) {
        super.o(fVar, j10);
        long jCurrentTimeMillis = System.currentTimeMillis();
        fh.b.a("netd.HttpEventListener", com.facebook.m.a(jCurrentTimeMillis, this.f16601e, androidx.concurrent.futures.a.a(j10, "responseBodyEnd: byteCount ", ", allDownloadTime ")));
        JSONObject jSONObject = this.f16599c;
        try {
            jSONObject.put("allByteTime", (Object) Long.valueOf(jCurrentTimeMillis - this.f16601e));
            jSONObject.put("receiveBytes", (Object) Long.valueOf(j10));
            jSONObject.put("bandwidth", (Object) Float.valueOf((j10 * 1000.0f) / (jCurrentTimeMillis - this.f16601e)));
            this.f16602f.put("responseBodyEnd", (Object) u(jCurrentTimeMillis));
        } catch (Throwable th2) {
            fh.b.b("netd.HttpEventListener", CodeInputView.EMPTY_TEXT + th2.getMessage());
        }
        this.f16601e = jCurrentTimeMillis;
    }

    public final void p(okhttp3.f fVar) {
        super.p(fVar);
        try {
            this.f16602f.put("responseBodyStart", (Object) u(System.currentTimeMillis()));
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    public final void q(okhttp3.f fVar, d0 d0Var) {
        super.q(fVar, d0Var);
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb2 = new StringBuilder("responseHeadersEnd, code ");
        s sVar = d0Var.g;
        int i10 = d0Var.e;
        sb2.append(i10);
        sb2.append(", firstByteTime ");
        fh.b.a("netd.HttpEventListener", com.facebook.m.a(jCurrentTimeMillis, this.f16601e, sb2));
        JSONObject jSONObject = this.f16599c;
        try {
            jSONObject.put("httpCode", (Object) Integer.valueOf(i10));
            jSONObject.put("httpProtocol", (Object) d0Var.c);
            this.f16602f.put("responseHeaderEnd", (Object) u(jCurrentTimeMillis));
            String strA = sVar.a("eagleeye-traceid");
            if (strA == null) {
                strA = null;
            }
            if (!TextUtils.isEmpty(strA)) {
                jSONObject.put("eagleEyeId", (Object) strA);
            }
            jSONObject.put("receiveBytes", (Object) 0);
            try {
                JSONObject jSONObject2 = new JSONObject();
                for (String str : sVar.d()) {
                    jSONObject2.put(str, (Object) sVar.a(str));
                }
                jSONObject.put("headers", (Object) jSONObject2);
            } catch (Throwable th2) {
                fh.b.b("netd.HttpEventListener", CodeInputView.EMPTY_TEXT + th2.getMessage());
            }
            if (i10 != 307 && i10 != 308) {
                switch (i10) {
                    case 300:
                    case 301:
                    case 302:
                    case 303:
                        break;
                    default:
                        return;
                }
                fh.b.b("netd.HttpEventListener", CodeInputView.EMPTY_TEXT + th.getMessage());
            }
            fh.b.a("netd.HttpEventListener", "responseHeadersEnd: redirect: " + sVar.toString());
            String strA2 = sVar.a("location");
            jSONObject.put("rdr-location", (Object) (strA2 != null ? strA2 : null));
            NetDetectInner.notify(this.f16603g, this.f16604h, jSONObject.toString());
        } catch (Throwable th3) {
            fh.b.b("netd.HttpEventListener", CodeInputView.EMPTY_TEXT + th3.getMessage());
        }
    }

    public final void r(okhttp3.f fVar) {
        super.r(fVar);
        long jCurrentTimeMillis = System.currentTimeMillis();
        fh.b.a("netd.HttpEventListener", com.facebook.m.a(jCurrentTimeMillis, this.f16601e, new StringBuilder("responseHeadersStart: firstByteTime ")));
        try {
            this.f16602f.put("responseHeadersStart", (Object) u(jCurrentTimeMillis));
            this.f16599c.put("firstByteTime", (Object) Long.valueOf(jCurrentTimeMillis - this.f16601e));
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    public final void s(okhttp3.f fVar, Handshake handshake) {
        super.s(fVar, handshake);
        long jCurrentTimeMillis = System.currentTimeMillis();
        fh.b.a("netd.HttpEventListener", com.facebook.m.a(jCurrentTimeMillis, this.f16601e, new StringBuilder("secureConnectEnd: sslTime ")));
        try {
            this.f16599c.put("sslTime", (Object) Long.valueOf(jCurrentTimeMillis - this.f16601e));
            this.f16602f.put("secureConnectEnd", (Object) u(jCurrentTimeMillis));
        } catch (Throwable th2) {
            fh.b.b("netd.HttpEventListener", CodeInputView.EMPTY_TEXT + th2.getMessage());
        }
        this.f16601e = jCurrentTimeMillis;
    }

    public final void t(okhttp3.f fVar) {
        super.t(fVar);
        long jCurrentTimeMillis = System.currentTimeMillis();
        fh.b.a("netd.HttpEventListener", com.facebook.m.a(jCurrentTimeMillis, this.f16601e, new StringBuilder("secureConnectStart: tcpTime ")));
        try {
            this.f16599c.put("tcpTime", (Object) Long.valueOf(jCurrentTimeMillis - this.f16601e));
            this.f16602f.put("secureConnectStart", (Object) u(jCurrentTimeMillis));
        } catch (Throwable th2) {
            fh.b.b("netd.HttpEventListener", CodeInputView.EMPTY_TEXT + th2.getMessage());
        }
        this.f16601e = jCurrentTimeMillis;
    }
}
