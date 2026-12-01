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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final b f62485a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final LinkedHashMap f62486b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final LinkedHashMap f62487c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final LinkedHashMap f62488d;

    static {
        new HashSet();
        f62486b = new LinkedHashMap();
        f62487c = new LinkedHashMap();
        f62488d = new LinkedHashMap();
    }

    public final void a(@Nullable AHETemplateItem aHETemplateItem, @Nullable JSONObject jSONObject, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2058463348")) {
            iSurgeon.surgeon$dispatch("2058463348", new Object[]{this, str, aHETemplateItem, jSONObject});
        } else {
            if (aHETemplateItem == null) {
                return;
            }
            f62488d.put(str, aHETemplateItem);
            f62486b.put(str, jSONObject);
        }
    }

    public final void b(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1481174816")) {
            iSurgeon.surgeon$dispatch("-1481174816", new Object[]{this, str});
            return;
        }
        LinkedHashMap linkedHashMap = f62487c;
        Integer num = (Integer) linkedHashMap.get(str);
        linkedHashMap.put(str, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
        Objects.toString(linkedHashMap.get(str));
    }
}
