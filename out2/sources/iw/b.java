package iw;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import kotlin.jvm.JvmField;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {

    @JvmField
    @NotNull
    public static final JSONObject a;

    static {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObjectA = com.aliexpress.android.aeaicart.ui.a.a("spm", "a1z65.home.searchbar");
        l lVar = l.a;
        jSONObject2.put(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS, jSONObjectA);
        jSONObject2.put("type", "ut_exposure");
        jSONArray.add(jSONObject2);
        jSONObject.put("onAppear", jSONArray);
        a = jSONObject;
    }
}
