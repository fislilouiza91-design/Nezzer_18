package f4;

import com.ahe.android.hybridengine.bindingx.AHEBindingXEventHandler;
import com.ahe.android.hybridengine.eventchain.AHEEventChainEventHandler;
import com.ahe.android.hybridengine.expression.eventhandler.AHEDebugLogEventHandler;
import com.ahe.android.hybridengine.expression.eventhandler.AHEDeclareLazyEventHandler;
import com.ahe.android.hybridengine.expression.eventhandler.AHEInjectDataEventHandler;
import com.ahe.android.hybridengine.expression.eventhandler.AHEJSCallEventHandler;
import com.ahe.android.hybridengine.expression.eventhandler.AHERefreshDataEventHandler;
import com.ahe.android.hybridengine.expression.eventhandler.AHESetDataEventHandler;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f13285a;

    static {
        HashMap map = new HashMap();
        f13285a = map;
        map.put(Long.valueOf(AHEDebugLogEventHandler.DEBUG_LOG_EVENT), "com.ahe.android.hybridengine.expression.eventhandler.AHEDebugLogEventHandler");
        map.put(Long.valueOf(AHEInjectDataEventHandler.AHE_EVENT_INJECT_DATA_EVENTHANDLER), "com.ahe.android.hybridengine.expression.eventhandler.AHEInjectDataEventHandler");
        map.put(Long.valueOf(AHEDeclareLazyEventHandler.AHE_EVENT_DECLARE_LAZY), "com.ahe.android.hybridengine.expression.eventhandler.AHEDeclareLazyEventHandler");
        map.put(Long.valueOf(AHEBindingXEventHandler.AHE_EVENT_BINDINGX), "com.ahe.android.hybridengine.bindingx.AHEBindingXEventHandler");
        map.put(Long.valueOf(AHERefreshDataEventHandler.AHE_EVENT_AHE_REFRESH_DATA), "com.ahe.android.hybridengine.expression.eventhandler.AHERefreshDataEventHandler");
        map.put(Long.valueOf(AHEJSCallEventHandler.AHE_EVENT_JSCALL), "com.ahe.android.hybridengine.expression.eventhandler.AHEJSCallEventHandler");
        map.put(Long.valueOf(AHESetDataEventHandler.AHE_EVENT_AHE_SETDATA), "com.ahe.android.hybridengine.expression.eventhandler.AHESetDataEventHandler");
        map.put(Long.valueOf(AHEEventChainEventHandler.AHE_EVENT_EVENTCHAIN), "com.ahe.android.hybridengine.eventchain.AHEEventChainEventHandler");
    }

    public static Map<Long, String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1766597758") ? (Map) iSurgeon.surgeon$dispatch("-1766597758", new Object[0]) : f13285a;
    }
}
