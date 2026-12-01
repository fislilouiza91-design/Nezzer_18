package rv;

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.event.AHEAeUTEventHandler;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import ke.f;
import ke.i;
import kotlin.Result;
import kotlin.g;
import kotlin.l;
import o40.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {

    @NotNull
    public static final a a = new a();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final long a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1230890477") ? ((Long) iSurgeon.surgeon$dispatch("-1230890477", new Object[]{this})).longValue() : AHEAeUTEventHandler.DX_EVENT_AEUT;
        }

        public final void b(@Nullable com.aliexpress.component.ahe.event.a aVar, @Nullable f fVar, @Nullable RecyclerView recyclerView, @Nullable JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1835371144")) {
                iSurgeon.surgeon$dispatch("-1835371144", new Object[]{this, aVar, fVar, recyclerView, jSONObject});
                return;
            }
            h hVar = h.a;
            if (hVar.c()) {
                System.out.println((Object) "AHESearchUTEventHandler: startTrack");
                if (hVar.d()) {
                    hVar.a().add("startTrack");
                }
            }
            if (aVar == null || jSONObject.isEmpty()) {
                HashMap map = new HashMap();
                map.put("contextValid", String.valueOf(aVar != null));
                map.put("spmTrackValid", String.valueOf(true));
                map.put("argsValid", String.valueOf(!jSONObject.isEmpty()));
                String jSONString = jSONObject.toJSONString();
                if (jSONString == null) {
                    jSONString = InitSecurityBridge.BLANK_STRING;
                }
                map.put("args", jSONString);
                map.put("errMsg", "contextOrSpmTrackOrArgsNull");
                i.u("snap_shot_ut_track_handle", map);
                return;
            }
            try {
                JSONArray jSONArray = jSONObject.getJSONArray("args");
                Object obj = jSONArray.get(0);
                String string = obj != null ? obj.toString() : null;
                Object obj2 = jSONArray.get(1);
                String string2 = obj2 != null ? obj2.toString() : null;
                Object obj3 = jSONArray.get(2);
                String string3 = obj3 != null ? obj3.toString() : null;
                JSONObject jSONObject2 = jSONArray.size() > 3 ? jSONArray.getJSONObject(3) : null;
                a aVar2 = d.a;
                Map<String, String> mapD = aVar.d();
                kotlin.jvm.internal.i.e(mapD, "aeUserContext.utParam");
                aVar2.c(mapD, string, string2, string3, jSONObject2, fVar);
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }

        /* JADX WARN: Code duplicated, block: B:20:0x005d A[Catch: Exception -> 0x0059, TRY_LEAVE, TryCatch #0 {Exception -> 0x0059, blocks: (B:17:0x004f, B:20:0x005d), top: B:66:0x004f }] */
        public final void c(Map map, String str, String str2, String str3, JSONObject jSONObject, f fVar) {
            String str4;
            HashMap<String, String> map2;
            ke.g spmTracker;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-426307425")) {
                iSurgeon.surgeon$dispatch("-426307425", new Object[]{this, map, str, str2, str3, jSONObject, fVar});
                return;
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            try {
                map2 = (HashMap) JSON.parseObject(JSON.toJSONString(jSONObject), HashMap.class);
                if (map2 != null) {
                    try {
                        str4 = map2.get("spm-cnt");
                    } catch (Exception unused) {
                        str4 = InitSecurityBridge.BLANK_STRING;
                    }
                } else {
                    str4 = null;
                }
                if (map2 != null) {
                    try {
                        map2.put("isFromSnapshot", "true");
                        if (map2 != null) {
                            map2.putAll(map);
                        }
                    } catch (Exception unused2) {
                    }
                } else if (map2 != null) {
                    map2.putAll(map);
                }
            } catch (Exception unused3) {
                str4 = InitSecurityBridge.BLANK_STRING;
                map2 = null;
            }
            if (!kotlin.jvm.internal.i.a(str, "2101")) {
                if (kotlin.jvm.internal.i.a(str, "19999")) {
                    i.u(str3, map2);
                    return;
                } else {
                    if (kotlin.jvm.internal.i.a(str, "2201")) {
                        if (TextUtils.isEmpty(str2)) {
                            e.a.b(InitSecurityBridge.BLANK_STRING, str3, map2);
                            return;
                        } else {
                            e.a.b(str2, str3, map2);
                            return;
                        }
                    }
                    return;
                }
            }
            if (str4 == null || str4.length() == 0) {
                HashMap map3 = new HashMap();
                map3.put("kvMap", String.valueOf(map2));
                map3.put("errMsg", "searchUTCLickSpmCntZero");
                i.u("snap_shot_ut_track_handle", map3);
                str4 = "a1z65.home.10009201.";
            }
            f fVarA = ke.g.a(fVar);
            if (fVarA != null && (spmTracker = fVarA.getSpmTracker()) != null) {
                spmTracker.g(str4);
            }
            i.F(str2, str3, map2);
            Iterator<T> it = e.a.a().iterator();
            while (it.hasNext()) {
                Map map4 = (Map) it.next();
                Object obj = map4.get("pageName");
                String string = obj != null ? obj.toString() : null;
                Object obj2 = map4.get("utName");
                String string2 = obj2 != null ? obj2.toString() : null;
                Object obj3 = map4.get("kvMap");
                HashMap map5 = obj3 instanceof HashMap ? (HashMap) obj3 : null;
                if (str2 == null || str2.length() == 0) {
                    i.g(string2, map5);
                } else {
                    i.f(string, string2, map5);
                }
            }
        }
    }
}
