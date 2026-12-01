package wu;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCAdapterHelper;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.android.aeaicart.ui.base.CartBaseComponent;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final void a(@NotNull ANCAdapterHelper aNCAdapterHelper, @NotNull String str, @NotNull CartBaseComponent cartBaseComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-225713846")) {
            iSurgeon.surgeon$dispatch("-225713846", new Object[]{aNCAdapterHelper, str, cartBaseComponent});
        } else {
            aNCAdapterHelper.n(cartBaseComponent, IAncItemModel.INSTANCE.viewTypeId("native", str, InitSecurityBridge.BLANK_STRING));
        }
    }
}
