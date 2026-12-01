package com.aliexpress.w.library.page.home.component.pad2;

import android.view.View;
import android.view.ViewGroup;
import be1.l;
import com.alibaba.arch.lifecycle.b;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.w.library.page.home.bean.HomeHeaderBean;
import com.aliexpress.w.library.page.home.bean.PADHeaderBean;
import com.aliexpress.w.library.page.home.component.base2.WalletHomeBaseViewHolder;
import com.aliexpress.w.library.page.home.fragment2.WalletHomePADFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/w/library/page/home/component/pad2/PADHeaderViewHolder;", "Lcom/aliexpress/w/library/page/home/component/base2/WalletHomeBaseViewHolder;", "Lbe1/l;", "a", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PADHeaderViewHolder extends WalletHomeBaseViewHolder<l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final View c;

    public static final class a extends st.a<l> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final WalletHomePADFragment a;

        public a(@NotNull WalletHomePADFragment walletHomePADFragment) {
            this.a = walletHomePADFragment;
        }

        public final ANCHolder create(ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "590435606")) {
                return (PADHeaderViewHolder) iSurgeon.surgeon$dispatch("590435606", new Object[]{this, viewGroup});
            }
            i.f(viewGroup, "parent");
            return new PADHeaderViewHolder(new View(viewGroup.getContext()), this.a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PADHeaderViewHolder(@NotNull View view, @NotNull WalletHomePADFragment walletHomePADFragment) {
        super(view, walletHomePADFragment);
        i.f(walletHomePADFragment, "openContext");
        this.c = view;
    }

    @Override // com.aliexpress.w.library.page.home.component.base2.WalletHomeBaseViewHolder
    public final void T(zd1.a aVar) {
        PADHeaderBean pADHeaderBeanT0;
        HomeHeaderBean homeHeaderBean;
        l lVar = (l) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "618538308")) {
            iSurgeon.surgeon$dispatch("618538308", new Object[]{this, lVar});
        } else {
            if (lVar == null || (pADHeaderBeanT0 = lVar.T0()) == null || (homeHeaderBean = pADHeaderBeanT0.getHomeHeaderBean()) == null) {
                return;
            }
            lVar.s().j(new b(homeHeaderBean));
        }
    }

    @Override // com.aliexpress.w.library.page.home.component.base2.WalletHomeBaseViewHolder
    public final void U(zd1.a aVar) {
        l lVar = (l) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "473685003")) {
            iSurgeon.surgeon$dispatch("473685003", new Object[]{this, lVar});
        }
    }
}
