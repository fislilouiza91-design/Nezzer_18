package f70;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.io.net.akita.net.NetType;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001¨\u0006\u0003"}, d2 = {"Lf70/e;", "Lva0/a;", "Lcom/alibaba/fastjson/JSONObject;", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class e extends va0.a<JSONObject> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final String[] a = {"flashdeal_remind", "mtop.global.ug.grouppush.subscription.addSubscribe", "1.0", NetType.POST};

    public final boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1997097372")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1997097372", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1332787218")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1332787218", new Object[]{this})).booleanValue();
        }
        return true;
    }
}
