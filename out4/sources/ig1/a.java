package ig1;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.taobao.windvane.extra.uc.WVUCWebView;
import android.taobao.windvane.extra.uc.t;
import android.taobao.windvane.extra.uc.w;
import android.text.TextUtils;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.k;
import com.alibaba.fastjson.JSONObject;
import com.etao.feimagesearch.model.IrpParamModel;
import com.google.android.gms.internal.fido.d0;
import com.taobao.android.muise_sdk.IMUSRenderListener;
import com.taobao.android.muise_sdk.MUSInstance;
import com.taobao.android.muise_sdk.MUSInstanceFactory;
import com.taobao.android.searchbaseframe.xsl.page.uikit.XslPageLayout;
import com.taobao.weex.IWXRenderListener;
import com.taobao.weex.WXSDKInstance;
import com.taobao.weex.common.WXRenderStrategy;
import com.taobao.weex.ui.component.WXComponent;
import com.taobao.weex.ui.view.listview.WXRecyclerView;
import com.uc.webview.export.WebView;
import hg1.g;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    public FrameLayout a;
    public Activity b;
    public WXSDKInstance c;
    public WVUCWebView d;
    public MUSInstance e;
    public String f;

    @Nullable
    public InterfaceC0089a g;
    public boolean h;
    public boolean i;
    public boolean j;

    @Nullable
    public JSONObject k;

    /* JADX INFO: renamed from: ig1.a$a, reason: collision with other inner class name */
    public interface InterfaceC0089a {
    }

    public class b implements IWXRenderListener {
    }

    public class c extends t {
        public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            if (consoleMessage != null) {
                consoleMessage.message();
            }
            return super.onConsoleMessage(consoleMessage);
        }
    }

    public class d extends w {
        public d(Context context) {
            super(context);
        }

        public final void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            InterfaceC0089a interfaceC0089a = a.this.g;
            if (interfaceC0089a != null) {
                interfaceC0089a.getClass();
            }
        }

        public final void onReceivedError(WebView webView, int i, String str, String str2) {
            super.onReceivedError(webView, i, str, str2);
            xf1.e.b(str, "errorCode=" + i + " description=" + str);
            if (a.this.g != null) {
                String.valueOf(i);
            }
        }

        public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
            String itemidFromUrl = IrpParamModel.getItemidFromUrl(str);
            if (super.shouldOverrideUrlLoading(webView, str)) {
                return true;
            }
            LinkedList linkedList = wf1.a.a;
            boolean zIsEmpty = TextUtils.isEmpty(str);
            a aVar = a.this;
            if (!zIsEmpty) {
                Iterator it = wf1.a.a.iterator();
                while (it.hasNext()) {
                    if (str.startsWith((String) it.next())) {
                        if (TextUtils.isEmpty(itemidFromUrl)) {
                            break;
                        }
                        d0.a.c(aVar.b, str, itemidFromUrl);
                        return true;
                    }
                }
            }
            d0.a.a(aVar.b, str);
            return true;
        }
    }

    public class e implements IMUSRenderListener {
    }

    public final void a() {
        this.a.removeAllViews();
        WXSDKInstance wXSDKInstance = this.c;
        if (wXSDKInstance != null) {
            if (!wXSDKInstance.isDestroy()) {
                this.c.destroy();
            }
            this.c = null;
        }
        MUSInstance mUSInstance = this.e;
        if (mUSInstance != null && !mUSInstance.isDestroyed()) {
            this.e.destroy();
            this.e = null;
        }
        WVUCWebView wVUCWebView = this.d;
        if (wVUCWebView != null) {
            wVUCWebView.coreDestroy();
            this.d = null;
        }
    }

    public final void b(String str, String str2, String str3, boolean z) {
        a();
        this.f = str2;
        if (!TextUtils.isEmpty(str) && !z) {
            c(str, str3);
            return;
        }
        if (TextUtils.isEmpty(this.f)) {
            return;
        }
        WXSDKInstance wXSDKInstance = this.c;
        if (wXSDKInstance != null && !wXSDKInstance.isDestroy()) {
            this.c.destroy();
        }
        this.c = null;
        Activity activity = this.b;
        WVUCWebView wVUCWebView = new WVUCWebView(activity);
        this.d = wVUCWebView;
        wVUCWebView.setWebChromeClient(new c(activity));
        this.d.setWebViewClient(new d(activity));
        this.d.loadUrl(this.f);
        this.a.addView(this.d);
    }

    public final void c(String str, String str2) {
        if (!this.j) {
            WXSDKInstance wXSDKInstance = new WXSDKInstance(this.b);
            this.c = wXSDKInstance;
            wXSDKInstance.registerRenderListener(new b());
            this.c.renderByUrl(str2, str, k.b("bundleUrl", str2), (String) null, WXRenderStrategy.APPEND_ASYNC);
            return;
        }
        MUSInstance mUSInstanceCreateInstance = MUSInstanceFactory.getInstance().createInstance(this.b);
        this.e = mUSInstanceCreateInstance;
        mUSInstanceCreateInstance.registerRenderListener(new e());
        JSONObject jSONObject = new JSONObject();
        if (!TextUtils.isEmpty(str2)) {
            try {
                Uri uri = Uri.parse(str2);
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                if (queryParameterNames != null) {
                    for (String str3 : queryParameterNames) {
                        jSONObject.put(str3, uri.getQueryParameter(str3));
                    }
                }
            } catch (Exception unused) {
            }
        }
        this.k = jSONObject;
        this.e.renderByUrl(IrpParamModel.DEFAULT_MUISE_URL, str2, jSONObject, (Map) null);
        this.a.removeAllViews();
        this.a.addView(this.e.getRenderRoot());
    }

    public final boolean d() {
        XslPageLayout xslPageLayout;
        View renderRoot = this.e.getRenderRoot();
        if (renderRoot == null || !this.j || ((this.c == null && this.e == null) || (xslPageLayout = (XslPageLayout) g.a(renderRoot, XslPageLayout.class)) == null)) {
            return false;
        }
        return xslPageLayout.isReachTop();
    }

    public final void e(String str) {
        if (this.e != null) {
            this.e.refresh(android.taobao.windvane.jsbridge.api.b.b("scene", "regionUpdated", "region", str), (Map) null);
        }
    }

    public final boolean f() {
        View realView;
        View childAt;
        WXComponent rootComponent = this.c.getRootComponent();
        if (rootComponent != null && (realView = rootComponent.getRealView()) != null) {
            if (!this.i || (this.c == null && this.e == null)) {
                WXRecyclerView wXRecyclerView = (WXRecyclerView) g.a(realView, WXRecyclerView.class);
                if (wXRecyclerView != null && (childAt = wXRecyclerView.getLayoutManager().getChildAt(0)) != null && wXRecyclerView.getChildViewHolder(childAt).getLayoutPosition() == 0) {
                    return true;
                }
            } else {
                XslPageLayout xslPageLayout = (XslPageLayout) g.a(realView, XslPageLayout.class);
                if (xslPageLayout != null) {
                    return xslPageLayout.isReachTop();
                }
            }
        }
        return false;
    }
}
