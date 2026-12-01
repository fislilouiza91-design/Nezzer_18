package wx0;

import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSONObject;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public interface j {
    @Nullable
    AHETemplateItem a();

    void b(@NotNull JSONObject jSONObject);

    @NotNull
    JSONObject c(@Nullable JSONObject jSONObject, @NotNull String str);

    void d(@NotNull AHETemplateItem aHETemplateItem);

    @Nullable
    JSONObject e();

    @NotNull
    List<AHETemplateItem> f();

    boolean g(int i12);
}
