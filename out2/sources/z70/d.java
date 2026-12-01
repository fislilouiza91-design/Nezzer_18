package z70;

import android.graphics.Color;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Result;
import kotlin.g;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final d a = new d();

    public static int b(d dVar, JSONObject jSONObject) {
        Integer numValueOf;
        Object obj;
        dVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-419983779")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-419983779", new Object[]{dVar, jSONObject, "orderLineSize", 0})).intValue();
        }
        if (jSONObject != null) {
            try {
                numValueOf = Integer.valueOf(jSONObject.getIntValue("orderLineSize"));
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
        } else {
            numValueOf = null;
        }
        obj = Result.constructor-impl(numValueOf);
        Integer num = (Integer) (Result.isFailure-impl(obj) ? null : obj);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static long c(d dVar, JSONObject jSONObject, String str) {
        Long lValueOf;
        Object obj;
        dVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "563702990")) {
            return ((Long) iSurgeon.surgeon$dispatch("563702990", new Object[]{dVar, jSONObject, str, 0L})).longValue();
        }
        if (jSONObject != null) {
            try {
                lValueOf = Long.valueOf(jSONObject.getLongValue(str));
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
        } else {
            lValueOf = null;
        }
        obj = Result.constructor-impl(lValueOf);
        Long l = (Long) (Result.isFailure-impl(obj) ? null : obj);
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    public final int a(int i, @Nullable String str) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-578320033")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-578320033", new Object[]{this, str, Integer.valueOf(i)})).intValue();
        }
        if (str == null || w.E(str)) {
            return i;
        }
        try {
            obj = Result.constructor-impl(Integer.valueOf(Color.parseColor(str)));
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Integer numValueOf = Integer.valueOf(i);
        if (Result.isFailure-impl(obj)) {
            obj = numValueOf;
        }
        return ((Number) obj).intValue();
    }
}
