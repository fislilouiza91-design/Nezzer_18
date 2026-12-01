package wl0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.taobao.android.ultron.common.model.IDMComponent;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public static final String a(@Nullable IDMComponent iDMComponent) {
        String compName;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "124250068")) {
            return (String) iSurgeon.surgeon$dispatch("124250068", new Object[]{iDMComponent});
        }
        IGalaxyComponent iGalaxyComponent = iDMComponent instanceof IGalaxyComponent ? (IGalaxyComponent) iDMComponent : null;
        if (iGalaxyComponent != null && (compName = iGalaxyComponent.getCompName()) != null) {
            return compName;
        }
        if (iDMComponent != null) {
            return iDMComponent.getType();
        }
        return null;
    }
}
