package i20;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiFacadeService;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.task.task.BusinessResult;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: i20.a$a, reason: collision with other inner class name */
    public class C0140a implements b61.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ HashMap a;

        public C0140a(HashMap map) {
            this.a = map;
        }

        public final void onBusinessResult(BusinessResult businessResult) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "42346101")) {
                iSurgeon.surgeon$dispatch("42346101", new Object[]{this, businessResult});
                return;
            }
            HashMap map = new HashMap(2);
            HashMap map2 = this.a;
            map.put("eventId", map2.get("userEvent"));
            map.put("type", map2.get("type"));
            if (businessResult == null || !businessResult.isSuccessful()) {
                yt.c.a.a(map, businessResult);
                return;
            }
            IGlobalHouyiFacadeService iGlobalHouyiFacadeService = (IGlobalHouyiFacadeService) com.alibaba.droid.ripper.c.getServiceInstance(IGlobalHouyiFacadeService.class);
            if (iGlobalHouyiFacadeService != null) {
                iGlobalHouyiFacadeService.processDataAndTriggerImmediatelyForSOG(businessResult);
            }
            ke.i.u("SOGDriveEventSuccess", map);
        }
    }

    public final void a(HashMap<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "610868031")) {
            iSurgeon.surgeon$dispatch("610868031", new Object[]{this, map});
            return;
        }
        b bVar = new b();
        IGlobalHouyiFacadeService iGlobalHouyiFacadeService = (IGlobalHouyiFacadeService) com.alibaba.droid.ripper.c.getServiceInstance(IGlobalHouyiFacadeService.class);
        if (iGlobalHouyiFacadeService != null && iGlobalHouyiFacadeService.enableGlobalHouyiSDK()) {
            bVar.setApiVersion("2.0");
        }
        bVar.putRequest("clientType", "android");
        bVar.putRequest("appVersion", wa0.b.b() + InitSecurityBridge.BLANK_STRING);
        for (Map.Entry<String, String> entry : map.entrySet()) {
            bVar.putRequest(entry.getKey(), entry.getValue());
        }
        bVar.asyncRequest(new C0140a(map));
    }
}
