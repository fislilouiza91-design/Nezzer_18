package c51;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.widget.api.IWidgetService;
import com.aliexpress.module.widget.service.constant.WidgetConstant;
import com.aliexpress.module.widget.service.track.WidgetTrackConstant;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class i implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f6406a;

    public i(String str) {
        this.f6406a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "707668564")) {
            iSurgeon.surgeon$dispatch("707668564", new Object[]{this});
            return;
        }
        IWidgetService iWidgetService = (IWidgetService) com.alibaba.droid.ripper.c.getServiceInstance(IWidgetService.class);
        String str = this.f6406a;
        boolean zIsWidgetInstalled = iWidgetService.isWidgetInstalled(str);
        HashMap map = new HashMap();
        map.put(WidgetConstant.WIDGET_ID, str);
        map.put(WidgetTrackConstant.SINGLE_OS_EVENT_PARAMS, "Android_AE_Widget_Install_Timeout");
        if (!zIsWidgetInstalled) {
            map.put("isInstall", "false");
            p.b("AE_Widget_Install_Timeout", map);
        } else {
            map.put("isDelayReport", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
            map.put("delay", "10000ms");
            p.b(WidgetTrackConstant.WIDGET_INSTALL_SUCCESS_EVENT, map);
        }
    }
}
