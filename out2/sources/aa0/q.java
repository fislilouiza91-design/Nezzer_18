package aa0;

import android.app.Application;
import android.app.UiModeManager;
import android.view.accessibility.AccessibilityManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.ui.model.bean.AdcStatusBarBean;
import com.aliexpress.app.optimize.startup.abtest.StartupAB;
import java.util.HashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class q {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void a(@Nullable Application application) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1606782900")) {
                iSurgeon.surgeon$dispatch("1606782900", new Object[]{this, application});
            } else {
                q.a(new q(), application);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0045  */
    public static final void a(q qVar, Application application) {
        String str;
        boolean zBooleanValue = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1558736648")) {
            iSurgeon.surgeon$dispatch("-1558736648", new Object[]{qVar, application});
            return;
        }
        HashMap map = new HashMap();
        UiModeManager uiModeManager = (UiModeManager) (application != null ? application.getSystemService("uimode") : null);
        if (uiModeManager != null) {
            int nightMode = uiModeManager.getNightMode();
            if (nightMode == 0) {
                str = "auto";
            } else if (nightMode == 1) {
                str = AdcStatusBarBean.STATUS_BAR_STYLE_LIGHT;
            } else if (nightMode == 2) {
                str = AdcStatusBarBean.STATUS_BAR_STYLE_DARK;
            } else if (nightMode != 3) {
                str = "unknown";
            } else {
                str = "auto";
            }
            map.put("systemDarkmode", str);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-202903645")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-202903645", new Object[]{qVar, application})).booleanValue();
        } else {
            AccessibilityManager accessibilityManager = (AccessibilityManager) (application != null ? application.getSystemService("accessibility") : null);
            if (accessibilityManager == null || !accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled()) {
                zBooleanValue = false;
            }
        }
        map.put("isAccessibilityUser", String.valueOf(zBooleanValue));
        StartupAB.G().h(map);
        ke.i.u("AE_app_common_info", map);
    }
}
