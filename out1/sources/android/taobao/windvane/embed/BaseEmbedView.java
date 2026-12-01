package android.taobao.windvane.embed;

import android.app.Activity;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.graphics.Bitmap;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.webview.h;
import android.text.TextUtils;
import android.view.View;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.uc.webview.export.extension.EmbedViewConfig;
import com.uc.webview.export.extension.IEmbedView;
import com.uc.webview.export.extension.IEmbedViewContainer;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class BaseEmbedView extends WVApiPlugin implements IEmbedView, IEmbedViewContainer.OnParamChangedListener, IEmbedViewContainer.OnStateChangedListener, IEmbedViewContainer.OnVisibilityChangedListener {
    Context context;
    public h webView;
    public View view = null;
    public EmbedViewConfig params = null;
    public String id = CodeInputView.EMPTY_TEXT;

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        return false;
    }

    public abstract View generateView(Context context);

    public Bitmap getSnapShot() {
        return null;
    }

    public View getView() {
        View view = this.view;
        if (view != null) {
            return view;
        }
        Context context = this.context;
        if (context == null) {
            return null;
        }
        View viewGenerateView = generateView(context);
        this.view = viewGenerateView;
        return viewGenerateView;
    }

    public abstract String getViewType();

    public boolean init(String str, String str2, h hVar, EmbedViewConfig embedViewConfig) {
        if (!str2.equals(getViewType()) || hVar == null) {
            return false;
        }
        hVar.addJsObject(TextUtils.isEmpty(str) ? "WVEmbedView" : a.c("WVEmbedView_", str), this);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("bridgeId", str);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        hVar.evaluateJavascript("javascript:window.WindVane&&window.WindVane.fireEvent('WVEmbed.Ready'," + jSONObject.toString() + ");");
        this.context = hVar.getContext();
        if (hVar.getContext() instanceof MutableContextWrapper) {
            this.context = ((MutableContextWrapper) hVar.getContext()).getBaseContext();
        }
        if (!(this.context instanceof Activity)) {
            this.context = null;
        }
        this.webView = hVar;
        this.params = embedViewConfig;
        return true;
    }

    public void onAttachedToWebView() {
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public void onDestroy() {
        this.view = null;
        this.context = null;
    }

    public void onDetachedFromWebView() {
    }

    public void onParamChanged(String[] strArr, String[] strArr2) {
    }

    public void onVisibilityChanged(int i10) {
    }
}
