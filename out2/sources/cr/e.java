package cr;

import com.alibaba.fastjson.JSONArray;
import com.aliexpress.adc.bridge.api.DataPrefetchApi;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface e {
    boolean a(@NotNull String str);

    void b(@NotNull JSONArray jSONArray);

    void c(@Nullable Long l, @NotNull String str);

    void clearAll();

    boolean containsKey(@NotNull String str);

    void d(@NotNull String str, @NotNull DataPrefetchApi.b bVar);

    @Nullable
    a e(@NotNull String str);
}
