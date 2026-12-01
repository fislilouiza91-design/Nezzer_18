package as;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.error.ADCError;
import com.aliexpress.adc.webview.base.WebviewFetchType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface i {

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static void a(@NotNull cs.a aVar, @NotNull WebviewFetchType webviewFetchType) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1213988807")) {
                iSurgeon.surgeon$dispatch("-1213988807", new Object[]{aVar, webviewFetchType});
            } else {
                kotlin.jvm.internal.i.f(webviewFetchType, "fetchType");
            }
        }
    }

    void addAdcError(@NotNull ADCError aDCError);

    void addInteractionListener(@Nullable j jVar);

    void addPerformance(@NotNull String str, @NotNull String str2, boolean z);

    void addRenderListener(@Nullable k kVar);

    @NotNull
    vp.c getBridgeHolder();

    int getCoreScrollY();

    @Nullable
    c getPageView();

    @Nullable
    k getRenderListener();

    @NotNull
    View getWebview();

    @NotNull
    m getWebviewMonitorInfo();

    @NotNull
    n getWebviewState();

    @NotNull
    k0.g getWvPerformance();

    boolean isDestroied();

    boolean isUCWeb();

    void onDestroy();

    void setPageView(@NotNull c cVar);

    void setWebChromeClient(@Nullable d dVar);

    void setWebViewClient(@Nullable h hVar);

    void setWebviewFetchType(@NotNull WebviewFetchType webviewFetchType);
}
