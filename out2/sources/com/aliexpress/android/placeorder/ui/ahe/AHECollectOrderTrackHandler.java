package com.aliexpress.android.placeorder.ui.ahe;

import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.category.module.ahe.CategoryAheDispatchEventHandler;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import ke.f;
import ke.i;
import kotlin.Metadata;
import kotlin.collections.o;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p4.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 )2\u00020\u0001:\u0001*B\u001d\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u000f\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ!\u0010\u0010\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ5\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\b2\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00132\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J5\u0010\u001f\u001a\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0010\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0018\u00010\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\f¢\u0006\u0004\b!\u0010\"R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010$R$\u0010'\u001a\u0012\u0012\u0004\u0012\u00020\b0%j\b\u0012\u0004\u0012\u00020\b`&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006+"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/ahe/AHECollectOrderTrackHandler;", "Lcom/ahe/android/hybridengine/AHEAbsEventHandler;", "Lke/f;", "spmPageTrack", InitSecurityBridge.BLANK_STRING, "needFilter", "<init>", "(Lke/f;Z)V", InitSecurityBridge.BLANK_STRING, CategoryAheDispatchEventHandler.KEY_EVENT_NAME, "Lcom/alibaba/fastjson/JSONObject;", "args", "Lkotlin/l;", "handleClick", "(Ljava/lang/String;Lcom/alibaba/fastjson/JSONObject;)V", "handleExposure", "handleCustom", "pageTrack", "controlName", InitSecurityBridge.BLANK_STRING, "kvMap", "onExposure", "(Lke/f;Ljava/lang/String;Ljava/util/Map;)V", "toKvMap", "(Lcom/alibaba/fastjson/JSONObject;)Ljava/util/Map;", "Lp4/c;", "event", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "runtimeContext", "handleEvent", "(Lp4/c;[Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)V", "resetExposureState", "()V", "Lke/f;", "Z", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "exposureDoneEvents", "Ljava/util/HashSet;", "Companion", "a", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AHECollectOrderTrackHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_EVENT_CARTADDONTRACK = -856366140262691835L;
    public static final long AHE_EVENT_KEY = -856366140262691835L;

    @NotNull
    private final HashSet<String> exposureDoneEvents;
    private final boolean needFilter;

    @Nullable
    private final f spmPageTrack;

    /* JADX WARN: Illegal instructions before constructor call */
    public AHECollectOrderTrackHandler() {
        f fVar = null;
        this(fVar, false, 3, fVar);
    }

    private final void handleClick(String eventName, JSONObject args) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "114371920")) {
            iSurgeon.surgeon$dispatch("114371920", new Object[]{this, eventName, args});
            return;
        }
        f fVar = this.spmPageTrack;
        if (fVar == null) {
            return;
        }
        Map<String, String> kvMap = toKvMap(args);
        String page = fVar.getPage();
        String spm_b = fVar.getSPM_B();
        String str = kvMap.get("spmc");
        if (str == null) {
            str = eventName;
        }
        i.E(page, eventName, i.j(fVar, spm_b, str, (String) null), kvMap);
    }

    private final void handleCustom(String eventName, JSONObject args) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1620887701")) {
            iSurgeon.surgeon$dispatch("-1620887701", new Object[]{this, eventName, args});
            return;
        }
        f fVar = this.spmPageTrack;
        if (fVar == null) {
            return;
        }
        i.t(fVar.getPage(), eventName, toKvMap(args));
    }

    private final void handleExposure(String eventName, JSONObject args) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2024900161")) {
            iSurgeon.surgeon$dispatch("2024900161", new Object[]{this, eventName, args});
            return;
        }
        f fVar = this.spmPageTrack;
        if (fVar == null) {
            return;
        }
        Map<String, String> kvMap = toKvMap(args);
        if (!this.needFilter) {
            onExposure(fVar, eventName, kvMap);
            return;
        }
        String str = kvMap.get("uniqueExposureKey");
        if (str == null) {
            onExposure(fVar, eventName, kvMap);
        } else {
            if (this.exposureDoneEvents.contains(str)) {
                return;
            }
            this.exposureDoneEvents.add(str);
            onExposure(fVar, eventName, kvMap);
        }
    }

    private final void onExposure(f pageTrack, String controlName, Map<String, String> kvMap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1617630398")) {
            iSurgeon.surgeon$dispatch("1617630398", new Object[]{this, pageTrack, controlName, kvMap});
            return;
        }
        String page = pageTrack.getPage();
        String spm_b = pageTrack.getSPM_B();
        String str = kvMap.get("spmc");
        if (str == null) {
            str = controlName;
        }
        i.e(page, controlName, i.j(pageTrack, spm_b, str, (String) null), kvMap);
    }

    private final Map<String, String> toKvMap(JSONObject args) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2139762949")) {
            return (Map) iSurgeon.surgeon$dispatch("2139762949", new Object[]{this, args});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (args != null) {
            for (Map.Entry entry : args.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                kotlin.jvm.internal.i.e(str, "key");
                if (value == null || (string = value.toString()) == null) {
                    string = InitSecurityBridge.BLANK_STRING;
                }
                linkedHashMap.put(str, string);
            }
        }
        return linkedHashMap;
    }

    public void handleEvent(@Nullable c event, @Nullable Object[] args, @Nullable AHERuntimeContext runtimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-484390912")) {
            iSurgeon.surgeon$dispatch("-484390912", new Object[]{this, event, args, runtimeContext});
            return;
        }
        if (args == null || args.length == 0) {
            return;
        }
        Object objP = o.p(0, args);
        String str = objP instanceof String ? (String) objP : null;
        if (str == null) {
            return;
        }
        Object objP2 = o.p(1, args);
        String str2 = objP2 instanceof String ? (String) objP2 : null;
        if (str2 == null) {
            return;
        }
        Object objP3 = o.p(2, args);
        JSONObject jSONObject = objP3 instanceof JSONObject ? (JSONObject) objP3 : null;
        int iHashCode = str.hashCode();
        if (iHashCode == -1926005497) {
            if (str.equals("exposure")) {
                handleExposure(str2, jSONObject);
            }
        } else if (iHashCode == -1349088399) {
            if (str.equals("custom")) {
                handleCustom(str2, jSONObject);
            }
        } else if (iHashCode == 94750088 && str.equals("click")) {
            handleClick(str2, jSONObject);
        }
    }

    public final void resetExposureState() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1815688807")) {
            iSurgeon.surgeon$dispatch("-1815688807", new Object[]{this});
        } else {
            this.exposureDoneEvents.clear();
        }
    }

    public /* synthetic */ AHECollectOrderTrackHandler(f fVar, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : fVar, (i & 2) != 0 ? true : z);
    }

    public AHECollectOrderTrackHandler(@Nullable f fVar, boolean z) {
        this.spmPageTrack = fVar;
        this.needFilter = z;
        this.exposureDoneEvents = new HashSet<>(30);
    }
}
