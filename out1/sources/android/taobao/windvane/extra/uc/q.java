package android.taobao.windvane.extra.uc;

import android.taobao.windvane.embed.BaseEmbedView;
import android.taobao.windvane.embed.Empty;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import com.ahe.android.hybridengine.widget.AHERecyclerLayout;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.uc.webview.export.WebView;
import com.uc.webview.export.extension.EmbedViewConfig;
import com.uc.webview.export.extension.IEmbedView;
import com.uc.webview.export.extension.IEmbedViewContainer;
import com.uc.webview.export.extension.UCClient;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class q extends UCClient {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.taobao.windvane.webview.h f430a;

    public class a implements ValueCallback<Object> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ WVUCWebView f431a;

        public a(WVUCWebView wVUCWebView) {
            this.f431a = wVUCWebView;
        }

        @Override // android.webkit.ValueCallback
        public final void onReceiveValue(Object obj) {
            String str;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-673971601")) {
                iSurgeon.surgeon$dispatch("-673971601", new Object[]{this, obj});
                return;
            }
            WVUCWebView wVUCWebView = this.f431a;
            w wVar = wVUCWebView.webViewClient;
            if (wVar == null) {
                str = "unknow";
            } else {
                str = wVar.crashCount != 0 ? "Recover_Success" : "R_Success";
            }
            if (obj instanceof Integer) {
                int iIntValue = ((Integer) obj).intValue();
                if (q0.o.getWvMonitorInterface() != null) {
                    q0.o.getWvMonitorInterface().commitRenderType(wVUCWebView.getUrl(), str, iIntValue);
                }
                c1.n.f();
            }
        }
    }

    public q(android.taobao.windvane.webview.h hVar) {
        this.f430a = hVar;
    }

    public final String getCachedFilePath(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1546354")) {
            return (String) iSurgeon.surgeon$dispatch("1546354", new Object[]{this, str});
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x008e  */
    /* JADX WARN: Code duplicated, block: B:35:0x0092  */
    public final IEmbedView getEmbedView(EmbedViewConfig embedViewConfig, IEmbedViewContainer iEmbedViewContainer) {
        BaseEmbedView baseEmbedView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "698893013")) {
            return (IEmbedView) iSurgeon.surgeon$dispatch("698893013", new Object[]{this, embedViewConfig, iEmbedViewContainer});
        }
        Map map = embedViewConfig.mObjectParam;
        boolean zContainsKey = map.containsKey("viewType");
        android.taobao.windvane.webview.h hVar = this.f430a;
        if (zContainsKey) {
            String str = (String) map.get("viewType");
            String str2 = map.containsKey("bridgeId") ? (String) map.get("bridgeId") : CodeInputView.EMPTY_TEXT;
            android.taobao.windvane.embed.b.a aVar = (android.taobao.windvane.embed.b.a) android.taobao.windvane.embed.b.f280a.get(str);
            if (aVar == null) {
                c1.n.g();
            } else {
                try {
                    ClassLoader classLoader = aVar.f282b;
                    String str3 = aVar.f281a;
                    Class<?> cls = classLoader == null ? Class.forName(str3) : classLoader.loadClass(str3);
                    if (cls == null || !BaseEmbedView.class.isAssignableFrom(cls)) {
                        c1.n.g();
                    } else {
                        baseEmbedView = (BaseEmbedView) cls.newInstance();
                        if (!baseEmbedView.init(str2, str, hVar, embedViewConfig)) {
                            baseEmbedView.getViewType();
                            c1.n.g();
                        }
                        if (baseEmbedView == null) {
                            iEmbedViewContainer.setOnParamChangedListener(baseEmbedView);
                            iEmbedViewContainer.setOnStateChangedListener(baseEmbedView);
                            iEmbedViewContainer.setOnVisibilityChangedListener(baseEmbedView);
                            return baseEmbedView;
                        }
                        c1.n.g();
                    }
                } catch (Exception e10) {
                    e10.getMessage();
                    c1.n.g();
                }
            }
            baseEmbedView = null;
            if (baseEmbedView == null) {
                iEmbedViewContainer.setOnParamChangedListener(baseEmbedView);
                iEmbedViewContainer.setOnStateChangedListener(baseEmbedView);
                iEmbedViewContainer.setOnVisibilityChangedListener(baseEmbedView);
                return baseEmbedView;
            }
            c1.n.g();
        } else {
            c1.n.g();
        }
        Empty empty = new Empty();
        empty.init(CodeInputView.EMPTY_TEXT, AHERecyclerLayout.LOAD_MORE_EMPTY, hVar, null);
        return empty;
    }

    public void onWebViewEvent(WebView webView, int i10, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1080953422")) {
            iSurgeon.surgeon$dispatch("-1080953422", new Object[]{this, webView, Integer.valueOf(i10), obj});
            return;
        }
        if (i10 == 9) {
            try {
                Integer num = (Integer) obj;
                String url = webView.getUrl();
                if (!TextUtils.isEmpty(url)) {
                    q0.a.commitEmptyPage(url, "TYPEB_" + num.toString());
                } else if (webView instanceof WVUCWebView) {
                    String currentUrl = ((WVUCWebView) webView).getCurrentUrl();
                    if (!TextUtils.isEmpty(currentUrl)) {
                        q0.a.commitEmptyPage(currentUrl, "TYPEA_" + num.toString());
                    }
                }
            } catch (Throwable unused) {
            }
        } else if (i10 == 107) {
            c1.n.f();
            if ((webView instanceof WVUCWebView) && webView.getUCExtension() != null) {
                webView.getUCExtension().getCoreStatus(1, new a((WVUCWebView) webView));
            }
        }
        super.onWebViewEvent(webView, i10, obj);
    }
}
