package com.facebook;

import android.content.Context;
import android.content.SharedPreferences;
import com.facebook.appevents.internal.AppEventsLoggerUtility;
import com.facebook.internal.AttributionIdentifiers;
import com.facebook.internal.p0;
import com.huawei.hms.ads.installreferrer.api.ReferrerDetails;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class o implements Runnable {
    public final /* synthetic */ Context a;
    public final /* synthetic */ String b;

    public /* synthetic */ o(Context context, String str) {
        this.a = context;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.a;
        String str = this.b;
        p pVar = p.a;
        pVar.getClass();
        try {
            if (dh1.a.b(pVar)) {
                return;
            }
            try {
                AttributionIdentifiers attributionIdentifiersA = AttributionIdentifiers.a.a(context);
                SharedPreferences sharedPreferences = context.getSharedPreferences("com.facebook.sdk.attributionTracking", 0);
                String strL = kotlin.jvm.internal.i.l("ping", str);
                long j = sharedPreferences.getLong(strL, 0L);
                try {
                    HashMap map = AppEventsLoggerUtility.a;
                    JSONObject jSONObjectA = AppEventsLoggerUtility.a(AppEventsLoggerUtility.GraphAPIActivityType.MOBILE_INSTALL_EVENT, attributionIdentifiersA, ng1.k.a(context), p.g(context), context);
                    ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = ng1.l.c;
                    String strC = ng1.l.a.c();
                    if (strC != null) {
                        jSONObjectA.put(ReferrerDetails.KEY_INSTALL_REFERRER, strC);
                    }
                    String str2 = String.format("%s/activities", Arrays.copyOf(new Object[]{str}, 1));
                    p.u.getClass();
                    String str3 = GraphRequest.j;
                    GraphRequest graphRequestH = GraphRequest.c.h(null, str2, jSONObjectA, null);
                    if (j == 0 && graphRequestH.c().c == null) {
                        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                        editorEdit.putLong(strL, System.currentTimeMillis());
                        editorEdit.apply();
                        com.facebook.internal.d0.a aVar = com.facebook.internal.d0.d;
                        LoggingBehavior loggingBehavior = LoggingBehavior.APP_EVENTS;
                        String str4 = p.b;
                        kotlin.jvm.internal.i.e(str4, "TAG");
                        com.facebook.internal.d0.a.a(loggingBehavior, str4, "MOBILE_APP_INSTALL has been logged");
                    }
                } catch (JSONException e) {
                    throw new FacebookException("An error occurred while publishing install.", e);
                }
            } catch (Exception unused) {
                p0 p0Var = p0.a;
            }
        } catch (Throwable th) {
            dh1.a.a(pVar, th);
        }
    }
}
