package g60;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.taffy.bus.EventStatus;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.framework.pojo.Env;
import com.aliexpress.service.nav.Nav;
import dh0.c0;
import java.util.HashMap;
import kotlin.Result;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class k extends me0.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final EventStatus c(@Nullable me0.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "23730180")) {
            return (EventStatus) iSurgeon.surgeon$dispatch("23730180", new Object[]{this, cVar});
        }
        try {
            JSONObject jSONObjectA = a();
            if (jSONObjectA == null) {
                Result.constructor-impl(kotlin.l.a);
                return EventStatus.FAIL;
            }
            JSONObject jSONObject = jSONObjectA.getJSONObject("params");
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            String string = jSONObjectA.getString(DialogData.ActionBtn.ACTION_URL);
            if (string == null) {
                string = jSONObject.getString(DialogData.ActionBtn.ACTION_URL);
            }
            if (string != null && string.length() != 0) {
                String string2 = jSONObjectA.getString("pageType");
                HashMap mapF = cVar != null ? cVar.f() : null;
                if (mapF != null) {
                    for (String str : mapF.keySet()) {
                        jSONObject.put(str, mapF.get(str));
                    }
                }
                if (kotlin.jvm.internal.i.a(string2, "Native")) {
                    f(string, jSONObject, cVar != null ? cVar.b() : null);
                } else if (kotlin.jvm.internal.i.a(string2, "H5")) {
                    e(string, jSONObject, jSONObjectA.getJSONObject("extra"), cVar != null ? cVar.b() : null);
                } else {
                    f(string, jSONObject, cVar != null ? cVar.b() : null);
                }
                return EventStatus.SUCCESS;
            }
            return EventStatus.IGNORE;
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final Bundle d(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1071556537")) {
            return (Bundle) iSurgeon.surgeon$dispatch("1071556537", new Object[]{this, jSONObject});
        }
        Bundle bundle = new Bundle();
        if (jSONObject != null) {
            try {
                for (String str : jSONObject.keySet()) {
                    if (!TextUtils.isEmpty(str)) {
                        Object obj = jSONObject.get(str);
                        if (obj instanceof Boolean) {
                            bundle.putBoolean(str, ((Boolean) obj).booleanValue());
                        } else if (obj instanceof Integer) {
                            bundle.putString(str, String.valueOf(((Number) obj).intValue()));
                        } else if (obj instanceof Double) {
                            bundle.putDouble(str, ((Number) obj).doubleValue());
                        } else if (obj instanceof Long) {
                            bundle.putString(str, String.valueOf(((Number) obj).longValue()));
                        } else if (obj instanceof String) {
                            bundle.putString(str, (String) obj);
                        }
                    }
                }
            } catch (Exception unused) {
                com.aliexpress.service.utils.l.c("OpenUrlEventListener createBundle:", jSONObject.toString(), new Object[0]);
            }
        }
        return bundle;
    }

    public final void e(String str, JSONObject jSONObject, JSONObject jSONObject2, Context context) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1242417957")) {
            iSurgeon.surgeon$dispatch("-1242417957", new Object[]{this, str, jSONObject, jSONObject2, context});
            return;
        }
        if (str == null || !(!w.E(str))) {
            return;
        }
        StringBuilder sb = new StringBuilder(str);
        sb.append("locale=");
        sb.append(Env.findLocale());
        for (String str2 : jSONObject.keySet()) {
            if (!TextUtils.isEmpty(str2) && (obj = jSONObject.get(str2)) != null) {
                sb.append("&");
                sb.append(str2);
                sb.append("=");
                sb.append(obj);
            }
        }
        Bundle bundleD = d(jSONObject2);
        bundleD.putString(DialogData.ActionBtn.ACTION_URL, sb.toString());
        Nav.d(context).C(bundleD).z("https://m.aliexpress.com/app/web_view.htm");
    }

    public final void f(String str, JSONObject jSONObject, Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1113409701")) {
            iSurgeon.surgeon$dispatch("-1113409701", new Object[]{this, str, jSONObject, context});
            return;
        }
        Bundle bundleD = d(jSONObject);
        if (context != null) {
            a9.f.a(context, bundleD, str);
            c0.i(context instanceof Activity ? (Activity) context : null);
        }
    }
}
