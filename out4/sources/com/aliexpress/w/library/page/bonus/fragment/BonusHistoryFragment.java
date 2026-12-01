package com.aliexpress.w.library.page.bonus.fragment;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.alibaba.arch.h;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.order.ui.widget.s;
import com.aliexpress.common.util.j;
import com.aliexpress.w.library.page.base.BaseFragment;
import com.aliexpress.w.library.page.bonus.bean.BonusHistoryDTO;
import com.aliexpress.w.library.page.bonus.bean.BonusItemDTO;
import com.aliexpress.w.library.page.bonus.bean.FilterItem;
import com.aliexpress.w.library.page.bonus.bean.PageResp;
import com.aliexpress.w.library.widget.CommonEmpty;
import com.aliexpress.w.library.widget.CommonError;
import com.aliexpress.w.library.widget.FilterView;
import hd1.p;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import oi.d;
import org.jetbrains.annotations.NotNull;
import sd1.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/w/library/page/bonus/fragment/BonusHistoryFragment;", "Lcom/aliexpress/w/library/page/base/BaseFragment;", "<init>", "()V", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBonusHistoryFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BonusHistoryFragment.kt\ncom/aliexpress/w/library/page/bonus/fragment/BonusHistoryFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,173:1\n1855#2,2:174\n*S KotlinDebug\n*F\n+ 1 BonusHistoryFragment.kt\ncom/aliexpress/w/library/page/bonus/fragment/BonusHistoryFragment\n*L\n93#1:174,2\n*E\n"})
public final class BonusHistoryFragment extends BaseFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public p b;
    public kd1.b c;
    public c d;

    @NotNull
    public final qd1.a e = new qd1.a();

    public static final class a implements jd1.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // jd1.a
        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1757183068")) {
                iSurgeon.surgeon$dispatch("-1757183068", new Object[]{this});
                return;
            }
            BonusHistoryFragment bonusHistoryFragment = BonusHistoryFragment.this;
            if (bonusHistoryFragment.e.c()) {
                return;
            }
            kd1.b bVar = bonusHistoryFragment.c;
            if (bVar == null) {
                i.o("mAdapter");
                throw null;
            }
            bVar.D();
            c cVar = bonusHistoryFragment.d;
            if (cVar != null) {
                cVar.V0().m(Integer.valueOf(bonusHistoryFragment.e.a()));
            } else {
                i.o("mViewModel");
                throw null;
            }
        }
    }

    public static final class b implements he1.a<FilterItem> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // he1.a
        public final void onItemClick(FilterItem filterItem) {
            FilterItem filterItem2 = filterItem;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1138735700")) {
                iSurgeon.surgeon$dispatch("1138735700", new Object[]{this, filterItem2});
                return;
            }
            i.f(filterItem2, "itemData");
            BonusHistoryFragment bonusHistoryFragment = BonusHistoryFragment.this;
            bonusHistoryFragment.e.d();
            c cVar = bonusHistoryFragment.d;
            if (cVar != null) {
                cVar.T0().m(filterItem2.getKey());
            } else {
                i.o("mViewModel");
                throw null;
            }
        }
    }

    public static void I2(BonusHistoryFragment bonusHistoryFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1693698782")) {
            iSurgeon.surgeon$dispatch("1693698782", new Object[]{bonusHistoryFragment, view});
            return;
        }
        i.f(bonusHistoryFragment, "this$0");
        bonusHistoryFragment.e.d();
        c cVar = bonusHistoryFragment.d;
        if (cVar != null) {
            cVar.e();
        } else {
            i.o("mViewModel");
            throw null;
        }
    }

    public static void J2(BonusHistoryFragment bonusHistoryFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "781499955")) {
            iSurgeon.surgeon$dispatch("781499955", new Object[]{bonusHistoryFragment});
            return;
        }
        i.f(bonusHistoryFragment, "this$0");
        bonusHistoryFragment.e.d();
        c cVar = bonusHistoryFragment.d;
        if (cVar != null) {
            cVar.e();
        } else {
            i.o("mViewModel");
            throw null;
        }
    }

    public static void K2(BonusHistoryFragment bonusHistoryFragment, com.alibaba.arch.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1974892537")) {
            iSurgeon.surgeon$dispatch("-1974892537", new Object[]{bonusHistoryFragment, iVar});
            return;
        }
        i.f(bonusHistoryFragment, "this$0");
        boolean zA = iVar.a.a();
        String message = null;
        h hVar = iVar.a;
        if (zA) {
            kd1.b bVar = bonusHistoryFragment.c;
            if (bVar == null) {
                i.o("mAdapter");
                throw null;
            }
            bVar.C();
            bonusHistoryFragment.N2(false);
            p pVar = bonusHistoryFragment.b;
            if (pVar == null) {
                i.o("mBinding");
                throw null;
            }
            String str = hVar.b;
            if (str == null) {
                Throwable th = hVar.c;
                if (th != null) {
                    message = th.getMessage();
                }
            } else {
                message = str;
            }
            pVar.e.showError(true, message);
            return;
        }
        if (!i.a(hVar, h.e)) {
            if (i.a(hVar, h.d)) {
                bonusHistoryFragment.N2(false);
                BonusHistoryDTO bonusHistoryDTO = (BonusHistoryDTO) iVar.b;
                if (bonusHistoryDTO != null) {
                    bonusHistoryFragment.M2(true, bonusHistoryDTO);
                    return;
                }
                return;
            }
            return;
        }
        bonusHistoryFragment.N2(true);
        p pVar2 = bonusHistoryFragment.b;
        if (pVar2 == null) {
            i.o("mBinding");
            throw null;
        }
        CommonError commonError = pVar2.e;
        i.e(commonError, "mBinding.llPageError");
        CommonError.showError$default(commonError, false, null, 2, null);
    }

    public static void L2(BonusHistoryFragment bonusHistoryFragment, com.alibaba.arch.i iVar) {
        BonusHistoryDTO bonusHistoryDTO;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "413671493")) {
            iSurgeon.surgeon$dispatch("413671493", new Object[]{bonusHistoryFragment, iVar});
            return;
        }
        i.f(bonusHistoryFragment, "this$0");
        if ((iVar.a.a() || i.a(iVar.a, h.d)) && (bonusHistoryDTO = (BonusHistoryDTO) iVar.b) != null) {
            bonusHistoryFragment.M2(false, bonusHistoryDTO);
        }
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final void E2(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "403434686")) {
            iSurgeon.surgeon$dispatch("403434686", new Object[]{this, view});
            return;
        }
        p pVarA = p.a(view);
        i.e(pVarA, "bind(root)");
        this.b = pVarA;
        pVarA.b().setPadding(0, d.b(getActivity()), 0, 0);
        Context context = getContext();
        i.c(context);
        this.c = new kd1.b(context);
        this.d = id1.a.c(this);
        p pVar = this.b;
        if (pVar == null) {
            i.o("mBinding");
            throw null;
        }
        pVar.f.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        p pVar2 = this.b;
        if (pVar2 == null) {
            i.o("mBinding");
            throw null;
        }
        kd1.b bVar = this.c;
        if (bVar == null) {
            i.o("mAdapter");
            throw null;
        }
        pVar2.f.setAdapter(bVar);
        p pVar3 = this.b;
        if (pVar3 == null) {
            i.o("mBinding");
            throw null;
        }
        Context context2 = getContext();
        i.c(context2);
        pVar3.f.addItemDecoration(new pd1.a(context2));
        p pVar4 = this.b;
        if (pVar4 == null) {
            i.o("mBinding");
            throw null;
        }
        pVar4.f.setLoadMoreListener(new a());
        p pVar5 = this.b;
        if (pVar5 == null) {
            i.o("mBinding");
            throw null;
        }
        pVar5.g.setOnRefreshListener(new com.aliexpress.android.aesearch.category.module.content.c(this));
        p pVar6 = this.b;
        if (pVar6 == null) {
            i.o("mBinding");
            throw null;
        }
        pVar6.e.getRefresh().setOnClickListener(new s(this, 4));
        p pVar7 = this.b;
        if (pVar7 != null) {
            pVar7.c.setOnItemAction(new b());
        } else {
            i.o("mBinding");
            throw null;
        }
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final int F2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-32190804")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-32190804", new Object[]{this})).intValue();
        }
        return 2131560047;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final void H2() {
        Intent intent;
        Uri data;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "323356732")) {
            iSurgeon.surgeon$dispatch("323356732", new Object[]{this});
            return;
        }
        FragmentActivity activity = getActivity();
        HashMap mapC = j.c((activity == null || (intent = activity.getIntent()) == null || (data = intent.getData()) == null) ? null : data.toString());
        if (mapC != null) {
            Set<Map.Entry> setEntrySet = mapC.entrySet();
            i.e(setEntrySet, "map.entries");
            for (Map.Entry entry : setEntrySet) {
                if (entry.getValue() != null) {
                    c cVar = this.d;
                    if (cVar == null) {
                        i.o("mViewModel");
                        throw null;
                    }
                    Map<String, String> mapP0 = cVar.P0();
                    Object key = entry.getKey();
                    i.e(key, "it.key");
                    Object value = entry.getValue();
                    i.e(value, "it.value");
                    mapP0.put(key, value);
                }
            }
        }
        c cVar2 = this.d;
        if (cVar2 == null) {
            i.o("mViewModel");
            throw null;
        }
        cVar2.T0().j((Object) null);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1465449200")) {
            iSurgeon2.surgeon$dispatch("-1465449200", new Object[]{this});
            return;
        }
        c cVar3 = this.d;
        if (cVar3 == null) {
            i.o("mViewModel");
            throw null;
        }
        cVar3.S0().f(this, new com.aliexpress.android.aesearch.category.module.content.h(this, 6));
        c cVar4 = this.d;
        if (cVar4 == null) {
            i.o("mViewModel");
            throw null;
        }
        cVar4.U0().f(this, new com.aliexpress.android.aesearch.category.module.content.i(this, 3));
    }

    public final void M2(boolean z, BonusHistoryDTO bonusHistoryDTO) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1533545697")) {
            iSurgeon.surgeon$dispatch("-1533545697", new Object[]{this, Boolean.valueOf(z), bonusHistoryDTO});
            return;
        }
        kd1.b bVar = this.c;
        if (bVar == null) {
            i.o("mAdapter");
            throw null;
        }
        bVar.C();
        if (z) {
            List<BonusItemDTO> bonusItems = bonusHistoryDTO.getBonusItems();
            p pVar = this.b;
            if (pVar == null) {
                i.o("mBinding");
                throw null;
            }
            pVar.b.setTitle(bonusHistoryDTO.getHeadTitle());
            p pVar2 = this.b;
            if (pVar2 == null) {
                i.o("mBinding");
                throw null;
            }
            FilterView.setData$default(pVar2.c, bonusHistoryDTO.getTimePeriodSelects(), false, 2, null);
            if (bonusItems == null || bonusItems.isEmpty()) {
                O2(bonusHistoryDTO.getNoRecord(), true);
            } else {
                O2(null, false);
                kd1.b bVar2 = this.c;
                if (bVar2 == null) {
                    i.o("mAdapter");
                    throw null;
                }
                bVar2.A(bonusHistoryDTO.getBottomLabel(), bonusItems);
                p pVar3 = this.b;
                if (pVar3 == null) {
                    i.o("mBinding");
                    throw null;
                }
                CommonEmpty.showEmpty$default(pVar3.d, false, null, 2, null);
            }
        } else {
            List<BonusItemDTO> bonusItems2 = bonusHistoryDTO.getBonusItems();
            if (bonusItems2 != null) {
                kd1.b bVar3 = this.c;
                if (bVar3 == null) {
                    i.o("mAdapter");
                    throw null;
                }
                bVar3.q(bonusItems2);
            }
        }
        PageResp pageResp = bonusHistoryDTO.getPageResp();
        String totalCount = pageResp != null ? pageResp.getTotalCount() : null;
        PageResp pageResp2 = bonusHistoryDTO.getPageResp();
        String pageSize = pageResp2 != null ? pageResp2.getPageSize() : null;
        PageResp pageResp3 = bonusHistoryDTO.getPageResp();
        String pageNum = pageResp3 != null ? pageResp3.getPageNum() : null;
        PageResp pageResp4 = bonusHistoryDTO.getPageResp();
        String totalPage = pageResp4 != null ? pageResp4.getTotalPage() : null;
        qd1.a aVar = this.e;
        aVar.b(totalCount, pageSize, pageNum, totalPage);
        if (aVar.c()) {
            kd1.b bVar4 = this.c;
            if (bVar4 != null) {
                bVar4.B();
            } else {
                i.o("mAdapter");
                throw null;
            }
        }
    }

    public final void N2(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-456455086")) {
            iSurgeon.surgeon$dispatch("-456455086", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        p pVar = this.b;
        if (pVar != null) {
            pVar.g.setRefreshing(z);
        } else {
            i.o("mBinding");
            throw null;
        }
    }

    public final void O2(String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-763094086")) {
            iSurgeon.surgeon$dispatch("-763094086", new Object[]{this, Boolean.valueOf(z), str});
            return;
        }
        p pVar = this.b;
        if (pVar == null) {
            i.o("mBinding");
            throw null;
        }
        pVar.d.showEmpty(z, str);
        if (z) {
            p pVar2 = this.b;
            if (pVar2 != null) {
                pVar2.f.setVisibility(8);
                return;
            } else {
                i.o("mBinding");
                throw null;
            }
        }
        p pVar3 = this.b;
        if (pVar3 != null) {
            pVar3.f.setVisibility(0);
        } else {
            i.o("mBinding");
            throw null;
        }
    }
}
