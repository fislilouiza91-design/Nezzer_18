package xd1;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.home.bean.WalletDTO;
import com.huawei.hms.support.feature.result.CommonConstant;
import kotlin.Metadata;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lxd1/e;", "Lva0/a;", "Lcom/aliexpress/w/library/page/home/bean/WalletDTO;", "<init>", "()V", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class e extends va0.a<WalletDTO> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public e() {
        super("mtop.aliexpress.wallet.member.queryWalletMemberInfo", "mtop.aliexpress.wallet.member.queryWalletMemberInfo", "1.0", "POST");
        putRequest("merchantKey", "AE");
        putRequest(CommonConstant.KEY_COUNTRY_CODE, tg0.e.q().g());
    }

    public final boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2105097201")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2105097201", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final boolean isResponseTrackToTLog() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1164883637")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1164883637", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1296128227")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1296128227", new Object[]{this})).booleanValue();
        }
        return true;
    }
}
