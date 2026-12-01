package s70;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.taffy.bus.EventStatus;
import kotlin.jvm.internal.Lambda;
import kotlin.l;
import kotlin.text.s;
import kotlin.text.w;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f extends me0.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a d = new a();

    @NotNull
    public final Lambda c;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final Integer a(@Nullable JSONObject jSONObject) {
            Object obj;
            JSONObject jSONObject2;
            JSONObject jSONObject3;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-5627643")) {
                return (Integer) iSurgeon.surgeon$dispatch("-5627643", new Object[]{this, jSONObject});
            }
            if (jSONObject == null || (jSONObject3 = jSONObject.getJSONObject("dinamicParam")) == null || (obj = jSONObject3.get("index")) == null) {
                obj = jSONObject != null ? jSONObject.get("index") : null;
                if (obj == null) {
                    obj = (jSONObject == null || (jSONObject2 = jSONObject.getJSONObject("params")) == null) ? null : jSONObject2.get("index");
                    if (obj == null) {
                        return null;
                    }
                }
            }
            if (obj instanceof Number) {
                return Integer.valueOf(((Number) obj).intValue());
            }
            if (obj instanceof String) {
                return s.h(w.X((String) obj).toString());
            }
            return null;
        }
    }

    public f(@NotNull p<? super Integer, ? super AHERuntimeContext, l> pVar) {
        this.c = (Lambda) pVar;
    }

    @NotNull
    public final EventStatus c(@Nullable me0.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-102165122")) {
            return (EventStatus) iSurgeon.surgeon$dispatch("-102165122", new Object[]{this, cVar});
        }
        Integer numA = d.a(a());
        if (numA == null || numA.intValue() < 0) {
            return EventStatus.FAIL;
        }
        this.c.invoke(numA, cVar != null ? (AHERuntimeContext) cVar.e("runtimeContext") : null);
        return EventStatus.SUCCESS;
    }
}
