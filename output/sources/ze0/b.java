package ze0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.apibase.util.CurrencyUtil;
import com.taobao.orange.OrangeConfig;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b implements i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f75326a = ib0.a.c().a("need_add_url_params", false);

    static {
        OrangeConfig.getInstance().registerListener(new String[]{"app_config"}, new a(), true);
    }

    public static void e(String str, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2089040064")) {
            iSurgeon.surgeon$dispatch("-2089040064", new Object[]{str, map});
        } else if (kotlin.jvm.internal.i.a(str, "app_config")) {
            String config = OrangeConfig.getInstance().getConfig("app_config", "need_add_url_params", "false");
            f75326a = config != null && config.equalsIgnoreCase(MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
            ib0.a.c().u("need_add_url_params", f75326a);
        }
    }

    @Override // ze0.i
    public final boolean a(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1542326652") ? ((Boolean) iSurgeon.surgeon$dispatch("1542326652", new Object[]{this, str})).booleanValue() : f75326a;
    }

    @Override // ze0.i
    @NotNull
    public final String b(@NotNull String url) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1222269828")) {
            return (String) iSurgeon.surgeon$dispatch("-1222269828", new Object[]{this, url});
        }
        kotlin.jvm.internal.i.f(url, "url");
        String htmlUrlForCurrency = CurrencyUtil.getHtmlUrlForCurrency(url);
        kotlin.jvm.internal.i.e(htmlUrlForCurrency, "getHtmlUrlForCurrency(url)");
        return htmlUrlForCurrency;
    }

    @Override // ze0.i
    public final boolean c(@NotNull android.taobao.windvane.webview.h hVar, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1237114871") ? ((Boolean) iSurgeon.surgeon$dispatch("1237114871", new Object[]{this, str, hVar})).booleanValue() : i.a.c(this, str, hVar);
    }

    @Override // ze0.i
    public final boolean d(@NotNull android.taobao.windvane.webview.h hVar, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1483524515") ? ((Boolean) iSurgeon.surgeon$dispatch("1483524515", new Object[]{this, str, hVar})).booleanValue() : i.a.b(this, str, hVar);
    }
}
