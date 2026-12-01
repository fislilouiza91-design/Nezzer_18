package f4;

import com.alibaba.aliexpress.android.search.core.ahe.handler.AHESearchUTEventHandler;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f13286a;

    static {
        HashMap map = new HashMap();
        f13286a = map;
        map.put(34696035233L, "com.aliexpress.component.ahe.event.AHEHTapEventHandler");
        map.put(Long.valueOf(AHESearchUTEventHandler.AHE_EVENT_AEUT), "com.aliexpress.component.ahe.event.AHEAeUTEventHandler");
        map.put(4692565160228417748L, "com.aliexpress.component.ahe.event.AHEBindSpmEventHandler");
        map.put(6746792917094656224L, "com.aliexpress.component.ahe.event.AHEAeEventDispatcherEventHandler");
        map.put(3731934777827465329L, "com.aliexpress.component.ahe.event.AHEAeChangeFieldsEventHandler");
        map.put(234892094205747062L, "com.aliexpress.component.ahe.event.AHESceneExposureEventHandler");
        map.put(-6161300775627945287L, "com.aliexpress.component.ahe.event.AHEAeCategoryUTEventHandler");
        map.put(-6209166810589367204L, "com.aliexpress.component.ahe.event.AHEAeMtopRequestEventHandler");
        map.put(16883529949407L, "com.aliexpress.component.ahe.event.AHEAecmdEventHandler");
        map.put(-5275230199060744314L, "com.aliexpress.component.ahe.event.AHEAeShareCommandEventHandler");
        map.put(7022012549250205838L, "com.aliexpress.component.ahe.event.AHEUpdateNextPageUtparamEventHandler");
        map.put(4517466974444777421L, "com.aliexpress.component.ahe.event.AHEAeSearchChangeFieldsEventHandler");
        map.put(5176777946386787820L, "com.aliexpress.component.ahe.event.AHEOpenUrlEventHandler");
        map.put(4994762596772361916L, "com.aliexpress.component.ahe.event.AHEAeDXDialogEventHandler");
        map.put(3142994167699644444L, "com.aliexpress.component.ahe.event.AHERegisterAeEventEventHandler");
        map.put(4654800150879121737L, "com.aliexpress.component.ahe.event.AHEAePutSpEventHandler");
        map.put(-61278816640734701L, "com.aliexpress.component.ahe.event.AHEHomeTabChangeEventHandler");
        map.put(16883484076272L, "com.aliexpress.component.ahe.event.AHEAeNavEventHandler");
        map.put(8836415528718375L, "com.aliexpress.component.ahe.event.AHEAeCopyEventHandler");
        map.put(2355536058331757187L, "com.aliexpress.component.ahe.event.AHEExposureEventHandler");
        map.put(8836414365047165L, "com.aliexpress.component.ahe.event.AHEAeBackEventHandler");
    }

    public static Map<Long, String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-793448444") ? (Map) iSurgeon.surgeon$dispatch("-793448444", new Object[0]) : f13286a;
    }
}
