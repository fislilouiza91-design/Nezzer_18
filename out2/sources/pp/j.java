package pp;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.utils.v;
import com.uc.webview.export.WebView;
import com.uc.webview.export.extension.INetworkDelegate;
import java.util.Map;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j extends INetworkDelegate {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final boolean a(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-758583025")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-758583025", new Object[]{this, map})).booleanValue();
        }
        return kotlin.jvm.internal.i.a(map != null ? map.get("uc-res-type") : null, "0");
    }

    public final void onBeforeSendRequest(@Nullable WebView webView, @NotNull INetworkDelegate.IRequestData iRequestData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "970383466")) {
            iSurgeon.surgeon$dispatch("970383466", new Object[]{this, webView, iRequestData});
            return;
        }
        kotlin.jvm.internal.i.f(iRequestData, "request");
        if (a(iRequestData.getExtraInfo())) {
            try {
                i.a aVar = i.a.a;
                String url = iRequestData.getUrl();
                kotlin.jvm.internal.i.e(url, "request.url");
                aVar.d(url);
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
    }

    public final void onCompleted(@Nullable WebView webView, @Nullable String str, @Nullable Map<String, String> map) {
        as.m webviewMonitorInfo;
        k0.g gVarF;
        JSONObject jSONObjectB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "403634569")) {
            iSurgeon.surgeon$dispatch("403634569", new Object[]{this, webView, str, map});
            return;
        }
        if (str == null) {
            return;
        }
        try {
            if (a(map)) {
                i.a.C0183a c0183aA = i.a.a.a(str);
                if (c0183aA != null && (webView instanceof cs.b) && (webviewMonitorInfo = ((cs.b) webView).getWebviewMonitorInfo()) != null && (gVarF = webviewMonitorInfo.f()) != null && (jSONObjectB = gVarF.b()) != null) {
                    jSONObjectB.put("ssrDocTime", String.valueOf(c0183aA.b()));
                    jSONObjectB.put("docResponseEnd", String.valueOf(v.a()));
                }
                Result.constructor-impl(kotlin.l.a);
            }
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void onError(@Nullable WebView webView, @Nullable String str, int i, @Nullable Map<String, String> map) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "335590107")) {
            iSurgeon.surgeon$dispatch("335590107", new Object[]{this, webView, str, Integer.valueOf(i), map});
            return;
        }
        if (str != null) {
            try {
                i.a.a.b(str);
                obj = Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            Result.box-impl(obj);
        }
    }

    public final void onResponseReceived(@Nullable WebView webView, @NotNull INetworkDelegate.IResponseData iResponseData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "27767032")) {
            iSurgeon.surgeon$dispatch("27767032", new Object[]{this, webView, iResponseData});
            return;
        }
        kotlin.jvm.internal.i.f(iResponseData, "response");
        try {
            i.a aVar = i.a.a;
            String url = iResponseData.getUrl();
            kotlin.jvm.internal.i.e(url, "response.url");
            aVar.c(url);
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }
}
