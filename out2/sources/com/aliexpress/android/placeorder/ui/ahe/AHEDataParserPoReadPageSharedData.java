package com.aliexpress.android.placeorder.ui.ahe;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.r0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.viewmodel.g;
import com.aliexpress.android.placeorder.viewmodel.i;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v4.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u000b2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\t\u001a\u0004\u0018\u00010\u00052\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/ahe/AHEDataParserPoReadPageSharedData;", "Lv4/a;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "operationList", "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "runtimeContext", "evalWithArgs", "([Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)Ljava/lang/Object;", "Companion", "a", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AHEDataParserPoReadPageSharedData implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_EVENT_KEY = 1228993314661900989L;

    @NotNull
    private static final String TYPE_COMMON_TRACK = "commonTrack";

    @NotNull
    private static final String TYPE_GLOBAL_DATA = "globalData";

    @NotNull
    private static final String TYPE_PERSISTENT = "persistent";

    @NotNull
    private static final String TYPE_TRANSIENT = "transient";

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Nullable
    public Object evalWithArgs(@Nullable Object[] operationList, @Nullable AHERuntimeContext runtimeContext) {
        i iVarA;
        g gVarT0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1579004081")) {
            return iSurgeon.surgeon$dispatch("1579004081", new Object[]{this, operationList, runtimeContext});
        }
        Object objP = operationList != null ? o.p(0, operationList) : null;
        String str = objP instanceof String ? (String) objP : null;
        if (str == null) {
            return null;
        }
        r0 r0VarA0 = runtimeContext != null ? runtimeContext.a0() : null;
        g80.a aVar = r0VarA0 instanceof g80.a ? (g80.a) r0VarA0 : null;
        if (aVar != null && (iVarA = aVar.a()) != null && (gVarT0 = iVarA.T0()) != null) {
            switch (str.hashCode()) {
                case -1934994912:
                    if (str.equals(TYPE_COMMON_TRACK)) {
                        Map<String, Object> mapD = gVarT0.d();
                        if (!mapD.isEmpty()) {
                            return mapD;
                        }
                    }
                    return null;
                case -859251219:
                    if (str.equals(TYPE_GLOBAL_DATA)) {
                        return gVarT0.f();
                    }
                    return null;
                case 512462487:
                    if (str.equals(TYPE_PERSISTENT)) {
                        return gVarT0.a().t();
                    }
                    return null;
                case 1052746378:
                    if (str.equals(TYPE_TRANSIENT)) {
                        return gVarT0.a().A();
                    }
                    return null;
                default:
                    return null;
            }
        }
        return null;
    }
}
