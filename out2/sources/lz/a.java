package lz;

import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.android.aesearch.service.recommend.CommonRecommendRefreshPolicy;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface a {
    boolean a();

    void b(int i, int i2);

    void c(@NotNull ANCContainerView aNCContainerView);

    boolean d(@NotNull CommonRecommendRefreshPolicy commonRecommendRefreshPolicy);

    @NotNull
    d getState();
}
