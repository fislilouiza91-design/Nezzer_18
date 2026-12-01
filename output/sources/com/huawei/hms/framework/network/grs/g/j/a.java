package com.huawei.hms.framework.network.grs.g.j;

import android.content.Context;
import android.text.TextUtils;
import com.aliexpress.module.global.payment.wallet.widget.MMYYInputEditText;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.framework.network.grs.GrsApp;
import com.huawei.hms.framework.network.grs.g.k.d;
import com.huawei.hms.framework.network.grs.h.c;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f47154a = "a";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static d f47155b;

    public static synchronized d a(Context context) {
        try {
            d dVar = f47155b;
            if (dVar != null) {
                return dVar;
            }
            String strA = c.a(GrsApp.getInstance().getBrand(MMYYInputEditText.Separator) + "grs_sdk_server_config.json", context);
            ArrayList arrayList = null;
            if (TextUtils.isEmpty(strA)) {
                return null;
            }
            try {
                JSONObject jSONObject = new JSONObject(strA).getJSONObject("grs_server");
                JSONArray jSONArray = jSONObject.getJSONArray("grs_base_url");
                if (jSONArray != null && jSONArray.length() > 0) {
                    arrayList = new ArrayList();
                    for (int i12 = 0; i12 < jSONArray.length(); i12++) {
                        arrayList.add(jSONArray.get(i12).toString());
                    }
                }
                d dVar2 = new d();
                f47155b = dVar2;
                dVar2.a(arrayList);
                f47155b.b(jSONObject.getString("grs_query_endpoint_1.0"));
                f47155b.a(jSONObject.getString("grs_query_endpoint_2.0"));
                f47155b.a(jSONObject.getInt("grs_query_timeout"));
            } catch (JSONException e12) {
                Logger.w(f47154a, "getGrsServerBean catch JSONException: %s", StringUtils.anonymizeMessage(e12.getMessage()));
            }
            return f47155b;
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
