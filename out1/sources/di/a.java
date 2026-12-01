package di;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f12950a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f12951b = {"pageName", "pageURL", "title", "subtitle", "code", "mappingCode", "responseCode", "apiName", "errorType", AHESnapshotModel.KEY_ERROR_MSG, "traceId", "bizInfo"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f12952c = {"value"};

    public static void a(@NonNull DimensionValueSet dimensionValueSet, @NonNull String str, @Nullable Map<String, String> map, @Nullable String... strArr) {
        String strConcat = "Unknown".concat(str);
        if (strArr.length > 0) {
            for (String str2 : strArr) {
                if (!TextUtils.isEmpty(str2)) {
                    strConcat = str2;
                    break;
                }
            }
        }
        String str3 = null;
        if (map != null) {
            String str4 = map.get(str);
            if (!TextUtils.isEmpty(str4)) {
                str3 = str4;
            }
        }
        if (!TextUtils.isEmpty(str3)) {
            strConcat = str3;
        }
        dimensionValueSet.setValue(str, strConcat);
    }
}
