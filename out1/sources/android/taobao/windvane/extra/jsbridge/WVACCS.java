package android.taobao.windvane.extra.jsbridge;

import android.content.Context;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.taobao.windvane.webview.h;
import android.text.TextUtils;
import c1.n;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.taobao.accs.ACCSManager;
import java.lang.ref.WeakReference;
import java.net.URL;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import z0.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class WVACCS extends WVApiPlugin {
    private static final String serviceClassName = "android.taobao.windvane.extra.jsbridge.WVACCSService";
    private static final String serviceIdDefault = "windvane";
    private ArrayList<String> serviceIdList = new ArrayList<>();

    public static class a implements z0.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WeakReference<h> f283a;

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // z0.b
        public final z0.c onEvent(int i10, z0.a aVar, Object... objArr) {
            h hVar = this.f283a.get();
            if (hVar != null) {
                switch (i10) {
                    case 5001:
                        String str = (String) objArr[0];
                        String str2 = new String((byte[]) objArr[1]);
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("serviceId", str);
                            jSONObject.put("resultData", str2);
                            hVar.fireEvent("WV.Event.ACCS.OnData", jSONObject.toString());
                            if (n.e()) {
                                n.f();
                            }
                        } catch (Throwable unused) {
                        }
                        break;
                    case 5002:
                        hVar.fireEvent("WV.Event.ACCS.OnConnected", "{}");
                        if (n.e()) {
                            n.g();
                            return null;
                        }
                        break;
                    case 5003:
                        hVar.fireEvent("WV.Event.ACCS.OnDisConnected", "{}");
                        if (n.e()) {
                            n.g();
                            return null;
                        }
                        break;
                }
            } else if (n.e()) {
                n.g();
                return null;
            }
            return null;
        }
    }

    private void bindService(WVCallBackContext wVCallBackContext, String str) {
        String strOptString;
        try {
            strOptString = new JSONObject(str).optString("serviceId", CodeInputView.EMPTY_TEXT);
        } catch (JSONException unused) {
            wVCallBackContext.error(new WVResult(WVResult.PARAM_ERR));
            strOptString = null;
        }
        if (TextUtils.isEmpty(strOptString)) {
            wVCallBackContext.error(new WVResult(WVResult.PARAM_ERR));
            return;
        }
        if (this.serviceIdList == null) {
            try {
                ArrayList<String> arrayList = new ArrayList<>();
                this.serviceIdList = arrayList;
                arrayList.add(serviceIdDefault);
                ACCSManager.registerSerivce(this.mContext.getApplicationContext(), serviceIdDefault, serviceClassName);
            } catch (Exception unused2) {
            }
        }
        if (this.serviceIdList.contains(strOptString)) {
            wVCallBackContext.success();
        } else {
            if (this.mContext == null) {
                wVCallBackContext.error();
                return;
            }
            this.serviceIdList.add(strOptString);
            ACCSManager.registerSerivce(this.mContext.getApplicationContext(), strOptString, serviceClassName);
            wVCallBackContext.success();
        }
    }

    private void connectionState(WVCallBackContext wVCallBackContext, String str) {
        WVResult wVResult = new WVResult();
        try {
            if (ACCSManager.getChannelState(this.mContext) == null) {
                wVResult.addData(AHEScrollableLayout.MSG_PROPERTY_status, "false");
                wVCallBackContext.error();
            }
        } catch (Exception unused) {
            wVResult.addData(AHEScrollableLayout.MSG_PROPERTY_status, "false");
            wVCallBackContext.error();
        }
        wVResult.addData(AHEScrollableLayout.MSG_PROPERTY_status, "true");
        wVCallBackContext.success(wVResult);
    }

    private void init(Context context) {
        d dVarC = d.c();
        h hVar = this.mWebView;
        a aVar = new a();
        aVar.f283a = new WeakReference<>(hVar);
        dVarC.a(aVar);
    }

    private void setData(WVCallBackContext wVCallBackContext, String str) {
        String strOptString;
        ACCSManager.AccsRequest accsRequest;
        URL url;
        String str2 = null;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString2 = jSONObject.optString("serviceId", CodeInputView.EMPTY_TEXT);
            try {
                if (TextUtils.isEmpty(strOptString2)) {
                    WVResult wVResult = new WVResult();
                    wVResult.addData("msg", "serviceId " + strOptString2 + " is not bind!");
                    wVCallBackContext.error(wVResult);
                    return;
                }
                String strOptString3 = jSONObject.optString("userId", CodeInputView.EMPTY_TEXT);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("options");
                strOptString = jSONObject.optString(AHEScrollableLayout.MSG_PROPERTY_data, CodeInputView.EMPTY_TEXT);
                try {
                    if (jSONObjectOptJSONObject == null) {
                        wVCallBackContext.error(new WVResult(WVResult.PARAM_ERR));
                        return;
                    }
                    String strOptString4 = jSONObjectOptJSONObject.optString("dataId", CodeInputView.EMPTY_TEXT);
                    String strOptString5 = jSONObjectOptJSONObject.optString("host", CodeInputView.EMPTY_TEXT);
                    String strOptString6 = jSONObjectOptJSONObject.optString("tag", CodeInputView.EMPTY_TEXT);
                    boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("isUnit", false);
                    int iOptInt = jSONObjectOptJSONObject.optInt("timeout", 0);
                    String strOptString7 = jSONObjectOptJSONObject.optString("target", CodeInputView.EMPTY_TEXT);
                    String strOptString8 = jSONObjectOptJSONObject.optString("businessId", CodeInputView.EMPTY_TEXT);
                    try {
                        url = new URL(strOptString5);
                    } catch (Exception unused) {
                        url = null;
                    }
                    accsRequest = new ACCSManager.AccsRequest(strOptString3, strOptString2, strOptString.getBytes(), strOptString4, strOptString7, url, strOptString8);
                    try {
                        accsRequest.setTag(strOptString6);
                        accsRequest.setIsUnitBusiness(zOptBoolean);
                        accsRequest.setTimeOut(iOptInt);
                    } catch (JSONException unused2) {
                        str2 = strOptString2;
                        wVCallBackContext.error(new WVResult(WVResult.PARAM_ERR));
                        strOptString2 = str2;
                    }
                    if (TextUtils.isEmpty(strOptString2) || TextUtils.isEmpty(strOptString) || accsRequest == null) {
                        wVCallBackContext.error(new WVResult(WVResult.PARAM_ERR));
                    } else {
                        ACCSManager.sendData(this.mContext, accsRequest);
                        wVCallBackContext.success();
                    }
                } catch (JSONException unused3) {
                    accsRequest = null;
                }
            } catch (JSONException unused4) {
                strOptString = null;
                accsRequest = null;
            }
        } catch (JSONException unused5) {
            strOptString = null;
            accsRequest = null;
        }
    }

    private void unBindService(WVCallBackContext wVCallBackContext, String str) {
        String strOptString;
        try {
            strOptString = new JSONObject(str).optString("serviceId", CodeInputView.EMPTY_TEXT);
        } catch (JSONException unused) {
            wVCallBackContext.error(new WVResult(WVResult.PARAM_ERR));
            strOptString = null;
        }
        if (TextUtils.isEmpty(strOptString)) {
            wVCallBackContext.error(new WVResult(WVResult.PARAM_ERR));
            return;
        }
        if (this.serviceIdList == null) {
            this.serviceIdList = new ArrayList<>();
        }
        if (!this.serviceIdList.contains(strOptString)) {
            wVCallBackContext.success();
        } else {
            if (this.mContext == null) {
                wVCallBackContext.error();
                return;
            }
            this.serviceIdList.remove(strOptString);
            ACCSManager.unregisterService(this.mContext.getApplicationContext(), strOptString);
            wVCallBackContext.success();
        }
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        if ("bindService".equals(str)) {
            bindService(wVCallBackContext, str2);
            return true;
        }
        if ("unBindService".equals(str)) {
            unBindService(wVCallBackContext, str2);
            return true;
        }
        if ("setData".equals(str)) {
            setData(wVCallBackContext, str2);
            return true;
        }
        if (!"connectionState".equals(str)) {
            return false;
        }
        connectionState(wVCallBackContext, str2);
        return true;
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public void initialize(Context context, h hVar) {
        super.initialize(context, hVar);
        init(context);
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public void onDestroy() {
        if (this.mContext != null && this.serviceIdList != null) {
            for (int i10 = 0; i10 < this.serviceIdList.size(); i10++) {
                ACCSManager.unregisterService(this.mContext.getApplicationContext(), this.serviceIdList.get(i10));
            }
            this.serviceIdList.clear();
            this.serviceIdList = null;
        }
        super.onDestroy();
    }
}
