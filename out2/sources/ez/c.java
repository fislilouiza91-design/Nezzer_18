package ez;

import android.app.Activity;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$snapShotActionInterface$1;
import com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$snapShotActionInterface$2;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.event.AHEAeUTEventHandler;
import com.aliexpress.component.ahe.event.AHEExposureEventHandler;
import com.aliexpress.component.ahe.event.AHEHTapEventHandler;
import com.aliexpress.service.nav.Nav;
import java.util.HashMap;
import ke.f;
import ke.i;
import kotlin.Result;
import kotlin.g;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements y4.d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final RcmdTabPageFragment$snapShotActionInterface$1 a;

    @NotNull
    public final RcmdTabPageFragment$snapShotActionInterface$2 b;

    public c(@NotNull RcmdTabPageFragment$snapShotActionInterface$1 rcmdTabPageFragment$snapShotActionInterface$1, @NotNull RcmdTabPageFragment$snapShotActionInterface$2 rcmdTabPageFragment$snapShotActionInterface$2) {
        this.a = rcmdTabPageFragment$snapShotActionInterface$1;
        this.b = rcmdTabPageFragment$snapShotActionInterface$2;
    }

    public final boolean a(long j, @NotNull JSONObject jSONObject) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "808517336")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("808517336", new Object[]{this, Long.valueOf(j), jSONObject})).booleanValue();
        }
        try {
            if (ky.b.a.b()) {
                StringBuilder sb = new StringBuilder();
                sb.append(ky.b.a("RcmdTabPage"));
                sb.append(": ");
                sb.append("snapShotAction eventId=" + j + " params=" + jSONObject);
                System.out.println((Object) sb.toString());
            }
            if (j == AHEHTapEventHandler.DX_EVENT_HTAP) {
                c(jSONObject);
            } else if (j == AHEExposureEventHandler.DX_EVENT_EXPOSURE) {
                b(jSONObject);
            } else if (j == AHEAeUTEventHandler.DX_EVENT_AEUT) {
                d(jSONObject);
            }
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null && ky.b.a.b()) {
            StringBuilder sb2 = new StringBuilder();
            StringBuilder sbA = com.aliexpress.android.aesearch.category.module.categorynav.d.a("RcmdTabPage", ": ", "snapShotAction eventId=", sb2);
            sbA.append(j);
            sbA.append(" failed: ");
            sbA.append(th2.getMessage());
            sb2.append(sbA.toString());
            System.out.println((Object) sb2.toString());
        }
        return y4.d.a.a(this, j, jSONObject);
    }

    public final void b(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1540952303")) {
            iSurgeon.surgeon$dispatch("-1540952303", new Object[]{this, jSONObject});
            return;
        }
        String string = jSONObject.getString("spm");
        String str = InitSecurityBridge.BLANK_STRING;
        if (string == null) {
            string = InitSecurityBridge.BLANK_STRING;
        }
        if (string.length() == 0) {
            return;
        }
        f fVar = (f) invoke();
        String page = fVar != null ? fVar.getPage() : null;
        if (page != null) {
            str = page;
        }
        HashMap mapA = android.taobao.windvane.jsbridge.c.a("spm-cnt", string, "isFromSnapshot", "true");
        mapA.put("isCache", "true");
        i.f(str, "Floor_Exposure", mapA);
    }

    public final void c(JSONObject jSONObject) {
        JSONArray jSONArray;
        f fVarA;
        ke.g spmTracker;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-896738449")) {
            iSurgeon.surgeon$dispatch("-896738449", new Object[]{this, jSONObject});
            return;
        }
        Activity activity = (Activity) invoke();
        if (activity == null || (jSONArray = jSONObject.getJSONArray("args")) == null || jSONArray.isEmpty()) {
            return;
        }
        String string = jSONArray.getString(0);
        if (string == null) {
            string = InitSecurityBridge.BLANK_STRING;
        }
        if (string.length() == 0) {
            return;
        }
        String string2 = jSONObject.getString("spm");
        f fVar = (f) invoke();
        if (string2 != null && string2.length() != 0 && fVar != null && (fVarA = ke.g.a(fVar)) != null && (spmTracker = fVarA.getSpmTracker()) != null) {
            spmTracker.g(string2);
        }
        Nav.d(activity).z(string);
    }

    public final void d(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "171873257")) {
            iSurgeon.surgeon$dispatch("171873257", new Object[]{this, jSONObject});
            return;
        }
        JSONArray jSONArray = jSONObject.getJSONArray("args");
        if (jSONArray != null && jSONArray.size() >= 3) {
            String string = jSONArray.getString(0);
            String str = InitSecurityBridge.BLANK_STRING;
            if (string == null) {
                string = InitSecurityBridge.BLANK_STRING;
            }
            String string2 = jSONArray.getString(1);
            if (string2 == null) {
                f fVar = (f) invoke();
                string2 = fVar != null ? fVar.getPage() : null;
                if (string2 == null) {
                    string2 = InitSecurityBridge.BLANK_STRING;
                }
            }
            String string3 = jSONArray.getString(2);
            if (string3 != null) {
                str = string3;
            }
            if (string.length() == 0 || str.length() == 0) {
                return;
            }
            JSONObject jSONObject2 = jSONArray.size() > 3 ? jSONArray.getJSONObject(3) : null;
            HashMap map = jSONObject2 != null ? (HashMap) JSON.parseObject(jSONObject2.toJSONString(), HashMap.class) : null;
            HashMap map2 = map != null ? map : null;
            if (map2 == null) {
                map2 = new HashMap();
            }
            map2.put("isFromSnapshot", "true");
            map2.put("isCache", "true");
            int iHashCode = string.hashCode();
            if (iHashCode == 1538176) {
                if (string.equals("2101")) {
                    i.F(string2, str, map2);
                }
            } else if (iHashCode == 1539137) {
                if (string.equals("2201")) {
                    i.f(string2, str, map2);
                }
            } else if (iHashCode == 47007217 && string.equals("19999")) {
                i.u(str, map2);
            }
        }
    }
}
