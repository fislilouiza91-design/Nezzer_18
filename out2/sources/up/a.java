package up;

import android.content.Context;
import android.content.MutableContextWrapper;
import android.taobao.windvane.extra.uc.WVUCWebView;
import android.webkit.WebView;
import as.g;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.adapter.prerender.AdcUCPreRenderWebview;
import com.aliexpress.adc.adapter.webview.AdcSystemWebview;
import com.aliexpress.adc.adapter.webview.AdcUCWebview;
import com.aliexpress.adc.utils.j;
import op.e;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    @NotNull
    public final g a(@NotNull Context context, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "550137145")) {
            return (g) iSurgeon.surgeon$dispatch("550137145", new Object[]{this, context, Boolean.valueOf(z)});
        }
        if (z) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-633082808") ? ((Boolean) iSurgeon2.surgeon$dispatch("-633082808", new Object[]{this})).booleanValue() : false) {
                j.a aVar = j.a;
                if (aVar.f()) {
                    WebView.setWebContentsDebuggingEnabled(aVar.f());
                }
                return new AdcSystemWebview(context);
            }
        }
        WVUCWebView.Builder builder = new WVUCWebView.Builder();
        builder.a(context);
        if (z) {
            builder.b(2);
            builder.c(true);
        } else {
            builder.b(3);
            builder.c(false);
        }
        return new AdcUCWebview(builder);
    }

    @NotNull
    public final AdcUCPreRenderWebview b(@NotNull MutableContextWrapper mutableContextWrapper) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1678707145")) {
            return (AdcUCPreRenderWebview) iSurgeon.surgeon$dispatch("1678707145", new Object[]{this, mutableContextWrapper});
        }
        WVUCWebView.Builder builder = new WVUCWebView.Builder();
        builder.a(mutableContextWrapper);
        if (e.a.n()) {
            builder.b(3);
            builder.c(false);
        } else {
            builder.b(2);
            builder.c(true);
        }
        return new AdcUCPreRenderWebview(builder);
    }
}
