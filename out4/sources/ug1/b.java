package ug1;

import android.os.Bundle;
import com.facebook.appevents.AppEvent;
import com.facebook.appevents.ondeviceprocessing.RemoteServiceWrapper;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.o;
import com.facebook.internal.p0;
import com.facebook.p;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.y;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {

    @NotNull
    public static final b a = new b();

    @JvmStatic
    @Nullable
    public static final Bundle a(@NotNull RemoteServiceWrapper.EventType eventType, @NotNull String str, @NotNull List<AppEvent> list) {
        if (!dh1.a.b(b.class)) {
            try {
                i.f(eventType, "eventType");
                i.f(list, "appEvents");
                Bundle bundle = new Bundle();
                bundle.putString("event", eventType.getEventType());
                bundle.putString(HiAnalyticsConstant.BI_KEY_APP_ID, str);
                if (RemoteServiceWrapper.EventType.CUSTOM_APP_EVENTS != eventType) {
                    return bundle;
                }
                JSONArray jSONArrayB = a.b(str, list);
                if (jSONArrayB.length() != 0) {
                    bundle.putString("custom_events", jSONArrayB.toString());
                    return bundle;
                }
            } catch (Throwable th) {
                dh1.a.a(b.class, th);
                return null;
            }
        }
        return null;
    }

    public final JSONArray b(String str, List list) {
        if (dh1.a.b(this)) {
            return null;
        }
        try {
            JSONArray jSONArray = new JSONArray();
            ArrayList<AppEvent> arrayListJ0 = y.j0(list);
            rg1.a.b(arrayListJ0);
            boolean z = false;
            if (!dh1.a.b(this)) {
                try {
                    o oVarH = FetchedAppSettingsManager.h(str, false);
                    if (oVarH != null) {
                        z = oVarH.a;
                    }
                } catch (Throwable th) {
                    dh1.a.a(this, th);
                }
            }
            for (AppEvent appEvent : arrayListJ0) {
                if (!appEvent.isChecksumValid()) {
                    p0 p0Var = p0.a;
                    i.l(appEvent, "Event with invalid checksum: ");
                    p pVar = p.a;
                } else if (!appEvent.isImplicit() || (appEvent.isImplicit() && z)) {
                    jSONArray.put(appEvent.getJsonObject());
                }
            }
            return jSONArray;
        } catch (Throwable th2) {
            dh1.a.a(this, th2);
            return null;
        }
    }
}
