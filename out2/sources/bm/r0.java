package bm;

import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.sky.auth.snsuser.bean.SnsBindResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lbm/r0;", "Lcom/alibaba/aliexpress/gundam/ocean/netscene/GdmOceanNetScene;", "Lcom/alibaba/sky/auth/snsuser/bean/SnsBindResult;", "SkyAuth_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNSSnsBind.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NSSnsBind.kt\ncom/alibaba/sky/auth/user/netscene/NSSnsBind\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,18:1\n1#2:19\n*E\n"})
public final class r0 extends GdmOceanNetScene<SnsBindResult> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1585950579")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1585950579", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "108826369")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("108826369", new Object[]{this})).booleanValue();
        }
        return true;
    }
}
