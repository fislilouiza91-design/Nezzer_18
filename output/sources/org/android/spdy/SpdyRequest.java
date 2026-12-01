package org.android.spdy;

import android.taobao.windvane.jsbridge.utils.WVUtils;
import com.aliexpress.module.global.payment.wallet.widget.MMYYInputEditText;
import com.taobao.ju.track.constants.Constants;
import java.net.URL;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class SpdyRequest {
    public static final String GET_METHOD = "GET";
    public static final String POST_METHOD = "POST";
    private static final String TAG = "tnetsdk.SpdyRequest";
    private int bodyRdTimeoutMs;
    private int connectionTimeoutMs;
    private String domain;
    private Map<String, String> extHead;
    private String host;
    private String method;
    private int port;
    private RequestPriority priority;
    private String proxyIp;
    private int proxyPort;
    private int requestFecDownSize;
    private int requestFecUpSize;
    private int requestRdTimeoutMs;
    private int requestRecvRateBps;
    private int requestTimeoutMs;
    private int retryTimes;
    private URL url;

    public SpdyRequest(URL url, String str, String str2, int i12, String str3, int i13, String str4, RequestPriority requestPriority, int i14, int i15, int i16) {
        this.domain = "";
        this.proxyIp = Constants.PARAM_OUTER_SPM_NONE;
        this.proxyPort = 0;
        this.extHead = new HashMap(5);
        this.priority = RequestPriority.DEFAULT_PRIORITY;
        this.requestTimeoutMs = 20000;
        this.requestRdTimeoutMs = 0;
        this.bodyRdTimeoutMs = 0;
        this.connectionTimeoutMs = 0;
        this.retryTimes = 0;
        this.requestRecvRateBps = 0;
        this.requestFecDownSize = 0;
        this.requestFecUpSize = 0;
        this.url = url;
        if (str != null) {
            this.domain = str;
        }
        this.host = str2;
        this.port = i12;
        if (str3 != null && i13 != 0) {
            this.proxyIp = str3;
            this.proxyPort = i13;
        }
        this.method = str4;
        if (requestPriority != null) {
            this.priority = requestPriority;
        }
        this.requestTimeoutMs = i14;
        this.connectionTimeoutMs = i15;
        this.retryTimes = i16;
    }

    private String getPath() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.url.getPath());
        if (this.url.getQuery() != null) {
            sb2.append(WVUtils.URL_DATA_CHAR);
            sb2.append(this.url.getQuery());
        }
        if (this.url.getRef() != null) {
            sb2.append("#");
            sb2.append(this.url.getRef());
        }
        if (sb2.length() == 0) {
            sb2.append('/');
        }
        return sb2.toString();
    }

    public void addHeader(String str, String str2) {
        this.extHead.put(str, str2);
    }

    public void addHeaders(Map<String, String> map) {
        this.extHead.putAll(map);
    }

    public String getAuthority() {
        return this.host + com.taobao.analysis.v3.Constants.Symbol.COLON + Integer.toString(this.port) + MMYYInputEditText.Separator + this.proxyIp + com.taobao.analysis.v3.Constants.Symbol.COLON + this.proxyPort;
    }

    public int getBodyRdTimeoutMs() {
        return this.bodyRdTimeoutMs;
    }

    public int getConnectionTimeoutMs() {
        return this.connectionTimeoutMs;
    }

    public String getDomain() {
        return this.domain;
    }

    public Map<String, String> getHeaders() {
        HashMap map = new HashMap(5);
        map.put(":path", getPath());
        map.put(":method", this.method);
        map.put(":version", "HTTP/1.1");
        map.put(":host", this.url.getAuthority());
        map.put(":scheme", this.url.getProtocol());
        Map<String, String> map2 = this.extHead;
        if (map2 != null && map2.size() > 0) {
            map.putAll(this.extHead);
        }
        return map;
    }

    public String getHost() {
        return this.host;
    }

    public String getMethod() {
        return this.method;
    }

    public int getPort() {
        int i12 = this.port;
        if (i12 < 0) {
            return 80;
        }
        return i12;
    }

    public int getPriority() {
        return this.priority.getPriorityInt();
    }

    public String getProxyIp() {
        return this.proxyIp;
    }

    public int getProxyPort() {
        return this.proxyPort;
    }

    public int getRequestFecSize() {
        return this.requestFecDownSize;
    }

    public int getRequestFecUpSize() {
        return this.requestFecUpSize;
    }

    public int getRequestRdTimeoutMs() {
        return this.requestRdTimeoutMs;
    }

    public int getRequestRecvRateBps() {
        return this.requestRecvRateBps;
    }

    public int getRequestTimeoutMs() {
        return this.requestTimeoutMs;
    }

    public int getRetryTimes() {
        return this.retryTimes;
    }

    public URL getUrl() {
        return this.url;
    }

    public String getUrlPath() {
        return this.url.getProtocol() + "://" + this.url.getAuthority() + getPath();
    }

    public void optimizeRequestTimeout() {
        int i12;
        long j12;
        int i13;
        try {
            if (iz1.e.f56746l && iz1.e.S) {
                URL url = this.url;
                ConcurrentHashMap<String, List<String>> concurrentHashMap = iz1.e.f56753s;
                boolean z12 = false;
                if (url != null && concurrentHashMap != null) {
                    try {
                        List<String> list = concurrentHashMap.get(url.getHost());
                        if (list != null) {
                            Iterator<String> it = list.iterator();
                            while (it.hasNext()) {
                                if (url.getPath().startsWith(it.next())) {
                                    z12 = true;
                                    break;
                                }
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
                if (z12) {
                    return;
                }
                if (iz1.e.d(this.url, "fast")) {
                    i12 = (int) iz1.e.f56750p;
                    j12 = iz1.e.f56751q;
                } else {
                    if (!iz1.e.d(this.url, "normal")) {
                        return;
                    }
                    i12 = (int) iz1.e.f56747m;
                    j12 = iz1.e.f56748n;
                }
                int i14 = (int) j12;
                if (i12 > 0 && ((i13 = this.requestRdTimeoutMs) <= 0 || i13 > i12)) {
                    this.requestRdTimeoutMs = i12;
                }
                if (iz1.e.T) {
                    this.bodyRdTimeoutMs = i14;
                }
            }
        } catch (Throwable unused2) {
        }
    }

    public void setDomain(String str) {
        this.domain = str;
    }

    public void setRequestFecSize(int i12) {
        if (i12 > 0) {
            this.requestFecDownSize = i12;
        }
    }

    public void setRequestFecUpSize(int i12) {
        if (i12 > 0) {
            this.requestFecUpSize = i12;
        }
    }

    public void setRequestPriority(RequestPriority requestPriority) {
        if (requestPriority != null) {
            this.priority = requestPriority;
        }
    }

    public void setRequestRdTimeoutMs(int i12) {
        if (i12 >= 0) {
            this.requestRdTimeoutMs = i12;
        }
    }

    public void setRequestRecvRateBps(int i12) {
        if (i12 > 0) {
            this.requestRecvRateBps = i12;
        }
    }

    public void setRequestTimeoutMs(int i12) {
        if (i12 >= 0) {
            this.requestTimeoutMs = i12;
        }
    }

    public SpdyRequest(URL url, String str, int i12, String str2, int i13, String str3, RequestPriority requestPriority, int i14, int i15, int i16) {
        this(url, null, str, i12, str2, i13, str3, requestPriority, i14, i15, i16);
    }

    public SpdyRequest(URL url, String str, String str2, int i12, String str3, RequestPriority requestPriority) {
        this(url, str, str2, i12, null, 0, str3, requestPriority, 0, 0, 0);
    }

    public SpdyRequest(URL url, String str, int i12, String str2, RequestPriority requestPriority) {
        this(url, str, i12, null, 0, str2, requestPriority, 0, 0, 0);
    }

    public SpdyRequest(URL url, String str, String str2, RequestPriority requestPriority, int i12, int i13) {
        this.domain = "";
        this.proxyIp = Constants.PARAM_OUTER_SPM_NONE;
        this.proxyPort = 0;
        this.extHead = new HashMap(5);
        this.priority = RequestPriority.DEFAULT_PRIORITY;
        this.requestTimeoutMs = 20000;
        this.requestRdTimeoutMs = 0;
        this.bodyRdTimeoutMs = 0;
        this.connectionTimeoutMs = 0;
        this.retryTimes = 0;
        this.requestRecvRateBps = 0;
        this.requestFecDownSize = 0;
        this.requestFecUpSize = 0;
        this.url = url;
        if (str != null) {
            this.domain = str;
        }
        this.host = url.getHost();
        int port = url.getPort();
        this.port = port;
        if (port < 0) {
            this.port = url.getDefaultPort();
        }
        this.method = str2;
        if (requestPriority != null) {
            this.priority = requestPriority;
        }
        this.requestTimeoutMs = i12;
        this.connectionTimeoutMs = i13;
    }

    public SpdyRequest(URL url, String str, RequestPriority requestPriority, int i12, int i13) {
        this(url, (String) null, str, requestPriority, i12, i13);
    }

    public SpdyRequest(URL url, String str, String str2, RequestPriority requestPriority) {
        this(url, str, str2, requestPriority, 0, 0);
    }

    public SpdyRequest(URL url, String str, RequestPriority requestPriority) {
        this(url, str, requestPriority, 0, 0);
    }

    public SpdyRequest(URL url, String str, String str2) {
        this(url, str, str2, (RequestPriority) null, 0, 0);
    }

    public SpdyRequest(URL url, String str) {
        this(url, str, (RequestPriority) null, 0, 0);
    }
}
