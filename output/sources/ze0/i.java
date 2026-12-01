package ze0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public interface i {

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public static String a(@NotNull i iVar, @NotNull String url) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1313951411")) {
                return (String) iSurgeon.surgeon$dispatch("-1313951411", new Object[]{iVar, url});
            }
            kotlin.jvm.internal.i.f(url, "url");
            return url;
        }

        public static boolean b(@NotNull i iVar, @NotNull String url, @NotNull android.taobao.windvane.webview.h webview) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1375978290")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1375978290", new Object[]{iVar, url, webview})).booleanValue();
            }
            kotlin.jvm.internal.i.f(url, "url");
            kotlin.jvm.internal.i.f(webview, "webview");
            return false;
        }

        public static boolean c(@NotNull i iVar, @NotNull String url, @NotNull android.taobao.windvane.webview.h webview) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-211375162")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-211375162", new Object[]{iVar, url, webview})).booleanValue();
            }
            kotlin.jvm.internal.i.f(url, "url");
            kotlin.jvm.internal.i.f(webview, "webview");
            return false;
        }
    }

    boolean a(@Nullable String str);

    @NotNull
    String b(@NotNull String str);

    boolean c(@NotNull android.taobao.windvane.webview.h hVar, @NotNull String str);

    boolean d(@NotNull android.taobao.windvane.webview.h hVar, @NotNull String str);
}
