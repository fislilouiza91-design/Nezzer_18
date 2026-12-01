package rv;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.y;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final e a = new e();

    @NotNull
    public static final ArrayList b = new ArrayList();

    @NotNull
    public final List<Map<String, Object>> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1884636732") ? (List) iSurgeon.surgeon$dispatch("-1884636732", new Object[]{this}) : y.i0(b);
    }

    public final void b(@Nullable String str, @Nullable String str2, @Nullable HashMap<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-829321304")) {
            iSurgeon.surgeon$dispatch("-829321304", new Object[]{this, str, str2, map});
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str != null && str.length() != 0) {
            linkedHashMap.put("pageName", str);
        }
        if (str2 != null && str2.length() != 0) {
            linkedHashMap.put("utName", str2);
        }
        if (map != null) {
            linkedHashMap.put("kvMap", map);
        }
        b.add(linkedHashMap);
    }
}
