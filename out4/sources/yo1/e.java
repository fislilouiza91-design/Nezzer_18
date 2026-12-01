package yo1;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.MessageBoxService;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.platform.ServiceBus;
import com.taobao.message.ripple.datasource.dataobject.Message;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e implements c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // yo1.c
    public final boolean a(Message message) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1001570812")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1001570812", new Object[]{this, message})).booleanValue();
        }
        String identifier = ConfigManager.getInstance().getLoginAdapter().getIdentifier();
        MessageBoxService messageBoxService = (MessageBoxService) ServiceBus.getInstance().get(MessageBoxService.class, ConfigManager.getInstance().getLoginAdapter().getIdentifier());
        if (messageBoxService == null) {
            return true;
        }
        return messageBoxService.getPushStatusBySwitchType("im", true, CallContext.obtain(identifier));
    }
}
