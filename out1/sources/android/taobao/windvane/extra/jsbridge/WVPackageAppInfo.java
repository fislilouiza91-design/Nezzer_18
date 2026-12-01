package android.taobao.windvane.extra.jsbridge;

import android.content.Context;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.taobao.windvane.webview.h;
import android.text.TextUtils;
import c1.n;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;
import z0.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class WVPackageAppInfo extends WVApiPlugin {
    private static final String TAG = "WVPackageAppInfo";

    public static class a implements z0.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WeakReference<h> f284a;

        @Override // z0.b
        public final z0.c onEvent(int i10, z0.a aVar, Object... objArr) {
            WeakReference<h> weakReference = this.f284a;
            if (weakReference.get() != null) {
                if (i10 == 6001) {
                    weakReference.get().fireEvent("WV.Event.Package.PreviewProgress", "{\"msg\":\"全部app安装完成\"}");
                    n.a();
                    return null;
                }
                switch (i10) {
                    case 6004:
                        Integer num = (Integer) objArr[0];
                        weakReference.get().fireEvent("WV.Event.Package.PreviewProgress", "{\"msg\":\"安装进度 : +" + num + "%\"}");
                        break;
                    case 6005:
                        weakReference.get().fireEvent("WV.Event.Package.PreviewProgress", "{\"msg\":\"解压状态 : " + objArr[0] + "\"}");
                        break;
                    case 6006:
                        weakReference.get().fireEvent("WV.Event.Package.PreviewProgress", "{\"msg\":\"校验结果 : " + objArr[0] + "\"}");
                        weakReference.get().fireEvent("WV.Event.Package.PreviewProgress", "{\"msg\":\"安装流程完成已安装seq : +" + objArr[1] + "\"}");
                        break;
                    case 6007:
                        weakReference.get().fireEvent("WV.Event.Package.PreviewProgress", "{\"msg\":\"安装失败 : " + objArr[0] + "\"}");
                        weakReference.get().fireEvent("WV.Event.Package.PreviewProgress", "{\"msg\":\"失败信息 : " + objArr[1] + "\"}");
                        break;
                }
            }
            return null;
        }
    }

    private void localPathForURL(WVCallBackContext wVCallBackContext, String str) {
        WVResult wVResult = new WVResult();
        try {
            String locPathByUrl = v0.c.getLocPathByUrl(new JSONObject(str).optString("url", CodeInputView.EMPTY_TEXT).replaceAll("^((?i)https:)?//", "http://"), false);
            if (TextUtils.isEmpty(locPathByUrl)) {
                wVResult.setResult(WVResult.FAIL);
                wVCallBackContext.error(wVResult);
            } else {
                wVResult.addData("localPath", locPathByUrl);
                wVCallBackContext.success(wVResult);
            }
        } catch (Exception unused) {
            n.g();
            wVResult.setResult(WVResult.PARAM_ERR);
            wVCallBackContext.error(wVResult);
        }
    }

    private void previewApp(WVCallBackContext wVCallBackContext, String str) {
    }

    private void readMemoryStatisitcs(WVCallBackContext wVCallBackContext, String str) {
        wVCallBackContext.success(new WVResult());
    }

    private void registerApp(WVCallBackContext wVCallBackContext, String str) {
        WVResult wVResult = new WVResult();
        try {
            String strOptString = new JSONObject(str).optString("appName");
            u0.a aVar = new u0.a();
            aVar.name = strOptString;
            aVar.isOptional = true;
            wVCallBackContext.success();
        } catch (JSONException unused) {
            n.g();
            wVResult.setResult(WVResult.PARAM_ERR);
            wVCallBackContext.error(wVResult);
        }
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        if ("localPathForURL".equals(str)) {
            localPathForURL(wVCallBackContext, str2);
            return true;
        }
        if ("registerApp".equals(str)) {
            registerApp(wVCallBackContext, str2);
            return true;
        }
        if ("previewApp".equals(str)) {
            previewApp(wVCallBackContext, str2);
            return true;
        }
        if (!"readMemoryStatisitcs".equals(str)) {
            return false;
        }
        readMemoryStatisitcs(wVCallBackContext, str2);
        return true;
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public void initialize(Context context, h hVar) {
        d dVarC = d.c();
        a aVar = new a();
        aVar.f284a = new WeakReference<>(hVar);
        dVarC.a(aVar);
        super.initialize(context, hVar);
    }
}
