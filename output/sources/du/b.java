package du;

import android.app.Application;
import android.content.ContentValues;
import android.content.Context;
import com.aliexpress.android.ae_dai_wrapper.service.Conflict;
import com.aliexpress.android.ae_dai_wrapper.service.DaiModel;
import com.aliexpress.android.ae_dai_wrapper.service.ModelPriority;
import com.aliexpress.android.ae_dai_wrapper.service.TrackDO;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface b {
    void addComputeTask(@NotNull DaiModel daiModel, @NotNull Map<String, ? extends Object> map, @NotNull ModelPriority modelPriority, @Nullable e eVar);

    @Nullable
    a createMNNCVExecutor(@NotNull String str);

    @Nullable
    DaiModel findDaiModel(@Nullable TrackDO trackDO);

    int getHyperspaceBucketIdForPercentageMode(@NotNull String str, @NotNull String str2, @NotNull String str3);

    @Nullable
    String getLatestNewPVSessionId(@NotNull String str);

    void getPVFeatureForSearch(@NotNull String[] strArr, @NotNull String str, @Nullable String str2, @NotNull d dVar);

    void initAIModule(@NotNull Application application);

    void initMnnFramework();

    long insertOrUpdateBXDB(@NotNull String str, boolean z12, @NotNull ContentValues contentValues, @Nullable String str2, @Nullable String[] strArr, @NotNull Conflict conflict);

    boolean isBXEnable();

    boolean isDaiEnable();

    boolean isMNNEnable();

    boolean isModelsEmpty();

    void trackUserAction(@NotNull f fVar);

    void updateMNNCVConfig(@NotNull Context context, @NotNull String str);
}
