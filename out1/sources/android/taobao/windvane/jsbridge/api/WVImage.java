package android.taobao.windvane.jsbridge.api;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.text.TextUtils;
import c1.i;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class WVImage extends WVApiPlugin {

    public class a implements i.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ WVCallBackContext f516a;

        public a(WVCallBackContext wVCallBackContext) {
            this.f516a = wVCallBackContext;
        }

        @Override // c1.i.b
        public final void error(String str) {
            this.f516a.error(android.taobao.windvane.jsbridge.api.a.b("msg", str));
        }

        @Override // c1.i.b
        public final void success() {
            this.f516a.success();
        }
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        if (!TextUtils.equals(str, "saveImage")) {
            return false;
        }
        try {
            String strOptString = new JSONObject(str2).optString("url", CodeInputView.EMPTY_TEXT);
            if (TextUtils.isEmpty(strOptString)) {
                return true;
            }
            i.f(this.mContext, strOptString, new a(wVCallBackContext));
            return true;
        } catch (JSONException e10) {
            WVResult wVResult = new WVResult();
            wVResult.addData("msg", e10.getMessage());
            wVCallBackContext.error(wVResult);
            return true;
        }
    }
}
