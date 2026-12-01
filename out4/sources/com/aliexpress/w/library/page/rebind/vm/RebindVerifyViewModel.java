package com.aliexpress.w.library.page.rebind.vm;

import androidx.lifecycle.d0;
import com.alibaba.arch.i;
import com.alibaba.global.verifysdk.card.f;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.open.bean.OpenWalletData;
import com.aliexpress.w.library.page.open.vm.j;
import com.aliexpress.w.library.page.rebind.rep.RebindPhoneRepository;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Map;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class RebindVerifyViewModel extends j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final RebindPhoneRepository d;

    @NotNull
    public final d0<i<OpenWalletData>> e;

    public RebindVerifyViewModel(@NotNull RebindPhoneRepository rebindPhoneRepository) {
        super(rebindPhoneRepository);
        this.d = rebindPhoneRepository;
        this.e = new d0<>();
    }

    public static void S0(RebindVerifyViewModel$reSendCode$1 rebindVerifyViewModel$reSendCode$1, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1252118795")) {
            iSurgeon.surgeon$dispatch("-1252118795", new Object[]{rebindVerifyViewModel$reSendCode$1, obj});
        } else {
            rebindVerifyViewModel$reSendCode$1.invoke(obj);
        }
    }

    @NotNull
    public final d0<i<OpenWalletData>> T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1769243423") ? (d0) iSurgeon.surgeon$dispatch("1769243423", new Object[]{this}) : this.e;
    }

    public final void U0(@NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1399070747")) {
            iSurgeon.surgeon$dispatch("-1399070747", new Object[]{this, map});
        } else {
            kotlin.jvm.internal.i.f(map, RemoteMessageConst.MessageBody.PARAM);
            this.e.n(this.d.d(map), new f(new l<i<? extends OpenWalletData>, kotlin.l>() { // from class: com.aliexpress.w.library.page.rebind.vm.RebindVerifyViewModel$reSendCode$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((i<OpenWalletData>) obj);
                    return kotlin.l.a;
                }

                public final void invoke(i<OpenWalletData> iVar) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1497212276")) {
                        iSurgeon2.surgeon$dispatch("-1497212276", new Object[]{this, iVar});
                    } else {
                        this.this$0.T0().m(iVar);
                    }
                }
            }, 4));
        }
    }
}
