package e60;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.o;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final c a = new c();

    public final boolean a(@Nullable JSONObject jSONObject, @Nullable String str) {
        boolean z = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "732902528")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("732902528", new Object[]{this, jSONObject, str})).booleanValue();
        }
        if (str.length() != 0) {
            JSONArray jSONArray = jSONObject != null ? jSONObject.getJSONArray("vehicleInfoList") : null;
            if (jSONArray != null) {
                boolean z2 = false;
                for (Object obj : jSONArray) {
                    JSONObject jSONObject2 = obj instanceof JSONObject ? (JSONObject) obj : null;
                    if (i.a(jSONObject2 != null ? jSONObject2.getString("treeKey") : null, str)) {
                        z2 = true;
                    }
                }
                if (z2) {
                    for (Object obj2 : jSONArray) {
                        JSONObject jSONObject3 = obj2 instanceof JSONObject ? (JSONObject) obj2 : null;
                        if (jSONObject3 != null) {
                            String str2 = i.a(jSONObject3.getString("treeKey"), str) ? "true" : "false";
                            if (!i.a(jSONObject3.getString("selected"), str2)) {
                                jSONObject3.put("selected", str2);
                                z = true;
                            }
                        }
                    }
                    return z;
                }
            }
        }
        return false;
    }

    public final boolean b(@NotNull IGalaxyComponent iGalaxyComponent) {
        JSONObject fields;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1563400300")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1563400300", new Object[]{this, iGalaxyComponent})).booleanValue();
        }
        i.f(iGalaxyComponent, "component");
        String compName = iGalaxyComponent.getCompName();
        String compName2 = iGalaxyComponent.getCompName();
        String tag = iGalaxyComponent.getTag();
        JSONObject engineInfo = iGalaxyComponent.getEngineInfo();
        ArrayList arrayListL = o.l(new String[]{compName, compName2, tag, engineInfo != null ? engineInfo.getString("compName") : null});
        if (!arrayListL.isEmpty()) {
            Iterator it = arrayListL.iterator();
            while (it.hasNext()) {
                if (w.u((String) it.next(), "vehicle", true)) {
                }
            }
            fields = iGalaxyComponent.getFields();
            if (fields == null) {
            }
            return false;
        }
        fields = iGalaxyComponent.getFields();
        if (fields == null || (!fields.containsKey("vehicleSelectUrl") && !fields.containsKey("carAdditionalInfo"))) {
            return false;
        }
        return true;
    }
}
