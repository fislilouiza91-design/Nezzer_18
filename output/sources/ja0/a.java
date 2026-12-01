package ja0;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap<String, String> f56988a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap<String, String> f56989b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f56990c;

    public a(@Nullable String str) {
        this.f56990c = str;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1394374260")) {
            iSurgeon.surgeon$dispatch("1394374260", new Object[]{this});
            return;
        }
        String str = this.f56990c;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        HashMap<String, String> utParam = this.f56988a;
        HashMap<String, String> map = this.f56989b;
        i.g(utParam, "utParam");
        b bVar = new b();
        bVar.f56991a = utParam;
        bVar.f56992b = str;
        bVar.f56993c = map;
        bVar.b();
    }

    @NotNull
    public final a b(@Nullable HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "688434406")) {
            return (a) iSurgeon.surgeon$dispatch("688434406", new Object[]{this, map});
        }
        if (map.isEmpty()) {
            return this;
        }
        this.f56989b.putAll(map);
        return this;
    }
}
