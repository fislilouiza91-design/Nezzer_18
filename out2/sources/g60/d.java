package g60;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.taffy.bus.EventStatus;
import com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initUltronEventRegistrar$5;
import com.taobao.android.ultron.common.model.IDMComponent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d extends me0.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final AIProductDetailFragment$initUltronEventRegistrar$5 c;

    public d(@NotNull AIProductDetailFragment$initUltronEventRegistrar$5 aIProductDetailFragment$initUltronEventRegistrar$5) {
        this.c = aIProductDetailFragment$initUltronEventRegistrar$5;
    }

    @NotNull
    public final EventStatus c(@Nullable me0.c cVar) {
        IDMComponent iDMComponentA;
        JSONObject fields;
        boolean booleanValue = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1188324232")) {
            return (EventStatus) iSurgeon.surgeon$dispatch("-1188324232", new Object[]{this, cVar});
        }
        if (cVar != null && (iDMComponentA = cVar.a()) != null && (fields = iDMComponentA.getFields()) != null) {
            booleanValue = fields.getBooleanValue("hideSpec");
        }
        invoke(Boolean.valueOf(booleanValue));
        return EventStatus.SUCCESS;
    }
}
