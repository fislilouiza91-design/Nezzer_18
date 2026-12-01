package f4;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.event.AHEAeBackEventHandler;
import com.aliexpress.component.ahe.event.AHEAeCategoryUTEventHandler;
import com.aliexpress.component.ahe.event.AHEAeChangeFieldsEventHandler;
import com.aliexpress.component.ahe.event.AHEAeCopyEventHandler;
import com.aliexpress.component.ahe.event.AHEAeDXDialogEventHandler;
import com.aliexpress.component.ahe.event.AHEAeEventDispatcherEventHandler;
import com.aliexpress.component.ahe.event.AHEAeMtopRequestEventHandler;
import com.aliexpress.component.ahe.event.AHEAeNavEventHandler;
import com.aliexpress.component.ahe.event.AHEAePutSpEventHandler;
import com.aliexpress.component.ahe.event.AHEAeSearchChangeFieldsEventHandler;
import com.aliexpress.component.ahe.event.AHEAeShareCommandEventHandler;
import com.aliexpress.component.ahe.event.AHEAecmdEventHandler;
import com.aliexpress.component.ahe.event.AHEBindSpmEventHandler;
import com.aliexpress.component.ahe.event.AHEExposureEventHandler;
import com.aliexpress.component.ahe.event.AHEHTapEventHandler;
import com.aliexpress.component.ahe.event.AHEHomeTabChangeEventHandler;
import com.aliexpress.component.ahe.event.AHEOpenUrlEventHandler;
import com.aliexpress.component.ahe.event.AHERegisterAeEventEventHandler;
import com.aliexpress.component.ahe.event.AHESceneExposureEventHandler;
import com.aliexpress.component.ahe.event.AHEUpdateNextPageUtparamEventHandler;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f52636a;

    static {
        HashMap map = new HashMap();
        f52636a = map;
        map.put(Long.valueOf(AHEHTapEventHandler.DX_EVENT_HTAP), "com.aliexpress.component.ahe.event.AHEHTapEventHandler");
        map.put(32695093923L, "com.aliexpress.component.ahe.event.AHEAeUTEventHandler");
        map.put(Long.valueOf(AHEBindSpmEventHandler.DX_EVENT_BINDSPM), "com.aliexpress.component.ahe.event.AHEBindSpmEventHandler");
        map.put(Long.valueOf(AHEAeEventDispatcherEventHandler.DX_EVENT_AEEVENTDISPATCHER), "com.aliexpress.component.ahe.event.AHEAeEventDispatcherEventHandler");
        map.put(Long.valueOf(AHEAeChangeFieldsEventHandler.DX_EVENT_AECHANGEFIELDS), "com.aliexpress.component.ahe.event.AHEAeChangeFieldsEventHandler");
        map.put(Long.valueOf(AHESceneExposureEventHandler.DX_EVENT_SCENEEXPOSURE), "com.aliexpress.component.ahe.event.AHESceneExposureEventHandler");
        map.put(Long.valueOf(AHEAeCategoryUTEventHandler.DX_EVENT_AECATEGORYUT), "com.aliexpress.component.ahe.event.AHEAeCategoryUTEventHandler");
        map.put(Long.valueOf(AHEAeMtopRequestEventHandler.DX_EVENT_AEMTOPREQUEST), "com.aliexpress.component.ahe.event.AHEAeMtopRequestEventHandler");
        map.put(Long.valueOf(AHEAecmdEventHandler.DX_EVENT_AECMD), "com.aliexpress.component.ahe.event.AHEAecmdEventHandler");
        map.put(Long.valueOf(AHEAeShareCommandEventHandler.AHE_EVENT_AESHARECOMMAND), "com.aliexpress.component.ahe.event.AHEAeShareCommandEventHandler");
        map.put(Long.valueOf(AHEUpdateNextPageUtparamEventHandler.DX_EVENT_UPDATENEXTPAGEUTPARAM), "com.aliexpress.component.ahe.event.AHEUpdateNextPageUtparamEventHandler");
        map.put(Long.valueOf(AHEAeSearchChangeFieldsEventHandler.AHE_EVENT_AESEARCHCHANGEFIELDS), "com.aliexpress.component.ahe.event.AHEAeSearchChangeFieldsEventHandler");
        map.put(Long.valueOf(AHEOpenUrlEventHandler.AHE_OPEN_URL), "com.aliexpress.component.ahe.event.AHEOpenUrlEventHandler");
        map.put(Long.valueOf(AHEAeDXDialogEventHandler.DX_EVENT_AEDXDIALOG), "com.aliexpress.component.ahe.event.AHEAeDXDialogEventHandler");
        map.put(Long.valueOf(AHERegisterAeEventEventHandler.AHE_EVENT_REGISTER_AE_EVENT), "com.aliexpress.component.ahe.event.AHERegisterAeEventEventHandler");
        map.put(Long.valueOf(AHEAePutSpEventHandler.DX_EVENT_AEPUTSP), "com.aliexpress.component.ahe.event.AHEAePutSpEventHandler");
        map.put(Long.valueOf(AHEHomeTabChangeEventHandler.DX_EVENT_HOMETABCHANGE), "com.aliexpress.component.ahe.event.AHEHomeTabChangeEventHandler");
        map.put(Long.valueOf(AHEAeNavEventHandler.DX_EVENT_AENAV), "com.aliexpress.component.ahe.event.AHEAeNavEventHandler");
        map.put(Long.valueOf(AHEAeCopyEventHandler.DX_EVENT_AHE_COPY), "com.aliexpress.component.ahe.event.AHEAeCopyEventHandler");
        map.put(Long.valueOf(AHEExposureEventHandler.DX_EVENT_EXPOSURE), "com.aliexpress.component.ahe.event.AHEExposureEventHandler");
        map.put(Long.valueOf(AHEAeBackEventHandler.DX_EVENT_AEBACK), "com.aliexpress.component.ahe.event.AHEAeBackEventHandler");
    }

    public static Map<Long, String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-793448444") ? (Map) iSurgeon.surgeon$dispatch("-793448444", new Object[0]) : f52636a;
    }
}
