package android.taobao.windvane.jsbridge.api;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.text.TextUtils;
import android.view.View;
import c1.n;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class WVUIActionSheet extends WVApiPlugin {
    private static final String TAG = "WVUIActionSheet";
    private String _index;
    private android.taobao.windvane.view.c mPopupWindowController;
    private WVCallBackContext mCallback = null;
    private View.OnClickListener popupClickListener = new a();

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            WVResult wVResult = new WVResult();
            wVResult.addData("type", (String) view.getTag());
            WVUIActionSheet wVUIActionSheet = WVUIActionSheet.this;
            wVResult.addData("_index", wVUIActionSheet._index);
            if (n.e()) {
                n.a();
            }
            wVUIActionSheet.mPopupWindowController.a();
            wVResult.setSuccess();
            wVUIActionSheet.mCallback.success(wVResult);
            wVUIActionSheet.mCallback.fireEvent("wv.actionsheet", wVResult.toJsonString());
        }
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        if (!"show".equals(str)) {
            return false;
        }
        show(wVCallBackContext, str2);
        return true;
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public void onDestroy() {
        this.mCallback = null;
    }

    public synchronized void show(WVCallBackContext wVCallBackContext, String str) {
        String str2;
        String[] strArr;
        String[] strArr2 = null;
        if (TextUtils.isEmpty(str)) {
            str2 = null;
            strArr = null;
        } else {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String strOptString = jSONObject.optString("title");
                this._index = jSONObject.optString("_index");
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("buttons");
                if (jSONArrayOptJSONArray != null) {
                    if (jSONArrayOptJSONArray.length() > 8) {
                        n.h();
                        WVResult wVResult = new WVResult();
                        wVResult.setResult(WVResult.PARAM_ERR);
                        wVResult.addData("msg", "ActionSheet is too long. limit 8");
                        wVCallBackContext.error(wVResult);
                        return;
                    }
                    strArr2 = new String[jSONArrayOptJSONArray.length()];
                    for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                        strArr2[i10] = jSONArrayOptJSONArray.optString(i10);
                    }
                }
                str2 = strOptString;
                strArr = strArr2;
            } catch (JSONException unused) {
                n.g();
                WVResult wVResult2 = new WVResult();
                wVResult2.setResult(WVResult.PARAM_ERR);
                wVCallBackContext.error(wVResult2);
                return;
            }
        }
        this.mCallback = wVCallBackContext;
        try {
            android.taobao.windvane.view.c cVar = new android.taobao.windvane.view.c(this.mContext, this.mWebView.getView(), str2, strArr, this.popupClickListener, null);
            this.mPopupWindowController = cVar;
            cVar.b();
            n.a();
        } catch (Exception e10) {
            e10.getMessage();
            n.h();
            WVResult wVResult3 = new WVResult();
            wVResult3.addData("errMsg", e10.getMessage());
            wVCallBackContext.error(wVResult3);
        }
    }
}
