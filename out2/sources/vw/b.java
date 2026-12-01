package vw;

import android.app.Activity;
import android.view.accessibility.AccessibilityManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public static Boolean a;

    public static final boolean a(@Nullable Activity activity) {
        boolean z = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "377991123")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("377991123", new Object[]{activity})).booleanValue();
        }
        x40.c cVar = x40.c.a;
        if (cVar.i(cVar.f(), true)) {
            Boolean bool = a;
            if (bool != null) {
                return bool.booleanValue();
            }
            if (activity != null) {
                Object systemService = activity.getSystemService("accessibility");
                kotlin.jvm.internal.i.d(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
                AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
                boolean zIsEnabled = accessibilityManager.isEnabled();
                boolean zIsTouchExplorationEnabled = accessibilityManager.isTouchExplorationEnabled();
                if (zIsEnabled && zIsTouchExplorationEnabled) {
                    z = true;
                }
                a = Boolean.valueOf(z);
                return z;
            }
        }
        return false;
    }
}
