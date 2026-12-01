package bm;

import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.sky.auth.user.pojo.AccountActiveInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.io.net.akita.net.NetType;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class e extends GdmOceanNetScene<AccountActiveInfo> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public e() {
        super("member.accountActive", "member.accountActive", "100", NetType.POST);
    }

    public final void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "406165156")) {
            iSurgeon.surgeon$dispatch("406165156", new Object[]{this, str});
        } else {
            putRequest("deviceId", str);
        }
    }

    public final void c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-45810291")) {
            iSurgeon.surgeon$dispatch("-45810291", new Object[]{this, str});
        } else {
            putRequest("email", str);
        }
    }

    public final void d(HashMap<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "364841834")) {
            iSurgeon.surgeon$dispatch("364841834", new Object[]{this, map});
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (entry != null) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (key != null) {
                    putRequest(key, value);
                }
            }
        }
    }

    public final void e(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1191092134")) {
            iSurgeon.surgeon$dispatch("-1191092134", new Object[]{this, str});
        } else {
            putRequest("password", str);
        }
    }

    public final boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1390856430")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1390856430", new Object[]{this})).booleanValue();
        }
        return true;
    }
}
