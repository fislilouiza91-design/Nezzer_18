package as;

import android.net.Uri;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.uc.webview.export.WebResourceRequest;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final WebResourceRequest f5140a;

    public a(@NotNull WebResourceRequest webResourceRequest) {
        this.f5140a = webResourceRequest;
    }

    @Override // as.e
    @NotNull
    public final String getMethod() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2037311345")) {
            return (String) iSurgeon.surgeon$dispatch("-2037311345", new Object[]{this});
        }
        String method = this.f5140a.getMethod();
        kotlin.jvm.internal.i.e(method, "webResourceRequest.method");
        return method;
    }

    @Override // as.e
    @NotNull
    public final Map<String, String> getRequestHeaders() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2125674832")) {
            return (Map) iSurgeon.surgeon$dispatch("2125674832", new Object[]{this});
        }
        Map<String, String> requestHeaders = this.f5140a.getRequestHeaders();
        kotlin.jvm.internal.i.e(requestHeaders, "webResourceRequest.requestHeaders");
        return requestHeaders;
    }

    @Override // as.e
    @NotNull
    public final Uri getUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1385890496")) {
            return (Uri) iSurgeon.surgeon$dispatch("1385890496", new Object[]{this});
        }
        Uri url = this.f5140a.getUrl();
        kotlin.jvm.internal.i.e(url, "webResourceRequest.url");
        return url;
    }

    @Override // as.e
    public final boolean isForMainFrame() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1861235567") ? ((Boolean) iSurgeon.surgeon$dispatch("-1861235567", new Object[]{this})).booleanValue() : this.f5140a.isForMainFrame();
    }
}
