package es;

import android.net.Uri;
import android.webkit.WebResourceRequest;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements as.e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final WebResourceRequest a;

    public a(@NotNull WebResourceRequest webResourceRequest) {
        this.a = webResourceRequest;
    }

    @Override // as.e
    @NotNull
    public final String getMethod() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2022772524")) {
            return (String) iSurgeon.surgeon$dispatch("-2022772524", new Object[]{this});
        }
        String method = this.a.getMethod();
        kotlin.jvm.internal.i.e(method, "webResourceRequest.method");
        return method;
    }

    @Override // as.e
    @NotNull
    public final Map<String, String> getRequestHeaders() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1938111445")) {
            return (Map) iSurgeon.surgeon$dispatch("-1938111445", new Object[]{this});
        }
        Map<String, String> requestHeaders = this.a.getRequestHeaders();
        kotlin.jvm.internal.i.e(requestHeaders, "webResourceRequest.requestHeaders");
        return requestHeaders;
    }

    @Override // as.e
    @NotNull
    public final Uri getUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "634504581")) {
            return (Uri) iSurgeon.surgeon$dispatch("634504581", new Object[]{this});
        }
        Uri url = this.a.getUrl();
        kotlin.jvm.internal.i.e(url, "webResourceRequest.url");
        return url;
    }

    @Override // as.e
    public final boolean isForMainFrame() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "501490774") ? ((Boolean) iSurgeon.surgeon$dispatch("501490774", new Object[]{this})).booleanValue() : this.a.isForMainFrame();
    }
}
