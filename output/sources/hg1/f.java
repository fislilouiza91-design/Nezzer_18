package hg1;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f {
    @NonNull
    public static String a(@NonNull String str, @Nullable HashMap map) {
        HashMap map2;
        try {
            if (TextUtils.isEmpty(str)) {
                return "";
            }
            if (map != null && map.size() != 0) {
                Uri uri = Uri.parse(str);
                try {
                    map2 = new HashMap();
                    if (!TextUtils.isEmpty(str)) {
                        Uri uri2 = Uri.parse(str);
                        for (String str2 : uri2.getQueryParameterNames()) {
                            map2.put(str2, uri2.getQueryParameter(str2));
                        }
                    }
                } catch (Exception e12) {
                    e12.printStackTrace();
                    map2 = new HashMap();
                }
                map2.putAll(map);
                Uri.Builder builderBuildUpon = uri.buildUpon();
                builderBuildUpon.clearQuery();
                for (Map.Entry entry : map2.entrySet()) {
                    String str3 = (String) entry.getKey();
                    String str4 = (String) entry.getValue();
                    if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4)) {
                        builderBuildUpon = builderBuildUpon.appendQueryParameter(str3, str4);
                    }
                }
                return builderBuildUpon.toString();
            }
            return str;
        } catch (Exception e13) {
            e13.printStackTrace();
            return str;
        }
    }
}
