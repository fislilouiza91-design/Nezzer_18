package hk;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.sdk.model.UltronParser;
import com.alibaba.global.payment.sdk.util.t;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.model.IDMComponent;
import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nPaymentGopViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentGopViewModel.kt\ncom/alibaba/global/payment/sdk/viewmodel/base/floor/PaymentGopViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,32:1\n1#2:33\n*E\n"})
public final class p extends c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public static final b f13821i = new b();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public static final a f13822j = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final IDMComponent f13823c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f13824d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f13825e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final Boolean f13826f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final String f13827g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final JSONObject f13828h;

    public static final class a implements UltronParser.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.alibaba.global.payment.sdk.floorcontainer.UltronParser.b
        @Nullable
        public final hk.a b(@NotNull IDMComponent iDMComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1535881133")) {
                return (hk.a) iSurgeon.surgeon$dispatch("1535881133", new Object[]{this, iDMComponent});
            }
            kotlin.jvm.internal.i.f(iDMComponent, "component");
            if (t.c(iDMComponent, "native$bridgeGop")) {
                return new p(iDMComponent);
            }
            return null;
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final UltronParser.b a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-421290656") ? (UltronParser.b) iSurgeon.surgeon$dispatch("-421290656", new Object[]{this}) : p.f13822j;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(@NotNull IDMComponent iDMComponent) {
        Object obj;
        super(iDMComponent, "native$bridgeGop");
        kotlin.jvm.internal.i.f(iDMComponent, "component");
        this.f13823c = iDMComponent;
        String string = iDMComponent.getFields().getString("apiName");
        String str = CodeInputView.EMPTY_TEXT;
        this.f13824d = string == null ? CodeInputView.EMPTY_TEXT : string;
        String string2 = iDMComponent.getFields().getString("apiVersion");
        this.f13825e = string2 != null ? string2 : str;
        JSONObject jSONObject = iDMComponent.getFields().getJSONObject("params");
        this.f13826f = jSONObject != null ? Boolean.valueOf(jSONObject.getBooleanValue("requestFromTrade")) : null;
        try {
            JSONObject jSONObject2 = iDMComponent.getFields().getJSONObject("params");
            obj = Result.constructor-impl(jSONObject2 != null ? jSONObject2.toJSONString() : null);
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
        this.f13827g = (String) (Result.isFailure-impl(obj) ? null : obj);
        this.f13828h = this.f13823c.getFields().getJSONObject("params");
    }

    @NotNull
    public final String X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1731658368") ? (String) iSurgeon.surgeon$dispatch("1731658368", new Object[]{this}) : this.f13824d;
    }

    @NotNull
    public final String Y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "997576889") ? (String) iSurgeon.surgeon$dispatch("997576889", new Object[]{this}) : this.f13825e;
    }

    public final JSONObject Z0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-539935722") ? (JSONObject) iSurgeon.surgeon$dispatch("-539935722", new Object[]{this}) : this.f13828h;
    }

    @Nullable
    public final String a1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1214225183") ? (String) iSurgeon.surgeon$dispatch("-1214225183", new Object[]{this}) : this.f13827g;
    }

    @Nullable
    public final Boolean b1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2126460425") ? (Boolean) iSurgeon.surgeon$dispatch("-2126460425", new Object[]{this}) : this.f13826f;
    }
}
