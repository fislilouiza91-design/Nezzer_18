package ur;

import android.net.Uri;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Map<String, String> f70976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f70977b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Uri f70978c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final HashMap<String, String> f70979d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f70980e;

    public f(@NotNull Map<String, String> headers, @NotNull String url) {
        i.f(headers, "headers");
        i.f(url, "url");
        this.f70976a = headers;
        this.f70977b = url;
        Uri uri = Uri.parse(url);
        i.e(uri, "parse(url)");
        this.f70978c = uri;
        this.f70979d = new HashMap<>();
        this.f70980e = com.aliexpress.adc.ssr.chunk.a.f15816a.a(url);
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1267856133") ? (String) iSurgeon.surgeon$dispatch("1267856133", new Object[]{this}) : this.f70980e;
    }

    @NotNull
    public final HashMap<String, String> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "112642423") ? (HashMap) iSurgeon.surgeon$dispatch("112642423", new Object[]{this}) : this.f70979d;
    }

    @NotNull
    public final Uri c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "164129213") ? (Uri) iSurgeon.surgeon$dispatch("164129213", new Object[]{this}) : this.f70978c;
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1940765347") ? (String) iSurgeon.surgeon$dispatch("-1940765347", new Object[]{this}) : this.f70977b;
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "684684388") ? ((Boolean) iSurgeon.surgeon$dispatch("684684388", new Object[]{this})).booleanValue() : er.a.D(this.f70978c);
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-422357601")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-422357601", new Object[]{this})).booleanValue();
        }
        if (com.aliexpress.adc.config.e.f15487d.x()) {
            return er.a.f52380a.N(this.f70978c);
        }
        return false;
    }
}
