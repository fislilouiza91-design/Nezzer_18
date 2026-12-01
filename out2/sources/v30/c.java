package v30;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyiadapter.service.pojo.ActionBean;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // v30.a
    public final void a(@NotNull ActionBean actionBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-388252136")) {
            iSurgeon.surgeon$dispatch("-388252136", new Object[]{this, actionBean});
        } else {
            EventCenter.b().d(EventBean.build(EventType.build(actionBean.actionName, 19000), actionBean.params));
        }
    }
}
