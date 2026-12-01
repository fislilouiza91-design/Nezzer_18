package com.aliexpress.android.moduleaidetail.ahe.parser;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.collections.o;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import kotlin.l;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B)\u0012 \b\u0002\u0010\u0005\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\r\u001a\u0004\u0018\u00010\t2\u0010\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR,\u0010\u0005\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ahe/parser/AHEDataParserTriggerPdpAHEEvent;", "Lcom/ahe/android/hybridengine/expression/parser/AHEAbsDataParser;", "Lkotlin/Function2;", "Lcom/alibaba/fastjson/JSONObject;", "Lkotlin/l;", "onVehicleSelect", "<init>", "(Lkv1/p;)V", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "operationList", "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "runtimeContext", "evalWithArgs", "([Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)Ljava/lang/Object;", "Lkv1/p;", "Companion", "a", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AHEDataParserTriggerPdpAHEEvent extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_PARSER_TRIGGERPDPAHEEVENT = -4685860387943127302L;

    @NotNull
    private static final String EVENT_VEHICLE_SELECT = "vehicleSelect";

    @Nullable
    private final p<JSONObject, JSONObject, l> onVehicleSelect;

    /* JADX WARN: Illegal instructions before constructor call */
    public AHEDataParserTriggerPdpAHEEvent() {
        p pVar = null;
        this(pVar, 1, pVar);
    }

    @Nullable
    public Object evalWithArgs(@Nullable Object[] operationList, @Nullable AHERuntimeContext runtimeContext) {
        p<JSONObject, JSONObject, l> pVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1550823063")) {
            return iSurgeon.surgeon$dispatch("1550823063", new Object[]{this, operationList, runtimeContext});
        }
        if (operationList != null && operationList.length != 0) {
            Object objP = o.p(0, operationList);
            String str = objP instanceof String ? (String) objP : null;
            Object objP2 = o.p(1, operationList);
            JSONObject jSONObject = objP2 instanceof JSONObject ? (JSONObject) objP2 : null;
            if (i.a(str, EVENT_VEHICLE_SELECT) && (pVar = this.onVehicleSelect) != null) {
                pVar.invoke(jSONObject, runtimeContext != null ? runtimeContext.t() : null);
            }
        }
        return null;
    }

    public /* synthetic */ AHEDataParserTriggerPdpAHEEvent(p pVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : pVar);
    }

    public AHEDataParserTriggerPdpAHEEvent(@Nullable p<? super JSONObject, ? super JSONObject, l> pVar) {
        this.onVehicleSelect = pVar;
    }
}
