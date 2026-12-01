package be1;

import androidx.lifecycle.e0;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.home.bean.AutoPaymentCardBean;
import com.aliexpress.w.library.page.home.bean.HomeHeaderBean;
import com.taobao.android.ultron.common.model.IDMComponent;
import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SourceDebugExtension({"SMAP\nPADAutoPaymentCardViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PADAutoPaymentCardViewModel.kt\ncom/aliexpress/w/library/page/home/component/pad2/PADAutoPaymentCardViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,38:1\n1#2:39\n*E\n"})
public final class b extends zd1.a implements com.aliexpress.w.library.page.home.component.action.e, com.aliexpress.w.library.page.home.component.action.b, com.aliexpress.w.library.page.home.component.action.c {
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
            if (InstrumentAPI.support(iSurgeon, "-1222746194")) {
                return (b) iSurgeon.surgeon$dispatch("-1222746194", new Object[]{this, iDMComponent});
            }
            kotlin.jvm.internal.i.f(iDMComponent, "component");
            return new b(iDMComponent);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull IDMComponent iDMComponent) {
        super(iDMComponent);
        kotlin.jvm.internal.i.f(iDMComponent, "data");
        this.d = new e0<>();
        this.e = new e0<>();
        this.f = new e0<>();
    }

    @Override // com.aliexpress.w.library.page.home.component.action.c
    public final e0 S() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-539014687") ? (e0) iSurgeon.surgeon$dispatch("-539014687", new Object[]{this}) : this.e;
    }

    @Nullable
    public final AutoPaymentCardBean T0() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-828988676")) {
            return (AutoPaymentCardBean) iSurgeon.surgeon$dispatch("-828988676", new Object[]{this});
        }
        JSONObject fields = getData().getFields();
        if (fields == null) {
            return null;
        }
        try {
            obj = Result.constructor-impl((AutoPaymentCardBean) JSON.parseObject(fields.toJSONString(), AutoPaymentCardBean.class));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        return (AutoPaymentCardBean) (Result.isFailure-impl(obj) ? null : obj);
    }

    @Override // com.aliexpress.w.library.page.home.component.action.b
    public final e0 d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1835113166") ? (e0) iSurgeon.surgeon$dispatch("1835113166", new Object[]{this}) : this.f;
    }

    @Override // com.aliexpress.w.library.page.home.component.action.e
    public final e0 s() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1356637106") ? (e0) iSurgeon.surgeon$dispatch("1356637106", new Object[]{this}) : this.d;
    }
}
