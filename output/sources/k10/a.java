package k10;

import com.alibaba.droid.ripper.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.inject.cart.IShoppingCartDIService;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final Integer a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-242677915")) {
            return (Integer) iSurgeon.surgeon$dispatch("-242677915", new Object[]{this});
        }
        try {
            IShoppingCartDIService iShoppingCartDIService = (IShoppingCartDIService) c.getServiceInstance(IShoppingCartDIService.class);
            if (iShoppingCartDIService == null) {
                return null;
            }
            return Integer.valueOf(iShoppingCartDIService.getShopCartCache());
        } catch (Throwable unused) {
            return null;
        }
    }
}
