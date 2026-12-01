package android.taobao.windvane.extra.uc;

import android.view.View;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.g0;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.module.feedback_v2.FeedbackActivity;
import java.io.File;
import java.util.ArrayList;
import kotlin.Pair;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class u implements g0 {
    public static JSONObject a(String str, String str2, String str3, String str4) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(str, str2);
        jSONObject.put(str3, str4);
        return jSONObject;
    }

    public static void b(String str, String str2, String str3, String str4, ArrayList arrayList) {
        arrayList.add(new Pair(str, str2));
        arrayList.add(new Pair(str3, str4));
    }

    public static boolean c(String str) {
        return new File(str).exists();
    }

    @Override // androidx.core.view.g0
    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        int i12 = FeedbackActivity.f30516d;
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), windowInsetsCompat.f2439a.f(2).f63597d);
        return windowInsetsCompat;
    }
}
