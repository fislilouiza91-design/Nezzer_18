package e;

import android.content.Context;
import com.ahe.jscore.sdk.api.AHECallBackContext;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import d.d;
import java.net.URL;
import java.net.URLEncoder;
import org.apache.http.HttpResponse;
import org.apache.http.HttpVersion;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.conn.ClientConnectionManager;
import org.apache.http.conn.scheme.PlainSocketFactory;
import org.apache.http.conn.scheme.Scheme;
import org.apache.http.conn.scheme.SchemeRegistry;
import org.apache.http.conn.ssl.SSLSocketFactory;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager;
import org.apache.http.params.BasicHttpParams;
import org.apache.http.params.HttpParams;
import org.apache.http.params.HttpProtocolParams;
import org.apache.http.util.EntityUtils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f12966a = "";

    /* JADX INFO: renamed from: e.a$a, reason: collision with other inner class name */
    public static class RunnableC0108a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f12967a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f12968b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f12969c;

        public RunnableC0108a(String str, String str2, String str3) {
            this.f12967a = str;
            this.f12968b = str2;
            this.f12969c = str3;
        }

        /* JADX WARN: Code duplicated, block: B:24:0x0070 A[Catch: Exception -> 0x0063, PHI: r1
          0x0070: PHI (r1v5 org.apache.http.conn.ClientConnectionManager) = (r1v4 org.apache.http.conn.ClientConnectionManager), (r1v9 org.apache.http.conn.ClientConnectionManager) binds: [B:23:0x006e, B:16:0x0060] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #3 {Exception -> 0x0063, blocks: (B:15:0x005c, B:24:0x0070, B:22:0x006a), top: B:37:0x0009 }] */
        @Override // java.lang.Runnable
        public final void run() {
            ClientConnectionManager connectionManager;
            String str = this.f12967a;
            String str2 = this.f12968b;
            String str3 = this.f12969c;
            HttpClient httpClient = null;
            try {
                try {
                    try {
                        BasicHttpParams basicHttpParams = new BasicHttpParams();
                        basicHttpParams.setParameter("http.connection.timeout", Integer.valueOf(AHECallBackContext.STATUS_FAIL_EXCEPTION));
                        basicHttpParams.setParameter("http.socket.timeout", Integer.valueOf(AHECallBackContext.STATUS_FAIL_EXCEPTION));
                        System.currentTimeMillis();
                        HttpClient httpClientB = a.b(basicHttpParams);
                        HttpResponse httpResponseExecute = httpClientB.execute(new HttpGet(a.a(str, str2, str3)));
                        if (httpResponseExecute.getStatusLine().getStatusCode() == 200) {
                            EntityUtils.toString(httpResponseExecute.getEntity());
                        } else {
                            httpResponseExecute.getStatusLine().getStatusCode();
                            httpResponseExecute.getStatusLine().getReasonPhrase();
                        }
                        connectionManager = httpClientB.getConnectionManager();
                        if (connectionManager != null) {
                            connectionManager.shutdown();
                        }
                    } catch (Exception e10) {
                        o.b.e("SEC_SDK-apdid", e10);
                        if (0 != 0 && (connectionManager = httpClient.getConnectionManager()) != null) {
                            connectionManager.shutdown();
                        }
                    }
                } catch (Exception e11) {
                    o.b.e("SEC_SDK-apdid", e11);
                }
                System.currentTimeMillis();
            } catch (Throwable th2) {
                if (0 != 0) {
                    try {
                        ClientConnectionManager connectionManager2 = httpClient.getConnectionManager();
                        if (connectionManager2 != null) {
                            connectionManager2.shutdown();
                        }
                    } catch (Exception e12) {
                        o.b.e("SEC_SDK-apdid", e12);
                    }
                }
                throw th2;
            }
        }
    }

    public static String a(String str, String str2, String str3) {
        String host;
        try {
            host = new URL(c.a.a().gateway).getHost();
        } catch (Exception e10) {
            o.b.e("SEC_SDK-apdid", e10);
            host = CodeInputView.EMPTY_TEXT;
        }
        return f12966a + "?tk=" + URLEncoder.encode(str, "utf-8") + "&ck=" + URLEncoder.encode(str3, "utf-8") + "&app=" + str2 + "&t=" + System.currentTimeMillis() + "&host=" + host;
    }

    public static HttpClient b(HttpParams httpParams) {
        try {
            HttpProtocolParams.setVersion(httpParams, HttpVersion.HTTP_1_1);
            HttpProtocolParams.setContentCharset(httpParams, "UTF-8");
            SchemeRegistry schemeRegistry = new SchemeRegistry();
            schemeRegistry.register(new Scheme("http", PlainSocketFactory.getSocketFactory(), 80));
            schemeRegistry.register(new Scheme("https", SSLSocketFactory.getSocketFactory(), 443));
            return new DefaultHttpClient(new ThreadSafeClientConnManager(httpParams, schemeRegistry), httpParams);
        } catch (Exception e10) {
            DefaultHttpClient defaultHttpClient = new DefaultHttpClient(httpParams);
            o.b.d("SEC_SDK-apdid", "send agent request, create https socket error.create default socket.", e10);
            return defaultHttpClient;
        }
    }

    public static void c(Context context, String str, String str2) {
        if (context == null) {
            return;
        }
        try {
            String strA = p.a.a(context, "vkeyid_settings", "agent_switch");
            if (strA != null && !strA.equals(CodeInputView.EMPTY_TEXT)) {
                f12966a = "https://" + strA + "/postToken.json";
                String packageName = context.getPackageName();
                a(str, packageName, str2);
                if (d.y(str) && d.y(str2)) {
                    return;
                }
                q.a.a().f15355b.execute(new RunnableC0108a(str, packageName, str2));
            }
        } catch (Exception e10) {
            o.b.e("SEC_SDK-apdid", e10);
        }
    }
}
