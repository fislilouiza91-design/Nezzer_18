package mw;

import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final b a = new b();

    @NotNull
    public static final LinkedHashMap b;

    @NotNull
    public static final LinkedHashMap c;

    @NotNull
    public static final LinkedHashMap d;

    static {
        new HashSet();
        b = new LinkedHashMap();
        c = new LinkedHashMap();
        d = new LinkedHashMap();
    }

    public final void a(@Nullable AHETemplateItem aHETemplateItem, @Nullable JSONObject jSONObject, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2058463348")) {
            iSurgeon.surgeon$dispatch("2058463348", new Object[]{this, str, aHETemplateItem, jSONObject});
        } else {
            if (aHETemplateItem == null) {
                return;
            }
            d.put(str, aHETemplateItem);
            b.put(str, jSONObject);
        }
    }

    public final void b(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1481174816")) {
            iSurgeon.surgeon$dispatch("-1481174816", new Object[]{this, str});
            return;
        }
        LinkedHashMap linkedHashMap = c;
        Integer num = (Integer) linkedHashMap.get(str);
        linkedHashMap.put(str, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
        Objects.toString(linkedHashMap.get(str));
    }
}
