package com.aliexpress.w.library.page.bonus.fragment;

import android.content.Intent;
import android.net.Uri;
import android.text.Html;
import android.text.Spanned;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.f0;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.alibaba.arch.h;
import com.alibaba.global.payment.ui.fragments.e;
import com.alibaba.global.payment.ui.widgets.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.module.waterfall.b;
import com.aliexpress.common.util.j;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.w.library.page.base.BaseFragment;
import com.aliexpress.w.library.page.bonus.bean.BonusItemDTO;
import com.aliexpress.w.library.page.bonus.bean.BonusListDTO;
import com.aliexpress.w.library.page.bonus.bean.BonusType;
import com.aliexpress.w.library.page.bonus.bean.PageResp;
import com.aliexpress.w.library.page.bonus.fragment.BaseBonusListFragment;
import com.aliexpress.w.library.page.bonus.view.LoadMoreRecyclerView;
import hd1.q;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kd1.c;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import sd1.d;
import sd1.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/w/library/page/bonus/fragment/BaseBonusListFragment;", "Lcom/aliexpress/w/library/page/base/BaseFragment;", "<init>", "()V", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBaseBonusListFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseBonusListFragment.kt\ncom/aliexpress/w/library/page/bonus/fragment/BaseBonusListFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,205:1\n1855#2,2:206\n*S KotlinDebug\n*F\n+ 1 BaseBonusListFragment.kt\ncom/aliexpress/w/library/page/bonus/fragment/BaseBonusListFragment\n*L\n85#1:206,2\n*E\n"})
public abstract class BaseBonusListFragment extends BaseFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public g b;
    public q c;
    public d d;

    @NotNull
    public final qd1.a e = new qd1.a();
    public c f;

    public static final class a implements jd1.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // jd1.a
        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2140544199")) {
                iSurgeon.surgeon$dispatch("2140544199", new Object[]{this});
                return;
            }
            BaseBonusListFragment baseBonusListFragment = BaseBonusListFragment.this;
            if (baseBonusListFragment.e.c()) {
                return;
            }
            c cVar = baseBonusListFragment.f;
            if (cVar == null) {
                i.o("mAdapter");
                throw null;
            }
            cVar.D();
            baseBonusListFragment.P2().T0().m(Integer.valueOf(baseBonusListFragment.e.a()));
        }
    }

    public static void I2(BaseBonusListFragment baseBonusListFragment, com.alibaba.arch.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-390018294")) {
            iSurgeon.surgeon$dispatch("-390018294", new Object[]{baseBonusListFragment, iVar});
            return;
        }
        i.f(baseBonusListFragment, "this$0");
        if (iVar.a.a() || i.a(iVar.a, h.d)) {
            c cVar = baseBonusListFragment.f;
            if (cVar == null) {
                i.o("mAdapter");
                throw null;
            }
            cVar.C();
            BonusListDTO bonusListDTO = (BonusListDTO) iVar.b;
            if (bonusListDTO != null) {
                baseBonusListFragment.S2(bonusListDTO, false);
            }
        }
    }

    public static void J2(BaseBonusListFragment baseBonusListFragment, String str, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1916376919")) {
            iSurgeon.surgeon$dispatch("1916376919", new Object[]{baseBonusListFragment, str, view});
        } else {
            i.f(baseBonusListFragment, "this$0");
            Nav.d(baseBonusListFragment.getContext()).z(str);
        }
    }

    public static void K2(BonusType bonusType, BaseBonusListFragment baseBonusListFragment, md1.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-123105670")) {
            iSurgeon.surgeon$dispatch("-123105670", new Object[]{bonusType, baseBonusListFragment, aVar});
            return;
        }
        i.f(bonusType, "$bonusType");
        i.f(baseBonusListFragment, "this$0");
        if (aVar.b() == bonusType) {
            String currentSelectType = aVar.a().getCurrentSelectType();
            if (currentSelectType == null || BonusType.INSTANCE.a(currentSelectType) != bonusType) {
                baseBonusListFragment.P2().V0(false);
            } else {
                baseBonusListFragment.S2(aVar.a(), true);
            }
        }
    }

    public static void L2(BaseBonusListFragment baseBonusListFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1637842305")) {
            iSurgeon.surgeon$dispatch("1637842305", new Object[]{baseBonusListFragment});
            return;
        }
        i.f(baseBonusListFragment, "this$0");
        baseBonusListFragment.e.d();
        baseBonusListFragment.P2().V0(true);
    }

    public static void M2(BaseBonusListFragment baseBonusListFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1843156366")) {
            iSurgeon.surgeon$dispatch("-1843156366", new Object[]{baseBonusListFragment, view});
            return;
        }
        i.f(baseBonusListFragment, "this$0");
        baseBonusListFragment.e.d();
        baseBonusListFragment.P2().V0(true);
    }

    public static void N2(BaseBonusListFragment baseBonusListFragment, com.alibaba.arch.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1421059192")) {
            iSurgeon.surgeon$dispatch("-1421059192", new Object[]{baseBonusListFragment, iVar});
            return;
        }
        i.f(baseBonusListFragment, "this$0");
        if (iVar.a.a()) {
            baseBonusListFragment.U2(true);
            baseBonusListFragment.R2(false);
        } else {
            if (i.a(iVar.a, h.e)) {
                baseBonusListFragment.R2(true);
                baseBonusListFragment.U2(false);
                return;
            }
            baseBonusListFragment.R2(false);
            BonusListDTO bonusListDTO = (BonusListDTO) iVar.b;
            if (bonusListDTO != null) {
                baseBonusListFragment.S2(bonusListDTO, true);
            }
        }
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final void E2(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1392165469")) {
            iSurgeon.surgeon$dispatch("-1392165469", new Object[]{this, view});
            return;
        }
        q qVarA = q.a(view);
        i.e(qVarA, "bind(root)");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-886855188")) {
            iSurgeon2.surgeon$dispatch("-886855188", new Object[]{this, qVarA});
        } else {
            this.c = qVarA;
        }
        O2().f.setOnRefreshListener(new b(this, 3));
        O2().b.getRefresh().setOnClickListener(new d1(this, 3));
        this.f = new c();
        O2().e.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        LoadMoreRecyclerView loadMoreRecyclerView = O2().e;
        c cVar = this.f;
        if (cVar == null) {
            i.o("mAdapter");
            throw null;
        }
        loadMoreRecyclerView.setAdapter(cVar);
        O2().e.setLoadMoreListener(new a());
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final int F2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1848735343")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1848735343", new Object[]{this})).intValue();
        }
        return 2131560048;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final void H2() {
        Uri data;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1094172535")) {
            iSurgeon.surgeon$dispatch("1094172535", new Object[]{this});
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        String strQ2 = Q2();
        this.d = id1.a.b(activity);
        g gVarD = id1.a.d(this, strQ2);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "786062232")) {
            iSurgeon2.surgeon$dispatch("786062232", new Object[]{this, gVarD});
        } else {
            i.f(gVarD, "<set-?>");
            this.b = gVarD;
        }
        Intent intent = activity.getIntent();
        HashMap mapC = j.c((intent == null || (data = intent.getData()) == null) ? null : data.toString());
        if (mapC != null) {
            Set<Map.Entry> setEntrySet = mapC.entrySet();
            i.e(setEntrySet, "map.entries");
            for (Map.Entry entry : setEntrySet) {
                if (entry.getValue() != null) {
                    d dVar = this.d;
                    if (dVar == null) {
                        i.o("mContainerViewModel");
                        throw null;
                    }
                    Map<String, String> mapP0 = dVar.P0();
                    Object key = entry.getKey();
                    i.e(key, "it.key");
                    Object value = entry.getValue();
                    i.e(value, "it.value");
                    mapP0.put(key, value);
                    Map<String, String> mapP1 = P2().P0();
                    Object key2 = entry.getKey();
                    i.e(key2, "it.key");
                    Object value2 = entry.getValue();
                    i.e(value2, "it.value");
                    mapP1.put(key2, value2);
                }
            }
        }
        final BonusType bonusTypeA = BonusType.INSTANCE.a(strQ2);
        d dVar2 = this.d;
        if (dVar2 == null) {
            i.o("mContainerViewModel");
            throw null;
        }
        dVar2.O0().f(this, new f0() { // from class: od1.a
            public final void onChanged(Object obj) {
                BaseBonusListFragment.K2(bonusTypeA, this, (md1.a) obj);
            }
        });
        P2().S0().f(this, new com.alibaba.global.payment.ui.fragments.d(this, 3));
        P2().U0().f(this, new e(this, 6));
    }

    @NotNull
    public final q O2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1953558232")) {
            return (q) iSurgeon.surgeon$dispatch("1953558232", new Object[]{this});
        }
        q qVar = this.c;
        if (qVar != null) {
            return qVar;
        }
        i.o("mBinding");
        throw null;
    }

    @NotNull
    public final g P2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "895777050")) {
            return (g) iSurgeon.surgeon$dispatch("895777050", new Object[]{this});
        }
        g gVar = this.b;
        if (gVar != null) {
            return gVar;
        }
        i.o("mBonusListViewModel");
        throw null;
    }

    @NotNull
    public abstract String Q2();

    public final void R2(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-546886835")) {
            iSurgeon.surgeon$dispatch("-546886835", new Object[]{this, Boolean.valueOf(z)});
        } else {
            O2().f.setRefreshing(z);
        }
    }

    public final void S2(BonusListDTO bonusListDTO, boolean z) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1239559939")) {
            iSurgeon.surgeon$dispatch("-1239559939", new Object[]{this, bonusListDTO, Boolean.valueOf(z)});
            return;
        }
        PageResp pageResp = bonusListDTO.getPageResp();
        String totalCount = pageResp != null ? pageResp.getTotalCount() : null;
        String pageSize = pageResp != null ? pageResp.getPageSize() : null;
        String pageNum = pageResp != null ? pageResp.getPageNum() : null;
        String totalPage = pageResp != null ? pageResp.getTotalPage() : null;
        qd1.a aVar = this.e;
        aVar.b(totalCount, pageSize, pageNum, totalPage);
        List<BonusItemDTO> bonusItems = bonusListDTO.getBonusItems();
        if (z) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "28562252")) {
                iSurgeon2.surgeon$dispatch("28562252", new Object[]{this, bonusListDTO});
            } else {
                O2().i.setText(bonusListDTO.getStatisticsInCurrentTab());
                String exchangeRateTips = bonusListDTO.getExchangeRateTips();
                if (exchangeRateTips != null) {
                    try {
                        obj = Result.constructor-impl(Html.fromHtml(exchangeRateTips));
                    } catch (Throwable th) {
                        obj = Result.constructor-impl(kotlin.g.a(th));
                    }
                    if (Result.isFailure-impl(obj)) {
                        obj = null;
                    }
                    Spanned spanned = (Spanned) obj;
                    CharSequence charSequence = exchangeRateTips;
                    if (spanned != null) {
                        charSequence = spanned;
                    }
                    O2().g.setText(charSequence);
                }
                String exchangeRateTipsUrl = bonusListDTO.getExchangeRateTipsUrl();
                if (exchangeRateTipsUrl != null) {
                    O2().d.setOnClickListener(new com.aliexpress.android.moduleaisku.ui.component.propview.flat.b(this, exchangeRateTipsUrl, 1));
                }
                String topLabel = bonusListDTO.getTopLabel();
                if (topLabel == null) {
                    O2().c.setVisibility(8);
                } else {
                    O2().c.setVisibility(0);
                    O2().h.setText(topLabel);
                }
            }
            if (bonusItems == null || bonusItems.isEmpty()) {
                T2(true, bonusListDTO.getNoRecord());
            } else {
                c cVar = this.f;
                if (cVar == null) {
                    i.o("mAdapter");
                    throw null;
                }
                cVar.A(bonusListDTO.getBottomLabel(), bonusItems);
                T2(false, null);
            }
        } else if (bonusItems != null) {
            c cVar2 = this.f;
            if (cVar2 == null) {
                i.o("mAdapter");
                throw null;
            }
            cVar2.q(bonusItems);
        }
        if (aVar.c()) {
            c cVar3 = this.f;
            if (cVar3 != null) {
                cVar3.B();
            } else {
                i.o("mAdapter");
                throw null;
            }
        }
    }

    public final void T2(boolean z, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-592124043")) {
            iSurgeon.surgeon$dispatch("-592124043", new Object[]{this, Boolean.valueOf(z), str});
            return;
        }
        O2().a.showEmpty(z, str);
        if (z) {
            O2().e.setVisibility(8);
        } else {
            O2().e.setVisibility(0);
        }
    }

    public final void U2(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2077546918")) {
            iSurgeon.surgeon$dispatch("2077546918", new Object[]{this, Boolean.valueOf(z)});
        } else if (z) {
            O2().b.setVisibility(0);
        } else {
            O2().b.setVisibility(8);
        }
    }
}
