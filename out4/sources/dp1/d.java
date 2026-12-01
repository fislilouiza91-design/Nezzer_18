package dp1;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.accs.connection.ConnectionServiceManager;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.util.Env;
import com.taobao.message.opensdk.component.panel.model.ExtendTool;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d implements j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // dp1.j
    public final List<ExtendTool> i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1424468191")) {
            return (List) iSurgeon.surgeon$dispatch("-1424468191", new Object[]{this});
        }
        ArrayList arrayList = new ArrayList(4);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (!(InstrumentAPI.support(iSurgeon2, "-820685063") ? ((Boolean) iSurgeon2.surgeon$dispatch("-820685063", new Object[]{this})).booleanValue() : "1".equals(ConfigManager.getInstance().getConfigurableInfoProvider().getConfig("prohibitSendingPictures", ConnectionServiceManager.TYPE_NONE)))) {
            arrayList.add(new ExtendTool(Env.getApplication().getResources().getString(2131889004), Env.getApplication().getResources().getString(2131888377), false, 2131231536, "photo", true));
            arrayList.add(new ExtendTool(Env.getApplication().getResources().getString(2131889006), Env.getApplication().getResources().getString(2131888370), false, 2131231536, "album", true));
        }
        arrayList.add(new ExtendTool(Env.getApplication().getResources().getString(2131889007), Env.getApplication().getResources().getString(2131888379), false, 2131231536, "products", true));
        arrayList.add(new ExtendTool(Env.getApplication().getResources().getString(2131889005), Env.getApplication().getResources().getString(2131888376), false, 2131231536, "orders", true));
        arrayList.add(new ExtendTool(Env.getApplication().getResources().getString(2131886600), Env.getApplication().getResources().getString(2131888382), false, 2131231536, "video", true));
        return arrayList;
    }
}
