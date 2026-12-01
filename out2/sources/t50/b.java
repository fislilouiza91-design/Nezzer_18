package t50;

import androidx.lifecycle.LiveData;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.arch.h;
import com.alibaba.arch.i;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.io.net.akita.exception.AkException;
import com.aliexpress.service.task.task.BusinessResult;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final s50.a a;

    public static final class a extends LiveData<i<? extends JSONObject>> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final AtomicBoolean l = new AtomicBoolean(false);
        public final /* synthetic */ String n;

        public a(String str) {
            this.n = str;
            new AtomicBoolean(false);
        }

        public static void n(a aVar, BusinessResult businessResult) {
            i iVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-966775429")) {
                iSurgeon.surgeon$dispatch("-966775429", new Object[]{aVar, businessResult});
                return;
            }
            kotlin.jvm.internal.i.f(aVar, "this$0");
            Integer numValueOf = businessResult != null ? Integer.valueOf(businessResult.mResultCode) : null;
            if (numValueOf != null && numValueOf.intValue() == 0) {
                Object data = businessResult.getData();
                iVar = new i(h.d, data instanceof JSONObject ? (JSONObject) data : null);
            } else if (numValueOf != null && numValueOf.intValue() == 1) {
                Object data2 = businessResult.getData();
                GdmBaseException gdmBaseException = data2 instanceof AkException ? (AkException) data2 : null;
                String resultMsg = businessResult.getResultMsg();
                if (resultMsg == null) {
                    resultMsg = gdmBaseException != null ? gdmBaseException.getLocalizedMessage() : null;
                }
                h hVar = h.d;
                iVar = new i(h.a.a(resultMsg, gdmBaseException), (Object) null);
            } else {
                h hVar2 = h.d;
                iVar = new i(h.a.a("response null", (Throwable) null), (Object) null);
            }
            aVar.m(iVar);
        }

        public final void h() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-274365201")) {
                iSurgeon.surgeon$dispatch("-274365201", new Object[]{this});
            } else if (this.l.compareAndSet(false, true)) {
                b.this.a.c(this.n, new t50.a(this));
            }
        }
    }

    /* JADX INFO: renamed from: t50.b$b, reason: collision with other inner class name */
    public static final class C0204b extends LiveData<i<? extends JSONObject>> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final AtomicBoolean l = new AtomicBoolean(false);
        public final /* synthetic */ String n;

        public C0204b(String str) {
            this.n = str;
        }

        public static void n(C0204b c0204b, BusinessResult businessResult) {
            i iVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1247175371")) {
                iSurgeon.surgeon$dispatch("1247175371", new Object[]{c0204b, businessResult});
                return;
            }
            kotlin.jvm.internal.i.f(c0204b, "this$0");
            Integer numValueOf = businessResult != null ? Integer.valueOf(businessResult.mResultCode) : null;
            if (numValueOf != null && numValueOf.intValue() == 0) {
                iVar = new i(h.d, JSON.parseObject(JSON.toJSONString(businessResult.getData())));
            } else if (numValueOf != null && numValueOf.intValue() == 1) {
                Object data = businessResult.getData();
                GdmBaseException gdmBaseException = data instanceof AkException ? (AkException) data : null;
                String resultMsg = businessResult.getResultMsg();
                if (resultMsg == null) {
                    resultMsg = gdmBaseException != null ? gdmBaseException.getLocalizedMessage() : null;
                }
                h hVar = h.d;
                iVar = new i(h.a.a(resultMsg, gdmBaseException), (Object) null);
            } else {
                h hVar2 = h.d;
                iVar = new i(h.a.a("response null", (Throwable) null), (Object) null);
            }
            c0204b.m(iVar);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v1, types: [t50.c] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public final void h() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1762257703")) {
                iSurgeon.surgeon$dispatch("-1762257703", new Object[]{this});
            } else if (this.l.compareAndSet(false, true)) {
                b.this.a.d(this.n, new b61.b() { // from class: t50.c
                    public final void onBusinessResult(BusinessResult businessResult) {
                        b.C0204b.n(this.a, businessResult);
                    }
                });
            }
        }
    }

    public b(@NotNull s50.a aVar) {
        this.a = aVar;
    }

    @NotNull
    public final LiveData<i<JSONObject>> a(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1972510701")) {
            return (LiveData) iSurgeon.surgeon$dispatch("1972510701", new Object[]{this, str});
        }
        kotlin.jvm.internal.i.f(str, "couponList");
        return new a(str);
    }

    @NotNull
    public final LiveData<i<JSONObject>> b(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "521453685") ? (LiveData) iSurgeon.surgeon$dispatch("521453685", new Object[]{this, str}) : new C0204b(str);
    }
}
