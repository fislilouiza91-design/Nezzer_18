package q9;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import ke.i;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f15428a = new a();

    @SourceDebugExtension({"SMAP\nDataMonitorTrackUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataMonitorTrackUtil.kt\ncom/alibaba/aliexpress/android/search/core/monitor/DataMonitorTrackUtil$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,62:1\n1855#2,2:63\n*S KotlinDebug\n*F\n+ 1 DataMonitorTrackUtil.kt\ncom/alibaba/aliexpress/android/search/core/monitor/DataMonitorTrackUtil$Companion\n*L\n43#1:63,2\n*E\n"})
    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final Map a(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1238116733")) {
                return (Map) iSurgeon.surgeon$dispatch("-1238116733", new Object[]{this, 10008, str});
            }
            LinkedHashMap linkedHashMapK = i0.k(new Pair[]{new Pair("code", String.valueOf(10008))});
            linkedHashMapK.put("message", String.valueOf(str));
            return linkedHashMapK;
        }

        public final void b(@Nullable Map<String, String> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1450599116")) {
                iSurgeon.surgeon$dispatch("1450599116", new Object[]{this, map});
                return;
            }
            HashMap map2 = new HashMap();
            if (map != null) {
                map2.putAll(map);
            }
            i.f(null, "SearchExceptionEvent", map2);
        }
    }
}
