package n20;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.datamodel.IDMContext;
import com.taobao.android.ultron.datamodel.imp.DMContext;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final String a(@NotNull IDMComponent iDMComponent, @NotNull IDMContext iDMContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1568681726")) {
            return (String) iSurgeon.surgeon$dispatch("-1568681726", new Object[]{iDMContext, iDMComponent});
        }
        i.f(iDMContext, "<this>");
        i.f(iDMComponent, "trigger");
        if (iDMContext instanceof com.aliexpress.android.galaxy.datamodel.imp.a) {
            String strA = iDMComponent instanceof IGalaxyComponent ? ((com.aliexpress.android.galaxy.datamodel.imp.a) iDMContext).a((IGalaxyComponent) iDMComponent) : ((com.aliexpress.android.galaxy.datamodel.imp.a) iDMContext).a(null);
            i.e(strA, "{\n        if (trigger is…ata(null)\n        }\n    }");
            return strA;
        }
        if (!(iDMContext instanceof DMContext)) {
            w20.b.c(iDMContext);
            return InitSecurityBridge.BLANK_STRING;
        }
        DMContext dMContext = (DMContext) iDMContext;
        String strAsyncRequestData = dMContext.getEngine().asyncRequestData(dMContext, iDMComponent);
        i.e(strAsyncRequestData, "{\n        (this as DMCon…Data(this, trigger)\n    }");
        return strAsyncRequestData;
    }
}
