package com.aliexpress.w.library.page.mobile.changephone;

import androidx.lifecycle.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.open.bean.OpenWalletData;
import com.aliexpress.w.library.page.open.fragment.OpenWalletBindPhoneFragment;
import com.aliexpress.w.library.page.open.rep.OpenWalletBindPhoneRepository;
import com.aliexpress.w.library.page.open.vm.j;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/w/library/page/mobile/changephone/ChangePhoneNewBindPhoneFragment;", "Lcom/aliexpress/w/library/page/open/fragment/OpenWalletBindPhoneFragment;", "<init>", "()V", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ChangePhoneNewBindPhoneFragment extends OpenWalletBindPhoneFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Metadata(d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"com/aliexpress/w/library/page/mobile/changephone/ChangePhoneNewBindPhoneFragment$a", "Lje1/b;", "Lcom/aliexpress/w/library/page/open/bean/OpenWalletData;", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a extends je1.b<OpenWalletData> {
        public a() {
            super("mtop.aliexpress.wallet.portal.asyncRegister", "mtop.aliexpress.wallet.portal.asyncRegister", null, 12);
        }
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletBindPhoneFragment
    @NotNull
    public final j v3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1645487638") ? (j) iSurgeon.surgeon$dispatch("-1645487638", new Object[]{this}) : (j) d1.a(this, new le1.a(new OpenWalletBindPhoneRepository(new ChangePhoneNewBindPhoneFragment$providerOpenBindPhoneModel$dataSource$1(new a())))).a(j.class);
    }
}
