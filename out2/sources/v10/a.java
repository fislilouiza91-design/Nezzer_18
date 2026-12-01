package v10;

import b.b;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.module.whitescreenmonitor.WhiteScreenMonitorModule$buildContextMap$1;
import com.aliexpress.android.aesearch.srp.module.whitescreenmonitor.types.ErrorClassification;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.Map;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.internal.i;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static boolean d(a aVar, int i) {
        aVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "495500315")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("495500315", new Object[]{aVar, Integer.valueOf(i), 4})).booleanValue();
        }
        return i >= 0 && i < 4;
    }

    @NotNull
    public final String a(int i, @NotNull String str, @NotNull String str2, @NotNull String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-66974737")) {
            return (String) iSurgeon.surgeon$dispatch("-66974737", new Object[]{this, str, Integer.valueOf(i), str2, str3});
        }
        i.f(str, "message");
        i.f(str2, "templateName");
        i.f(str3, "bizType");
        StringBuilder sb = new StringBuilder("message = ");
        sb.append(str);
        sb.append(", position = ");
        sb.append(i);
        sb.append(", templateName = ");
        return b.a(str2, ", bizType = ", str3, sb);
    }

    @NotNull
    public final Map b(@NotNull WhiteScreenMonitorModule$buildContextMap$1 whiteScreenMonitorModule$buildContextMap$1, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1353619394")) {
            return (Map) iSurgeon.surgeon$dispatch("1353619394", new Object[]{this, whiteScreenMonitorModule$buildContextMap$1, str});
        }
        i.f(str, "traceId");
        Map map = (Map) whiteScreenMonitorModule$buildContextMap$1.invoke();
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.put("traceId", str);
        String str2 = (String) map.get("query");
        String str3 = InitSecurityBridge.BLANK_STRING;
        if (str2 == null) {
            str2 = InitSecurityBridge.BLANK_STRING;
        }
        mapBuilder.put("q", str2);
        String str4 = (String) map.get("query_from");
        if (str4 == null) {
            str4 = InitSecurityBridge.BLANK_STRING;
        }
        mapBuilder.put("osf", str4);
        String str5 = (String) map.get("filter_by");
        if (str5 == null) {
            str5 = InitSecurityBridge.BLANK_STRING;
        }
        mapBuilder.put("filterSelected", str5);
        String str6 = (String) map.get("searchResultType");
        if (str6 == null) {
            str6 = InitSecurityBridge.BLANK_STRING;
        }
        mapBuilder.put("searchResultType", str6);
        String str7 = (String) map.get("researched");
        if (str7 == null) {
            str7 = InitSecurityBridge.BLANK_STRING;
        }
        mapBuilder.put("researched", str7);
        String str8 = (String) map.get("finished");
        if (str8 != null) {
            str3 = str8;
        }
        mapBuilder.put("finished", str3);
        return mapBuilder.build();
    }

    @NotNull
    public final String c(@NotNull Map<String, String> map) {
        boolean z = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2084668301")) {
            return (String) iSurgeon.surgeon$dispatch("-2084668301", new Object[]{this, map});
        }
        i.f(map, "contextMap");
        StringBuilder sb = new StringBuilder("{");
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (!z) {
                sb.append(",");
            }
            sb.append("\"" + f(key) + "\":\"" + f(value) + '\"');
            z = false;
        }
        return gk.b.a(sb, "}", "sb.toString()");
    }

    @NotNull
    public final ErrorClassification e(boolean z, boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "816700567")) {
            return (ErrorClassification) iSurgeon.surgeon$dispatch("816700567", new Object[]{this, Boolean.valueOf(z), Boolean.valueOf(z2)});
        }
        if (z) {
            return ErrorClassification.NETWORK;
        }
        return z2 ? ErrorClassification.EMPTY : ErrorClassification.RENDER_ERROR;
    }

    @NotNull
    public final String f(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "516953214")) {
            return (String) iSurgeon.surgeon$dispatch("516953214", new Object[]{this, str});
        }
        i.f(str, "value");
        return t.p(t.p(t.p(t.p(t.p(str, "\\", "\\\\"), "\"", "\\\""), "\n", "\\n"), "\r", "\\r"), "\t", "\\t");
    }

    public final int g(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1759014606")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1759014606", new Object[]{this, str})).intValue();
        }
        Integer num = u10.b.a.a().get(str);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final boolean h(int i, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1817064138")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1817064138", new Object[]{this, Integer.valueOf(i), str})).booleanValue();
        }
        return g(str) > i;
    }
}
