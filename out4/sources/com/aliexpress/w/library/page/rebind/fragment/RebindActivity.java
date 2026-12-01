package com.aliexpress.w.library.page.rebind.fragment;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.d1;
import androidx.room.j;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.open.OpenWalletActivity;
import com.aliexpress.w.library.page.open.rep.OpenWalletStartRepository;
import com.aliexpress.w.library.page.open.vm.n;
import com.aliexpress.w.library.page.rebind.rep.RebindWalletStartDataSource;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \f2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/aliexpress/w/library/page/rebind/fragment/RebindActivity;", "Lcom/aliexpress/w/library/page/open/OpenWalletActivity;", "<init>", "()V", "Lcom/aliexpress/w/library/page/open/vm/n;", "providerOpenWalletModel", "()Lcom/aliexpress/w/library/page/open/vm/n;", "", "type", "Landroidx/fragment/app/Fragment;", "createFragment", "(Ljava/lang/String;)Landroidx/fragment/app/Fragment;", "Companion", "a", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class RebindActivity extends OpenWalletActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String PAGE_TAG = "RefundContainerFragment";

    @Override // com.aliexpress.w.library.page.open.OpenWalletActivity
    @NotNull
    public Fragment createFragment(@Nullable String type) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1134133071")) {
            return (Fragment) iSurgeon.surgeon$dispatch("-1134133071", new Object[]{this, type});
        }
        if (type == null) {
            throw new RuntimeException("Invalid fragment  name: null!.");
        }
        int iHashCode = type.hashCode();
        if (iHashCode != -1851541875) {
            if (iHashCode != 1929179130) {
                if (iHashCode == 1929194426 && type.equals("refund_verify_sms")) {
                    return new RebindVerifyFragment();
                }
            } else if (type.equals("refund_verify_cpf")) {
                return new RebindCPFFragment();
            }
        } else if (type.equals("refund_check_page")) {
            return new RebindResultFragment();
        }
        throw new RuntimeException(j.c('.', "Invalid fragment  name: ", type));
    }

    @Override // com.aliexpress.w.library.page.open.OpenWalletActivity, com.aliexpress.w.library.page.base.AEWBaseActivity
    public /* bridge */ /* synthetic */ String getSPM_B() {
        return null;
    }

    @Override // com.aliexpress.w.library.page.open.OpenWalletActivity, com.aliexpress.w.library.page.base.AEWBaseActivity
    public /* bridge */ /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
    }

    @Override // com.aliexpress.w.library.page.open.OpenWalletActivity
    @NotNull
    public n providerOpenWalletModel() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "214272140") ? (n) iSurgeon.surgeon$dispatch("214272140", new Object[]{this}) : (n) d1.b(this, new le1.c(new OpenWalletStartRepository(new RebindWalletStartDataSource()))).a(n.class);
    }

    @Override // com.aliexpress.w.library.page.open.OpenWalletActivity, com.aliexpress.w.library.page.base.AEWBaseActivity
    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }
}
