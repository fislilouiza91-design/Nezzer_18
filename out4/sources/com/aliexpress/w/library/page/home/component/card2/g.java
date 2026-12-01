package com.aliexpress.w.library.page.home.component.card2;

import androidx.lifecycle.e0;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.home.bean.CreditCardFields;
import com.aliexpress.w.library.page.home.bean.CreditCardInfo;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.s;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g extends zd1.a implements com.aliexpress.w.library.page.home.component.action.b, com.aliexpress.w.library.page.home.component.action.d, com.aliexpress.w.library.page.home.component.action.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final IDMComponent d;

    @NotNull
    public final CreditCardInfo e;

    @NotNull
    public final e0<com.alibaba.arch.lifecycle.b<yd1.e>> f;

    @NotNull
    public final e0<com.alibaba.arch.lifecycle.b<yd1.c>> g;

    @NotNull
    public final e0<com.alibaba.arch.lifecycle.b<yd1.b>> h;

    @SourceDebugExtension({"SMAP\nCardViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardViewModel.kt\ncom/aliexpress/w/library/page/home/component/card2/CardViewModel$Parser\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,53:1\n1549#2:54\n1620#2,3:55\n*S KotlinDebug\n*F\n+ 1 CardViewModel.kt\ncom/aliexpress/w/library/page/home/component/card2/CardViewModel$Parser\n*L\n38#1:54\n38#1:55,3\n*E\n"})
    public static final class a extends lt.e.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final List<lt.d> a(@NotNull IDMComponent iDMComponent) {
            CreditCardFields creditCardFields;
            List<CreditCardInfo> creditCardInfos;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-338955587")) {
                return (List) iSurgeon.surgeon$dispatch("-338955587", new Object[]{this, iDMComponent});
            }
            if (!kotlin.jvm.internal.i.a(iDMComponent.getTag(), "creditCardManagement") || (creditCardFields = (CreditCardFields) JSON.parseObject(iDMComponent.getFields().toJSONString(), CreditCardFields.class)) == null || (creditCardInfos = creditCardFields.getCreditCardInfos()) == null) {
                return null;
            }
            List<CreditCardInfo> list = creditCardInfos;
            ArrayList arrayList = new ArrayList(s.m(list));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new g(iDMComponent, (CreditCardInfo) it.next()));
            }
            return arrayList;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(@NotNull IDMComponent iDMComponent, @NotNull CreditCardInfo creditCardInfo) {
        super(iDMComponent);
        kotlin.jvm.internal.i.f(creditCardInfo, "creditCardInfo");
        this.d = iDMComponent;
        this.e = creditCardInfo;
        this.f = new e0<>();
        this.g = new e0<>();
        this.h = new e0<>();
    }

    @Override // com.aliexpress.w.library.page.home.component.action.b
    @NotNull
    /* JADX INFO: renamed from: T0, reason: merged with bridge method [inline-methods] */
    public final e0<com.alibaba.arch.lifecycle.b<yd1.b>> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1466460513") ? (e0) iSurgeon.surgeon$dispatch("1466460513", new Object[]{this}) : this.h;
    }

    @NotNull
    public final CreditCardInfo U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1113930701") ? (CreditCardInfo) iSurgeon.surgeon$dispatch("-1113930701", new Object[]{this}) : this.e;
    }

    @Override // com.aliexpress.w.library.page.home.component.action.c
    @NotNull
    /* JADX INFO: renamed from: V0, reason: merged with bridge method [inline-methods] */
    public final e0<com.alibaba.arch.lifecycle.b<yd1.c>> S() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-838824338") ? (e0) iSurgeon.surgeon$dispatch("-838824338", new Object[]{this}) : this.g;
    }

    @Override // com.aliexpress.w.library.page.home.component.action.d
    @NotNull
    /* JADX INFO: renamed from: W0, reason: merged with bridge method [inline-methods] */
    public final e0<com.alibaba.arch.lifecycle.b<yd1.e>> R() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1483822698") ? (e0) iSurgeon.surgeon$dispatch("1483822698", new Object[]{this}) : this.f;
    }
}
