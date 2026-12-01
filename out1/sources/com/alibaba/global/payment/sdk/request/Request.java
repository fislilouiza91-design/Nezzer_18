package com.alibaba.global.payment.sdk.request;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSON;
import com.alibaba.global.payment.sdk.util.k;
import com.alibaba.global.payment.sdk.util.r;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.tao.remotebusiness.IRemoteBaseListener;
import com.taobao.tao.remotebusiness.RemoteBusiness;
import dp0.i;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.mtop.domain.BaseOutDo;
import mtopsdk.mtop.domain.MethodEnum;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.util.ReflectUtil;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class Request implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    protected static final String TAG = "GBPaymentRequest";
    private String apiName;
    public Map<String, String> dataParams;
    public Map<String, String> headers;
    private MethodEnum method;
    private String version;

    public interface a {
        void a(@NonNull MtopResponse mtopResponse);

        void b(@Nullable MtopResponse mtopResponse);
    }

    public Request() {
        this(CodeInputView.EMPTY_TEXT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getParamsJsonStr(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "108610730")) {
            return (String) iSurgeon.surgeon$dispatch("108610730", new Object[]{this, map});
        }
        if (map == null) {
            return CodeInputView.EMPTY_TEXT;
        }
        try {
            return JSON.toJSONString(map);
        } catch (Exception unused) {
            return CodeInputView.EMPTY_TEXT;
        }
    }

    public void addHeaders(HashMap<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-380398404")) {
            iSurgeon.surgeon$dispatch("-380398404", new Object[]{this, map});
        } else {
            this.headers.putAll(map);
        }
    }

    public String getApiName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "693587155") ? (String) iSurgeon.surgeon$dispatch("693587155", new Object[]{this}) : this.apiName;
    }

    public Map<String, String> getDataParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "333081821") ? (Map) iSurgeon.surgeon$dispatch("333081821", new Object[]{this}) : this.dataParams;
    }

    public MethodEnum getMethod() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "936231179") ? (MethodEnum) iSurgeon.surgeon$dispatch("936231179", new Object[]{this}) : this.method;
    }

    public String getVersion() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1433643418") ? (String) iSurgeon.surgeon$dispatch("-1433643418", new Object[]{this}) : this.version;
    }

    public void put(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2003376237")) {
            iSurgeon.surgeon$dispatch("-2003376237", new Object[]{this, str, str2});
        } else {
            this.dataParams.put(str, str2);
        }
    }

    public void putAll(HashMap<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-889548311")) {
            iSurgeon.surgeon$dispatch("-889548311", new Object[]{this, map});
        } else if (map != null) {
            this.dataParams.putAll(map);
        }
    }

    public void sendRequest(final a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1501090592")) {
            iSurgeon.surgeon$dispatch("-1501090592", new Object[]{this, aVar});
            return;
        }
        String strA = r.a();
        String strC = android.taobao.windvane.embed.a.c("Request#", strA);
        final String strC2 = android.taobao.windvane.embed.a.c("Response#", strA);
        k.c(TAG, strC + " =====================================================>");
        StringBuilder sb2 = new StringBuilder("apiName:");
        sb2.append(this.apiName);
        k.c(TAG, sb2.toString());
        k.c(TAG, "apiVersion:" + this.version);
        final MtopRequest mtopRequest = new MtopRequest();
        mtopRequest.setApiName(this.apiName);
        mtopRequest.setVersion(this.version);
        HashMap map = new HashMap();
        mtopRequest.dataParams = map;
        Map<String, String> map2 = this.dataParams;
        if (map2 != null) {
            map.putAll(map2);
        }
        i iVar = yj.a.f17347a;
        if (iVar != null) {
            iVar.a(this.apiName, this.version, this.dataParams, this.headers, aVar);
            return;
        }
        k.c(TAG, "params:");
        for (Map.Entry entry : mtopRequest.dataParams.entrySet()) {
            k.c(TAG, ((String) entry.getKey()) + ":" + ((String) entry.getValue()));
        }
        k.c(TAG, "params end");
        String strConvertMapToDataStr = ReflectUtil.convertMapToDataStr(mtopRequest.dataParams);
        k.c(TAG, "request data:" + strConvertMapToDataStr);
        mtopRequest.setData(strConvertMapToDataStr);
        RemoteBusiness remoteBusinessReqContext = RemoteBusiness.build(mtopRequest).registeListener(new IRemoteBaseListener() { // from class: com.alibaba.global.payment.sdk.request.Request.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public void onError(int i10, MtopResponse mtopResponse, Object obj) {
                String retMsg;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-814321358")) {
                    iSurgeon2.surgeon$dispatch("-814321358", new Object[]{this, Integer.valueOf(i10), mtopResponse, obj});
                    return;
                }
                k.c(Request.TAG, strC2 + " <=====================================================");
                k.c(Request.TAG, strC2 + " apiName:" + Request.this.apiName);
                k.c(Request.TAG, strC2 + " apiVersion:" + Request.this.version);
                StringBuilder sb3 = new StringBuilder();
                sb3.append(strC2);
                sb3.append(" onError");
                k.c(Request.TAG, sb3.toString());
                String retCode = CodeInputView.EMPTY_TEXT;
                if (mtopResponse != null) {
                    k.c(Request.TAG, strC2 + " response:" + mtopResponse);
                    byte[] bytedata = mtopResponse.getBytedata();
                    k.c(Request.TAG, strC2 + " response:" + (bytedata != null ? new String(bytedata) : CodeInputView.EMPTY_TEXT));
                }
                try {
                    a aVar2 = aVar;
                    if (aVar2 != null) {
                        aVar2.b(mtopResponse);
                    }
                } catch (Throwable unused) {
                }
                if (mtopResponse != null) {
                    try {
                        retCode = mtopResponse.getRetCode();
                        retMsg = mtopResponse.getRetMsg();
                    } catch (Throwable unused2) {
                        return;
                    }
                } else {
                    retMsg = CodeInputView.EMPTY_TEXT;
                }
                ak.a.a(Request.this.apiName, Request.this.getParamsJsonStr(mtopRequest.dataParams), retCode, retMsg);
            }

            public void onSuccess(int i10, MtopResponse mtopResponse, BaseOutDo baseOutDo, Object obj) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "341190469")) {
                    iSurgeon2.surgeon$dispatch("341190469", new Object[]{this, Integer.valueOf(i10), mtopResponse, baseOutDo, obj});
                    return;
                }
                k.c(Request.TAG, strC2 + " <=====================================================");
                k.c(Request.TAG, strC2 + " apiName:" + Request.this.apiName);
                k.c(Request.TAG, strC2 + " apiVersion:" + Request.this.version);
                StringBuilder sb3 = new StringBuilder();
                sb3.append(strC2);
                sb3.append(" onSuccess");
                k.c(Request.TAG, sb3.toString());
                if (mtopResponse != null) {
                    k.c(Request.TAG, strC2 + " response:" + mtopResponse);
                    byte[] bytedata = mtopResponse.getBytedata();
                    k.c(Request.TAG, strC2 + " response:" + (bytedata != null ? new String(bytedata) : CodeInputView.EMPTY_TEXT));
                }
                try {
                    a aVar2 = aVar;
                    if (aVar2 != null) {
                        if (mtopResponse == null) {
                            aVar2.b(null);
                        } else {
                            aVar2.a(mtopResponse);
                        }
                    }
                } catch (Throwable unused) {
                }
                try {
                    ak.a.b(Request.this.apiName, Request.this.getParamsJsonStr(mtopRequest.dataParams));
                } catch (Throwable unused2) {
                }
            }

            public void onSystemError(int i10, MtopResponse mtopResponse, Object obj) {
                String retMsg;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1285967107")) {
                    iSurgeon2.surgeon$dispatch("1285967107", new Object[]{this, Integer.valueOf(i10), mtopResponse, obj});
                    return;
                }
                k.c(Request.TAG, strC2 + " <=====================================================");
                k.c(Request.TAG, strC2 + " apiName:" + Request.this.apiName);
                k.c(Request.TAG, strC2 + " apiVersion:" + Request.this.version);
                StringBuilder sb3 = new StringBuilder();
                sb3.append(strC2);
                sb3.append(" onSystemError");
                k.c(Request.TAG, sb3.toString());
                String retCode = CodeInputView.EMPTY_TEXT;
                if (mtopResponse != null) {
                    k.c(Request.TAG, strC2 + " response:" + mtopResponse);
                    byte[] bytedata = mtopResponse.getBytedata();
                    k.c(Request.TAG, strC2 + " response:" + (bytedata != null ? new String(bytedata) : CodeInputView.EMPTY_TEXT));
                }
                try {
                    a aVar2 = aVar;
                    if (aVar2 != null) {
                        aVar2.b(mtopResponse);
                    }
                } catch (Throwable unused) {
                }
                if (mtopResponse != null) {
                    try {
                        retCode = mtopResponse.getRetCode();
                        retMsg = mtopResponse.getRetMsg();
                    } catch (Throwable unused2) {
                        return;
                    }
                } else {
                    retMsg = CodeInputView.EMPTY_TEXT;
                }
                ak.a.a(Request.this.apiName, Request.this.getParamsJsonStr(mtopRequest.dataParams), retCode, retMsg);
            }
        }).reqContext(this);
        remoteBusinessReqContext.reqMethod(this.method);
        remoteBusinessReqContext.useWua();
        remoteBusinessReqContext.startRequest(0, (Class) null);
    }

    public void setApiName(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1589888253")) {
            iSurgeon.surgeon$dispatch("-1589888253", new Object[]{this, str});
        } else {
            this.apiName = str;
        }
    }

    public void setMethod(MethodEnum methodEnum) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "782249271")) {
            iSurgeon.surgeon$dispatch("782249271", new Object[]{this, methodEnum});
        } else {
            this.method = methodEnum;
        }
    }

    public void setVersion(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1185440720")) {
            iSurgeon.surgeon$dispatch("1185440720", new Object[]{this, str});
        } else {
            this.version = str;
        }
    }

    public Request(String str) {
        this(str, "1.0");
    }

    public Request(String str, String str2) {
        this.apiName = str;
        this.version = str2;
        this.method = MethodEnum.POST;
        this.dataParams = new HashMap();
        this.headers = new HashMap();
    }
}
