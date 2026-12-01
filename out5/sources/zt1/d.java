package zt1;

import com.aliexpress.service.eventcenter.EventCenter;
import com.taobao.tao.powermsg.common.IPowerMsgDispatcher;
import com.taobao.tao.powermsg.common.PowerMessage;
import com.ugc.aaf.base.util.j;
import za0.g;
import za0.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d implements IPowerMsgDispatcher {
    public final /* synthetic */ c a;

    public d(c cVar) {
        this.a = cVar;
    }

    @Override // com.taobao.tao.powermsg.common.IPowerMsgDispatcher
    public final void onDispatch(PowerMessage powerMessage) {
        int i = powerMessage.type;
        new String(powerMessage.data);
        k.d(g.class).v();
        yt1.a aVar = yt1.a.d;
        int i2 = powerMessage.type;
        String str = powerMessage.topic;
        int i3 = powerMessage.bizCode;
        aVar.a(powerMessage.timestamp, str, i2, powerMessage.data, i3);
    }

    @Override // com.taobao.tao.powermsg.common.IPowerMsgDispatcher
    public final void onError(int i, Object obj) {
        j.e("UGCModule.PowerMsgMan", "IPowerMsgDispatcher onError i: " + i);
        b.b.b("EVENT_NAME_ACCS_STATUS", 100, EventCenter.b());
        this.a.getClass();
        throw null;
    }
}
