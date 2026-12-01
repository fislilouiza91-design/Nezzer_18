package com.aliexpress.w.library.page.bonus.fragment;

import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.alibaba.arch.h;
import com.alibaba.arch.i;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.util.j;
import com.aliexpress.w.library.page.base.BaseFragment;
import com.aliexpress.w.library.page.bean.BonusBalanceResp;
import com.aliexpress.w.library.page.bonus.bean.BonusListDTO;
import com.aliexpress.w.library.page.bonus.bean.BonusType;
import com.google.android.material.tabs.TabLayout;
import hd1.o;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kd1.d;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.e;
import kotlin.f;
import kotlin.jvm.internal.SourceDebugExtension;
import od1.b;
import od1.c;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/w/library/page/bonus/fragment/BonusContainerFragment;", "Lcom/aliexpress/w/library/page/base/BaseFragment;", "<init>", "()V", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBonusContainerFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BonusContainerFragment.kt\ncom/aliexpress/w/library/page/bonus/fragment/BonusContainerFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,249:1\n1855#2,2:250\n*S KotlinDebug\n*F\n+ 1 BonusContainerFragment.kt\ncom/aliexpress/w/library/page/bonus/fragment/BonusContainerFragment\n*L\n80#1:250,2\n*E\n"})
public final class BonusContainerFragment extends BaseFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public o b;
    public d d;
    public sd1.d e;

    @NotNull
    public final ArrayList c = new ArrayList();

    @NotNull
    public final e f = f.b(new kv1.a<Typeface>() { // from class: com.aliexpress.w.library.page.bonus.fragment.BonusContainerFragment$selectTypeface$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Typeface m3invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1640684904") ? (Typeface) iSurgeon.surgeon$dispatch("-1640684904", new Object[]{this}) : Typeface.create("sans-serif-medium", 0);
        }
    });

    @NotNull
    public final e g = f.b(new kv1.a<Typeface>() { // from class: com.aliexpress.w.library.page.bonus.fragment.BonusContainerFragment$unSelectTypeface$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Typeface m4invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-831756353") ? (Typeface) iSurgeon.surgeon$dispatch("-831756353", new Object[]{this}) : Typeface.create("sans-serif-medium", 1);
        }
    });

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[BonusType.values().length];
            try {
                iArr[BonusType.Available.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BonusType.Pending.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BonusType.Frozen.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public static void I2(BonusContainerFragment bonusContainerFragment, i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-955042697")) {
            iSurgeon.surgeon$dispatch("-955042697", new Object[]{bonusContainerFragment, iVar});
            return;
        }
        kotlin.jvm.internal.i.f(bonusContainerFragment, "this$0");
        if (iVar.a.a()) {
            bonusContainerFragment.N2(true);
            bonusContainerFragment.O2(false);
            return;
        }
        if (kotlin.jvm.internal.i.a(iVar.a, h.e)) {
            bonusContainerFragment.N2(false);
            bonusContainerFragment.O2(true);
            return;
        }
        bonusContainerFragment.O2(false);
        Object obj = iVar.b;
        if (obj != null) {
            BonusListDTO bonusListDTO = (BonusListDTO) obj;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-319862562")) {
                iSurgeon2.surgeon$dispatch("-319862562", new Object[]{bonusContainerFragment, bonusListDTO});
                return;
            }
            o oVar = bonusContainerFragment.b;
            if (oVar == null) {
                kotlin.jvm.internal.i.o("mBinding");
                throw null;
            }
            oVar.b.setTitle(bonusListDTO.getHeadTitle());
            BonusBalanceResp bonusBalanceResp = bonusListDTO.getBonusBalanceResp();
            if (bonusBalanceResp != null) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-121398403")) {
                    iSurgeon3.surgeon$dispatch("-121398403", new Object[]{bonusContainerFragment, bonusListDTO});
                } else {
                    o oVar2 = bonusContainerFragment.b;
                    if (oVar2 == null) {
                        kotlin.jvm.internal.i.o("mBinding");
                        throw null;
                    }
                    oVar2.f.addOnPageChangeListener(new b(bonusContainerFragment, bonusListDTO));
                }
                o oVar3 = bonusContainerFragment.b;
                if (oVar3 == null) {
                    kotlin.jvm.internal.i.o("mBinding");
                    throw null;
                }
                oVar3.e.setupWithViewPager(oVar3.f, false);
                o oVar4 = bonusContainerFragment.b;
                if (oVar4 == null) {
                    kotlin.jvm.internal.i.o("mBinding");
                    throw null;
                }
                d dVar = bonusContainerFragment.d;
                if (dVar == null) {
                    kotlin.jvm.internal.i.o("mAdapter");
                    throw null;
                }
                oVar4.f.setAdapter(dVar);
                String availableAmountTitle = bonusBalanceResp.getAvailableAmountTitle();
                ArrayList arrayList = bonusContainerFragment.c;
                if (availableAmountTitle != null && bonusBalanceResp.getAvailableAmountString() != null) {
                    arrayList.add(BonusType.Available);
                    o oVar5 = bonusContainerFragment.b;
                    if (oVar5 == null) {
                        kotlin.jvm.internal.i.o("mBinding");
                        throw null;
                    }
                    TabLayout.h hVarNewTab = oVar5.e.newTab();
                    kotlin.jvm.internal.i.e(hVarNewTab, "this");
                    String availableAmountTitle2 = bonusBalanceResp.getAvailableAmountTitle();
                    kotlin.jvm.internal.i.c(availableAmountTitle2);
                    bonusContainerFragment.L2(hVarNewTab, availableAmountTitle2);
                    o oVar6 = bonusContainerFragment.b;
                    if (oVar6 == null) {
                        kotlin.jvm.internal.i.o("mBinding");
                        throw null;
                    }
                    oVar6.e.addTab(hVarNewTab);
                }
                if (bonusBalanceResp.getPendingAmountTitle() != null && bonusBalanceResp.getPendingAmountString() != null) {
                    arrayList.add(BonusType.Pending);
                    o oVar7 = bonusContainerFragment.b;
                    if (oVar7 == null) {
                        kotlin.jvm.internal.i.o("mBinding");
                        throw null;
                    }
                    TabLayout.h hVarNewTab2 = oVar7.e.newTab();
                    kotlin.jvm.internal.i.e(hVarNewTab2, "this");
                    String pendingAmountTitle = bonusBalanceResp.getPendingAmountTitle();
                    kotlin.jvm.internal.i.c(pendingAmountTitle);
                    bonusContainerFragment.L2(hVarNewTab2, pendingAmountTitle);
                    o oVar8 = bonusContainerFragment.b;
                    if (oVar8 == null) {
                        kotlin.jvm.internal.i.o("mBinding");
                        throw null;
                    }
                    oVar8.e.addTab(hVarNewTab2);
                }
                if (bonusBalanceResp.getFrozenAmountTitle() != null && bonusBalanceResp.getFrozenAmountString() != null) {
                    arrayList.add(BonusType.Frozen);
                    o oVar9 = bonusContainerFragment.b;
                    if (oVar9 == null) {
                        kotlin.jvm.internal.i.o("mBinding");
                        throw null;
                    }
                    TabLayout.h hVarNewTab3 = oVar9.e.newTab();
                    kotlin.jvm.internal.i.e(hVarNewTab3, "this");
                    String frozenAmountTitle = bonusBalanceResp.getFrozenAmountTitle();
                    kotlin.jvm.internal.i.c(frozenAmountTitle);
                    bonusContainerFragment.L2(hVarNewTab3, frozenAmountTitle);
                    o oVar10 = bonusContainerFragment.b;
                    if (oVar10 == null) {
                        kotlin.jvm.internal.i.o("mBinding");
                        throw null;
                    }
                    oVar10.e.addTab(hVarNewTab3);
                }
                d dVar2 = bonusContainerFragment.d;
                if (dVar2 == null) {
                    kotlin.jvm.internal.i.o("mAdapter");
                    throw null;
                }
                dVar2.setData(arrayList);
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "-972530448")) {
                    iSurgeon4.surgeon$dispatch("-972530448", new Object[]{bonusContainerFragment});
                } else {
                    o oVar11 = bonusContainerFragment.b;
                    if (oVar11 == null) {
                        kotlin.jvm.internal.i.o("mBinding");
                        throw null;
                    }
                    oVar11.e.addOnTabSelectedListener((TabLayout.d) new c(bonusContainerFragment));
                }
                BonusType.Companion companion = BonusType.INSTANCE;
                String currentSelectType = bonusListDTO.getCurrentSelectType();
                if (currentSelectType == null) {
                    currentSelectType = "";
                }
                BonusType bonusTypeA = companion.a(currentSelectType);
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    o oVar12 = bonusContainerFragment.b;
                    if (oVar12 == null) {
                        kotlin.jvm.internal.i.o("mBinding");
                        throw null;
                    }
                    TabLayout.h tabAt = oVar12.e.getTabAt(i);
                    if (arrayList.get(i) == bonusTypeA) {
                        o oVar13 = bonusContainerFragment.b;
                        if (oVar13 == null) {
                            kotlin.jvm.internal.i.o("mBinding");
                            throw null;
                        }
                        if (oVar13.f.getCurrentItem() == i) {
                            sd1.d dVar3 = bonusContainerFragment.e;
                            if (dVar3 == null) {
                                kotlin.jvm.internal.i.o("mViewModel");
                                throw null;
                            }
                            dVar3.O0().j(new md1.a((BonusType) arrayList.get(i), bonusListDTO));
                            bonusContainerFragment.M2(tabAt != null ? tabAt.f : null, true);
                        } else {
                            o oVar14 = bonusContainerFragment.b;
                            if (oVar14 == null) {
                                kotlin.jvm.internal.i.o("mBinding");
                                throw null;
                            }
                            oVar14.f.setCurrentItem(i);
                            if (tabAt != null) {
                                tabAt.a();
                            }
                        }
                    } else {
                        bonusContainerFragment.M2(tabAt != null ? tabAt.f : null, false);
                    }
                }
            }
        }
    }

    public static void J2(BonusContainerFragment bonusContainerFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-597341329")) {
            iSurgeon.surgeon$dispatch("-597341329", new Object[]{bonusContainerFragment, view});
            return;
        }
        kotlin.jvm.internal.i.f(bonusContainerFragment, "this$0");
        sd1.d dVar = bonusContainerFragment.e;
        if (dVar != null) {
            dVar.e();
        } else {
            kotlin.jvm.internal.i.o("mViewModel");
            throw null;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Fragment K2(BonusContainerFragment bonusContainerFragment, BonusType bonusType) throws NoWhenBranchMatchedException {
        bonusContainerFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1432352913")) {
            return (Fragment) iSurgeon.surgeon$dispatch("1432352913", new Object[]{bonusContainerFragment, bonusType});
        }
        int i = a.a[bonusType.ordinal()];
        if (i == 1) {
            return new BonusAvailableFragment();
        }
        if (i == 2) {
            return new BonusPendingFragment();
        }
        if (i == 3) {
            return new BonusFrozenFragment();
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final void E2(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1478825685")) {
            iSurgeon.surgeon$dispatch("-1478825685", new Object[]{this, view});
            return;
        }
        o oVarA = o.a(view);
        kotlin.jvm.internal.i.e(oVarA, "bind(root)");
        this.b = oVarA;
        oVarA.b().setPadding(0, oi.d.b(getActivity()), 0, 0);
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final int F2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "389825817")) {
            return ((Integer) iSurgeon.surgeon$dispatch("389825817", new Object[]{this})).intValue();
        }
        return 2131560046;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final void H2() {
        Uri data;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1612254993")) {
            iSurgeon.surgeon$dispatch("-1612254993", new Object[]{this});
            return;
        }
        if (getFragmentManager() == null || getActivity() == null) {
            return;
        }
        FragmentManager childFragmentManager = getChildFragmentManager();
        kotlin.jvm.internal.i.e(childFragmentManager, "this.childFragmentManager");
        this.d = new d(childFragmentManager, new BonusContainerFragment$initData$1(this));
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("type") : null;
        if (string == null) {
            string = "all";
        }
        FragmentActivity activity = getActivity();
        kotlin.jvm.internal.i.c(activity);
        this.e = id1.a.b(activity);
        FragmentActivity activity2 = getActivity();
        kotlin.jvm.internal.i.c(activity2);
        Intent intent = activity2.getIntent();
        HashMap mapC = j.c((intent == null || (data = intent.getData()) == null) ? null : data.toString());
        if (mapC != null) {
            Set<Map.Entry> setEntrySet = mapC.entrySet();
            kotlin.jvm.internal.i.e(setEntrySet, "map.entries");
            for (Map.Entry entry : setEntrySet) {
                if (entry.getValue() != null) {
                    sd1.d dVar = this.e;
                    if (dVar == null) {
                        kotlin.jvm.internal.i.o("mViewModel");
                        throw null;
                    }
                    Map<String, String> mapP0 = dVar.P0();
                    Object key = entry.getKey();
                    kotlin.jvm.internal.i.e(key, "it.key");
                    Object value = entry.getValue();
                    kotlin.jvm.internal.i.e(value, "it.value");
                    mapP0.put(key, value);
                }
            }
        }
        sd1.d dVar2 = this.e;
        if (dVar2 == null) {
            kotlin.jvm.internal.i.o("mViewModel");
            throw null;
        }
        dVar2.T0().m(string);
        o oVar = this.b;
        if (oVar == null) {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
        oVar.d.getRefresh().setOnClickListener(new com.alibaba.aliexpress.android.search.widget.b(this, 5));
        sd1.d dVar3 = this.e;
        if (dVar3 == null) {
            kotlin.jvm.internal.i.o("mViewModel");
            throw null;
        }
        dVar3.S0().f(this, new com.aliexpress.android.aesearch.category.module.content.b(this, 4));
    }

    public final void L2(TabLayout.h hVar, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-632249361")) {
            iSurgeon.surgeon$dispatch("-632249361", new Object[]{this, hVar, str});
            return;
        }
        TextView textView = new TextView(getContext());
        textView.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        textView.setText(str);
        textView.setTextSize(2, 14.0f);
        hVar.f = textView;
        hVar.d();
    }

    public final void M2(View view, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1272959592")) {
            iSurgeon.surgeon$dispatch("-1272959592", new Object[]{this, view, Boolean.valueOf(z)});
            return;
        }
        if (view != null && (view instanceof TextView)) {
            if (z) {
                TextView textView = (TextView) view;
                ISurgeon iSurgeon2 = $surgeonFlag;
                textView.setTypeface(InstrumentAPI.support(iSurgeon2, "967198261") ? (Typeface) iSurgeon2.surgeon$dispatch("967198261", new Object[]{this}) : (Typeface) this.g.getValue());
                textView.setTextColor(androidx.core.content.res.a.b(getResources(), 2131100712, (Resources.Theme) null));
                return;
            }
            TextView textView2 = (TextView) view;
            ISurgeon iSurgeon3 = $surgeonFlag;
            textView2.setTypeface(InstrumentAPI.support(iSurgeon3, "-1848801266") ? (Typeface) iSurgeon3.surgeon$dispatch("-1848801266", new Object[]{this}) : (Typeface) this.f.getValue());
            textView2.setTextColor(androidx.core.content.res.a.b(getResources(), 2131100713, (Resources.Theme) null));
        }
    }

    public final void N2(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-344093410")) {
            iSurgeon.surgeon$dispatch("-344093410", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        if (z) {
            o oVar = this.b;
            if (oVar != null) {
                oVar.d.setVisibility(0);
                return;
            } else {
                kotlin.jvm.internal.i.o("mBinding");
                throw null;
            }
        }
        o oVar2 = this.b;
        if (oVar2 != null) {
            oVar2.d.setVisibility(8);
        } else {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
    }

    public final void O2(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2071136110")) {
            iSurgeon.surgeon$dispatch("-2071136110", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        if (z) {
            o oVar = this.b;
            if (oVar != null) {
                oVar.c.setVisibility(0);
                return;
            } else {
                kotlin.jvm.internal.i.o("mBinding");
                throw null;
            }
        }
        o oVar2 = this.b;
        if (oVar2 != null) {
            oVar2.c.setVisibility(8);
        } else {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
    }
}
