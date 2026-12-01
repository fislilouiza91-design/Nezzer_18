package com.braintreepayments.api;

import android.content.Context;
import android.os.Build;
import androidx.work.WorkManager;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {

    @NotNull
    public final c0 a;

    @NotNull
    public final AnalyticsDatabase b;

    @NotNull
    public final WorkManager c;

    @NotNull
    public final x0 d;

    public a(@NotNull Context context) {
        c0 c0Var = new c0();
        AnalyticsDatabase.a aVar = AnalyticsDatabase.a;
        Context applicationContext = context.getApplicationContext();
        kotlin.jvm.internal.i.e(applicationContext, "context.applicationContext");
        AnalyticsDatabase analyticsDatabase = AnalyticsDatabase.b;
        if (analyticsDatabase == null) {
            synchronized (aVar) {
                analyticsDatabase = (AnalyticsDatabase) androidx.room.i.a(applicationContext.getApplicationContext(), AnalyticsDatabase.class, "analytics_database").b();
                AnalyticsDatabase.b = analyticsDatabase;
            }
        }
        WorkManager workManager = WorkManager.getInstance(context.getApplicationContext());
        kotlin.jvm.internal.i.e(workManager, "getInstance(context.applicationContext)");
        x0 x0Var = new x0();
        this.a = c0Var;
        this.b = analyticsDatabase;
        this.c = workManager;
        this.d = x0Var;
    }

    public static JSONObject a(n nVar, List list, y0 y0Var) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put(HiAnalyticsConstant.BI_KEY_APP_ID, y0Var.a).put("app_name", y0Var.b).put("c_sdk_ver", "4.47.0").put("client_os", y0Var.c).put("comp", "braintreeclientsdk").put("device_manufacturer", Build.MANUFACTURER).put("mobile_device_model", Build.MODEL).put("drop_in_sdk_ver", y0Var.d).put("event_source", "mobile-native").put("merchant_sdk_env", y0Var.e).put("api_integration_type", y0Var.f).put("is_simulator", y0Var.g).put("mapv", y0Var.h).put("merchant_id", y0Var.i).put("platform", "Android").put("session_id", y0Var.j);
        kotlin.jvm.internal.i.e(jSONObjectPut, "JSONObject()\n           …ESSION_ID_KEY, sessionId)");
        if (nVar != null) {
            if (nVar instanceof n0) {
                jSONObjectPut.put("authorization_fingerprint", ((n0) nVar).c);
            } else {
                jSONObjectPut.put("tokenization_key", nVar.a());
            }
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("batch_params", jSONObjectPut);
        JSONArray jSONArray = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            f fVar = (f) it.next();
            jSONArray.put(new JSONObject().put("event_name", fVar.a).putOpt("paypal_context_id", fVar.b).putOpt("link_type", fVar.c).put("t", fVar.d).put("venmo_installed", fVar.e).put("is_vault", fVar.f).put("tenant_name", "Braintree"));
        }
        jSONObject.put("event_params", jSONArray);
        JSONObject jSONObjectPut2 = new JSONObject().put(ProtocolConst.KEY_EVENTS, new JSONArray(new JSONObject[]{jSONObject}));
        kotlin.jvm.internal.i.e(jSONObjectPut2, "JSONObject().put(EVENTS_…NTAINER_KEY, eventsArray)");
        return jSONObjectPut2;
    }
}
