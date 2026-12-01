package ur;

import android.net.Uri;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Map<String, String> a;

    @NotNull
    public final String b;

    @NotNull
    public final Uri c;

    @NotNull
    public final HashMap<String, String> d;

    @NotNull
    public final String e;

    public f(@NotNull Map<String, String> map, @NotNull String str) {
        i.f(map, "headers");
        i.f(str, DialogData.ActionBtn.ACTION_URL);
        this.a = map;
        this.b = str;
        Uri uri = Uri.parse(str);
        i.e(uri, "parse(url)");
        this.c = uri;
        this.d = new HashMap<>();
        this.e = com.aliexpress.adc.ssr.chunk.a.a.a(str);
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1267856133") ? (String) iSurgeon.surgeon$dispatch("1267856133", new Object[]{this}) : this.e;
    }

    @NotNull
    public final HashMap<String, String> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "112642423") ? (HashMap) iSurgeon.surgeon$dispatch("112642423", new Object[]{this}) : this.d;
    }

    @NotNull
    public final Uri c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "164129213") ? (Uri) iSurgeon.surgeon$dispatch("164129213", new Object[]{this}) : this.c;
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1940765347") ? (String) iSurgeon.surgeon$dispatch("-1940765347", new Object[]{this}) : this.b;
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "684684388") ? ((Boolean) iSurgeon.surgeon$dispatch("684684388", new Object[]{this})).booleanValue() : er.a.D(this.c);
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-422357601")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-422357601", new Object[]{this})).booleanValue();
        }
        if (com.aliexpress.adc.config.e.d.x()) {
            return er.a.a.N(this.c);
        }
        return false;
    }
}
