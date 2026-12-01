package com.alibaba.android.umbrella.link;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.android.umbrella.link.export.UMDimKey;
import com.alibaba.android.umbrella.link.export.UMTagKey;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Keep
public interface UMLinkLogInterface {
    void commitFailure(String str, String str2, String str3, String str4, String str5, Map<String, String> map, String str6, String str7);

    void commitSuccess(String str, String str2, String str3, String str4, String str5, Map<String, String> map);

    l createLinkId(String str);

    void logBegin(@NonNull String str, @NonNull String str2, @NonNull String str3, @Nullable l lVar, @Nullable Map<UMDimKey, Object> map, @Nullable bi.a aVar);

    void logEnd(@NonNull String str, @NonNull String str2, @NonNull String str3, @Nullable l lVar, @NonNull String str4, @NonNull String str5, @Nullable Map<UMDimKey, Object> map, @Nullable bi.a aVar);

    void logError(@NonNull String str, @NonNull String str2, @NonNull String str3, @Nullable l lVar, @NonNull String str4, @NonNull String str5, @Nullable Map<UMDimKey, Object> map, @Nullable bi.a aVar);

    void logErrorRawDim(@NonNull String str, @NonNull String str2, @NonNull String str3, @Nullable l lVar, @NonNull String str4, @NonNull String str5, @Nullable Map<String, Object> map, @Nullable bi.a aVar);

    void logInfo(@NonNull String str, @NonNull String str2, @NonNull String str3, @Nullable l lVar, @Nullable Map<UMDimKey, Object> map, @Nullable bi.a aVar);

    void logInfoRawDim(@NonNull String str, @NonNull String str2, @NonNull String str3, @Nullable l lVar, @Nullable Map<String, Object> map, @Nullable bi.a aVar);

    void logMtopReq(@NonNull String str, @NonNull String str2, @Nullable l lVar, @NonNull String str3, @NonNull String str4, @NonNull String str5, @Nullable Map<UMTagKey, String> map, @Nullable bi.a aVar);

    void logMtopResponse(@NonNull String str, @NonNull String str2, @Nullable l lVar, @NonNull Object obj, @NonNull String str3, @Nullable Map<UMTagKey, String> map, @Nullable bi.a aVar);

    void logPageLifecycle(@NonNull String str, @NonNull String str2, @Nullable l lVar, int i10, int i11, @NonNull String str3, @NonNull String str4, @Nullable Map<UMTagKey, String> map, @Nullable bi.a aVar);

    void logPageLifecycle2(@NonNull String str, @NonNull String str2, @Nullable l lVar, @NonNull String str3, @NonNull String str4, @NonNull String str5, @NonNull String str6, @Nullable Map<UMTagKey, String> map, @Nullable bi.a aVar);

    void logSimpleInfo(@NonNull String str, @NonNull String str2, @NonNull String str3, @Nullable String str4);

    @Deprecated
    void logUIAction(@NonNull String str, @NonNull String str2, @Nullable l lVar, int i10, @NonNull String str3, @NonNull String str4, @Nullable String str5, @Nullable Map<UMTagKey, String> map, @Nullable bi.a aVar);

    void logUIAction2(@NonNull String str, @NonNull String str2, @Nullable l lVar, int i10, @NonNull String str3, @NonNull String str4, @NonNull String str5, @Nullable String str6, @Nullable Map<UMTagKey, String> map, @Nullable bi.a aVar);
}
