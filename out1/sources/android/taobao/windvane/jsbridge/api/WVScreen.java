package android.taobao.windvane.jsbridge.api;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.text.TextUtils;
import android.view.View;
import com.ahe.android.hybridengine.expression.ExepressionEvaluation.AHEDataParserDeviceLevel;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.io.File;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class WVScreen extends WVApiPlugin {
    private static final String TAG = "WVScreen";

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ WVCallBackContext f532a;

        public a(WVCallBackContext wVCallBackContext) {
            this.f532a = wVCallBackContext;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f532a.error(android.taobao.windvane.jsbridge.api.a.b("msg", "no permission"));
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ WVCallBackContext f533a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f534b;

        public b(WVCallBackContext wVCallBackContext, String str) {
            this.f533a = wVCallBackContext;
            this.f534b = str;
        }

        @Override // java.lang.Runnable
        public final void run() throws Throwable {
            WVScreen.this.capture(this.f533a, this.f534b);
        }
    }

    public void capture(WVCallBackContext wVCallBackContext, String str) throws Throwable {
        String strOptString;
        String strOptString2;
        boolean zOptBoolean;
        long j10;
        long j11;
        long jCapture;
        WVResult wVResult = new WVResult();
        int i10 = 50;
        if (TextUtils.isEmpty(str)) {
            strOptString = CodeInputView.EMPTY_TEXT;
            strOptString2 = "app";
            j10 = 10240;
            j11 = 10240;
            zOptBoolean = true;
        } else {
            try {
                JSONObject jSONObject = new JSONObject(str);
                strOptString = jSONObject.optString("inAlbum", "false");
                strOptString2 = jSONObject.optString("type", "view");
                long jOptLong = jSONObject.optLong("maxShortSide", 10240L);
                long jOptLong2 = jSONObject.optLong("maxLongSide", 10240L);
                int iOptInt = jSONObject.optInt("quality", 50);
                if (iOptInt <= 100 && iOptInt >= 0) {
                    i10 = iOptInt;
                }
                zOptBoolean = jSONObject.optBoolean("compress", true);
                j10 = jOptLong2;
                j11 = jOptLong;
            } catch (Exception e10) {
                wVResult.addData("msg", "param error: [" + e10.getMessage() + "]");
                wVCallBackContext.error(wVResult);
                return;
            }
        }
        boolean z10 = !"false".equals(strOptString);
        try {
            if (strOptString2.equals("app")) {
                jCapture = ScreenCaptureUtil.captureByActivty((Activity) getContext(), z10, i10, j10, j11, zOptBoolean);
            } else {
                try {
                    jCapture = ScreenCaptureUtil.capture(this.mWebView.getView(), z10, i10, j10, j11, zOptBoolean);
                } catch (Exception unused) {
                    wVCallBackContext.error();
                    return;
                }
            }
            String virtualPath = WVUtils.getVirtualPath(Long.valueOf(jCapture));
            wVResult.addData("url", virtualPath);
            wVResult.addData("localPath", android.taobao.windvane.cache.a.b().a(true) + File.separator + c1.d.b(virtualPath));
            wVCallBackContext.success(wVResult);
        } catch (Exception unused2) {
        }
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) throws Throwable {
        if (!"capture".equals(str)) {
            if ("getOrientation".equals(str)) {
                getOrientation(wVCallBackContext, str2);
                return true;
            }
            if (!"setOrientation".equals(str)) {
                return false;
            }
            setOrientation(wVCallBackContext, str2);
            return true;
        }
        Context context = this.mContext;
        if (context == null) {
            return true;
        }
        if (Build.VERSION.SDK_INT >= 30) {
            capture(wVCallBackContext, str2);
            return true;
        }
        x0.b.a aVarA = x0.b.a(context, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"});
        aVarA.f16844c = new b(wVCallBackContext, str2);
        aVarA.f16845d = new a(wVCallBackContext);
        aVarA.a();
        return true;
    }

    public void getOrientation(WVCallBackContext wVCallBackContext, String str) {
        WVResult wVResult = new WVResult();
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
            wVResult.addData("error", "Context must be Activty!");
            wVCallBackContext.error(wVResult);
            return;
        }
        int requestedOrientation = ((Activity) getContext()).getRequestedOrientation();
        wVResult.addData("orientation", requestedOrientation == 0 ? "landscape" : requestedOrientation == 1 ? "portrait" : AHEDataParserDeviceLevel.PARAM_LEVEL_UNKNOWN);
        wVCallBackContext.success(wVResult);
    }

    public void setOrientation(WVCallBackContext wVCallBackContext, String str) {
        new WVResult();
        boolean zIsEmpty = TextUtils.isEmpty(str);
        String strOptString = CodeInputView.EMPTY_TEXT;
        if (!zIsEmpty) {
            try {
                strOptString = new JSONObject(str).optString("orientation", CodeInputView.EMPTY_TEXT);
            } catch (Exception unused) {
                wVCallBackContext.error(new WVResult(WVResult.PARAM_ERR));
            }
        }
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
            wVResult.addData("error", "Context must be Activty!");
            wVCallBackContext.error(wVResult);
            return;
        }
        Activity activity = (Activity) getContext();
        if (strOptString.equals("landscape") || strOptString.equals("landscapeRight")) {
            activity.setRequestedOrientation(0);
        } else if (strOptString.equals("landscapeLeft")) {
            activity.setRequestedOrientation(8);
        } else if (strOptString.equals("portrait") || strOptString.equals("default")) {
            activity.setRequestedOrientation(1);
        } else if (strOptString.equals("portraitUpsideDown")) {
            activity.setRequestedOrientation(9);
        } else {
            if (!strOptString.equals("auto")) {
                wVCallBackContext.error();
                return;
            }
            activity.setRequestedOrientation(4);
        }
        wVCallBackContext.success();
    }
}
