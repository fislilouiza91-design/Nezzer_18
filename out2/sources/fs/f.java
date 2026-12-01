package fs;

import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.uc.webview.export.WebResourceRequest;
import com.uc.webview.export.WebResourceResponse;
import java.io.ByteArrayInputStream;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    @SourceDebugExtension({"SMAP\nUCRequestResponseConvert.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UCRequestResponseConvert.kt\ncom/aliexpress/adc/webview/impl/uc/UCRequestResponseConvert$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,109:1\n1855#2,2:110\n*S KotlinDebug\n*F\n+ 1 UCRequestResponseConvert.kt\ncom/aliexpress/adc/webview/impl/uc/UCRequestResponseConvert$Companion\n*L\n85#1:110,2\n*E\n"})
    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @JvmStatic
        @NotNull
        public final WebResourceResponse a(@NotNull as.f fVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-24244101")) {
                return (WebResourceResponse) iSurgeon.surgeon$dispatch("-24244101", new Object[]{this, fVar});
            }
            WebResourceResponse webResourceResponse = new WebResourceResponse(fVar.c(), fVar.b(), fVar.getData());
            webResourceResponse.setResponseHeaders(fVar.a());
            return webResourceResponse;
        }

        @JvmStatic
        @NotNull
        public final as.b b(@NotNull String str, @NotNull String str2, @Nullable List list, boolean z) {
            String str3;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1119292743")) {
                return (as.b) iSurgeon.surgeon$dispatch("-1119292743", new Object[]{this, str, str2, Boolean.valueOf(z), list});
            }
            i.f(str2, AHEWrapperView.DATA);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "555597467")) {
                str3 = (String) iSurgeon2.surgeon$dispatch("555597467", new Object[]{this, str});
            } else if (t.l(str, ".js", false)) {
                str3 = "application/javascript";
            } else if (t.l(str, ".css", false)) {
                str3 = "text/css";
            } else {
                str3 = t.l(str, ".html", false) ? "text/html" : InitSecurityBridge.BLANK_STRING;
            }
            byte[] bytes = str2.getBytes(kotlin.text.d.b);
            i.e(bytes, "this as java.lang.String).getBytes(charset)");
            as.b bVar = new as.b(str3, "UTF-8", new ByteArrayInputStream(bytes));
            LinkedHashMap linkedHashMapC = d1.c("Access-Control-Allow-Origin", "*");
            linkedHashMapC.put(ManifestProperty.FetchType.CACHE, String.valueOf(z ? 1 : 0));
            bVar.f(linkedHashMapC);
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    bVar.e((String) it.next());
                }
            }
            bVar.g(200, "success");
            return bVar;
        }

        @JvmStatic
        @NotNull
        public final as.e c(@NotNull WebResourceRequest webResourceRequest) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "264679661") ? (as.e) iSurgeon.surgeon$dispatch("264679661", new Object[]{this, webResourceRequest}) : new as.a(webResourceRequest);
        }

        @JvmStatic
        @NotNull
        public final as.f d(@NotNull WebResourceResponse webResourceResponse) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-586436685") ? (as.f) iSurgeon.surgeon$dispatch("-586436685", new Object[]{this, webResourceResponse}) : new as.b(webResourceResponse.getMimeType(), webResourceResponse.getEncoding(), webResourceResponse.getStatusCode(), webResourceResponse.getReasonPhrase(), webResourceResponse.getResponseHeaders(), webResourceResponse.getData());
        }
    }
}
