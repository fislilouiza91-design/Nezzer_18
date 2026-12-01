package android.taobao.windvane.extra.uc.preRender;

import android.content.Context;
import android.net.Uri;
import android.taobao.windvane.extra.uc.preRender.PreRenderWebView;
import android.text.TextUtils;
import android.webkit.URLUtil;
import androidx.annotation.Keep;
import androidx.annotation.UiThread;
import c1.n;
import com.ahe.jscore.sdk.render.common.Constants;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.reflect.ParameterizedType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class BasePreInitManager<WebView extends PreRenderWebView> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f401a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f402b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Class<WebView> f403c;

    public BasePreInitManager() {
        new ArrayList();
        new HashMap();
        this.f402b = new HashMap();
        try {
            this.f403c = (Class) ((ParameterizedType) getClass().getGenericSuperclass()).getActualTypeArguments()[0];
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        Objects.toString(this.f403c);
    }

    @Keep
    @UiThread
    public WebView getPreRenderWebView(String str, Context context) {
        String str2;
        String str3;
        char c10;
        boolean zBooleanValue;
        boolean zBooleanValue2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1803921524")) {
            return (WebView) iSurgeon.surgeon$dispatch("-1803921524", new Object[]{this, str, context});
        }
        WebView webview = null;
        if (str != null && !str.isEmpty()) {
            "getPreRenderWebView for url: ".concat(str);
            n.g();
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1521415612")) {
                str2 = (String) iSurgeon2.surgeon$dispatch("1521415612", new Object[]{this, str});
            } else if (URLUtil.isHttpUrl(str) || URLUtil.isHttpsUrl(str)) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                str2 = InstrumentAPI.support(iSurgeon3, "1160300675") ? (String) iSurgeon3.surgeon$dispatch("1160300675", new Object[]{this, str}) : str.split(Constants.Prefix.COLOR_PREFIX)[0];
            } else {
                str2 = str;
            }
            HashMap map = this.f401a;
            PreRenderWebView preRenderWebView = (PreRenderWebView) map.get(str2);
            if (preRenderWebView != null) {
                str3 = CodeInputView.EMPTY_TEXT;
                break;
            }
            Uri uri = Uri.parse(str2);
            Iterator it = map.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    str3 = CodeInputView.EMPTY_TEXT;
                    break;
                }
                str3 = (String) ((Map.Entry) it.next()).getKey();
                Uri uri2 = Uri.parse(str3);
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "356159402")) {
                    c10 = 2;
                    zBooleanValue = ((Boolean) iSurgeon4.surgeon$dispatch("356159402", new Object[]{this, uri2, uri})).booleanValue();
                } else {
                    c10 = 2;
                    if (TextUtils.equals(uri2.getHost(), uri.getHost()) && TextUtils.equals(uri2.getPath(), uri.getPath())) {
                        zBooleanValue = true;
                    } else {
                        n.g();
                        zBooleanValue = false;
                    }
                }
                if (zBooleanValue) {
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon5, "560621553")) {
                        Object[] objArr = new Object[3];
                        objArr[0] = this;
                        objArr[1] = uri2;
                        objArr[c10] = uri;
                        zBooleanValue2 = ((Boolean) iSurgeon5.surgeon$dispatch("560621553", objArr)).booleanValue();
                    } else {
                        Set<String> queryParameterNames = uri2.getQueryParameterNames();
                        if (queryParameterNames == null || queryParameterNames.isEmpty()) {
                            zBooleanValue2 = true;
                        } else {
                            Set<String> queryParameterNames2 = uri.getQueryParameterNames();
                            if (queryParameterNames2 == null || queryParameterNames2.isEmpty()) {
                                n.g();
                            } else {
                                Iterator<String> it2 = queryParameterNames.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        String next = it2.next();
                                        String queryParameter = uri2.getQueryParameter(next);
                                        String queryParameter2 = uri.getQueryParameter(next);
                                        if (!TextUtils.equals(queryParameter, queryParameter2)) {
                                            try {
                                                JSONObject object = JSON.parseObject(queryParameter);
                                                JSONObject object2 = JSON.parseObject(queryParameter2);
                                                if (object2 != null && object != null) {
                                                    Iterator<String> it3 = object.keySet().iterator();
                                                    while (true) {
                                                        if (it3.hasNext()) {
                                                            String next2 = it3.next();
                                                            if (!TextUtils.equals(object.getString(next2), object2.getString(next2))) {
                                                                n.g();
                                                            }
                                                        } else {
                                                            continue;
                                                        }
                                                    }
                                                }
                                            } catch (Throwable unused) {
                                                n.g();
                                            }
                                        }
                                    } else {
                                        zBooleanValue2 = true;
                                    }
                                }
                            }
                            zBooleanValue2 = false;
                        }
                    }
                    if (!zBooleanValue2) {
                        break;
                    }
                    preRenderWebView = (PreRenderWebView) map.get(str3);
                    break;
                }
            }
            if (preRenderWebView != null && preRenderWebView.isPreRenderSuccess() && preRenderWebView.getExpireTime() >= System.currentTimeMillis()) {
                ScheduleProtocolCallback scheduleProtocolCallback = (ScheduleProtocolCallback) this.f402b.get(str3);
                new HashMap().put("fullUrl", str);
                if (scheduleProtocolCallback == null || scheduleProtocolCallback.a()) {
                    webview = (WebView) preRenderWebView;
                }
                if (webview != null) {
                    webview.setOuterContext(context);
                }
            }
        }
        return webview;
    }
}
