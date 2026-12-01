package a00;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    @Nullable
    public final b00.a a(@Nullable String str) {
        Object obj;
        b00.a aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1941020541")) {
            return (b00.a) iSurgeon.surgeon$dispatch("-1941020541", new Object[]{this, str});
        }
        if (str == null || str.length() == 0) {
            return null;
        }
        try {
            JSONObject object = JSON.parseObject(str);
            if (object == null) {
                aVar = null;
            } else {
                int intValue = object.getIntValue("total");
                String string = object.getString("dayKey");
                if (string == null) {
                    string = InitSecurityBridge.BLANK_STRING;
                }
                aVar = new b00.a(intValue, string, object.getIntValue("dayCount"));
            }
            obj = Result.constructor-impl(aVar);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        return (b00.a) (Result.isFailure-impl(obj) ? null : obj);
    }

    @NotNull
    public final String b(@NotNull b00.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "529847451")) {
            return (String) iSurgeon.surgeon$dispatch("529847451", new Object[]{this, aVar});
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("total", Integer.valueOf(aVar.c()));
        jSONObject.put("dayKey", aVar.b());
        jSONObject.put("dayCount", Integer.valueOf(aVar.a()));
        String jSONString = jSONObject.toJSONString();
        i.e(jSONString, "obj.toJSONString()");
        return jSONString;
    }
}
