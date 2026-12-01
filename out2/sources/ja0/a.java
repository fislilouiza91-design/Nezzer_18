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
    public final HashMap<String, String> a = new HashMap<>();
    public final HashMap<String, String> b = new HashMap<>();
    public final String c;

    public a(@Nullable String str) {
        this.c = str;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1394374260")) {
            iSurgeon.surgeon$dispatch("1394374260", new Object[]{this});
            return;
        }
        String str = this.c;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        HashMap<String, String> map = this.a;
        HashMap<String, String> map2 = this.b;
        i.g(map, "utParam");
        b bVar = new b();
        bVar.a = map;
        bVar.b = str;
        bVar.c = map2;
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
        this.b.putAll(map);
        return this;
    }
}
