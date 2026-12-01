package ds0;

import com.alibaba.droid.ripper.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.home.service.IHomeService;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    static {
        com.aliexpress.service.utils.a.a(com.aidc.immortal.a.f8351a, 48.0f);
    }

    @JvmStatic
    public static final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "982386860")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("982386860", new Object[0])).booleanValue();
        }
        c serviceInstance = c.getServiceInstance(IHomeService.class);
        i.e(serviceInstance, "RipperService.getService…IHomeService::class.java)");
        return ((IHomeService) serviceInstance).isNewESHome();
    }

    @JvmStatic
    public static final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-398414572")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-398414572", new Object[0])).booleanValue();
        }
        c serviceInstance = c.getServiceInstance(IHomeService.class);
        i.e(serviceInstance, "RipperService.getService…IHomeService::class.java)");
        return ((IHomeService) serviceInstance).isNewJPHome();
    }

    @JvmStatic
    public static final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1279751635")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1279751635", new Object[0])).booleanValue();
        }
        c serviceInstance = c.getServiceInstance(IHomeService.class);
        i.e(serviceInstance, "RipperService.getService…IHomeService::class.java)");
        return ((IHomeService) serviceInstance).isNewKRHome();
    }

    @JvmStatic
    public static final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1060697540")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1060697540", new Object[0])).booleanValue();
        }
        c serviceInstance = c.getServiceInstance(IHomeService.class);
        i.e(serviceInstance, "RipperService.getService…IHomeService::class.java)");
        return ((IHomeService) serviceInstance).isNewUSHome2024();
    }
}
