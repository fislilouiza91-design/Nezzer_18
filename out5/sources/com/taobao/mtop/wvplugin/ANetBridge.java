package com.taobao.mtop.wvplugin;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.text.TextUtils;
import anet.channel.request.ByteArrayEntry;
import anetwork.channel.c;
import anetwork.channel.e;
import anetwork.channel.entity.j;
import anetwork.channel.g;
import anetwork.channel.h;
import com.braintreepayments.api.c3;
import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.intf.Mtop;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import y3.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ANetBridge {
    private static final String DEFAULT_CHARSET = "UTF-8";
    private static final String ERR_BYTEARRAY_2_STRING = "ByteArray -> String Error";
    private static final String ERR_PARSE_PARAM = "parseParams error, param=";
    private static final String HTTP_STATUS = "status";
    private static final String HTTP_STATUS_CODE = "status_code";
    public static final String KEY_DATA = "data";
    public static final String KEY_HEADER = "header";
    public static final String KEY_METHOD = "method";
    public static final String KEY_URL = "url";
    public static final String METHOD_POST = "POST";
    public static final int MSG_ERR = -1;
    public static final int MSG_OK = 1;
    public static final String RESULT_CONTENT = "content";
    public static final String RESULT_KEY = "ret";
    private static final String TAG = "ANetBridge";
    private Context mContext = Mtop.instance(null).d.e;
    private Handler mHandler = new Handler(Looper.getMainLooper()) { // from class: com.taobao.mtop.wvplugin.ANetBridge.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            Bundle data = message.getData();
            WVResult wVResult = new WVResult();
            wVResult.addData(ANetBridge.HTTP_STATUS_CODE, String.valueOf(data.getInt(ANetBridge.HTTP_STATUS_CODE, 0)));
            String string = data.getString("status");
            if (TextUtils.isEmpty(string)) {
                wVResult.addData("status", string);
            }
            int i = message.what;
            if (i == -1) {
                wVResult.addData(ANetBridge.RESULT_KEY, new JSONArray().put(MtopWVPlugin.FAIL));
                ANetBridge.this.mJsContext.error(wVResult);
            } else if (i == 1) {
                wVResult.addData(ANetBridge.RESULT_KEY, new JSONArray().put("HY_SUCCESS"));
                wVResult.addData("content", data.getString("content"));
                ANetBridge.this.mJsContext.success(wVResult);
            }
        }
    };
    private WVCallBackContext mJsContext;

    public class NetworkListener implements c, e {
        private ByteArrayOutputStream outStream;

        private NetworkListener() {
            this.outStream = new ByteArrayOutputStream();
        }

        public void onDataReceived(h hVar, Object obj) {
            this.outStream.write(hVar.getBytedata(), 0, hVar.getSize());
        }

        public void onFinished(g gVar, Object obj) {
            Message messageObtainMessage = ANetBridge.this.mHandler.obtainMessage();
            Bundle bundle = new Bundle();
            try {
                if (gVar.getHttpCode() > 0) {
                    messageObtainMessage.what = 1;
                    bundle.putString("content", new String(this.outStream.toByteArray(), ANetBridge.DEFAULT_CHARSET));
                } else {
                    messageObtainMessage.what = -1;
                }
            } catch (UnsupportedEncodingException unused) {
                TBSdkLog.d(ANetBridge.TAG, null, ANetBridge.ERR_BYTEARRAY_2_STRING);
            }
            bundle.putInt(ANetBridge.HTTP_STATUS_CODE, gVar.getHttpCode());
            bundle.putString("status", gVar.getDesc());
            messageObtainMessage.setData(bundle);
            ANetBridge.this.mHandler.sendMessage(messageObtainMessage);
        }
    }

    private j parseParams(String str) {
        byte[] bytes;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString(KEY_URL);
            String string2 = jSONObject.getString("method");
            j jVar = new j(string);
            jVar.d = string2;
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(KEY_HEADER);
            if (jSONObjectOptJSONObject != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    String string3 = jSONObjectOptJSONObject.getString(next);
                    if (!TextUtils.isEmpty(next) && !TextUtils.isEmpty(string3)) {
                        jVar.addHeader(next, string3);
                    }
                }
            }
            if ("POST".equals(string2)) {
                String string4 = jSONObject.getString("data");
                if (!c3.c(string4)) {
                    try {
                        bytes = string4.getBytes(DEFAULT_CHARSET);
                    } catch (UnsupportedEncodingException e) {
                        e.printStackTrace();
                        bytes = null;
                    }
                    if (bytes != null) {
                        jVar.h = new ByteArrayEntry(bytes);
                    }
                }
            }
            return jVar;
        } catch (JSONException unused) {
            TBSdkLog.d(TAG, null, ERR_PARSE_PARAM + str);
            return null;
        }
    }

    public void sendRequest(WVCallBackContext wVCallBackContext, String str) {
        if (TBSdkLog.a) {
            TBSdkLog.b(TAG, null, "Send Params: " + str);
        }
        this.mJsContext = wVCallBackContext;
        j params = parseParams(str);
        if (params == null) {
            this.mHandler.sendEmptyMessage(-1);
        }
        new a(this.mContext, 1).a(params, (Object) null, new NetworkListener());
    }
}
