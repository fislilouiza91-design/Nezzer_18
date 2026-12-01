package qb0;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.config.IAppConfig;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y51.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f66370a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public static HashMap<String, JSONObject> f66371b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public static LinkedList<String> f66372c;

    @Nullable
    public final HashMap<String, JSONObject> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-505458234") ? (HashMap) iSurgeon.surgeon$dispatch("-505458234", new Object[]{this}) : f66371b;
    }

    public final void b(@Nullable LinkedHashMap linkedHashMap, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1637085224")) {
            iSurgeon.surgeon$dispatch("-1637085224", new Object[]{this, str, linkedHashMap});
            return;
        }
        IAppConfig iAppConfigA = c.b().a();
        if (iAppConfigA != null && iAppConfigA.isDebug()) {
            if (f66372c == null) {
                f66372c = new LinkedList<>();
            }
            LinkedList<String> linkedList = f66372c;
            if (linkedList == null) {
                return;
            }
            linkedList.add(String.valueOf(linkedHashMap));
        }
    }

    public final void c(@Nullable String str, @Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1815892119")) {
            iSurgeon.surgeon$dispatch("1815892119", new Object[]{this, str, map});
            return;
        }
        IAppConfig iAppConfigA = c.b().a();
        if (iAppConfigA != null && iAppConfigA.isDebug()) {
            if (f66371b == null) {
                f66371b = new HashMap<>();
            }
            HashMap<String, JSONObject> map2 = f66371b;
            if (map2 == null) {
                return;
            }
            map2.put(String.valueOf(str), new JSONObject(map));
        }
    }
}
