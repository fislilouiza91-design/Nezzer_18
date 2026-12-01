package fs;

import android.content.Context;
import android.content.MutableContextWrapper;
import android.taobao.windvane.extra.uc.q;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import as.h;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.webview.base.WebviewFetchType;
import com.aliexpress.adc.webview.impl.uc.BaseUCWebview;
import com.uc.webview.export.WebView;
import com.uc.webview.export.extension.UCExtension;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d extends cs.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final BaseUCWebview f;
    public boolean g = false;

    public class a extends q {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ h b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(android.taobao.windvane.webview.h hVar, h hVar2) {
            super(hVar);
            this.b = hVar2;
        }

        public final void onGpuProcessGone(WebView webView, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-103440856")) {
                iSurgeon.surgeon$dispatch("-103440856", new Object[]{this, webView, Integer.valueOf(i)});
            } else {
                super/*com.uc.webview.export.extension.UCClient*/.onGpuProcessGone(webView, i);
            }
        }

        public final void onWebViewEvent(WebView webView, int i, Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1337118267")) {
                iSurgeon.surgeon$dispatch("-1337118267", new Object[]{this, webView, Integer.valueOf(i), obj});
                return;
            }
            super.onWebViewEvent(webView, i, obj);
            if (webView instanceof as.g) {
                this.b.i((as.g) webView, i, obj);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d(BaseUCWebview baseUCWebview) {
        this.f = baseUCWebview;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1809334819")) {
            iSurgeon.surgeon$dispatch("-1809334819", new Object[]{this});
        } else {
            baseUCWebview.setWvPerformance(getWebviewMonitorInfo().f());
            baseUCWebview.setLongClickable(false);
        }
    }

    @NonNull
    public final Context b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-528116570")) {
            return (Context) iSurgeon.surgeon$dispatch("-528116570", new Object[]{this});
        }
        Context context = this.f.getContext();
        return context instanceof MutableContextWrapper ? ((MutableContextWrapper) context).getBaseContext() : context;
    }

    @Override // as.i
    public final int getCoreScrollY() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-830516695")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-830516695", new Object[]{this})).intValue();
        }
        BaseUCWebview baseUCWebview = this.f;
        if (baseUCWebview.isDestroied()) {
            return 0;
        }
        return baseUCWebview.getCoreView().getScrollY();
    }

    @Override // as.i
    public final boolean isUCWeb() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-134462843")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-134462843", new Object[]{this})).booleanValue();
        }
        return this.f.getUCExtension() != null;
    }

    @Override // as.i
    public final void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1029073410")) {
            iSurgeon.surgeon$dispatch("1029073410", new Object[]{this});
            return;
        }
        try {
            if (!this.g) {
                this.g = true;
                getBridgeHolder().a();
                BaseUCWebview baseUCWebview = this.f;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1612218318")) {
                    iSurgeon2.surgeon$dispatch("1612218318", new Object[]{this});
                } else {
                    try {
                        if (!baseUCWebview.isDestroied()) {
                            baseUCWebview.destroy();
                        }
                    } catch (Throwable th) {
                        com.aliexpress.adc.utils.d.k(th);
                    }
                }
            }
        } catch (Throwable th2) {
            com.aliexpress.adc.utils.d.k(th2);
        }
    }

    @Override // as.i
    public final void setWebChromeClient(@Nullable as.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1176797557")) {
            iSurgeon.surgeon$dispatch("-1176797557", new Object[]{this, dVar});
        } else {
            if (dVar == null) {
                return;
            }
            BaseUCWebview baseUCWebview = this.f;
            baseUCWebview.setWebChromeClient(new c(dVar, baseUCWebview));
        }
    }

    @Override // as.i
    public final void setWebViewClient(@Nullable h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1197224843")) {
            iSurgeon.surgeon$dispatch("-1197224843", new Object[]{this, hVar});
            return;
        }
        if (hVar == null) {
            return;
        }
        BaseUCWebview baseUCWebview = this.f;
        UCExtension uCExtension = baseUCWebview.getUCExtension();
        if (uCExtension != null) {
            uCExtension.setClient(new a(baseUCWebview, hVar));
        }
        baseUCWebview.setWebViewClient(new g(b(), hVar, baseUCWebview));
    }

    @Override // cs.a, as.i
    public final void setWebviewFetchType(@NonNull WebviewFetchType webviewFetchType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1997276150")) {
            iSurgeon.surgeon$dispatch("-1997276150", new Object[]{this, webviewFetchType});
        } else {
            super.setWebviewFetchType(webviewFetchType);
        }
    }
}
