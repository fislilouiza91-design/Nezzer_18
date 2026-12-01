package mtopsdk.mtop.common;

import android.os.Handler;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import mtopsdk.mtop.domain.ApiTypeEnum;
import mtopsdk.mtop.domain.EnvModeEnum;
import mtopsdk.mtop.domain.MethodEnum;
import mtopsdk.mtop.domain.ProtocolEnum;
import tx1.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MtopNetworkProp implements Serializable {
    private static final long serialVersionUID = -3528337805304245196L;
    public String accessToken;
    public ApiTypeEnum apiType;
    public String authCode;
    public boolean backGround;

    @Deprecated
    public int bizId;
    public String bizIdStr;
    public String bizTopic;
    public String clientTraceId;
    public String customDailyDomain;
    public String customDomain;
    public String customOnlineDomain;
    public String customPreDomain;
    public boolean enableProgressListener;
    public boolean enableZstd;
    public ExecutorService executorService;
    public String falcoId;
    public String fullTraceId;
    public Handler handler;
    public boolean isInnerOpen;
    public boolean isLoginTimeout;
    public boolean isTimeoutEnable;
    public long loginTime;
    public String miniAppKey;
    public int netParam;
    public String openBiz;
    public String openBizData;
    public Map<String, String> openTraceContext;
    public String pTraceId;
    public int pageIndex;
    public String pageName;
    public String pageUrl;
    public String placeId;
    public boolean priorityFlag;
    public Map<String, String> queryParameterMap;
    public String reqAppKey;
    public String reqBizExt;
    public int reqSource;
    public String reqUserId;
    public Map<String, String> requestHeaders;
    public String requestSourceAppKey;
    public String routerId;
    public boolean streamMode;
    public String ttid;
    public ProtocolEnum protocol = ProtocolEnum.HTTPSECURE;
    public MethodEnum method = MethodEnum.GET;
    public boolean allowSwitchToPOST = false;
    public boolean autoRedirect = true;
    public int retryTimes = 1;
    public boolean timeCalibrated = false;
    public boolean useCache = false;
    public boolean forceRefreshCache = false;
    public boolean skipCacheCallback = false;
    public List<String> cacheKeyBlackList = null;
    public int wuaFlag = -1;
    public boolean wuaRetry = false;
    public String openAppKey = "DEFAULT_AUTH";
    public int connTimeout = 0;
    public int socketTimeout = 0;
    public int requestCallbackTimeout = 0;
    public int streamFirstStageReadTimeMills = 0;
    public int streamSubStageReadTimeMills = 0;
    public boolean allowRedirect = true;
    public EnvModeEnum envMode = EnvModeEnum.ONLINE;
    public String userInfo = "DEFAULT";
    public Object reqContext = null;
    public Map<String, String> priorityData = null;
    public boolean signDegraded = false;
    public boolean disableCookie = false;
    public boolean useThreadSwitchOpt = false;

    @Deprecated
    public MethodEnum getMethod() {
        return this.method;
    }

    @Deprecated
    public ProtocolEnum getProtocol() {
        c cVar = c.q;
        c.s.getClass();
        return !c.r.f ? ProtocolEnum.HTTP : this.protocol;
    }

    @Deprecated
    public Map<String, String> getRequestHeaders() {
        return this.requestHeaders;
    }

    public boolean isCustomCallbackThread() {
        return (this.handler == null && this.executorService == null) ? false : true;
    }

    @Deprecated
    public void setMethod(MethodEnum methodEnum) {
        if (methodEnum == null) {
            return;
        }
        this.method = methodEnum;
    }

    @Deprecated
    public void setProtocol(ProtocolEnum protocolEnum) {
        if (protocolEnum == null) {
            return;
        }
        this.protocol = protocolEnum;
    }

    @Deprecated
    public void setRequestHeaders(Map<String, String> map) {
        this.requestHeaders = map;
    }

    public String toString() {
        StringBuilder sbA = androidx.fragment.app.a.a(256, "MtopNetworkProp [ protocol=");
        sbA.append(this.protocol);
        sbA.append(", method=");
        sbA.append(this.method);
        sbA.append(", envMode=");
        sbA.append(this.envMode);
        sbA.append(", autoRedirect=");
        sbA.append(this.autoRedirect);
        sbA.append(", retryTimes=");
        sbA.append(this.retryTimes);
        sbA.append(", requestHeaders=");
        sbA.append(this.requestHeaders);
        sbA.append(", timeCalibrated=");
        sbA.append(this.timeCalibrated);
        sbA.append(", ttid=");
        sbA.append(this.ttid);
        sbA.append(", useCache=");
        sbA.append(this.useCache);
        sbA.append(", forceRefreshCache=");
        sbA.append(this.forceRefreshCache);
        sbA.append(", cacheKeyBlackList=");
        sbA.append(this.cacheKeyBlackList);
        if (this.apiType != null) {
            sbA.append(", apiType=");
            sbA.append(this.apiType.getApiType());
            sbA.append(", openAppKey=");
            sbA.append(this.openAppKey);
            sbA.append(", accessToken=");
            sbA.append(this.accessToken);
        }
        sbA.append(", queryParameterMap=");
        sbA.append(this.queryParameterMap);
        sbA.append(", connTimeout=");
        sbA.append(this.connTimeout);
        sbA.append(", socketTimeout=");
        sbA.append(this.socketTimeout);
        sbA.append(", bizId=");
        sbA.append(this.bizIdStr);
        sbA.append(", pTraceId=");
        sbA.append(this.pTraceId);
        sbA.append(", reqBizExt=");
        sbA.append(this.reqBizExt);
        sbA.append(", reqUserId=");
        sbA.append(this.reqUserId);
        sbA.append(", reqAppKey=");
        sbA.append(this.reqAppKey);
        sbA.append(", authCode=");
        sbA.append(this.authCode);
        sbA.append(", clientTraceId =");
        sbA.append(this.clientTraceId);
        sbA.append(", netParam=");
        sbA.append(this.netParam);
        sbA.append(", reqSource=");
        return com.alibaba.fastjson.serializer.b.c(this.reqSource, "]", sbA);
    }
}
