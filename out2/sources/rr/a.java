package rr;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONObject;
import java.util.LinkedHashMap;
import java.util.Map;
import jq.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface a {
    Map<String, String> a(c cVar, Context context);

    void b(Context context, @NonNull Uri uri, @Nullable b bVar, LinkedHashMap linkedHashMap);

    void c(Context context, Map<String, String> map);

    void d(String str, int i, String str2, String str3, String str4, Map<String, String> map);

    void e(Context context);

    void f(Context context, c cVar, @Nullable JSONObject jSONObject);

    void g(Map<String, String> map);

    void h(Context context, Object obj);

    void i(Context context, String str);

    void j(String str);

    void k(Context context);

    void l(String str, String str2, Map<String, String> map);

    void m(String str, String str2, Map<String, String> map);

    void n(Context context);
}
