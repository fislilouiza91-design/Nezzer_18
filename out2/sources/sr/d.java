package sr;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.ssr.StreamingSsrConfig;
import com.aliexpress.android.placeorder.types.DialogData;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final boolean a(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1990639563")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1990639563", new Object[]{this, str})).booleanValue();
        }
        kotlin.jvm.internal.i.f(str, DialogData.ActionBtn.ACTION_URL);
        StreamingSsrConfig streamingSsrConfig = StreamingSsrConfig.a;
        return streamingSsrConfig.g() && streamingSsrConfig.c(str);
    }

    public final boolean b(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1776833421")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1776833421", new Object[]{this, str})).booleanValue();
        }
        kotlin.jvm.internal.i.f(str, DialogData.ActionBtn.ACTION_URL);
        StreamingSsrConfig streamingSsrConfig = StreamingSsrConfig.a;
        return !streamingSsrConfig.g() && streamingSsrConfig.c(str);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0038  */
    /* JADX WARN: Code duplicated, block: B:16:0x003d A[Catch: all -> 0x0036, TryCatch #1 {all -> 0x0036, blocks: (B:8:0x002a, B:10:0x002e, B:14:0x0039, B:16:0x003d, B:18:0x0041), top: B:55:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:17:0x0040  */
    /* JADX WARN: Code duplicated, block: B:36:0x0072  */
    /* JADX WARN: Code duplicated, block: B:39:0x0077 A[Catch: all -> 0x0070, TryCatch #0 {all -> 0x0070, blocks: (B:31:0x0064, B:33:0x0068, B:37:0x0073, B:39:0x0077, B:41:0x007b), top: B:53:0x0064 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x007a  */
    public final boolean c(@NotNull String str, @Nullable k0.g gVar) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Boolean bool;
        Boolean bool2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "251323553")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("251323553", new Object[]{this, gVar, str})).booleanValue();
        }
        kotlin.jvm.internal.i.f(str, DialogData.ActionBtn.ACTION_URL);
        if (gVar != null) {
            try {
                JSONObject jSONObject = gVar.a;
                if (jSONObject != null) {
                    obj = jSONObject.get("image_host_white_list_invalid");
                } else {
                    obj = null;
                }
                if (obj instanceof Boolean) {
                    bool2 = (Boolean) obj;
                } else {
                    bool2 = null;
                }
                obj2 = Result.constructor-impl(bool2);
            } catch (Throwable th) {
                obj2 = Result.constructor-impl(kotlin.g.a(th));
            }
        } else {
            obj = null;
            if (obj instanceof Boolean) {
                bool2 = (Boolean) obj;
            } else {
                bool2 = null;
            }
            obj2 = Result.constructor-impl(bool2);
        }
        if (Result.isFailure-impl(obj2)) {
            obj2 = null;
        }
        Boolean bool3 = (Boolean) obj2;
        if (bool3 != null ? bool3.booleanValue() : false) {
            return false;
        }
        if (gVar != null) {
            try {
                JSONObject jSONObject2 = gVar.a;
                if (jSONObject2 != null) {
                    obj3 = jSONObject2.get("image_host_is_channel");
                } else {
                    obj3 = null;
                }
                if (obj3 instanceof Boolean) {
                    bool = (Boolean) obj3;
                } else {
                    bool = null;
                }
                obj4 = Result.constructor-impl(bool);
            } catch (Throwable th2) {
                obj4 = Result.constructor-impl(kotlin.g.a(th2));
            }
        } else {
            obj3 = null;
            if (obj3 instanceof Boolean) {
                bool = (Boolean) obj3;
            } else {
                bool = null;
            }
            obj4 = Result.constructor-impl(bool);
        }
        Boolean bool4 = (Boolean) (Result.isFailure-impl(obj4) ? null : obj4);
        return tr.f.a(str, bool4 != null ? bool4.booleanValue() : false);
    }
}
