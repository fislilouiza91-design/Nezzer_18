package nx;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2089731390")) {
            return (String) iSurgeon.surgeon$dispatch("2089731390", new Object[]{this});
        }
        String strN = b().n("appId_list", InitSecurityBridge.BLANK_STRING);
        return strN == null ? InitSecurityBridge.BLANK_STRING : strN;
    }

    public final ib0.a b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "212244600") ? (ib0.a) iSurgeon.surgeon$dispatch("212244600", new Object[]{this}) : ib0.a.c();
    }

    @NotNull
    public final List<ox.a> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1043640527")) {
            return (List) iSurgeon.surgeon$dispatch("-1043640527", new Object[]{this});
        }
        String strN = b().n("test_params", InitSecurityBridge.BLANK_STRING);
        if (strN == null) {
            strN = InitSecurityBridge.BLANK_STRING;
        }
        if (strN.length() == 0) {
            return EmptyList.INSTANCE;
        }
        try {
            JSONArray array = JSON.parseArray(strN);
            if (array == null) {
                return EmptyList.INSTANCE;
            }
            ArrayList arrayList = new ArrayList();
            int size = array.size();
            for (int i = 0; i < size; i++) {
                JSONObject jSONObject = array.getJSONObject(i);
                String string = jSONObject.getString("key");
                if (string == null) {
                    string = InitSecurityBridge.BLANK_STRING;
                }
                String string2 = jSONObject.getString("value");
                if (string2 == null) {
                    string2 = InitSecurityBridge.BLANK_STRING;
                }
                arrayList.add(new ox.a(string, string2));
            }
            return arrayList;
        } catch (Exception unused) {
            return EmptyList.INSTANCE;
        }
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-212107451") ? ((Boolean) iSurgeon.surgeon$dispatch("-212107451", new Object[]{this})).booleanValue() : b().a("srp_stream_disable", false);
    }
}
