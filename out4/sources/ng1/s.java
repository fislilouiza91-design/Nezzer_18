package ng1;

import android.content.Context;
import android.os.Bundle;
import com.facebook.GraphRequest;
import com.facebook.appevents.AppEvent;
import com.facebook.appevents.internal.AppEventsLoggerUtility;
import com.facebook.internal.AttributionIdentifiers;
import com.facebook.internal.p0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class s {

    @NotNull
    public final AttributionIdentifiers a;

    @NotNull
    public final String b;

    @NotNull
    public ArrayList c = new ArrayList();

    @NotNull
    public final ArrayList d = new ArrayList();
    public int e;

    public s(@NotNull AttributionIdentifiers attributionIdentifiers, @NotNull String str) {
        this.a = attributionIdentifiers;
        this.b = str;
    }

    public final synchronized void a(@NotNull AppEvent appEvent) {
        if (dh1.a.b(this)) {
            return;
        }
        try {
            kotlin.jvm.internal.i.f(appEvent, "event");
            if (this.c.size() + this.d.size() >= 1000) {
                this.e++;
            } else {
                this.c.add(appEvent);
            }
        } catch (Throwable th) {
            dh1.a.a(this, th);
        }
    }

    public final synchronized int b() {
        if (dh1.a.b(this)) {
            return 0;
        }
        try {
            return this.c.size();
        } catch (Throwable th) {
            dh1.a.a(this, th);
            return 0;
        }
    }

    @NotNull
    public final synchronized List<AppEvent> c() {
        if (dh1.a.b(this)) {
            return null;
        }
        try {
            ArrayList arrayList = this.c;
            this.c = new ArrayList();
            return arrayList;
        } catch (Throwable th) {
            dh1.a.a(this, th);
            return null;
        }
    }

    public final int d(@NotNull GraphRequest graphRequest, @NotNull Context context, boolean z, boolean z2) {
        Throwable th;
        Throwable th2;
        if (dh1.a.b(this)) {
            return 0;
        }
        try {
            try {
                synchronized (this) {
                    try {
                        int i = this.e;
                        rg1.a aVar = rg1.a.a;
                        rg1.a.b(this.c);
                        this.d.addAll(this.c);
                        this.c.clear();
                        JSONArray jSONArray = new JSONArray();
                        for (AppEvent appEvent : this.d) {
                            try {
                                if (!appEvent.isChecksumValid()) {
                                    p0 p0Var = p0.a;
                                    kotlin.jvm.internal.i.l(appEvent, "Event with invalid checksum: ");
                                    com.facebook.p pVar = com.facebook.p.a;
                                } else if (z || !appEvent.isImplicit()) {
                                    jSONArray.put(appEvent.getJsonObject());
                                }
                            } catch (Throwable th3) {
                                th2 = th3;
                            }
                        }
                        if (jSONArray.length() != 0) {
                            kotlin.l lVar = kotlin.l.a;
                            e(graphRequest, context, i, jSONArray, z2);
                            return jSONArray.length();
                        }
                        try {
                            return 0;
                        } catch (Throwable th4) {
                            th = th4;
                            dh1.a.a(this, th);
                            return 0;
                        }
                    } catch (Throwable th5) {
                        th2 = th5;
                    }
                    throw th2;
                }
            } catch (Throwable th6) {
                th = th6;
                th = th;
                dh1.a.a(this, th);
                return 0;
            }
        } catch (Throwable th7) {
            th = th7;
            th = th;
            dh1.a.a(this, th);
            return 0;
        }
    }

    public final void e(GraphRequest graphRequest, Context context, int i, JSONArray jSONArray, boolean z) {
        JSONObject jSONObject;
        try {
            if (dh1.a.b(this)) {
                return;
            }
            try {
                HashMap map = AppEventsLoggerUtility.a;
                jSONObject = AppEventsLoggerUtility.a(AppEventsLoggerUtility.GraphAPIActivityType.CUSTOM_APP_EVENTS, this.a, this.b, z, context);
                if (this.e > 0) {
                    jSONObject.put("num_skipped_events", i);
                }
            } catch (JSONException unused) {
                jSONObject = new JSONObject();
            }
            graphRequest.c = jSONObject;
            Bundle bundle = graphRequest.d;
            String string = jSONArray.toString();
            kotlin.jvm.internal.i.e(string, "events.toString()");
            bundle.putString("custom_events", string);
            graphRequest.e = string;
            graphRequest.d = bundle;
        } catch (Throwable th) {
            dh1.a.a(this, th);
        }
    }
}
