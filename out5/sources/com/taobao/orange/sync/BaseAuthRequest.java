package com.taobao.orange.sync;

import android.text.TextUtils;
import androidx.appcompat.view.a;
import com.taobao.message.sync.statis.ReachClientUtils;
import com.taobao.mtop.wvplugin.ANetBridge;
import com.taobao.opentracing.api.tag.Tags;
import com.taobao.orange.GlobalOrange;
import com.taobao.orange.OConstant;
import com.taobao.orange.impl.HmacSign;
import com.taobao.orange.impl.HurlNetConnection;
import com.taobao.orange.impl.TBGuardSign;
import com.taobao.orange.impl.TBNetConnection;
import com.taobao.orange.inner.INetConnection;
import com.taobao.orange.inner.ISign;
import com.taobao.orange.util.MD5Util;
import com.taobao.orange.util.OLog;
import com.taobao.orange.util.OrangeUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.android.agoo.common.Config;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class BaseAuthRequest<T> extends BaseRequest<T> {
    private static final String CURVER_SIGN = "1.0";
    private static final String REQUEST_APP_KEY = "o-app-key";
    private static final String REQUEST_APP_VERSION = "o-app-version";
    private static final String REQUEST_DEVICEID = "o-device-id";
    private static final String REQUEST_HOST = "host";
    private static final String REQUEST_NUMBER = "o-request-unique";
    private static final String REQUEST_SDK_VERSION = "o-sdk-version";
    private static final String REQUEST_SIGN_INFO = "o-sign";
    private static final String REQUEST_SIGN_VERSION = "o-sign-version";
    private static final String REQUEST_TIMESTAMP = "o-timestamp";
    private static final String REQUEST_USER_INFO = "o-user-info";
    private static final String RESPONSE_CODE = "o-code";
    private static final String RESPONSE_CODE_EXPIRED = "10002";
    private static final String RESPONSE_SERVER_TIMESTAMP = "o-server-timestamp";
    private static final String SIGN_SEPARETOR = "&";
    private static final String TAG = "AuthRequest";
    private long mCurTimestamp;
    private String mHost;
    private boolean mIsAckReq;
    private String mMD5;
    private long mRealCurTimestamp;
    private String mReqNo;
    private String mReqType;
    private String mReqUrl;
    private ISign mSign;

    public BaseAuthRequest(String str, boolean z, String str2) {
        this.mMD5 = str;
        this.mIsAckReq = z;
        this.mHost = z ? GlobalOrange.ackHost : GlobalOrange.dcHost;
        this.mReqType = str2;
        updateReqTimestamp();
        if (TextUtils.isEmpty(GlobalOrange.appSecret)) {
            this.mSign = new TBGuardSign();
        } else {
            this.mSign = new HmacSign();
        }
    }

    private void checkResposeHeads(Map<String, List<String>> map) {
        if (map == null || map.isEmpty() || !"10002".equals(OrangeUtils.getDecodeValue(map.get(RESPONSE_CODE).get(0)))) {
            return;
        }
        OLog.w(TAG, "checkResposeHeads", "expired, correct timestamp");
        long j = OrangeUtils.parseLong(OrangeUtils.getDecodeValue(map.get(RESPONSE_SERVER_TIMESTAMP).get(0)));
        if (j != 0) {
            long j2 = this.mRealCurTimestamp;
            if (j2 != 0) {
                long j3 = j - j2;
                OLog.w(TAG, "checkResposeHeads update global", "reqTimestampOffset(s)", Long.valueOf(j3), "server", Long.valueOf(j), Tags.SPAN_KIND_CLIENT, Long.valueOf(this.mCurTimestamp), "relClient", Long.valueOf(this.mRealCurTimestamp));
                GlobalOrange.reqTimestampOffset = j3;
                updateReqTimestamp();
            }
        }
    }

    private void formatNetConnection(INetConnection iNetConnection, String str) throws Throwable {
        String encodeValue = OrangeUtils.getEncodeValue(GlobalOrange.appKey);
        String encodeValue2 = OrangeUtils.getEncodeValue(GlobalOrange.appVersion);
        String encodeValue3 = OrangeUtils.getEncodeValue(GlobalOrange.deviceId);
        String reqPostBody = getReqPostBody();
        String encodeValue4 = OrangeUtils.getEncodeValue(getSignInfoHeader(reqPostBody));
        if (TextUtils.isEmpty(encodeValue) || TextUtils.isEmpty(encodeValue3) || TextUtils.isEmpty(encodeValue2) || TextUtils.isEmpty(encodeValue4)) {
            OLog.e(TAG, "getRequestImpl error", "signInfo", encodeValue4, OConstant.KEY_APPKEY, encodeValue, "appVersion", encodeValue2, Config.KEY_DEVICE_TOKEN, encodeValue3);
            return;
        }
        iNetConnection.setParams(getReqParams());
        iNetConnection.openConnection(str);
        if (this.mIsAckReq) {
            iNetConnection.addHeader(REQUEST_NUMBER, OrangeUtils.getEncodeValue(this.mReqNo));
        }
        iNetConnection.addHeader(REQUEST_TIMESTAMP, OrangeUtils.getEncodeValue(String.valueOf(this.mCurTimestamp)));
        iNetConnection.addHeader(REQUEST_SIGN_VERSION, OrangeUtils.getEncodeValue("1.0"));
        iNetConnection.addHeader(REQUEST_SDK_VERSION, OrangeUtils.getEncodeValue("1.6.29.4-ae"));
        iNetConnection.addHeader(REQUEST_APP_KEY, encodeValue);
        iNetConnection.addHeader(REQUEST_APP_VERSION, encodeValue2);
        iNetConnection.addHeader(REQUEST_DEVICEID, encodeValue3);
        iNetConnection.addHeader(REQUEST_SIGN_INFO, encodeValue4);
        if (iNetConnection instanceof TBNetConnection) {
            iNetConnection.addHeader("f-refer", OConstant.ORANGE);
        }
        String str2 = GlobalOrange.userId;
        if (!TextUtils.isEmpty(str2)) {
            iNetConnection.addHeader(REQUEST_USER_INFO, str2);
        }
        iNetConnection.addHeader(REQUEST_HOST, OrangeUtils.getEncodeValue(this.mHost));
        if (TextUtils.isEmpty(reqPostBody)) {
            iNetConnection.setMethod("GET");
        } else {
            iNetConnection.setMethod("POST");
            iNetConnection.setBody(reqPostBody.getBytes());
        }
        iNetConnection.connect();
    }

    private String formateReqUrl(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        StringBuilder sbA = a.a(GlobalOrange.env == OConstant.ENV.ONLINE ? OConstant.HTTPS : OConstant.HTTP, "://", str);
        if (!TextUtils.isEmpty(str2)) {
            sbA.append(str2);
        }
        return sbA.toString();
    }

    private String getSignInfoHeader(String str) {
        StringBuilder sb = new StringBuilder(this.mReqType);
        sb.append(SIGN_SEPARETOR);
        sb.append(GlobalOrange.appKey);
        sb.append(SIGN_SEPARETOR);
        sb.append(GlobalOrange.appVersion);
        sb.append(SIGN_SEPARETOR);
        sb.append(GlobalOrange.deviceId);
        sb.append(SIGN_SEPARETOR);
        sb.append(this.mCurTimestamp);
        if (this.mIsAckReq) {
            sb.append(SIGN_SEPARETOR);
            sb.append(this.mReqNo);
            if (!TextUtils.isEmpty(str)) {
                sb.append(SIGN_SEPARETOR);
                sb.append(str);
            }
        }
        return this.mSign.sign(GlobalOrange.context, GlobalOrange.appKey, GlobalOrange.appSecret, sb.toString(), GlobalOrange.authCode);
    }

    private void updateReqTimestamp() {
        this.mRealCurTimestamp = System.currentTimeMillis() / 1000;
        this.mCurTimestamp = (System.currentTimeMillis() / 1000) + GlobalOrange.reqTimestampOffset;
        this.mReqNo = GlobalOrange.deviceId + "_" + this.mCurTimestamp;
    }

    public abstract Map<String, String> getReqParams();

    public abstract String getReqPostBody();

    public String getReqUrl() {
        return this.mReqUrl;
    }

    public abstract T parseResContent(String str);

    @Override // com.taobao.orange.sync.BaseRequest
    public T syncRequest() {
        char c;
        char c2;
        String response;
        if (OLog.isPrintLog(1)) {
            OLog.d(TAG, "syncRequest start", "isAckReq", Boolean.valueOf(this.mIsAckReq), "reqType", this.mReqType);
        }
        if (TextUtils.isEmpty(GlobalOrange.deviceId)) {
            this.code = -6;
            this.message = "utdid is null";
            OLog.e(TAG, "syncRequest fail", "code", -6, "message", this.message);
            return null;
        }
        try {
            INetConnection iNetConnectionNewInstance = GlobalOrange.netConnection.newInstance();
            if (iNetConnectionNewInstance instanceof HurlNetConnection) {
                List<String> listRandomListFromSet = OrangeUtils.randomListFromSet(this.mIsAckReq ? GlobalOrange.ackVips : GlobalOrange.dcVips);
                listRandomListFromSet.add(0, this.mHost);
                Iterator<String> it = listRandomListFromSet.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        c = 3;
                        response = null;
                        break;
                    }
                    c = 3;
                    String next = it.next();
                    try {
                        String str = formateReqUrl(next, this.mReqType);
                        this.mReqUrl = str;
                        formatNetConnection(iNetConnectionNewInstance, str);
                        int responseCode = iNetConnectionNewInstance.getResponseCode();
                        this.code = responseCode;
                        if (responseCode == 200) {
                            checkResposeHeads(iNetConnectionNewInstance.getHeadFields());
                            response = iNetConnectionNewInstance.getResponse();
                            iNetConnectionNewInstance.disconnect();
                            break;
                        }
                        this.httpCode = responseCode;
                        iNetConnectionNewInstance.disconnect();
                    } catch (Throwable th) {
                        try {
                            if (OLog.isPrintLog(3)) {
                                OLog.w(TAG, "syncRequest fail", th, REQUEST_HOST, next);
                            }
                            iNetConnectionNewInstance.disconnect();
                        } catch (Throwable th2) {
                            iNetConnectionNewInstance.disconnect();
                            throw th2;
                        }
                    }
                }
                c2 = 1;
            } else {
                c = 3;
                c2 = 1;
                try {
                    String str2 = formateReqUrl(this.mHost, this.mReqType);
                    this.mReqUrl = str2;
                    formatNetConnection(iNetConnectionNewInstance, str2);
                    int responseCode2 = iNetConnectionNewInstance.getResponseCode();
                    this.code = responseCode2;
                    if (responseCode2 == 200) {
                        checkResposeHeads(iNetConnectionNewInstance.getHeadFields());
                        response = iNetConnectionNewInstance.getResponse();
                    } else {
                        this.httpCode = responseCode2;
                        response = null;
                    }
                    iNetConnectionNewInstance.disconnect();
                } catch (Throwable th3) {
                    try {
                        if (OLog.isPrintLog(3)) {
                            OLog.w(TAG, "syncRequest fail", th3, REQUEST_HOST, this.mHost);
                        }
                        this.message = th3.getMessage();
                        iNetConnectionNewInstance.disconnect();
                        response = null;
                    } catch (Throwable th4) {
                        iNetConnectionNewInstance.disconnect();
                        throw th4;
                    }
                }
            }
            if (this.mIsAckReq) {
                return null;
            }
            if (!TextUtils.isEmpty(response)) {
                if (TextUtils.isEmpty(this.mMD5) || this.mMD5.equals(MD5Util.md5(response))) {
                    try {
                        return parseResContent(response);
                    } catch (Throwable th5) {
                        this.code = -4;
                        this.message = th5.getMessage();
                        OLog.e(TAG, "syncRequest fail", th5, new Object[0]);
                        return null;
                    }
                }
                this.code = -3;
                this.message = "content is broken";
                String str3 = this.message;
                Object[] objArr = new Object[4];
                objArr[0] = "code";
                objArr[c2] = -3;
                objArr[2] = "message";
                objArr[c] = str3;
                OLog.e(TAG, "syncRequest fail", objArr);
                return null;
            }
            this.code = -2;
            this.message = "content is empty";
            String str4 = this.message;
            String str5 = this.mReqUrl;
            Map<String, String> reqParams = getReqParams();
            Boolean boolValueOf = Boolean.valueOf(GlobalOrange.isChannelProcess);
            Boolean boolValueOf2 = Boolean.valueOf(GlobalOrange.isMainProcess);
            Object[] objArr2 = new Object[12];
            objArr2[0] = "code";
            objArr2[c2] = -2;
            objArr2[2] = ReachClientUtils.KEY_TYPE_MSG;
            objArr2[c] = str4;
            objArr2[4] = ANetBridge.KEY_URL;
            objArr2[5] = str5;
            objArr2[6] = "reqParams";
            objArr2[7] = reqParams;
            objArr2[8] = "isChannelProcess";
            objArr2[9] = boolValueOf;
            objArr2[10] = "isMainProcess";
            objArr2[11] = boolValueOf2;
            OLog.e(TAG, "syncRequest fail, content is empty.", objArr2);
            return null;
        } catch (Throwable th6) {
            OLog.e(TAG, "syncRequest", th6, new Object[0]);
            this.message = th6.getMessage();
            return null;
        }
    }
}
