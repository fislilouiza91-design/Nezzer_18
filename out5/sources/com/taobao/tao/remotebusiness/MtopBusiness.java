package com.taobao.tao.remotebusiness;

import android.content.Context;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.braintreepayments.api.c3;
import com.taobao.tao.remotebusiness.listener.MtopListenerProxyFactory;
import com.taobao.tao.stream.IMtopStreamListener;
import com.taobao.tao.stream.MtopStreamResponse;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.common.ApiID;
import mtopsdk.mtop.common.MtopNetworkProp;
import mtopsdk.mtop.common.b;
import mtopsdk.mtop.domain.ApiTypeEnum;
import mtopsdk.mtop.domain.BaseOutDo;
import mtopsdk.mtop.domain.JsonTypeEnum;
import mtopsdk.mtop.domain.MethodEnum;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.domain.ProtocolEnum;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.mtop.intf.MtopBuilder;
import mtopsdk.mtop.util.f;
import sx1.a;
import zx1.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MtopBusiness extends MtopBuilder {
    public static final int MAX_RETRY_TIMES = 3;
    private static final String TAG = "mtopsdk.MtopBusiness";
    private static AtomicInteger seqGen = new AtomicInteger(0);
    private boolean allowParseJson;
    private ApiID apiID;
    public String authParam;
    public Class<?> clazz;
    public boolean isCached;
    private boolean isCancelled;
    private boolean isErrorNotifyAfterCache;
    public b listener;
    private MtopResponse mtopResponse;
    private boolean needAuth;
    public long onBgFinishTime;
    public long onStreamFirstResReadyTime;
    public long reqStartTime;

    @Deprecated
    public Object requestContext;
    protected int requestType;
    protected int retryTime;
    public long sendStartTime;
    private final String seqNo;
    public boolean showAuthUI;
    private boolean showLoginUI;
    private boolean syncRequestFlag;

    public MtopBusiness(@NonNull Mtop mtop, a aVar, String str) {
        super(mtop, aVar, str);
        this.isCancelled = false;
        this.retryTime = 0;
        this.requestType = 0;
        this.requestContext = null;
        this.showLoginUI = true;
        this.isErrorNotifyAfterCache = false;
        this.authParam = null;
        this.showAuthUI = true;
        this.needAuth = false;
        this.isCached = false;
        this.reqStartTime = 0L;
        this.onBgFinishTime = 0L;
        this.sendStartTime = 0L;
        this.onStreamFirstResReadyTime = 0L;
        this.mtopResponse = null;
        this.syncRequestFlag = false;
        this.allowParseJson = true;
        this.seqNo = genSeqNo();
    }

    public static MtopBusiness build(Mtop mtop, a aVar, String str) {
        return new MtopBusiness(mtop, aVar, str);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0087 A[Catch: all -> 0x0085, TryCatch #0 {all -> 0x0085, blocks: (B:22:0x0075, B:24:0x0079, B:28:0x0090, B:27:0x0087), top: B:39:0x0075 }] */
    private void doErrorCallback(MtopResponse mtopResponse, IRemoteListener iRemoteListener) {
        boolean z = true;
        if (mtopResponse == null) {
            if (TBSdkLog.h(TBSdkLog.LogEnable.ErrorEnable)) {
                TBSdkLog.g(TAG, this.seqNo, "mtopResponse is null." + this.request);
            }
        } else if (mtopResponse.isSessionInvalid()) {
            if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.g(TAG, this.seqNo, "session invalid error." + this.request);
            }
        } else if (!mtopResponse.isMtopServerError() && !mtopResponse.isMtopSdkError()) {
            z = false;
        } else if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.g(TAG, this.seqNo, "mtopServerError or mtopSdkError." + this.request);
        }
        if (z) {
            try {
                if (iRemoteListener instanceof IRemoteBaseListener) {
                    ((IRemoteBaseListener) iRemoteListener).onSystemError(this.requestType, mtopResponse, getReqContext());
                } else {
                    iRemoteListener.onError(this.requestType, mtopResponse, getReqContext());
                }
                c.a aVar = c.a;
            } catch (Throwable th) {
                TBSdkLog.e(TAG, this.seqNo, "listener onError callback error", th);
            }
        } else {
            iRemoteListener.onError(this.requestType, mtopResponse, getReqContext());
            c.a aVar2 = c.a;
        }
        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.g(TAG, this.seqNo, "listener onError callback, ".concat(z ? "sys error" : "biz error"));
        }
    }

    private String genSeqNo() {
        StringBuilder sbA = androidx.fragment.app.a.a(16, "MB");
        sbA.append(seqGen.incrementAndGet());
        sbA.append('.');
        sbA.append(this.stat.e1);
        return sbA.toString();
    }

    private String getRequestLogInfo(String str, MtopBusiness mtopBusiness) {
        StringBuilder sb = new StringBuilder(32);
        sb.append(str);
        sb.append(" [");
        if (mtopBusiness != null) {
            sb.append("apiName=");
            sb.append(mtopBusiness.request.getApiName());
            sb.append(";version=");
            sb.append(mtopBusiness.request.getVersion());
            sb.append(";requestType=");
            sb.append(mtopBusiness.getRequestType());
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public /* bridge */ /* synthetic */ MtopBuilder addCacheKeyParamBlackList(List list) {
        return addCacheKeyParamBlackList((List<String>) list);
    }

    public MtopBusiness allowParseJson(boolean z) {
        this.allowParseJson = z;
        return this;
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    @Deprecated
    public ApiID asyncRequest() {
        startRequest();
        return this.apiID;
    }

    public void cancelRequest() {
        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.g(TAG, this.seqNo, getRequestLogInfo("cancelRequest.", this));
        }
        this.isCancelled = true;
        ApiID apiID = this.apiID;
        if (apiID != null) {
            try {
                apiID.cancelApiCall();
            } catch (Throwable th) {
                TBSdkLog.j(TAG, this.seqNo, getRequestLogInfo("cancelRequest failed.", this), th);
            }
        }
    }

    public MtopBusiness disableCookie(boolean z) {
        this.mtopProp.disableCookie = z;
        return this;
    }

    public void doFinish(MtopResponse mtopResponse, BaseOutDo baseOutDo) {
        if (this.syncRequestFlag) {
            this.mtopResponse = mtopResponse;
            synchronized (this.listener) {
                try {
                    this.listener.notify();
                } catch (Exception e) {
                    String str = this.seqNo;
                    StringBuilder sb = new StringBuilder("[doFinish]syncRequest do notify Exception. apiKey=");
                    sb.append(mtopResponse != null ? mtopResponse.getFullKey() : "");
                    TBSdkLog.e(TAG, str, sb.toString(), e);
                }
            }
        }
        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
            StringBuilder sbA = androidx.fragment.app.a.a(32, "doFinish request=");
            sbA.append(this.request);
            if (mtopResponse != null) {
                sbA.append(", retCode=");
                sbA.append(mtopResponse.getRetCode());
            }
            TBSdkLog.g(TAG, this.seqNo, sbA.toString());
        }
        if (this.isCancelled) {
            TBSdkLog.i(TAG, this.seqNo, "request is cancelled,don't callback listener.");
            return;
        }
        b bVar = this.listener;
        if (!(bVar instanceof IRemoteListener)) {
            String str2 = this.seqNo;
            StringBuilder sb2 = new StringBuilder("listener did't implement IRemoteBaseListener.apiKey=");
            sb2.append(mtopResponse != null ? mtopResponse.getFullKey() : "");
            TBSdkLog.d(TAG, str2, sb2.toString());
            return;
        }
        IRemoteListener iRemoteListener = (IRemoteListener) bVar;
        if (mtopResponse == null || !mtopResponse.isApiSuccess()) {
            if (!this.isCached || this.isErrorNotifyAfterCache) {
                doErrorCallback(mtopResponse, iRemoteListener);
                return;
            } else {
                TBSdkLog.g(TAG, this.seqNo, "listener onCached callback,doNothing in doFinish()");
                return;
            }
        }
        this.stat.getClass();
        long jE = f.e();
        f fVar = this.stat;
        fVar.N1 = jE - fVar.L;
        fVar.O1 = jE - fVar.E;
        fVar.L1 = this.mtopContext.d.isCustomCallbackThread();
        try {
            iRemoteListener.onSuccess(this.requestType, mtopResponse, baseOutDo, getReqContext());
            c.a aVar = c.a;
        } catch (Throwable th) {
            TBSdkLog.e(TAG, this.seqNo, "listener onSuccess callback error", th);
        }
        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.g(TAG, this.seqNo, "listener onSuccess callback.");
        }
    }

    public void doStreamFinish(MtopResponse mtopResponse, BaseOutDo baseOutDo) {
        ApiID apiID;
        ApiID apiID2;
        ApiID apiID3;
        ApiID apiID4;
        if (this.isCancelled) {
            TBSdkLog.i(TAG, this.seqNo, "request is cancelled,don't callback listener.");
            return;
        }
        if (!(this.listener instanceof IMtopStreamListener)) {
            String str = this.seqNo;
            StringBuilder sb = new StringBuilder("listener did't implement IMtopStreamListener.apiKey=");
            sb.append(mtopResponse != null ? mtopResponse.getFullKey() : "");
            TBSdkLog.d(TAG, str, sb.toString());
            return;
        }
        TBSdkLog.b(TAG, this.mtopContext.h, "[doStreamFinish] callback");
        IMtopStreamListener iMtopStreamListener = (IMtopStreamListener) this.listener;
        if (mtopResponse != null) {
            try {
                try {
                    mtopResponse.setAllowParseJson(this.allowParseJson);
                } catch (Throwable th) {
                    try {
                        TBSdkLog.e(TAG, this.seqNo, "doStreamFinish listener callback error", th);
                        MtopResponse mtopResponse2 = this.mtopResponse;
                        if (mtopResponse2 == null || mtopResponse2.getResponseCode() != -9 || (apiID2 = this.mtopContext.f) == null || apiID2.getCall() == null) {
                            return;
                        }
                        ((by1.b) this.mtopContext.f.getCall()).c();
                        return;
                    } catch (Throwable th2) {
                        try {
                            MtopResponse mtopResponse3 = this.mtopResponse;
                            if (mtopResponse3 != null && mtopResponse3.getResponseCode() == -9 && (apiID = this.mtopContext.f) != null && apiID.getCall() != null) {
                                ((by1.b) this.mtopContext.f.getCall()).c();
                            }
                        } catch (Throwable th3) {
                            TBSdkLog.e(TAG, this.seqNo, "doStreamFinish listener cancel error", th3);
                        }
                        throw th2;
                    }
                }
            } catch (Throwable th4) {
                TBSdkLog.e(TAG, this.seqNo, "doStreamFinish listener cancel error", th4);
                return;
            }
        }
        if (mtopResponse == null || !mtopResponse.isApiSuccess()) {
            if (mtopResponse != null && mtopResponse.getStreamModeData() == null) {
                TBSdkLog.d(TAG, this.seqNo, "stream listener degraded onReceiveData error callback.");
                iMtopStreamListener.onReceiveData(StreamResponseConvert.convertStreamResponse(mtopResponse), baseOutDo, this.requestType, getReqContext());
            }
            iMtopStreamListener.onError(StreamResponseConvert.convertStreamErrorEvent(mtopResponse), this.requestType, getReqContext());
            MtopResponse mtopResponse4 = this.mtopResponse;
            if (mtopResponse4 == null || mtopResponse4.getResponseCode() != -9 || (apiID3 = this.mtopContext.f) == null || apiID3.getCall() == null) {
                return;
            }
            ((by1.b) this.mtopContext.f.getCall()).c();
            return;
        }
        this.stat.getClass();
        long jE = f.e();
        f fVar = this.stat;
        fVar.N1 = jE - fVar.L;
        fVar.O1 = jE - fVar.E;
        fVar.L1 = this.mtopContext.d.handler != null;
        try {
            if (mtopResponse.getStreamModeData() == null) {
                iMtopStreamListener.onReceiveData(StreamResponseConvert.convertStreamResponse(mtopResponse), baseOutDo, this.requestType, getReqContext());
                TBSdkLog.d(TAG, this.seqNo, "stream listener degraded onReceiveData success callback.");
            }
            iMtopStreamListener.onFinish(StreamResponseConvert.convertStreamFinishEvent(mtopResponse), this.requestType, getReqContext());
        } catch (Throwable th5) {
            TBSdkLog.e(TAG, this.seqNo, "listener onSuccess callback error", th5);
        }
        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.g(TAG, this.seqNo, "listener onSuccess callback.");
        }
        MtopResponse mtopResponse5 = this.mtopResponse;
        if (mtopResponse5 == null || mtopResponse5.getResponseCode() != -9 || (apiID4 = this.mtopContext.f) == null || apiID4.getCall() == null) {
            return;
        }
        ((by1.b) this.mtopContext.f.getCall()).c();
    }

    public void doStreamReceiveData(MtopResponse mtopResponse, BaseOutDo baseOutDo) {
        if (this.isCancelled) {
            TBSdkLog.i(TAG, this.seqNo, "request is cancelled,don't callback listener.");
            return;
        }
        try {
            if (!(this.listener instanceof IMtopStreamListener)) {
                String str = this.seqNo;
                StringBuilder sb = new StringBuilder("listener did't implement IMtopStreamListener.apiKey=");
                sb.append(mtopResponse != null ? mtopResponse.getFullKey() : "");
                TBSdkLog.d(TAG, str, sb.toString());
                return;
            }
            if (mtopResponse != null) {
                mtopResponse.setAllowParseJson(this.allowParseJson);
            }
            IMtopStreamListener iMtopStreamListener = (IMtopStreamListener) this.listener;
            TBSdkLog.b(TAG, this.mtopContext.h, "[doStreamReceiveData] callback");
            long jCurrentTimeMillis = System.currentTimeMillis();
            MtopStreamResponse mtopStreamResponseConvertStreamResponse = StreamResponseConvert.convertStreamResponse(mtopResponse);
            f fVar = this.stat;
            if (fVar != null && fVar.S <= 0) {
                long jE = f.e();
                f fVar2 = this.stat;
                fVar.S = jE - fVar2.E;
                fVar2.T = f.e() - this.stat.K;
            }
            TBSdkLog.b(TAG, this.mtopContext.h, "[doStreamReceiveData] convertStreamResponse: " + (System.currentTimeMillis() - jCurrentTimeMillis));
            iMtopStreamListener.onReceiveData(mtopStreamResponseConvertStreamResponse, baseOutDo, this.requestType, getReqContext());
        } catch (Throwable th) {
            TBSdkLog.e(TAG, this.seqNo, "doStreamReceiveData listener callback error", th);
        }
    }

    public MtopBusiness enableZstd(boolean z) {
        this.mtopProp.enableZstd = z;
        return this;
    }

    public int getRequestType() {
        return this.requestType;
    }

    public int getRetryTime() {
        return this.retryTime;
    }

    public String getSeqNo() {
        return this.seqNo;
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public /* bridge */ /* synthetic */ MtopBuilder headers(Map map) {
        return headers((Map<String, String>) map);
    }

    public boolean isNeedAuth() {
        return this.needAuth || this.authParam != null;
    }

    public boolean isShowLoginUI() {
        return this.showLoginUI;
    }

    public boolean isSycnRequest() {
        return this.syncRequestFlag;
    }

    public boolean isTaskCanceled() {
        return this.isCancelled;
    }

    @Deprecated
    public MtopBusiness registerListener(b bVar) {
        this.listener = bVar;
        return this;
    }

    public void retryRequest() {
        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.g(TAG, this.seqNo, getRequestLogInfo("retryRequest.", this));
        }
        if (this.retryTime >= 3) {
            this.retryTime = 0;
            doFinish(this.mtopContext.c, null);
        } else {
            cancelRequest();
            startRequest(this.requestType, this.clazz);
            this.retryTime++;
        }
    }

    public MtopBusiness setErrorNotifyAfterCache(boolean z) {
        this.isErrorNotifyAfterCache = z;
        return this;
    }

    @Deprecated
    public void setErrorNotifyNeedAfterCache(boolean z) {
        setErrorNotifyAfterCache(z);
    }

    public MtopBusiness setNeedAuth(String str, boolean z) {
        this.authParam = str;
        this.showAuthUI = z;
        this.needAuth = true;
        if (TBSdkLog.h(TBSdkLog.LogEnable.DebugEnable)) {
            StringBuilder sb = new StringBuilder(64);
            sb.append("[setNeedAuth] authParam=");
            sb.append(str);
            sb.append(", showAuthUI=");
            sb.append(z);
            sb.append(", needAuth=");
            sb.append(this.needAuth);
            TBSdkLog.b(TAG, this.seqNo, sb.toString());
        }
        return this;
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public /* bridge */ /* synthetic */ MtopBuilder setOpenTracingContext(Map map) {
        return setOpenTracingContext((Map<String, String>) map);
    }

    public MtopBusiness setPriorityData(Map<String, String> map) {
        this.mtopProp.priorityData = map;
        return this;
    }

    public MtopBusiness setPriorityFlag(boolean z) {
        this.mtopProp.priorityFlag = z;
        return this;
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBuilder setRequestCallbackTimeout(int i) {
        return (MtopBusiness) super.setRequestCallbackTimeout(i);
    }

    public MtopBusiness showLoginUI(boolean z) {
        this.showLoginUI = z;
        return this;
    }

    public void startRequest() {
        startRequest(0, null);
    }

    public MtopBusiness streamMode(boolean z) {
        this.mtopProp.streamMode = z;
        return this;
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopResponse syncRequest() {
        if (this.mtopProp.streamMode) {
            TBSdkLog.d(TAG, this.seqNo, "Streaming requests do not support synchronous requests");
            return null;
        }
        MtopRequest mtopRequest = this.request;
        String key = mtopRequest != null ? mtopRequest.getKey() : "";
        if (mtopsdk.common.util.c.f()) {
            TBSdkLog.d(TAG, this.seqNo, "do syncRequest in UI main thread!");
        }
        this.syncRequestFlag = true;
        if (this.listener == null) {
            this.listener = new IRemoteBaseListener() { // from class: com.taobao.tao.remotebusiness.MtopBusiness.1
                @Override // com.taobao.tao.remotebusiness.IRemoteListener
                public void onError(int i, MtopResponse mtopResponse, Object obj) {
                }

                @Override // com.taobao.tao.remotebusiness.IRemoteListener
                public void onSuccess(int i, MtopResponse mtopResponse, BaseOutDo baseOutDo, Object obj) {
                }

                @Override // com.taobao.tao.remotebusiness.IRemoteBaseListener
                public void onSystemError(int i, MtopResponse mtopResponse, Object obj) {
                }
            };
        }
        startRequest();
        synchronized (this.listener) {
            try {
                try {
                    try {
                        if (this.mtopResponse == null) {
                            hx1.a aVar = this.mtopContext;
                            int i = aVar != null ? aVar.d.requestCallbackTimeout : 0;
                            if (i == 0) {
                                i = 60000;
                            }
                            this.listener.wait(i);
                        }
                    } catch (Exception unused) {
                        TBSdkLog.d(TAG, this.seqNo, "syncRequest do wait Exception. apiKey=" + key);
                    }
                } catch (InterruptedException unused2) {
                    TBSdkLog.d(TAG, this.seqNo, "syncRequest InterruptedException. apiKey=" + key);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.mtopResponse == null) {
            if (TBSdkLog.h(TBSdkLog.LogEnable.ErrorEnable)) {
                TBSdkLog.i(TAG, this.seqNo, "syncRequest timeout. apiKey=" + key);
            }
            cancelRequest();
        }
        MtopResponse mtopResponse = this.mtopResponse;
        return mtopResponse != null ? mtopResponse : handleAsyncTimeoutException();
    }

    public MtopBusiness useThreadSwitchOpt(boolean z) {
        this.mtopProp.useThreadSwitchOpt = z;
        return this;
    }

    public static MtopBusiness build(Mtop mtop, a aVar) {
        return build(mtop, aVar, (String) null);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness addCacheKeyParamBlackList(List<String> list) {
        return (MtopBusiness) super.addCacheKeyParamBlackList(list);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness addHttpQueryParameter(String str, String str2) {
        return (MtopBusiness) super.addHttpQueryParameter(str, str2);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    @Deprecated
    public MtopBusiness addListener(b bVar) {
        this.listener = bVar;
        return this;
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness addMteeUa(String str) {
        return (MtopBusiness) super.addMteeUa(str);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness addOpenApiParams(String str, String str2) {
        return (MtopBusiness) super.addOpenApiParams(str, str2);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness allowSwitchToPOST(boolean z) {
        return (MtopBusiness) super.allowSwitchToPOST(z);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness enableProgressListener() {
        return (MtopBusiness) super.enableProgressListener();
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness forceRefreshCache() {
        return (MtopBusiness) super.forceRefreshCache();
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness handler(Handler handler) {
        return (MtopBusiness) super.handler(handler);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness headers(Map<String, String> map) {
        return (MtopBusiness) super.headers(map);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public /* bridge */ /* synthetic */ MtopBuilder prefetch(long j, List list, mtopsdk.mtop.intf.c.d dVar) {
        return prefetch(j, (List<String>) list, dVar);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness prefetchComparator(mtopsdk.mtop.intf.c.e eVar) {
        return (MtopBusiness) super.prefetchComparator(eVar);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness protocol(ProtocolEnum protocolEnum) {
        return (MtopBusiness) super.protocol(protocolEnum);
    }

    public MtopBusiness registerListener(IRemoteListener iRemoteListener) {
        this.listener = iRemoteListener;
        return this;
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness reqContext(Object obj) {
        return (MtopBusiness) super.reqContext(obj);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness reqMethod(MethodEnum methodEnum) {
        return (MtopBusiness) super.reqMethod(methodEnum);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness retryTime(int i) {
        return (MtopBusiness) super.retryTime(i);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness securitySignDegraded(boolean z) {
        return (MtopBusiness) super.securitySignDegraded(z);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setBizTopic(String str) {
        return (MtopBusiness) super.setBizTopic(str);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setCacheControlNoCache() {
        return (MtopBusiness) super.setCacheControlNoCache();
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setConnectionTimeoutMilliSecond(int i) {
        return (MtopBusiness) super.setConnectionTimeoutMilliSecond(i);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setJsonType(JsonTypeEnum jsonTypeEnum) {
        return (MtopBusiness) super.setJsonType(jsonTypeEnum);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setNetInfo(int i) {
        return (MtopBusiness) super.setNetInfo(i);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setOpenTracingContext(Map<String, String> map) {
        return (MtopBusiness) super.setOpenTracingContext(map);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setPTraceId(String str) {
        return (MtopBusiness) super.setPTraceId(str);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setPageIndex(int i) {
        return (MtopBusiness) super.setPageIndex(i);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setPageName(String str) {
        return (MtopBusiness) super.setPageName(str);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setPageUrl(String str) {
        return (MtopBusiness) super.setPageUrl(str);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setReqAppKey(String str, String str2) {
        return (MtopBusiness) super.setReqAppKey(str, str2);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setReqBizExt(String str) {
        return (MtopBusiness) super.setReqBizExt(str);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setReqSource(int i) {
        return (MtopBusiness) super.setReqSource(i);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setReqUserId(String str) {
        return (MtopBusiness) super.setReqUserId(str);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setSocketTimeoutMilliSecond(int i) {
        return (MtopBusiness) super.setSocketTimeoutMilliSecond(i);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setTraceId(String str) {
        return (MtopBusiness) super.setTraceId(str);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setUnitStrategy(String str) {
        return (MtopBusiness) super.setUnitStrategy(str);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setUserInfo(@Nullable String str) {
        return (MtopBusiness) super.setUserInfo(str);
    }

    public void startRequest(Class<?> cls) {
        startRequest(0, cls);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness ttid(String str) {
        return (MtopBusiness) super.ttid(str);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness useCache() {
        return (MtopBusiness) super.useCache();
    }

    @Deprecated
    public static MtopBusiness build(a aVar, String str) {
        return build(Mtop.instance((Context) null, str), aVar, str);
    }

    public MtopBusiness registerListener(IMtopStreamListener iMtopStreamListener) {
        this.listener = iMtopStreamListener;
        return this;
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    @Deprecated
    public MtopBusiness setBizId(int i) {
        return (MtopBusiness) super.setBizId(i);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setCustomDomain(String str) {
        return (MtopBusiness) super.setCustomDomain(str);
    }

    public MtopBusiness setSocketTimeoutMilliSecond(int i, int i2) {
        MtopNetworkProp mtopNetworkProp = this.mtopProp;
        mtopNetworkProp.streamFirstStageReadTimeMills = i;
        mtopNetworkProp.streamSubStageReadTimeMills = i2;
        return this;
    }

    public void startRequest(int i, Class<?> cls) {
        if (this.request == null) {
            TBSdkLog.d(TAG, this.seqNo, "MtopRequest is null!");
            return;
        }
        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.g(TAG, this.seqNo, "startRequest " + this.request);
        }
        boolean z = this.mtopProp.streamMode;
        if ((z && !(this.listener instanceof IMtopStreamListener)) || (!z && (this.listener instanceof IMtopStreamListener))) {
            TBSdkLog.d(TAG, this.seqNo, "listener not match streamMode");
            return;
        }
        this.reqStartTime = System.currentTimeMillis();
        this.isCancelled = false;
        this.isCached = false;
        this.clazz = cls;
        this.requestType = i;
        Object obj = this.requestContext;
        if (obj != null) {
            reqContext(obj);
        }
        b bVar = this.listener;
        if (bVar != null && !this.isCancelled) {
            super.addListener(MtopListenerProxyFactory.getMtopListenerProxy(this, bVar));
        }
        mtopCommitStatData(false);
        this.sendStartTime = System.currentTimeMillis();
        this.apiID = super.asyncRequest();
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness useWua() {
        return (MtopBusiness) super.useWua();
    }

    @Deprecated
    public static MtopBusiness build(a aVar) {
        return build(Mtop.instance(null), aVar);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness prefetch(long j, List<String> list, mtopsdk.mtop.intf.c.d dVar) {
        return (MtopBusiness) super.prefetch(j, list, dVar);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setBizId(String str) {
        return (MtopBusiness) super.setBizId(str);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setCustomDomain(String str, String str2, String str3) {
        return (MtopBusiness) super.setCustomDomain(str, str2, str3);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    @Deprecated
    public MtopBusiness useWua(int i) {
        return (MtopBusiness) super.useWua(i);
    }

    public static MtopBusiness build(Mtop mtop, MtopRequest mtopRequest, String str) {
        return new MtopBusiness(mtop, mtopRequest, str);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness prefetch(long j, mtopsdk.mtop.intf.c.d dVar) {
        return (MtopBusiness) super.prefetch(j, dVar);
    }

    public static MtopBusiness build(Mtop mtop, MtopRequest mtopRequest) {
        return build(mtop, mtopRequest, (String) null);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness prefetch() {
        return (MtopBusiness) super.prefetch(0L, (mtopsdk.mtop.intf.c.d) null);
    }

    @Deprecated
    public static MtopBusiness build(MtopRequest mtopRequest, String str) {
        return build(Mtop.instance((Context) null, str), mtopRequest, str);
    }

    @Deprecated
    public static MtopBusiness build(MtopRequest mtopRequest) {
        return build(Mtop.instance(null), mtopRequest, (String) null);
    }

    public MtopBusiness setNeedAuth(@NonNull String str, String str2, boolean z) {
        MtopNetworkProp mtopNetworkProp = this.mtopProp;
        mtopNetworkProp.apiType = ApiTypeEnum.ISV_OPEN_API;
        mtopNetworkProp.isInnerOpen = true;
        if (c3.e(str)) {
            this.mtopProp.openAppKey = str;
        }
        this.authParam = str2;
        this.showAuthUI = z;
        this.needAuth = true;
        if (TBSdkLog.h(TBSdkLog.LogEnable.DebugEnable)) {
            StringBuilder sb = new StringBuilder(64);
            sb.append("[setNeedAuth] openAppKey=");
            sb.append(str);
            sb.append(", bizParam=");
            sb.append(str2);
            sb.append(", showAuthUI=");
            sb.append(z);
            sb.append(", needAuth=");
            sb.append(this.needAuth);
            sb.append(", isInnerOpen=true");
            TBSdkLog.b(TAG, this.seqNo, sb.toString());
        }
        return this;
    }

    public MtopBusiness(@NonNull Mtop mtop, MtopRequest mtopRequest, String str) {
        super(mtop, mtopRequest, str);
        this.isCancelled = false;
        this.retryTime = 0;
        this.requestType = 0;
        this.requestContext = null;
        this.showLoginUI = true;
        this.isErrorNotifyAfterCache = false;
        this.authParam = null;
        this.showAuthUI = true;
        this.needAuth = false;
        this.isCached = false;
        this.reqStartTime = 0L;
        this.onBgFinishTime = 0L;
        this.sendStartTime = 0L;
        this.onStreamFirstResReadyTime = 0L;
        this.mtopResponse = null;
        this.syncRequestFlag = false;
        this.allowParseJson = true;
        this.seqNo = genSeqNo();
    }
}
