package com.iap.ac.android.rpc;

import ag0.i;
import android.taobao.windvane.jsbridge.a;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.alipay.mobile.common.rpc.RpcException;
import com.facebook.m;
import com.iap.ac.android.common.json.JsonUtils;
import com.iap.ac.android.common.json.type.ParameterizedTypeImpl;
import com.iap.ac.android.common.log.ACLog;
import com.iap.ac.android.common.log.ACMonitor;
import com.iap.ac.android.common.log.event.LogEvent;
import com.iap.ac.android.common.log.event.LogEventType;
import com.iap.ac.android.common.rpc.RpcAppInfo;
import com.iap.ac.android.common.rpc.RpcRequest;
import com.iap.ac.android.common.rpc.http.HttpTransportFactory;
import com.iap.ac.android.common.rpc.interfaces.AbstractHttpTransport;
import com.iap.ac.android.common.rpc.interfaces.FacadeInvoker;
import com.iap.ac.android.common.rpc.interfaces.HttpsTransportEventListener;
import com.iap.ac.android.common.rpc.interfaces.SslPinningPlugin;
import com.iap.ac.android.common.rpc.model.HttpMethod;
import com.iap.ac.android.common.rpc.model.HttpRequest;
import com.iap.ac.android.common.rpc.model.HttpResponse;
import com.iap.ac.android.common.timesync.TimeSyncManager;
import com.iap.ac.android.rpc.constant.HeaderFields;
import com.iap.ac.android.rpc.constant.RpcLogEvent;
import com.iap.ac.android.rpc.http.impl.HttpUrlTransport;
import com.iap.ac.android.rpc.model.RpcResult;
import com.iap.ac.android.rpc.utils.RpcUtils;
import java.io.IOException;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class BaseRpcFacadeInvoker implements FacadeInvoker {
    private static final String TAG = RpcUtils.logTag("BaseRpcFacadeInvoker");
    private String bizCode;
    protected RpcProxyImpl mRpcProxy;

    public BaseRpcFacadeInvoker(@NonNull RpcProxyImpl rpcProxyImpl, @NonNull String str) {
        this.mRpcProxy = rpcProxyImpl;
        this.bizCode = str;
    }

    private String formatRequestBody(@NonNull String str, @NonNull String str2, @NonNull String str3) {
        StringBuilder sbC = i.c("operationType=", str, "&requestData=", str2, "&ts=");
        sbC.append(str3);
        return sbC.toString();
    }

    @NonNull
    public RpcAppInfo getRpcAppInfo() {
        return this.mRpcProxy.getRpcAppInfo();
    }

    @Override // com.iap.ac.android.common.rpc.interfaces.FacadeInvoker
    public Object invokeMethod(@NonNull Method method, @NonNull RpcRequest rpcRequest) throws RpcException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            return postRequest(method, rpcRequest);
        } catch (Exception e) {
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            String str = rpcRequest.operationType;
            RpcAppInfo rpcAppInfo = rpcRequest.getRpcAppInfo();
            if (rpcAppInfo == null) {
                rpcAppInfo = getRpcAppInfo();
            }
            ACLog.w(TAG, "Cannot invoke rpc with UrlTransport! operationType = " + str + ", message = " + e.getMessage());
            RpcException rpcException = e instanceof RpcException ? (RpcException) e : new RpcException(Integer.valueOf(RpcException.ErrorCode.SERVER_UNKNOWERROR), e);
            reportRpcError(rpcException.getCode() + "", rpcException.getMsg(), str, rpcAppInfo.rpcGateWayUrl, jCurrentTimeMillis2);
            throw rpcException;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    @VisibleForTesting
    public <Response> Response performRequest(@NonNull Method method, @NonNull HttpMethod httpMethod, @NonNull RpcRequest rpcRequest) throws RpcException, IOException {
        long j;
        Response response;
        String str;
        String str2;
        RpcResult rpcResult;
        String str3;
        long jCurrentTimeMillis = System.currentTimeMillis();
        RpcAppInfo rpcAppInfo = rpcRequest.getRpcAppInfo();
        if (rpcAppInfo == null) {
            rpcAppInfo = getRpcAppInfo();
        }
        RpcAppInfo rpcAppInfo2 = rpcAppInfo;
        if (TextUtils.isEmpty(rpcRequest.operationType)) {
            throw new RpcException(Integer.valueOf(RpcException.ErrorCode.SERVER_OPERATIONTYPEMISSED), "Error! request.operationType is empty!");
        }
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(rpcAppInfo2.appId)) {
            map.put(HeaderFields.APP_ID, rpcAppInfo2.appId);
        }
        if (!TextUtils.isEmpty(rpcAppInfo2.appKey)) {
            map.put(HeaderFields.APP_KEY, rpcAppInfo2.appKey);
        }
        Map<String, String> map2 = rpcAppInfo2.headers;
        if (map2 != null) {
            map.putAll(map2);
        }
        if (!map.containsKey(HttpUrlTransport.HEADER_CONTENT_TYPE)) {
            map.put(HttpUrlTransport.HEADER_CONTENT_TYPE, HttpUrlTransport.DEFAULT_CONTENT_TYPE);
        }
        Object obj = rpcRequest.request;
        String json = obj instanceof String ? (String) obj : JsonUtils.toJson(obj);
        if (!json.startsWith("[") || !json.endsWith("]")) {
            json = android.taobao.windvane.extra.uc.i.b("[", json, "]");
        }
        String strPrepareRequestBody = prepareRequestBody(method, rpcRequest.operationType, rpcAppInfo2, json, map);
        ACLog.i(TAG, "http request url=" + rpcAppInfo2.rpcGateWayUrl);
        int i = rpcAppInfo2.timeoutMS;
        HttpRequest httpRequest = i > 0 ? new HttpRequest(rpcAppInfo2.rpcGateWayUrl, httpMethod, map, strPrepareRequestBody, i) : new HttpRequest(rpcAppInfo2.rpcGateWayUrl, httpMethod, map, strPrepareRequestBody);
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        HashMap map3 = new HashMap();
        map3.put(RpcLogEvent.PARAM_KEY_OPERATION_TYPE, rpcRequest.operationType);
        map3.put("url", rpcAppInfo2.rpcGateWayUrl);
        ACMonitor.getInstance(this.bizCode).logEvent(new LogEvent(RpcLogEvent.RPC_NET_START, map3));
        try {
            AbstractHttpTransport abstractHttpTransportCreateHttpTransport = HttpTransportFactory.createHttpTransport(this.mRpcProxy.getApplicationContext());
            if (abstractHttpTransportCreateHttpTransport instanceof HttpUrlTransport) {
                ((HttpUrlTransport) abstractHttpTransportCreateHttpTransport).setEventListener(new HttpsTransportEventListener() { // from class: com.iap.ac.android.rpc.BaseRpcFacadeInvoker.1
                    @Override // com.iap.ac.android.common.rpc.interfaces.HttpsTransportEventListener
                    public void onConnect(HttpsURLConnection httpsURLConnection) throws SSLException {
                        SslPinningPlugin sslPinningPlugin = RpcProxyImpl.getInstance(BaseRpcFacadeInvoker.this.bizCode).getSslPinningPlugin();
                        if (sslPinningPlugin != null) {
                            sslPinningPlugin.verifyConnection(httpsURLConnection);
                        }
                    }
                });
            }
            HttpResponse httpResponsePerformRequest = abstractHttpTransportCreateHttpTransport.performRequest(httpRequest);
            long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis2;
            if (httpResponsePerformRequest == null) {
                throw new RpcException("response == null!");
            }
            Map<String, List<String>> map4 = httpResponsePerformRequest.headers;
            if (map4 != null) {
                List<String> list = map4.get(HeaderFields.TRACE_ID);
                String str4 = (list == null || list.size() <= 0) ? "" : list.get(0);
                List<String> list2 = httpResponsePerformRequest.headers.get(HeaderFields.SERVER_TIME);
                String str5 = (list2 == null || list2.size() <= 0) ? null : list2.get(0);
                if (TextUtils.isEmpty(str5)) {
                    str3 = str4;
                    j = jCurrentTimeMillis;
                    response = null;
                } else {
                    str3 = str4;
                    response = null;
                    try {
                        long j2 = Long.parseLong(str5);
                        j = jCurrentTimeMillis;
                        try {
                            TimeSyncManager timeSyncManager = TimeSyncManager.getInstance(RpcProxyImpl.getInstance(this.bizCode).getApplicationContext(), this.bizCode);
                            if (timeSyncManager != null) {
                                timeSyncManager.setServerTime(jCurrentTimeMillis3, j2);
                            }
                        } catch (Exception e) {
                            e = e;
                            ACLog.e(TAG, "get server time error!", e);
                        }
                    } catch (Exception e2) {
                        e = e2;
                        j = jCurrentTimeMillis;
                    }
                }
                str = str3;
            } else {
                j = jCurrentTimeMillis;
                response = null;
                str = "";
            }
            if (httpResponsePerformRequest.statusCode != 200) {
                throw new RpcException(Integer.valueOf(RpcException.ErrorCode.SERVER_UNKNOWERROR), String.format("traceId = %s, statusCode not HTTP_OK(200)! statusCode = %d, statusMessage = %s", str, Integer.valueOf(httpResponsePerformRequest.statusCode), httpResponsePerformRequest.statusMessage));
            }
            if (httpResponsePerformRequest.data == null) {
                throw new RpcException(Integer.valueOf(RpcException.ErrorCode.SERVER_UNKNOWERROR), m.c("traceId = ", str, ", response.data == null! statusMessage = ", httpResponsePerformRequest.statusMessage));
            }
            Class<?> returnType = method.getReturnType();
            if (returnType == Void.class || returnType == Void.TYPE) {
                ACLog.d(TAG, "Rpc Result class is Void. will return null");
                return response;
            }
            String str6 = new String(httpResponsePerformRequest.data, "UTF-8");
            try {
                str2 = "traceId = ";
                try {
                    rpcResult = (RpcResult) JsonUtils.fromJson(str6, new ParameterizedTypeImpl(RpcResult.class, new Type[]{returnType == String.class ? Object.class : returnType}));
                } catch (Throwable th) {
                    th = th;
                    ACLog.e(TAG, "Rpc deserialize failed: ", th);
                    rpcResult = response;
                }
            } catch (Throwable th2) {
                th = th2;
                str2 = "traceId = ";
            }
            if (rpcResult == 0) {
                throw new RpcException((Integer) 10, android.taobao.windvane.extra.uc.i.b(str2, str, ", Deserialize Rpc result returns null!"));
            }
            long jCurrentTimeMillis4 = System.currentTimeMillis() - j;
            int i2 = rpcResult.resultStatus;
            if (i2 != 1000) {
                throw new RpcException(Integer.valueOf(rpcResult.resultStatus), a.a(i.c("RpcError! traceId = ", str, ", resultStatus = ", String.valueOf(i2), ", tips = "), rpcResult.tips, ", memo = ", rpcResult.memo, "."));
            }
            HashMap map5 = new HashMap(5);
            map5.put(RpcLogEvent.PARAM_KEY_OPERATION_TYPE, rpcRequest.operationType);
            map5.put("url", rpcAppInfo2.rpcGateWayUrl);
            map5.put("result", "T");
            map5.put(RpcLogEvent.PARAM_KEY_NET_COST, a50.a.d(new StringBuilder(), jCurrentTimeMillis3, ""));
            map5.put("duration", jCurrentTimeMillis4 + "");
            ACMonitor.getInstance(this.bizCode).logEvent(new LogEvent(RpcLogEvent.RPC_NET_RESULT, map5));
            HashMap map6 = new HashMap(4);
            map6.put(RpcLogEvent.PARAM_KEY_RPC_ID, rpcRequest.operationType);
            map6.put(RpcLogEvent.PARAM_KEY_RPC_TIME, jCurrentTimeMillis4 + "");
            map6.put(RpcLogEvent.PARAM_KEY_RPC_RESULT_CODE, "1000");
            map6.put(RpcLogEvent.PARAM_KEY_RPC_RESULT, "T");
            LogEvent logEvent = new LogEvent(RpcLogEvent.RPC_NATIVE_RPC_PERFORMANCE, map6);
            logEvent.eventType = LogEventType.PERFORMANCE_LOG;
            ACMonitor.getInstance(this.bizCode).logEvent(logEvent);
            return returnType == String.class ? (Response) JsonUtils.getJsonObjectFieldAsString(str6, "result") : (Response) rpcResult.result;
        } catch (Exception e3) {
            ACLog.e(TAG, "", e3);
            throw new IOException(e3);
        }
    }

    @VisibleForTesting
    public <Response> Response postRequest(@NonNull Method method, @NonNull RpcRequest rpcRequest) throws RpcException, IOException {
        return (Response) performRequest(method, HttpMethod.POST, rpcRequest);
    }

    @NonNull
    public String prepareRequestBody(@NonNull Method method, @NonNull String str, @NonNull RpcAppInfo rpcAppInfo, @NonNull String str2, Map<String, String> map) {
        TimeSyncManager timeSyncManager = TimeSyncManager.getInstance(RpcProxyImpl.getInstance(this.bizCode).getApplicationContext(), this.bizCode);
        String strValueOf = timeSyncManager == null ? String.valueOf(System.currentTimeMillis()) : String.valueOf(timeSyncManager.getServerTime());
        String requestBody = formatRequestBody(str, str2, strValueOf);
        String forUrlEncode = RpcUtils.formatForUrlEncode(str, str2, strValueOf, RpcProxyImpl.getInstance(this.bizCode).signRequest(rpcAppInfo, requestBody, map));
        ACLog.d(TAG, "prepareRequestBody rawBody = " + requestBody + ", encodedBody = " + forUrlEncode);
        return forUrlEncode;
    }

    @VisibleForTesting
    public void reportRpcError(String str, String str2, String str3, String str4, long j) {
        HashMap map = new HashMap(5);
        map.put("code", str);
        map.put("message", str2);
        map.put(RpcLogEvent.PARAM_KEY_OPERATION_TYPE, str3);
        map.put("url", str4);
        map.put("duration", a50.a.d(new StringBuilder(), j, ""));
        ACMonitor.getInstance(this.bizCode).logEvent(new LogEvent(RpcLogEvent.RPC_NET_ERROR, map));
        HashMap map2 = new HashMap(4);
        map2.put(RpcLogEvent.PARAM_KEY_RPC_ID, str3);
        map2.put(RpcLogEvent.PARAM_KEY_RPC_TIME, j + "");
        map2.put(RpcLogEvent.PARAM_KEY_RPC_RESULT_CODE, str);
        map2.put(RpcLogEvent.PARAM_KEY_RPC_RESULT, str2);
        LogEvent logEvent = new LogEvent(RpcLogEvent.RPC_NATIVE_RPC_PERFORMANCE, map2);
        logEvent.eventType = LogEventType.PERFORMANCE_LOG;
        ACMonitor.getInstance(this.bizCode).logEvent(logEvent);
    }
}
