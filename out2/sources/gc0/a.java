package gc0;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.api.pojo.AddressNode;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class a extends va0.a<AddressNode> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public a() {
        super(fc0.a.a);
    }

    public final void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "269595605")) {
            iSurgeon.surgeon$dispatch("269595605", new Object[]{this, str});
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            putRequest("addressCode", str);
        }
    }

    public final void c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1521545843")) {
            iSurgeon.surgeon$dispatch("1521545843", new Object[]{this, str});
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            putRequest("countryCode", str);
        }
    }

    public final boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1466593549")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1466593549", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final void d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1364611329")) {
            iSurgeon.surgeon$dispatch("-1364611329", new Object[]{this, str});
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            putRequest("targetLanguage", str);
        }
    }

    public final boolean isResponseTrackToTLog() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "428374041")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("428374041", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1316725119")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1316725119", new Object[]{this})).booleanValue();
        }
        return true;
    }
}
