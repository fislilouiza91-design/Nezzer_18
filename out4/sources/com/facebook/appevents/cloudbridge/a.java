package com.facebook.appevents.cloudbridge;

import android.content.SharedPreferences;
import com.facebook.FacebookRequestError;
import com.facebook.GraphRequest;
import com.facebook.GraphResponse;
import com.facebook.LoggingBehavior;
import com.facebook.internal.d0;
import com.facebook.internal.p0;
import com.facebook.p;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import kotlin.collections.y;
import kotlin.text.w;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class a implements GraphRequest.b {
    @Override // com.facebook.GraphRequest.b
    public final void a(GraphResponse graphResponse) {
        boolean zBooleanValue = false;
        b.a.getClass();
        String str = b.b;
        linkedHashMap = null;
        linkedHashMap = null;
        linkedHashMap = null;
        linkedHashMap = null;
        linkedHashMap = null;
        linkedHashMap = null;
        linkedHashMap = null;
        linkedHashMap = null;
        LinkedHashMap linkedHashMap = null;
        FacebookRequestError facebookRequestError = graphResponse.c;
        if (facebookRequestError != null) {
            d0.a aVar = d0.d;
            LoggingBehavior loggingBehavior = LoggingBehavior.APP_EVENTS;
            if (str == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            d0.a.b(loggingBehavior, str, " \n\nGraph Response Error: \n================\nResponse Error: %s\nResponse Error Exception: %s\n\n ", facebookRequestError.toString(), String.valueOf(facebookRequestError.getException()));
            if (!dh1.a.b(b.class)) {
                try {
                    SharedPreferences sharedPreferences = p.a().getSharedPreferences("com.facebook.sdk.CloudBridgeSavedCredentials", 0);
                    if (sharedPreferences != null) {
                        SettingsAPIFields settingsAPIFields = SettingsAPIFields.DATASETID;
                        String string = sharedPreferences.getString(settingsAPIFields.getRawValue(), null);
                        SettingsAPIFields settingsAPIFields2 = SettingsAPIFields.URL;
                        String string2 = sharedPreferences.getString(settingsAPIFields2.getRawValue(), null);
                        SettingsAPIFields settingsAPIFields3 = SettingsAPIFields.ACCESSKEY;
                        String string3 = sharedPreferences.getString(settingsAPIFields3.getRawValue(), null);
                        if (string != null && !w.E(string) && string2 != null && !w.E(string2) && string3 != null && !w.E(string3)) {
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                            linkedHashMap2.put(settingsAPIFields2.getRawValue(), string2);
                            linkedHashMap2.put(settingsAPIFields.getRawValue(), string);
                            linkedHashMap2.put(settingsAPIFields3.getRawValue(), string3);
                            d0.a.b(loggingBehavior, str.toString(), " \n\nLoading Cloudbridge settings from saved Prefs: \n================\n DATASETID: %s\n URL: %s \n ACCESSKEY: %s \n\n ", string, string2, string3);
                            linkedHashMap = linkedHashMap2;
                        }
                    }
                } catch (Throwable th) {
                    dh1.a.a(b.class, th);
                }
            }
            if (linkedHashMap != null) {
                URL url = new URL(String.valueOf(linkedHashMap.get(SettingsAPIFields.URL.getRawValue())));
                HashSet<Integer> hashSet = d.a;
                d.a(String.valueOf(linkedHashMap.get(SettingsAPIFields.DATASETID.getRawValue())), url.getProtocol() + "://" + ((Object) url.getHost()), String.valueOf(linkedHashMap.get(SettingsAPIFields.ACCESSKEY.getRawValue())));
                b.c = true;
                return;
            }
            return;
        }
        d0.a aVar2 = d0.d;
        LoggingBehavior loggingBehavior2 = LoggingBehavior.APP_EVENTS;
        if (str == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        d0.a.b(loggingBehavior2, str, " \n\nGraph Response Received: \n================\n%s\n\n ", graphResponse);
        try {
            p0 p0Var = p0.a;
            JSONObject jSONObject = graphResponse.b;
            Object obj = jSONObject != null ? jSONObject.get("data") : null;
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type org.json.JSONArray");
            }
            HashMap mapH = p0.h(new JSONObject((String) y.I(p0.g((JSONArray) obj))));
            String str2 = (String) mapH.get(SettingsAPIFields.URL.getRawValue());
            String str3 = (String) mapH.get(SettingsAPIFields.DATASETID.getRawValue());
            String str4 = (String) mapH.get(SettingsAPIFields.ACCESSKEY.getRawValue());
            if (str2 == null || str3 == null || str4 == null) {
                d0.a.a(loggingBehavior2, str, "CloudBridge Settings API response doesn't have valid data");
                return;
            }
            try {
                d.a(str3, str2, str4);
                b.a(mapH);
                SettingsAPIFields settingsAPIFields4 = SettingsAPIFields.ENABLED;
                if (mapH.get(settingsAPIFields4.getRawValue()) != null) {
                    Object obj2 = mapH.get(settingsAPIFields4.getRawValue());
                    if (obj2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                    zBooleanValue = ((Boolean) obj2).booleanValue();
                }
                b.c = zBooleanValue;
            } catch (MalformedURLException e) {
                d0.a aVar3 = d0.d;
                d0.a.b(LoggingBehavior.APP_EVENTS, str, "CloudBridge Settings API response doesn't have valid url\n %s ", kotlin.b.b(e));
            }
        } catch (NullPointerException e2) {
            d0.a aVar4 = d0.d;
            d0.a.b(LoggingBehavior.APP_EVENTS, str, "CloudBridge Settings API response is not a valid json: \n%s ", kotlin.b.b(e2));
        } catch (JSONException e3) {
            d0.a aVar5 = d0.d;
            d0.a.b(LoggingBehavior.APP_EVENTS, str, "CloudBridge Settings API response is not a valid json: \n%s ", kotlin.b.b(e3));
        }
    }
}
