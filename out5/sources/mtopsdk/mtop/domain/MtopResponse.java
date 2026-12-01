package mtopsdk.mtop.domain;

import com.braintreepayments.api.c3;
import com.taobao.mtop.wvplugin.ANetBridge;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.io.Serializable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.util.f;
import org.json.JSONArray;
import org.json.JSONObject;
import sx1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MtopResponse implements Serializable, a {
    private static final String SHARP = "::";
    private static final String TAG = "mtopsdk.MtopResponse";
    private static final long serialVersionUID = 1566423746968673499L;
    private String api;
    private byte[] bytedata;

    @Deprecated
    private byte[] data;
    private JSONObject dataJsonObject;
    private Map<String, List<String>> headerFields;
    public String mappingCode;
    public String mappingCodeSuffix;
    private f mtopStat;
    private int netErrorCode;
    private int responseCode;

    @Deprecated
    private String[] ret;
    private String retCode;
    private String retMsg;
    private by1.f streamModeData;
    private String v;
    private volatile boolean bParsed = false;
    private volatile boolean allowParseJson = true;
    private ResponseSource responseSource = ResponseSource.NETWORK_REQUEST;

    public enum ResponseSource {
        FRESH_CACHE,
        EXPIRED_CACHE,
        NETWORK_REQUEST
    }

    public MtopResponse() {
    }

    public String getApi() {
        if (this.api == null && !this.bParsed && this.allowParseJson) {
            parseJsonByte();
        }
        return this.api;
    }

    public byte[] getBytedata() {
        return this.bytedata;
    }

    @Deprecated
    public byte[] getData() {
        return this.data;
    }

    public JSONObject getDataJsonObject() {
        if (this.dataJsonObject == null && !this.bParsed && this.allowParseJson) {
            parseJsonByte();
        }
        return this.dataJsonObject;
    }

    public String getFullKey() {
        if (c3.c(this.api) || c3.c(this.v)) {
            return null;
        }
        return c3.b(this.api, this.v);
    }

    public Map<String, List<String>> getHeaderFields() {
        return this.headerFields;
    }

    public String getMappingCode() {
        return this.mappingCode;
    }

    public f getMtopStat() {
        return this.mtopStat;
    }

    public int getNetErrorCode() {
        return this.netErrorCode;
    }

    public int getResponseCode() {
        return this.responseCode;
    }

    public String getResponseLog() {
        StringBuilder sb = new StringBuilder(128);
        try {
            sb.append("MtopResponse[ api=");
            sb.append(this.api);
            sb.append(",v=");
            sb.append(this.v);
            sb.append(",retCode=");
            sb.append(this.retCode);
            sb.append(",retMsg=");
            sb.append(this.retMsg);
            sb.append(",mappingCode=");
            sb.append(this.mappingCode);
            sb.append(",mappingCodeSuffix=");
            sb.append(this.mappingCodeSuffix);
            sb.append(",ret=");
            sb.append(Arrays.toString(this.ret));
            sb.append(",responseCode=");
            sb.append(this.responseCode);
            sb.append(",netErrorCode=");
            sb.append(this.netErrorCode);
            sb.append(",headerFields=");
            sb.append(this.headerFields);
            sb.append("]");
            return sb.toString();
        } catch (Throwable unused) {
            if (TBSdkLog.h(TBSdkLog.LogEnable.ErrorEnable)) {
                TBSdkLog.d(TAG, null, "[getResponseLog]MtopResponse get log error, api=" + this.api + ",v=" + this.v);
            }
            return super.toString();
        }
    }

    @Deprecated
    public String[] getRet() {
        if (this.ret == null && !this.bParsed && this.allowParseJson) {
            parseJsonByte();
        }
        return this.ret;
    }

    public String getRetCode() {
        return this.retCode;
    }

    public String getRetMsg() {
        if (this.retMsg == null && !this.bParsed && this.allowParseJson) {
            parseJsonByte();
        }
        return this.retMsg;
    }

    public ResponseSource getSource() {
        return this.responseSource;
    }

    public by1.f getStreamModeData() {
        return this.streamModeData;
    }

    public String getV() {
        if (this.v == null && !this.bParsed && this.allowParseJson) {
            parseJsonByte();
        }
        return this.v;
    }

    public boolean is41XResult() {
        String retCode = getRetCode();
        HashMap<String, String> map = mtopsdk.mtop.util.a.a;
        return "ANDROID_SYS_API_41X_ANTI_ATTACK".equals(retCode);
    }

    public boolean isApiLockedAndRequestQueued() {
        return 420 == this.responseCode && "FAIL_SYS_REQUEST_QUEUED".equalsIgnoreCase(getRetCode());
    }

    public boolean isApiLockedResult() {
        if (420 == this.responseCode) {
            return true;
        }
        String retCode = getRetCode();
        HashMap<String, String> map = mtopsdk.mtop.util.a.a;
        return "ANDROID_SYS_API_FLOW_LIMIT_LOCKED".equals(retCode);
    }

    public boolean isApiSuccess() {
        String retCode = getRetCode();
        HashMap<String, String> map = mtopsdk.mtop.util.a.a;
        return "SUCCESS".equals(retCode) && getBytedata() != null;
    }

    public boolean isExpiredRequest() {
        String retCode = getRetCode();
        HashMap<String, String> map = mtopsdk.mtop.util.a.a;
        return "FAIL_SYS_EXPIRED_REQUEST".equals(retCode) || "FAIL_SYS_REQUEST_EXPIRED".equals(retCode);
    }

    @Deprecated
    public boolean isIllegelSign() {
        String retCode = getRetCode();
        HashMap<String, String> map = mtopsdk.mtop.util.a.a;
        return "FAIL_SYS_ILEGEL_SIGN".equals(retCode);
    }

    public boolean isMtopSdkError() {
        return mtopsdk.mtop.util.a.b(getRetCode());
    }

    public boolean isMtopServerError() {
        String retCode = getRetCode();
        if (retCode != null) {
            return mtopsdk.mtop.util.a.c.containsKey(retCode) || retCode.startsWith("FAIL_SYS_");
        }
        HashMap<String, String> map = mtopsdk.mtop.util.a.a;
        return false;
    }

    public boolean isNetworkError() {
        String retCode = getRetCode();
        HashMap<String, String> map = mtopsdk.mtop.util.a.a;
        return "ANDROID_SYS_NETWORK_ERROR".equals(retCode) || "ANDROID_SYS_NO_NETWORK".equals(retCode);
    }

    public boolean isNoNetwork() {
        String retCode = getRetCode();
        HashMap<String, String> map = mtopsdk.mtop.util.a.a;
        return "ANDROID_SYS_NO_NETWORK".equals(retCode);
    }

    public boolean isSessionInvalid() {
        return mtopsdk.mtop.util.a.c(getRetCode());
    }

    @Deprecated
    public boolean isSystemError() {
        return mtopsdk.mtop.util.a.c.containsKey(getRetCode());
    }

    public void parseJsonByte() {
        String[] strArrSplit;
        if (this.bParsed) {
            return;
        }
        synchronized (this) {
            try {
                if (this.bParsed) {
                    return;
                }
                byte[] bArr = this.bytedata;
                if (bArr == null || bArr.length == 0) {
                    if (TBSdkLog.h(TBSdkLog.LogEnable.ErrorEnable)) {
                        TBSdkLog.d(TAG, null, "[parseJsonByte]MtopResponse bytedata is blank,api=" + this.api + ",v=" + this.v);
                    }
                    if (c3.c(this.retCode)) {
                        this.retCode = "ANDROID_SYS_JSONDATA_BLANK";
                    }
                    if (c3.c(this.retMsg)) {
                        this.retMsg = "返回JSONDATA为空";
                    }
                    this.bParsed = true;
                    return;
                }
                try {
                    String str = new String(bArr);
                    if (TBSdkLog.h(TBSdkLog.LogEnable.DebugEnable)) {
                        TBSdkLog.b(TAG, null, "[parseJsonByte]MtopResponse bytedata : ".concat(str));
                    }
                    JSONObject jSONObject = new JSONObject(str);
                    if (this.api == null) {
                        this.api = jSONObject.getString("api");
                    }
                    if (this.v == null) {
                        this.v = jSONObject.getString(MtopJSBridge.MtopJSParam.V);
                    }
                    JSONArray jSONArray = jSONObject.getJSONArray(ANetBridge.RESULT_KEY);
                    int length = jSONArray.length();
                    this.ret = new String[length];
                    for (int i = 0; i < length; i++) {
                        this.ret[i] = jSONArray.getString(i);
                    }
                    if (length > 0) {
                        String str2 = this.ret[0];
                        if (c3.e(str2) && (strArrSplit = str2.split(SHARP)) != null && strArrSplit.length > 1) {
                            if (c3.c(this.retCode)) {
                                this.retCode = strArrSplit[0];
                            }
                            if (c3.c(this.retMsg)) {
                                this.retMsg = strArrSplit[1];
                            }
                        }
                    }
                    this.dataJsonObject = jSONObject.optJSONObject("data");
                } catch (Throwable th) {
                    try {
                        f fVar = this.mtopStat;
                        TBSdkLog.j(TAG, fVar != null ? fVar.e1 : null, "[parseJsonByte] parse bytedata error ,api=" + this.api + ",v=" + this.v, th);
                        if (c3.c(this.retCode)) {
                            this.retCode = "ANDROID_SYS_JSONDATA_PARSE_ERROR";
                        }
                        if (c3.c(this.retMsg)) {
                            this.retMsg = "解析JSONDATA错误";
                        }
                    } catch (Throwable th2) {
                        this.bParsed = true;
                        throw th2;
                    }
                }
                this.bParsed = true;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public void setAllowParseJson(boolean z) {
        this.allowParseJson = z;
    }

    public void setApi(String str) {
        this.api = str;
    }

    public void setBytedata(byte[] bArr) {
        this.bytedata = bArr;
    }

    @Deprecated
    public void setData(byte[] bArr) {
        this.data = bArr;
    }

    public void setDataJsonObject(JSONObject jSONObject) {
        this.dataJsonObject = jSONObject;
    }

    public void setHeaderFields(Map<String, List<String>> map) {
        this.headerFields = map;
    }

    public void setMtopStat(f fVar) {
        this.mtopStat = fVar;
    }

    public void setNetErrorCode(int i) {
        this.netErrorCode = i;
    }

    public void setResponseCode(int i) {
        this.responseCode = i;
    }

    @Deprecated
    public void setRet(String[] strArr) {
        this.ret = strArr;
    }

    public void setRetCode(String str) {
        this.retCode = str;
    }

    public void setRetMsg(String str) {
        this.retMsg = str;
    }

    public void setSource(ResponseSource responseSource) {
        this.responseSource = responseSource;
    }

    public void setStreamModeData(by1.f fVar) {
        this.streamModeData = fVar;
    }

    public void setV(String str) {
        this.v = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        try {
            sb.append("MtopResponse[ api=");
            sb.append(this.api);
            sb.append(",v=");
            sb.append(this.v);
            sb.append(",retCode=");
            sb.append(this.retCode);
            sb.append(",retMsg=");
            sb.append(this.retMsg);
            sb.append(",mappingCode=");
            sb.append(this.mappingCode);
            sb.append(",mappingCodeSuffix=");
            sb.append(this.mappingCodeSuffix);
            sb.append(",ret=");
            sb.append(Arrays.toString(this.ret));
            sb.append(",data=");
            sb.append(this.dataJsonObject);
            sb.append(",responseCode=");
            sb.append(this.responseCode);
            sb.append(",netErrorCode=");
            sb.append(this.netErrorCode);
            sb.append(",headerFields=");
            sb.append(this.headerFields);
            sb.append(",bytedata=");
            byte[] bArr = this.bytedata;
            sb.append(bArr == null ? null : new String(bArr));
            sb.append("]");
            return sb.toString();
        } catch (Throwable th) {
            th.printStackTrace();
            return super.toString();
        }
    }

    public MtopResponse(String str, String str2) {
        this.retCode = str;
        this.retMsg = str2;
    }

    public MtopResponse(String str, String str2, String str3, String str4) {
        this.api = str;
        this.v = str2;
        this.retCode = str3;
        this.retMsg = str4;
    }
}
