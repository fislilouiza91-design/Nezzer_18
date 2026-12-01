package gd0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.aliexpress.component.monitor.requestmonitor.AERequestPerformanceModel;
import ec.l;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface a {

    /* JADX INFO: renamed from: gd0.a$a, reason: collision with other inner class name */
    public static final class C0557a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static /* synthetic */ void a(a aVar, String str, HashMap map, int i12) {
            if ((i12 & 2) != 0) {
                map = null;
            }
            aVar.m(str, map, false);
        }
    }

    void a(@Nullable String str, @Nullable l lVar);

    void b(@Nullable String str, @Nullable l lVar, @Nullable LinkedHashMap linkedHashMap);

    void c();

    void d(@Nullable String str, @Nullable LinkedHashMap linkedHashMap, boolean z12);

    void e(@Nullable String str, @Nullable String str2, @Nullable Map map, boolean z12);

    void f(@NotNull AERequestPerformanceModel aERequestPerformanceModel);

    void g(@Nullable String str);

    void h(@Nullable String str, long j12, @Nullable l lVar);

    void i(@Nullable String str);

    void j(@Nullable String str);

    void k(@NotNull String str, @NotNull String str2, @Nullable Long l12, @Nullable LinkedHashMap linkedHashMap);

    void l(@NotNull String str, @NotNull String str2, @Nullable Map<String, String> map);

    void m(@Nullable String str, @Nullable Map<String, String> map, boolean z12);

    void n(@Nullable String str, @Nullable Map<String, String> map, boolean z12, @Nullable String str2, @Nullable Long l12);

    void o(@Nullable LinkedHashMap linkedHashMap, @Nullable String str);

    void p(@Nullable String str, boolean z12);

    void q(@Nullable String str);
}
