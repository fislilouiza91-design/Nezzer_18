package com.aliexpress.w.library.page.bonus.fragment;

import androidx.fragment.app.Fragment;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.bonus.bean.BonusType;
import kotlin.Metadata;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
public final /* synthetic */ class BonusContainerFragment$initData$1 extends FunctionReferenceImpl implements l<BonusType, Fragment> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public BonusContainerFragment$initData$1(Object obj) {
        super(1, obj, BonusContainerFragment.class, "createFragment", "createFragment(Lcom/aliexpress/w/library/page/bonus/bean/BonusType;)Landroidx/fragment/app/Fragment;", 0);
    }

    @NotNull
    public final Fragment invoke(@NotNull BonusType bonusType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1636716306")) {
            return (Fragment) iSurgeon.surgeon$dispatch("1636716306", new Object[]{this, bonusType});
        }
        i.f(bonusType, "p0");
        return BonusContainerFragment.K2((BonusContainerFragment) ((CallableReference) this).receiver, bonusType);
    }
}
