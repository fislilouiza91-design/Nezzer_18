package t70;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Result;
import kotlin.g;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final f a = new f();

    /* JADX WARN: Code duplicated, block: B:12:0x0033  */
    /* JADX WARN: Code duplicated, block: B:15:0x0038 A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:7:0x0020, B:9:0x0029, B:13:0x0034, B:15:0x0038, B:19:0x004c, B:16:0x003f, B:18:0x0043), top: B:27:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:16:0x003f A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:7:0x0020, B:9:0x0029, B:13:0x0034, B:15:0x0038, B:19:0x004c, B:16:0x003f, B:18:0x0043), top: B:27:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x0043 A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:7:0x0020, B:9:0x0029, B:13:0x0034, B:15:0x0038, B:19:0x004c, B:16:0x003f, B:18:0x0043), top: B:27:0x0020 }] */
    public final boolean a(@Nullable JSONObject jSONObject) {
        Object obj;
        Object obj2;
        boolean zM = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-632573371")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-632573371", new Object[]{this, jSONObject})).booleanValue();
        }
        if (jSONObject != null) {
            try {
                JSONObject jSONObject2 = jSONObject.getJSONObject("appSwitchInfo");
                if (jSONObject2 != null) {
                    obj = jSONObject2.get("unreachableOptimize");
                } else {
                    obj = null;
                }
                if (obj instanceof Boolean) {
                    zM = ((Boolean) obj).booleanValue();
                } else if (obj instanceof String) {
                    zM = t.m((String) obj, "true", true);
                }
                obj2 = Result.constructor-impl(Boolean.valueOf(zM));
            } catch (Throwable th) {
                obj2 = Result.constructor-impl(g.a(th));
            }
        } else {
            obj = null;
            if (obj instanceof Boolean) {
                zM = ((Boolean) obj).booleanValue();
            } else if (obj instanceof String) {
                zM = t.m((String) obj, "true", true);
            }
            obj2 = Result.constructor-impl(Boolean.valueOf(zM));
        }
        Boolean bool = Boolean.FALSE;
        if (Result.isFailure-impl(obj2)) {
            obj2 = bool;
        }
        return ((Boolean) obj2).booleanValue();
    }
}
