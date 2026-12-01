package com.aliexpress.w.library.page.pad;

import android.content.Intent;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.d1;
import androidx.lifecycle.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.open.OpenWalletActivity;
import com.aliexpress.w.library.page.open.bean.OpenBindCardPageData;
import com.aliexpress.w.library.page.open.fragment.OpenBindCardFragment;
import com.aliexpress.w.library.page.open.rep.OpenWalletStartRepository;
import com.aliexpress.w.library.page.open.rep.SimpleRepository;
import com.aliexpress.w.library.page.open.source.ChangeAutoPayCardDataSource;
import com.aliexpress.w.library.page.open.vm.d;
import com.aliexpress.w.library.page.open.vm.e;
import com.aliexpress.w.library.page.open.vm.n;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import ne1.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004H\u0014¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/aliexpress/w/library/page/pad/ChangePayCardActivity;", "Lcom/aliexpress/w/library/page/open/OpenWalletActivity;", "<init>", "()V", "", "", "handleInitMap", "()Ljava/util/Map;", "Lcom/aliexpress/w/library/page/open/vm/n;", "providerOpenWalletModel", "()Lcom/aliexpress/w/library/page/open/vm/n;", "type", "Landroidx/fragment/app/Fragment;", "createFragment", "(Ljava/lang/String;)Landroidx/fragment/app/Fragment;", "ChangeBindCardFragment", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ChangePayCardActivity extends OpenWalletActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/w/library/page/pad/ChangePayCardActivity$ChangeBindCardFragment;", "Lcom/aliexpress/w/library/page/open/fragment/OpenBindCardFragment;", "<init>", "()V", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class ChangeBindCardFragment extends OpenBindCardFragment {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.aliexpress.w.library.page.open.fragment.OpenBindCardFragment
        @NotNull
        public final d x3() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1350813973") ? (d) iSurgeon.surgeon$dispatch("1350813973", new Object[]{this}) : (d) new z0(this, new e(new SimpleRepository("mtop.aliexpress.wallet.member.register.autoPayCard"), u3())).a(d.class);
        }

        @Override // com.aliexpress.w.library.page.open.fragment.OpenBindCardFragment
        public final void y3(@NotNull c cVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-768250442")) {
                iSurgeon.surgeon$dispatch("-768250442", new Object[]{this, cVar});
                return;
            }
            i.f(cVar, "cardData");
            d dVarW3 = w3();
            Pair pair = new Pair("currentPage", f3());
            OpenBindCardPageData openBindCardPageDataV3 = v3();
            Pair pair2 = new Pair("walletCountry", openBindCardPageDataV3 != null ? openBindCardPageDataV3.getCountryCode() : null);
            Pair pair3 = new Pair("cardToken", cVar.d());
            Pair pair4 = new Pair("hashCode", cVar.f());
            OpenBindCardPageData openBindCardPageDataV4 = v3();
            dVarW3.V0(i0.i(new Pair[]{pair, pair2, pair3, pair4, new Pair("operateType", openBindCardPageDataV4 != null ? openBindCardPageDataV4.getOperateType() : null), new Pair("extensions", Y2())}));
        }
    }

    @Override // com.aliexpress.w.library.page.open.OpenWalletActivity
    @NotNull
    public Fragment createFragment(@Nullable String type) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-78591294")) {
            return (Fragment) iSurgeon.surgeon$dispatch("-78591294", new Object[]{this, type});
        }
        if (type != null) {
            return type.equals("select_auto_pay_card_page") ? new ChangeBindCardFragment() : super.createFragment(type);
        }
        throw new RuntimeException("Invalid fragment  name: null!.");
    }

    @Override // com.aliexpress.w.library.page.open.OpenWalletActivity, com.aliexpress.w.library.page.base.AEWBaseActivity
    public /* bridge */ /* synthetic */ String getSPM_B() {
        return null;
    }

    @Override // com.aliexpress.w.library.page.open.OpenWalletActivity
    @NotNull
    public Map<String, String> handleInitMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1299408083")) {
            return (Map) iSurgeon.surgeon$dispatch("-1299408083", new Object[]{this});
        }
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra("source") : null;
        if (stringExtra == null) {
            stringExtra = "";
        }
        return com.alibaba.global.payment.cards.d.a("source", stringExtra);
    }

    @Override // com.aliexpress.w.library.page.open.OpenWalletActivity, com.aliexpress.w.library.page.base.AEWBaseActivity
    public /* bridge */ /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
    }

    @Override // com.aliexpress.w.library.page.open.OpenWalletActivity
    @NotNull
    public n providerOpenWalletModel() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-704480421") ? (n) iSurgeon.surgeon$dispatch("-704480421", new Object[]{this}) : (n) d1.b(this, new le1.c(new OpenWalletStartRepository(new ChangeAutoPayCardDataSource()))).a(n.class);
    }

    @Override // com.aliexpress.w.library.page.open.OpenWalletActivity, com.aliexpress.w.library.page.base.AEWBaseActivity
    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }
}
