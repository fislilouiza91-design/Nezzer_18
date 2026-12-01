package fi0;

import com.alibaba.arch.lifecycle.e;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.model.IDMComponent;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import lt.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@SourceDebugExtension({"SMAP\nANCCheckoutVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ANCCheckoutVM.kt\ncom/aliexpress/module/addon/anc/biz/components/checkout/ANCCheckoutVM\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,72:1\n1#2:73\n*E\n"})
public final class b extends ti0.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final IDMComponent f52849e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public String f52850f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public String f52851g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f52852h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final e<Boolean> f52853i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public final String f52854j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public final String f52855k;

    public static final class a extends ti0.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // ti0.b
        public final d e(IDMComponent component) {
            Object objM197constructorimpl;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-382349120")) {
                return (ti0.a) iSurgeon.surgeon$dispatch("-382349120", new Object[]{this, component});
            }
            i.f(component, "component");
            try {
                b bVar = new b(component);
                JSONObject fields = component.getFields();
                if (fields != null) {
                    bVar.h1(fields.getString("dialogVO"));
                    bVar.j1(fields.getString("shippingFee"));
                    JSONObject jSONObject = fields.getJSONObject("checkout");
                    bVar.g1(jSONObject != null ? jSONObject.getString("text") : null);
                    bVar.i1(fields.getIntValue("selectItemNum"));
                    JSONObject jSONObject2 = fields.getJSONObject("checkout");
                    bVar.f1(jSONObject2 != null ? jSONObject2.getString("bgColor") : null);
                    xl0.a aVar = xl0.a.f73221a;
                    aVar.c(aVar.b(aVar.a(), fields.getJSONObject("priceLocalConfig")));
                }
                objM197constructorimpl = Result.m197constructorimpl(bVar);
            } catch (Throwable th2) {
                objM197constructorimpl = Result.m197constructorimpl(g.a(th2));
            }
            return (ti0.a) (Result.m203isFailureimpl(objM197constructorimpl) ? null : objM197constructorimpl);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull IDMComponent component) {
        Object objM197constructorimpl;
        Object objM197constructorimpl2;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        super(component);
        i.f(component, "component");
        this.f52849e = component;
        this.f52853i = new e<>();
        try {
            JSONObject fields = component.getFields();
            objM197constructorimpl = Result.m197constructorimpl((fields == null || (jSONObject2 = fields.getJSONObject("goToCart")) == null) ? null : jSONObject2.getString("text"));
        } catch (Throwable th2) {
            objM197constructorimpl = Result.m197constructorimpl(g.a(th2));
        }
        this.f52854j = (String) (Result.m203isFailureimpl(objM197constructorimpl) ? null : objM197constructorimpl);
        try {
            JSONObject fields2 = this.f52849e.getFields();
            objM197constructorimpl2 = Result.m197constructorimpl((fields2 == null || (jSONObject = fields2.getJSONObject("goToCart")) == null) ? null : jSONObject.getString("bgColor"));
        } catch (Throwable th3) {
            objM197constructorimpl2 = Result.m197constructorimpl(g.a(th3));
        }
        this.f52855k = (String) (Result.m203isFailureimpl(objM197constructorimpl2) ? null : objM197constructorimpl2);
    }

    @Override // ti0.a
    public final void T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "604921159")) {
            iSurgeon.surgeon$dispatch("604921159", new Object[]{this});
        } else {
            super.T0();
        }
    }

    @Override // ti0.a
    public final void U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1005191309")) {
            iSurgeon.surgeon$dispatch("1005191309", new Object[]{this});
            return;
        }
        super.U0();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1739003978")) {
            iSurgeon2.surgeon$dispatch("1739003978", new Object[]{this});
        } else {
            this.f52853i.m(Boolean.valueOf(this.f52852h > 0));
        }
    }

    public final void Y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "151942191")) {
            iSurgeon.surgeon$dispatch("151942191", new Object[]{this});
            return;
        }
        ol0.c.d(P0().b(), "Checkout_Click", i0.k(new Pair("type", "checkout")), null, null, 24);
        IDMComponent data = getData();
        dispatch(new c("checkout", data != null ? data.getFields() : null));
    }

    @Nullable
    public final String Z0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1817831790") ? (String) iSurgeon.surgeon$dispatch("-1817831790", new Object[]{this}) : this.f52850f;
    }

    @Nullable
    public final String a1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "495676692") ? (String) iSurgeon.surgeon$dispatch("495676692", new Object[]{this}) : this.f52851g;
    }

    @NotNull
    public final IDMComponent b1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "987658386") ? (IDMComponent) iSurgeon.surgeon$dispatch("987658386", new Object[]{this}) : this.f52849e;
    }

    @Nullable
    public final String c1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1659095243") ? (String) iSurgeon.surgeon$dispatch("-1659095243", new Object[]{this}) : this.f52855k;
    }

    @Nullable
    public final String d1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-330486767") ? (String) iSurgeon.surgeon$dispatch("-330486767", new Object[]{this}) : this.f52854j;
    }

    @NotNull
    public final e<Boolean> e1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-356380955") ? (e) iSurgeon.surgeon$dispatch("-356380955", new Object[]{this}) : this.f52853i;
    }

    public final void f1(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1908092964")) {
            iSurgeon.surgeon$dispatch("1908092964", new Object[]{this, str});
        } else {
            this.f52850f = str;
        }
    }

    public final void g1(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1416010678")) {
            iSurgeon.surgeon$dispatch("-1416010678", new Object[]{this, str});
        } else {
            this.f52851g = str;
        }
    }

    public final void h1(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2104687920")) {
            iSurgeon.surgeon$dispatch("-2104687920", new Object[]{this, str});
        }
    }

    public final void i1(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-761404029")) {
            iSurgeon.surgeon$dispatch("-761404029", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f52852h = i12;
        }
    }

    public final void j1(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-453641655")) {
            iSurgeon.surgeon$dispatch("-453641655", new Object[]{this, str});
        }
    }
}
