package ae1;

import androidx.lifecycle.e0;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.home.bean.HomeBonusBean;
import com.aliexpress.w.library.page.home.bean.HomeHeaderBean;
import com.taobao.android.ultron.common.model.IDMComponent;
import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SourceDebugExtension({"SMAP\nBonusViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BonusViewModel.kt\ncom/aliexpress/w/library/page/home/component/bonus2/BonusViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,58:1\n1#2:59\n*E\n"})
public final class i extends zd1.a implements com.aliexpress.w.library.page.home.component.action.e, com.aliexpress.w.library.page.home.component.action.b, com.aliexpress.w.library.page.home.component.action.c {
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
            if (InstrumentAPI.support(iSurgeon, "-1702533700")) {
                return (i) iSurgeon.surgeon$dispatch("-1702533700", new Object[]{this, iDMComponent});
            }
            kotlin.jvm.internal.i.f(iDMComponent, "component");
            return new i(iDMComponent);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(@NotNull IDMComponent iDMComponent) {
        super(iDMComponent);
        kotlin.jvm.internal.i.f(iDMComponent, "data");
        this.d = new e0<>();
        this.e = new e0<>();
        this.f = new e0<>();
    }

    @Nullable
    public final HomeBonusBean T0() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "710478496")) {
            return (HomeBonusBean) iSurgeon.surgeon$dispatch("710478496", new Object[]{this});
        }
        JSONObject fields = getData().getFields();
        if (fields == null) {
            return null;
        }
        try {
            obj = Result.constructor-impl((HomeBonusBean) JSON.parseObject(fields.toJSONString(), HomeBonusBean.class));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        return (HomeBonusBean) (Result.isFailure-impl(obj) ? null : obj);
    }

    @Override // com.aliexpress.w.library.page.home.component.action.b
    @NotNull
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
    public final e0<com.alibaba.arch.lifecycle.b<yd1.b>> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "859103001") ? (e0) iSurgeon.surgeon$dispatch("859103001", new Object[]{this}) : this.f;
    }

    @Override // com.aliexpress.w.library.page.home.component.action.c
    @NotNull
    /* JADX INFO: renamed from: V0, reason: merged with bridge method [inline-methods] */
    public final e0<com.alibaba.arch.lifecycle.b<yd1.c>> S() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "70753718") ? (e0) iSurgeon.surgeon$dispatch("70753718", new Object[]{this}) : this.e;
    }

    @Override // com.aliexpress.w.library.page.home.component.action.e
    @NotNull
    /* JADX INFO: renamed from: W0, reason: merged with bridge method [inline-methods] */
    public final e0<com.alibaba.arch.lifecycle.b<HomeHeaderBean>> s() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "465345671") ? (e0) iSurgeon.surgeon$dispatch("465345671", new Object[]{this}) : this.d;
    }
}
