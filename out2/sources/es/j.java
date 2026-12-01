package es;

import android.net.Uri;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.io.net.akita.net.NetType;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: es.j$a$a, reason: collision with other inner class name */
        public static final class C0110a implements WebResourceRequest {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public final /* synthetic */ String a;

            public C0110a(String str) {
                this.a = str;
            }

            @Override // android.webkit.WebResourceRequest
            @NotNull
            public final String getMethod() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "379661350") ? (String) iSurgeon.surgeon$dispatch("379661350", new Object[]{this}) : NetType.GET;
            }

            @Override // android.webkit.WebResourceRequest
            @NotNull
            public final Map<String, String> getRequestHeaders() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-429732839") ? (Map) iSurgeon.surgeon$dispatch("-429732839", new Object[]{this}) : new LinkedHashMap();
            }

            @Override // android.webkit.WebResourceRequest
            @NotNull
            public final Uri getUrl() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "469400023")) {
                    return (Uri) iSurgeon.surgeon$dispatch("469400023", new Object[]{this});
                }
                Uri uri = Uri.parse(this.a);
                kotlin.jvm.internal.i.e(uri, "parse(url)");
                return uri;
            }

            @Override // android.webkit.WebResourceRequest
            public final boolean hasGesture() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1544143822")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("1544143822", new Object[]{this})).booleanValue();
                }
                return false;
            }

            @Override // android.webkit.WebResourceRequest
            public final boolean isForMainFrame() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-525907288")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("-525907288", new Object[]{this})).booleanValue();
                }
                return true;
            }

            @Override // android.webkit.WebResourceRequest
            public final boolean isRedirect() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "456385175")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("456385175", new Object[]{this})).booleanValue();
                }
                return false;
            }
        }

        @JvmStatic
        @NotNull
        public final WebResourceResponse a(@NotNull as.f fVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-979864526")) {
                return (WebResourceResponse) iSurgeon.surgeon$dispatch("-979864526", new Object[]{this, fVar});
            }
            WebResourceResponse webResourceResponse = new WebResourceResponse(fVar.c(), fVar.b(), fVar.getData());
            webResourceResponse.setResponseHeaders(fVar.a());
            return webResourceResponse;
        }

        @JvmStatic
        @NotNull
        public final as.e b(@NotNull WebResourceRequest webResourceRequest) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1923626690") ? (as.e) iSurgeon.surgeon$dispatch("-1923626690", new Object[]{this, webResourceRequest}) : new es.a(webResourceRequest);
        }

        @JvmStatic
        @NotNull
        public final as.f c(@NotNull WebResourceResponse webResourceResponse) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "113498524") ? (as.f) iSurgeon.surgeon$dispatch("113498524", new Object[]{this, webResourceResponse}) : new b(webResourceResponse.getMimeType(), webResourceResponse.getEncoding(), webResourceResponse.getStatusCode(), webResourceResponse.getReasonPhrase(), webResourceResponse.getResponseHeaders(), webResourceResponse.getData());
        }

        @NotNull
        public final WebResourceRequest d(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "416916745") ? (WebResourceRequest) iSurgeon.surgeon$dispatch("416916745", new Object[]{this, str}) : new C0110a(str);
        }
    }
}
