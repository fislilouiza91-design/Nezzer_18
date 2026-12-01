package be1;

import androidx.lifecycle.e0;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.home.bean.HomeHeaderBean;
import com.aliexpress.w.library.page.home.bean.PADDueAmountBean;
import com.taobao.android.ultron.common.model.IDMComponent;
import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SourceDebugExtension({"SMAP\nPADDueAmountViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PADDueAmountViewModel.kt\ncom/aliexpress/w/library/page/home/component/pad2/PADDueAmountViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,37:1\n1#2:38\n*E\n"})
public final class k extends zd1.a implements com.aliexpress.w.library.page.home.component.action.e, com.aliexpress.w.library.page.home.component.action.b, com.aliexpress.w.library.page.home.component.action.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final e0<com.alibaba.arch.lifecycle.b<HomeHeaderBean>> d;

    @NotNull
    public final e0<com.alibaba.arch.lifecycle.b<yd1.c>> e;

    @NotNull
    public final e0<com.alibaba.arch.lifecycle.b<yd1.b>> f;

    public static final class a extends zd1.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // zd1.b
        public final zd1.a c(IDMComponent iDMComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-643540082")) {
                return (k) iSurgeon.surgeon$dispatch("-643540082", new Object[]{this, iDMComponent});
            }
            kotlin.jvm.internal.i.f(iDMComponent, "component");
            return new k(iDMComponent);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(@NotNull IDMComponent iDMComponent) {
        super(iDMComponent);
        kotlin.jvm.internal.i.f(iDMComponent, "data");
        this.d = new e0<>();
        this.e = new e0<>();
        this.f = new e0<>();
    }

    @Override // com.aliexpress.w.library.page.home.component.action.c
    @NotNull
    /* JADX INFO: renamed from: T0, reason: merged with bridge method [inline-methods] */
    public final e0<com.alibaba.arch.lifecycle.b<yd1.c>> S() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1275480954") ? (e0) iSurgeon.surgeon$dispatch("-1275480954", new Object[]{this}) : this.e;
    }

    @Nullable
    public final PADDueAmountBean U0() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1849517825")) {
            return (PADDueAmountBean) iSurgeon.surgeon$dispatch("1849517825", new Object[]{this});
        }
        JSONObject fields = getData().getFields();
        if (fields == null) {
            return null;
        }
        try {
            obj = Result.constructor-impl((PADDueAmountBean) JSON.parseObject(fields.toJSONString(), PADDueAmountBean.class));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        return (PADDueAmountBean) (Result.isFailure-impl(obj) ? null : obj);
    }

    @Override // com.aliexpress.w.library.page.home.component.action.b
    public final e0 d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1937160777") ? (e0) iSurgeon.surgeon$dispatch("1937160777", new Object[]{this}) : this.f;
    }

    @Override // com.aliexpress.w.library.page.home.component.action.e
    public final e0 s() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1792375977") ? (e0) iSurgeon.surgeon$dispatch("-1792375977", new Object[]{this}) : this.d;
    }
}
