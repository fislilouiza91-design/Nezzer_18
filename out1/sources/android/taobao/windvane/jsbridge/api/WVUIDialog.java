package android.taobao.windvane.jsbridge.api;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Application;
import android.content.Context;
import android.content.DialogInterface;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.text.TextUtils;
import android.view.View;
import c1.n;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class WVUIDialog extends WVApiPlugin {
    private static final String TAG = "WVUIDialog";
    private String _index;
    private String identifier;
    private WVCallBackContext mCallback = null;
    private String okBtnText = CodeInputView.EMPTY_TEXT;
    private String cancelBtnText = CodeInputView.EMPTY_TEXT;
    protected DialogInterface.OnClickListener confirmClickListener = new a();

    public class AlertListener implements DialogInterface.OnClickListener {
        public AlertListener() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            if (WVUIDialog.this.mCallback != null) {
                WVResult wVResult = new WVResult();
                if (!TextUtils.isEmpty(WVUIDialog.this.identifier)) {
                    wVResult.addData("identifier", WVUIDialog.this.identifier);
                }
                wVResult.setSuccess();
                if (WVUIDialog.this.mCallback != null) {
                    WVUIDialog.this.mCallback.fireEvent("WV.Event.Alert", wVResult.toJsonString());
                    WVUIDialog.this.mCallback.success(wVResult);
                }
            }
        }
    }

    public class a implements DialogInterface.OnClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i10) {
            String str;
            WVResult wVResult = new WVResult();
            WVUIDialog wVUIDialog = WVUIDialog.this;
            if (i10 == -1) {
                str = wVUIDialog.okBtnText;
            } else {
                str = i10 == -2 ? wVUIDialog.cancelBtnText : CodeInputView.EMPTY_TEXT;
            }
            wVResult.addData("type", str);
            wVResult.addData("_index", wVUIDialog._index);
            if (n.e()) {
                n.a();
            }
            wVResult.setSuccess();
            if (wVUIDialog.mCallback != null) {
                wVUIDialog.mCallback.fireEvent("wv.dialog", wVResult.toJsonString());
                wVUIDialog.mCallback.success(wVResult);
            }
        }
    }

    public synchronized void alert(WVCallBackContext wVCallBackContext, String str) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                builder.setTitle(jSONObject.optString("title", "提示"));
                builder.setMessage(jSONObject.optString("message"));
                this.okBtnText = jSONObject.optString("okbutton");
                this.identifier = jSONObject.optString("identifier");
                builder.setPositiveButton(this.okBtnText, new AlertListener());
            } catch (JSONException unused) {
                n.g();
                WVResult wVResult = new WVResult();
                wVResult.setResult(WVResult.PARAM_ERR);
                wVCallBackContext.error(wVResult);
                return;
            }
        }
        this.mCallback = wVCallBackContext;
        try {
            AlertDialog alertDialogCreate = builder.create();
            alertDialogCreate.setCanceledOnTouchOutside(false);
            alertDialogCreate.show();
        } catch (Throwable unused2) {
        }
        n.a();
    }

    public synchronized void confirm(WVCallBackContext wVCallBackContext, String str) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                builder.setTitle(jSONObject.optString("title", CodeInputView.EMPTY_TEXT));
                builder.setMessage(jSONObject.optString("message"));
                String strOptString = jSONObject.optString("okbutton");
                this.okBtnText = strOptString;
                builder.setPositiveButton(strOptString, this.confirmClickListener);
                String strOptString2 = jSONObject.optString("canclebutton");
                this.cancelBtnText = strOptString2;
                builder.setNegativeButton(strOptString2, this.confirmClickListener);
                this._index = jSONObject.optString("_index");
            } catch (JSONException unused) {
                n.g();
                WVResult wVResult = new WVResult();
                wVResult.setResult(WVResult.PARAM_ERR);
                wVCallBackContext.error(wVResult);
                return;
            }
        }
        this.mCallback = wVCallBackContext;
        try {
            AlertDialog alertDialogCreate = builder.create();
            alertDialogCreate.setCanceledOnTouchOutside(false);
            alertDialogCreate.show();
        } catch (Throwable unused2) {
        }
        n.a();
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        try {
            if (getContext() instanceof Application) {
                for (View view = this.mWebView.getView(); view != null && view.getParent() != null; view = (View) view.getParent()) {
                    Context context = ((View) view.getParent()).getContext();
                    if (context instanceof Activity) {
                        this.mContext = context;
                        break;
                    }
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        if (!(getContext() instanceof Activity)) {
            WVResult wVResult = new WVResult();
            wVResult.addData("error", "Context must be Activity!!!");
            wVCallBackContext.error(wVResult);
            return true;
        }
        this.mCallback = wVCallBackContext;
        if ("alert".equals(str)) {
            alert(wVCallBackContext, str2);
            return true;
        }
        if (!"confirm".equals(str)) {
            return false;
        }
        confirm(wVCallBackContext, str2);
        return true;
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public void onDestroy() {
        this.mCallback = null;
        this.cancelBtnText = CodeInputView.EMPTY_TEXT;
        this.okBtnText = CodeInputView.EMPTY_TEXT;
    }
}
