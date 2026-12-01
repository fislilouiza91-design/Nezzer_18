package e40;

import android.content.Context;
import android.taobao.windvane.extra.uc.WVUCWebView;
import android.taobao.windvane.webview.WVWebView;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.WebSettings;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyiadapter.view.PopLayerWebView;
import com.aliexpress.android.globalhouyiadapter.view.h5.plugin.PopLayerWVPlugin;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final HashMap a;

    static {
        HashMap map = new HashMap();
        a = map;
        map.put(ConsoleMessage.MessageLevel.TIP, 'v');
        map.put(ConsoleMessage.MessageLevel.LOG, 'i');
        map.put(ConsoleMessage.MessageLevel.WARNING, 'w');
        map.put(ConsoleMessage.MessageLevel.ERROR, 'e');
        map.put(ConsoleMessage.MessageLevel.DEBUG, 'd');
    }

    public static void a(Context context, PopLayerWebView popLayerWebView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-940887557")) {
            iSurgeon.surgeon$dispatch("-940887557", new Object[]{context, popLayerWebView});
            return;
        }
        WVWebView webView = popLayerWebView.getWebView();
        if (webView instanceof WVWebView) {
            WVWebView wVWebView = webView;
            wVWebView.setBackgroundColor(1);
            WebSettings settings = wVWebView.getSettings();
            settings.setJavaScriptEnabled(true);
            settings.setSavePassword(false);
            wVWebView.addJsObject("WVPopLayer", new PopLayerWVPlugin(popLayerWebView));
            View view = new View(context);
            view.setBackgroundColor(1);
            wVWebView.getWvUIModel().c(view);
            wVWebView.removeJavascriptInterface("searchBoxJavaBridge_");
            return;
        }
        if (popLayerWebView.getWebView() instanceof WVUCWebView) {
            WVUCWebView wVUCWebView = (WVUCWebView) webView;
            wVUCWebView.setBackgroundColor(0);
            com.uc.webview.export.WebSettings settings2 = wVUCWebView.getSettings();
            settings2.setJavaScriptEnabled(true);
            settings2.setSavePassword(false);
            wVUCWebView.addJsObject("WVPopLayer", new PopLayerWVPlugin(popLayerWebView));
            View view2 = new View(context);
            view2.setBackgroundColor(1);
            wVUCWebView.getWvUIModel().c(view2);
            popLayerWebView.setUseCacheMark(false);
            wVUCWebView.removeJavascriptInterface("searchBoxJavaBridge_");
            wVUCWebView.removeJavascriptInterface("accessibility");
            wVUCWebView.removeJavascriptInterface("accessibilityTraversal");
        }
    }
}
