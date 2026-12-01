package n20;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.datamodel.imp.GalaxyComponent;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.datamodel.imp.DMComponent;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final String a(@NotNull IDMComponent iDMComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1689546527")) {
            return (String) iSurgeon.surgeon$dispatch("1689546527", new Object[]{iDMComponent});
        }
        if (iDMComponent instanceof GalaxyComponent) {
            String compName = ((GalaxyComponent) iDMComponent).getCompName();
            if (compName != null) {
                return compName;
            }
        } else {
            if (!(iDMComponent instanceof DMComponent)) {
                w20.b.c(iDMComponent);
                return InitSecurityBridge.BLANK_STRING;
            }
            String type = ((DMComponent) iDMComponent).getType();
            if (type != null) {
                return type;
            }
        }
        return InitSecurityBridge.BLANK_STRING;
    }
}
