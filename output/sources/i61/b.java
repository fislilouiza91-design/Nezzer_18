package i61;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.eventcenter.EventBean;
import tg0.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b implements com.aliexpress.service.eventcenter.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.service.eventcenter.a
    public void onEventHandler(EventBean eventBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-530660569")) {
            iSurgeon.surgeon$dispatch("-530660569", new Object[]{this, eventBean});
        } else {
            if (eventBean == null) {
                return;
            }
            Object object = eventBean.getObject();
            if (object instanceof String) {
                l.c((String) object);
            }
        }
    }
}
