package anet.channel.statist;

import android.text.TextUtils;
import androidx.fragment.app.a;
import anet.channel.entity.ConnType;
import anet.channel.g;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.n;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import g3.b;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
import u3.d;
import u3.j;
import u3.s;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Monitor(module = "networkPrefer", monitorPoint = "network")
public class RequestStatistic extends StatObject {

    @Dimension
    public String abTestBucket;

    @Dimension
    public String abTestExperimentId;

    @Dimension
    public volatile String bizId;

    @Dimension
    public String bizReqId;

    @Dimension
    public int bodyDeflatedRefer;

    @Dimension
    public int bodyDeflatedRet;

    @Dimension
    public int bodyDeflatedType;

    @Dimension
    public volatile String bssid;

    @Dimension
    public volatile String cdnType;

    @Dimension
    public String cid;

    @Dimension
    public String clientIp;
    public long connTimeoutInterval;

    @Dimension
    public int deviceLevel;

    @Dimension
    public String eagleEyeId;

    @Dimension
    public volatile String f_refer;

    @Dimension
    public String falcoId;

    @Dimension
    public int firstErrorCode;

    @Dimension
    public String firstProtocol;

    @Dimension
    public String harmonyVersion;

    @Dimension
    public volatile String host;
    public String httpMethod;

    @Dimension
    public volatile String ip;

    @Dimension
    public volatile String ipSortType;

    @Dimension
    public int ipStackType;

    @Dimension
    public boolean is0RttOptimize;

    @Dimension
    public volatile String isBg;

    @Dimension
    public volatile String isBgAndHasEnterBg;

    @Dimension
    public boolean isComplex;

    @Dimension
    public boolean isComplexEnable;

    @Dimension
    public boolean isFastDegrade;

    @Dimension
    public int isHarmonyOS;

    @Dimension
    public boolean isHitCache;

    @Dimension
    public boolean isHttpDetectEnable;

    @Dimension
    public boolean isIpv4Degrade;

    @Dimension
    public long isKL;

    @Dimension
    public boolean isMPQuic;

    @Dimension
    public int isPrimarySession;

    @Dimension
    public volatile boolean isProxy;
    public boolean isReqMain;
    public boolean isReqSync;

    @Dimension
    public volatile boolean isSSL;

    @Dimension
    public boolean isStandby;

    @Dimension
    public boolean isStrategyUpgrade;

    @Dimension
    public boolean isTunnel;
    public String lastInterceptor;
    public String locationUrl;

    @Dimension
    public volatile int longLinkRetryTimes;

    @Dimension
    public volatile int maxLongLinkRetryTime;

    @Dimension
    public volatile int maxRetryTime;

    @Dimension
    public String mnc;

    @Measure
    public double mpquicRecvWeight;

    @Measure
    public double mpquicSendWeight;

    @Dimension
    public int multiNetworkStatus;
    public volatile long netReqStart;

    @Dimension
    public volatile String netType;
    public String pTraceId;

    @Dimension
    public String pageReferer;

    @Dimension
    public String phaseTime;

    @Dimension
    public volatile int port;

    @Dimension
    public String process;

    @Dimension
    public volatile String protocolType;

    @Dimension
    public volatile String proxyType;

    @Deprecated
    public volatile String quicConnectionID;

    @Dimension
    public long raceABBucket;
    public volatile long reqServiceTransmissionEnd;

    @Dimension
    public int requestType;

    @Dimension
    public volatile int ret;

    @Dimension
    public volatile boolean retryOnlyLongLink;

    @Dimension
    public volatile int retryTimes;

    @Dimension
    public int roaming;
    public volatile long rspCbDispatch;
    public volatile long rspCbEnd;
    public volatile long rspCbStart;

    @Dimension
    public String sessionCloseReason;

    @Dimension
    public volatile String sessionNotReuseReason;

    @Dimension
    public long sinceBgTime;

    @Dimension
    public long sinceInitTime;

    @Dimension
    public long sinceLastLaunchTime;

    @Measure
    public long sinceNetInitTime;
    public long socketTimeoutInterval;
    public b span;

    @Dimension
    public String speedBucket;

    @Dimension
    public volatile String threadPoolType;

    @Deprecated
    public String traceId;

    @Dimension
    public String tunnelInfo;

    @Dimension
    public String unit;

    @Dimension(name = "URL")
    public volatile String url;

    @Dimension
    public int useOkHttp;
    public String userInfo;

    @Dimension
    public String xqcConnEnv;

    @Dimension
    public volatile int ipRefer = 0;

    @Dimension
    public volatile int ipType = 1;

    @Dimension
    public volatile boolean isDNS = false;

    @Dimension(name = "errorCode")
    public volatile int statusCode = 0;

    @Dimension(name = AHESnapshotModel.KEY_ERROR_MSG)
    public volatile String msg = CodeInputView.EMPTY_TEXT;

    @Dimension
    public volatile String contentEncoding = null;

    @Dimension
    public long streamId = -1;

    @Dimension
    public volatile String contentType = null;

    @Dimension
    public volatile int degraded = 0;

    @Dimension
    public volatile StringBuilder errorTrace = null;

    @Dimension
    public double lng = 90000.0d;

    @Dimension
    public double lat = 90000.0d;

    @Dimension
    public float accuracy = -1.0f;

    @Dimension
    public JSONObject extra = null;

    @Dimension
    public int startType = 0;

    @Dimension
    public int isFromExternal = 0;

    @Dimension
    public int useMultiPath = 0;

    @Dimension
    public int allowMultiPath = 0;

    @Dimension
    public int multiPathOpened = 0;

    @Dimension
    public int mpquicOpened = 0;

    @Dimension
    public int allowStandbyReq = 0;

    @Dimension
    public int mpquicStatus = 0;

    @Dimension
    public int bodyTimeout = 0;

    @Dimension
    public int h2CdnImplType = 0;

    @Dimension
    @AmdcMissType
    public int amdcMissType = -1;

    @Dimension
    public int policyRace = 0;

    @Dimension
    public int policyRaceTag = 0;

    @Measure
    public double policyScore = -1.0d;

    @Dimension
    public int isRatingAPI = 0;

    @Dimension
    public int isSecondSessionMajor = 0;

    @Measure
    public int sessionSwitchCount = 0;

    @Measure
    public volatile long reqHeadInflateSize = 0;

    @Measure
    public volatile long reqBodyInflateSize = 0;

    @Measure
    public volatile long reqHeadDeflateSize = 0;

    @Measure
    public volatile long reqBodyDeflateSize = 0;

    @Measure
    public volatile long rspHeadDeflateSize = 0;

    @Measure
    public volatile long rspBodyDeflateSize = 0;

    @Measure
    public volatile long rspHeadInflateSize = 0;

    @Measure
    public volatile long rspBodyInflateSize = 0;

    @Measure
    public volatile long retryCostTime = 0;

    @Measure
    public volatile long connWaitTime = 0;

    @Measure
    public volatile long sendBeforeTime = 0;

    @Measure
    public volatile long processTime = 0;

    @Measure
    public volatile long sendDataTime = 0;

    @Measure
    public volatile long firstDataTime = 0;

    @Measure
    public volatile long recDataTime = 0;

    @Measure
    public volatile long serverRT = 0;

    @Measure
    public volatile long cacheTime = 0;

    @Measure
    public volatile long lastProcessTime = 0;

    @Measure
    public volatile long callbackTime = 0;

    @Measure(max = 60000.0d)
    public volatile long oneWayTime = 0;

    @Measure
    public volatile long sendDataSize = 0;

    @Measure
    public volatile long recDataSize = 0;

    @Deprecated
    public volatile long waitingTime = 0;

    @Measure
    public volatile long serializeTransferTime = 0;

    @Measure
    public volatile long lastRecvDataTime = 0;

    @Measure
    public volatile long okhttpDNSTime = 0;

    @Measure
    public volatile long okhttpTcpTime = 0;

    @Measure
    public volatile long okhttpSlsTime = 0;

    @Measure
    public volatile long okhttpConnRetryTime = 0;

    @Measure
    public volatile long okhttpConnFailCnt = 0;

    @Measure
    public volatile long okhttpRequestHeaderTime = 0;

    @Measure
    public volatile long okhttpRequestBodyTime = 0;

    @Measure
    public volatile long okhttpFirstByteTime = 0;

    @Measure
    public volatile long okhttpAllByteTime = 0;

    @Measure
    public volatile long lossCount = 0;
    public final AtomicBoolean isDone = new AtomicBoolean(false);
    public volatile boolean spdyRequestSend = false;

    @Dimension
    public volatile int isSessionReused = 0;

    @Dimension
    public volatile int isSpdySessionReused = 0;
    public volatile long start = 0;
    public volatile long reqTaskStart = 0;
    public volatile long reqStart = 0;
    public volatile long sendStart = 0;
    public volatile long sendEnd = 0;
    public volatile long rspStart = 0;
    public volatile long rspEnd = 0;
    public volatile long contentLength = 0;
    public volatile int tnetErrorCode = 0;

    @Dimension
    public volatile int netErrorCode = 0;

    @Dimension
    public volatile String lowLatencyType = CodeInputView.EMPTY_TEXT;

    @Measure
    public volatile long lowLatencyTime = 0;

    @Dimension
    public volatile int isStrategyInvalid = -1;

    @Dimension
    public int threadCount = -1;

    @Dimension
    public boolean isFirst = false;

    @Dimension
    public int isPowerSave = 0;

    @Dimension
    public int congControlKind = 0;

    @Dimension
    public long tnetGabBucketId = 0;
    public boolean okhttpUseHostIp = false;

    @Dimension
    public volatile int isVpn = anet.channel.status.b.f3981j ? 1 : 0;

    public RequestStatistic(String str, String str2) {
        this.proxyType = CodeInputView.EMPTY_TEXT;
        this.netType = CodeInputView.EMPTY_TEXT;
        this.bssid = null;
        this.isBg = CodeInputView.EMPTY_TEXT;
        this.isBgAndHasEnterBg = CodeInputView.EMPTY_TEXT;
        this.roaming = 0;
        this.mnc = SplashScreen.track.spmD;
        this.sinceBgTime = 0L;
        this.multiNetworkStatus = 0;
        this.isHarmonyOS = 0;
        this.host = str;
        this.proxyType = NetworkStatusHelper.b();
        this.isProxy = !this.proxyType.isEmpty();
        this.netType = anet.channel.status.b.f3975d;
        this.bssid = anet.channel.status.b.f3978g;
        this.isBg = g.m() ? "bg" : "fg";
        this.isBgAndHasEnterBg = g.n() ? "bg" : "fg";
        if ("bg".equals(this.isBg) && d.f16347b > 0) {
            this.sinceBgTime = System.currentTimeMillis() - d.f16347b;
        }
        this.roaming = anet.channel.status.b.f3983l ? 1 : 0;
        this.mnc = anet.channel.status.b.f3980i;
        this.bizId = str2;
        this.ipStackType = j.f();
        this.isHttpDetectEnable = anet.channel.b.t0();
        this.multiNetworkStatus = (anet.channel.status.b.f3974c == NetworkStatusHelper.NetworkStatus.WIFI ? anet.channel.status.b.f3992u : null) != null ? 1 : 0;
        if (s.g()) {
            this.isHarmonyOS = 1;
            this.harmonyVersion = s.b();
        }
        this.isComplexEnable = anet.channel.b.T();
        this.isStrategyUpgrade = anet.channel.b.k1();
        this.clientIp = n.a().m();
    }

    public void appendErrorTrace(String str) {
        if (this.errorTrace == null) {
            this.errorTrace = new StringBuilder();
        }
        if (this.errorTrace.length() != 0) {
            this.errorTrace.append(";");
        }
        StringBuilder sb2 = this.errorTrace;
        sb2.append(str);
        sb2.append("=");
        sb2.append(System.currentTimeMillis() - this.reqStart);
    }

    @Override // anet.channel.statist.StatObject
    public boolean beforeCommit() {
        return this.statusCode != -200;
    }

    public int getErrorOccuredTimes(String str) {
        int length = 0;
        if (this.errorTrace == null || str == null) {
            return 0;
        }
        int i10 = 0;
        while (true) {
            int iIndexOf = this.errorTrace.indexOf(str, length);
            if (iIndexOf == -1) {
                return i10;
            }
            i10++;
            length = iIndexOf + str.length();
        }
    }

    public int getTnetErrorFromErrorTrace() {
        if (this.errorTrace == null) {
            return 0;
        }
        try {
            String[] strArrSplit = new String(this.errorTrace).split("\\|");
            String str = strArrSplit[strArrSplit.length - 1];
            int iIndexOf = str.indexOf(61);
            if (iIndexOf > 0) {
                return Integer.parseInt(str.substring(0, iIndexOf));
            }
        } catch (Throwable unused) {
        }
        return 0;
    }

    public void putExtra(String str, Object obj) {
        try {
            if (this.extra == null) {
                this.extra = new JSONObject();
            }
            this.extra.put(str, obj);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    public void recordRedirect(int i10, String str) {
        this.url = str;
        appendErrorTrace(String.valueOf(i10));
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.retryCostTime = (jCurrentTimeMillis - this.start) + this.retryCostTime;
        this.start = jCurrentTimeMillis;
    }

    public void setConnType(ConnType connType) {
        this.isSSL = connType.d();
        this.protocolType = connType.f3832c;
    }

    public void setIPAndPort(String str, int i10) {
        this.ip = str;
        this.port = i10;
        if (str != null) {
            this.isDNS = true;
        }
        if (this.retryTimes != 0 || str == null) {
            return;
        }
        putExtra("firstIp", str);
    }

    public void setIpInfo(int i10, int i11) {
        this.ipRefer = i10;
        this.ipType = i11;
    }

    public String toString() {
        StringBuilder sbA = a.a(256, "[RequestStatistic]ret=");
        sbA.append(this.ret);
        sbA.append(",statusCode=");
        sbA.append(this.statusCode);
        sbA.append(",msg=");
        sbA.append(this.msg);
        sbA.append(",bizId=");
        sbA.append(this.bizId);
        sbA.append(",bizReqId=");
        sbA.append(this.bizReqId);
        sbA.append(",host=");
        sbA.append(this.host);
        sbA.append(",ipRefer=");
        sbA.append(this.ipRefer);
        sbA.append(",f_refer=");
        sbA.append(this.f_refer);
        sbA.append(",ip=");
        sbA.append(this.ip);
        sbA.append(",ipSortType=");
        sbA.append(this.ipSortType);
        sbA.append(",cdnType=");
        sbA.append(this.cdnType);
        sbA.append(",port=");
        sbA.append(this.port);
        sbA.append(",protocolType=");
        sbA.append(this.protocolType);
        sbA.append(",retryTime=");
        sbA.append(this.retryTimes);
        sbA.append(",longLinkRetryTimes=");
        sbA.append(this.longLinkRetryTimes);
        sbA.append(",retryCostTime=");
        sbA.append(this.retryCostTime);
        sbA.append(",errorTrace=");
        sbA.append((CharSequence) this.errorTrace);
        sbA.append(",processTime=");
        sbA.append(this.processTime);
        sbA.append(",connWaitTime=");
        sbA.append(this.connWaitTime);
        sbA.append(",sinceInitTime=");
        sbA.append(this.sinceInitTime);
        sbA.append(",sendDataTime=");
        sbA.append(this.sendDataTime);
        sbA.append(",firstDataTime=");
        sbA.append(this.firstDataTime);
        sbA.append(",recDataTime=");
        sbA.append(this.recDataTime);
        sbA.append(",lastProcessTime=");
        sbA.append(this.lastProcessTime);
        sbA.append(",lastRecvDataTime=");
        sbA.append(this.lastRecvDataTime);
        sbA.append(",oneWayTime=");
        sbA.append(this.oneWayTime);
        sbA.append(",callbackTime=");
        sbA.append(this.callbackTime);
        sbA.append(",serverRT=");
        sbA.append(this.serverRT);
        sbA.append(",sendSize=");
        sbA.append(this.sendDataSize);
        sbA.append(",recDataSize=");
        sbA.append(this.recDataSize);
        sbA.append(",originalDataSize=");
        sbA.append(this.rspBodyDeflateSize);
        sbA.append(",bodyDeflatedRefer=");
        sbA.append(this.bodyDeflatedRefer);
        sbA.append(",bodyDeflatedType=");
        sbA.append(this.bodyDeflatedType);
        sbA.append(",bodyDeflatedRet=");
        sbA.append(this.bodyDeflatedRet);
        if (this.extra != null) {
            sbA.append(",extra=");
            sbA.append(this.extra.toString());
        }
        if (this.retryTimes > 0) {
            sbA.append(",firstProtocol=");
            sbA.append(this.firstProtocol);
            sbA.append(",firstErrorCode=");
            sbA.append(this.firstErrorCode);
        }
        if (this.statusCode == -304) {
            sbA.append(",tnetErrorCode=");
            sbA.append(this.tnetErrorCode);
        }
        sbA.append(",lastInterceptor=");
        sbA.append(this.lastInterceptor);
        sbA.append(",isReqSync=");
        sbA.append(this.isReqSync);
        sbA.append(",isReqMain=");
        sbA.append(this.isReqMain);
        sbA.append(",process=");
        sbA.append(this.process);
        if (!TextUtils.isEmpty(this.speedBucket)) {
            sbA.append(", speedBucket=");
            sbA.append(this.speedBucket);
        }
        sbA.append(",cid=");
        sbA.append(this.cid);
        sbA.append(",xqcConnEnv=");
        sbA.append(this.xqcConnEnv);
        sbA.append(",ipStackType=");
        sbA.append(this.ipStackType);
        sbA.append(",multiPathOpened=");
        sbA.append(this.multiPathOpened);
        sbA.append(",useMultiPath=");
        sbA.append(this.useMultiPath);
        sbA.append(",isHttpDetectEnable=");
        sbA.append(this.isHttpDetectEnable);
        sbA.append(",isHarmonyOS=");
        sbA.append(this.isHarmonyOS);
        sbA.append(",multiNetworkStatus=");
        sbA.append(this.multiNetworkStatus);
        sbA.append(",isComplex=");
        sbA.append(this.isComplex);
        sbA.append(",isComplexEnable=");
        sbA.append(this.isComplexEnable);
        sbA.append(",isFastDegrade=");
        sbA.append(this.isFastDegrade);
        sbA.append(",is0RttOptimize=");
        sbA.append(this.is0RttOptimize);
        sbA.append(",isIpv4Degrade=");
        sbA.append(this.isIpv4Degrade);
        sbA.append(",isStrategyUpgrade=");
        sbA.append(this.isStrategyUpgrade);
        if ("http3".equalsIgnoreCase(this.protocolType) || "http3plain".equalsIgnoreCase(this.protocolType) || "http3_1rtt".equals(this.protocolType)) {
            sbA.append(",isTunnel=");
            sbA.append(this.isTunnel);
            sbA.append(",isMPQuic=");
            sbA.append(this.isMPQuic);
            if (this.isTunnel) {
                sbA.append(",tunnelInfo=");
                sbA.append(this.tunnelInfo);
            }
            if (this.isMPQuic) {
                sbA.append(",mpquicStatus=");
                sbA.append(this.mpquicStatus);
            }
        }
        sbA.append(",bodyTimeout=");
        sbA.append(this.bodyTimeout);
        sbA.append(",useOkhttp=");
        sbA.append(this.useOkHttp);
        sbA.append(",h2CdnImplType=");
        sbA.append(this.h2CdnImplType);
        sbA.append(",amdcMissType=");
        sbA.append(this.amdcMissType);
        sbA.append(",isSessionReused=");
        sbA.append(this.isSessionReused);
        sbA.append(",sessionNotReuseReason=");
        sbA.append(this.sessionNotReuseReason);
        sbA.append(",isSpdySessionReused=");
        sbA.append(this.isSpdySessionReused);
        sbA.append(",url=");
        sbA.append(this.url);
        return sbA.toString();
    }
}
