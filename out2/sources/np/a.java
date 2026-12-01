package np;

import as.b;
import as.e;
import as.f;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.uc.webview.export.WebResourceRequest;
import com.uc.webview.export.WebResourceResponse;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final C0169a a = new C0169a();

    /* JADX INFO: renamed from: np.a$a, reason: collision with other inner class name */
    public static final class C0169a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @JvmStatic
        @NotNull
        public final e a(@NotNull WebResourceRequest webResourceRequest) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "667209793") ? (e) iSurgeon.surgeon$dispatch("667209793", new Object[]{this, webResourceRequest}) : new as.a(webResourceRequest);
        }

        @JvmStatic
        @NotNull
        public final f b(@NotNull WebResourceResponse webResourceResponse) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-359964705") ? (f) iSurgeon.surgeon$dispatch("-359964705", new Object[]{this, webResourceResponse}) : new b(webResourceResponse.getMimeType(), webResourceResponse.getEncoding(), webResourceResponse.getStatusCode(), webResourceResponse.getReasonPhrase(), webResourceResponse.getResponseHeaders(), webResourceResponse.getData());
        }
    }
}
