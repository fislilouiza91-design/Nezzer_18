package u9;

import android.util.Log;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import eb.d;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import w9.b;
import y9.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nAENSearchRequestList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AENSearchRequestList.kt\ncom/alibaba/aliexpress/android/search/core/net/AENSearchRequestList\n+ 2 SearchFlowLog.kt\ncom/alibaba/aliexpress/android/search/util/log/SearchFlowLog\n*L\n1#1,184:1\n23#2,5:185\n23#2,5:190\n23#2,5:195\n24#2,4:200\n24#2,4:204\n*S KotlinDebug\n*F\n+ 1 AENSearchRequestList.kt\ncom/alibaba/aliexpress/android/search/core/net/AENSearchRequestList\n*L\n82#1:185,5\n105#1:190,5\n126#1:195,5\n152#1:200,4\n154#1:204,4\n*E\n"})
public abstract class a<T extends y9.b<?>, H extends w9.b> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public ia.a f16459a;

    /* JADX INFO: renamed from: u9.a$a, reason: collision with other inner class name */
    public static final class C0208a implements u9.b<H> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d f16460a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ u9.b<H> f16461b;

        public C0208a(d dVar, u9.b bVar) {
            this.f16460a = dVar;
            this.f16461b = bVar;
        }

        @Override // u9.b
        public final void b(@Nullable JSONObject jSONObject, boolean z10, @Nullable String str, boolean z11) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1398393194")) {
                iSurgeon.surgeon$dispatch("-1398393194", new Object[]{this, jSONObject, Boolean.valueOf(z10), str, Boolean.valueOf(z11)});
            } else {
                a.a(this.f16460a, jSONObject, z10, str, this.f16461b);
            }
        }

        @Override // u9.b
        public final void c(@Nullable H h10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1122562551")) {
                iSurgeon.surgeon$dispatch("1122562551", new Object[]{this, h10});
            } else {
                u9.b.a.c(this, h10);
            }
        }

        @Override // u9.b
        public final void onFinish() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1295451357")) {
                iSurgeon.surgeon$dispatch("-1295451357", new Object[]{this});
            } else {
                u9.b.a.b(this);
            }
        }
    }

    public static final class b implements u9.b<H> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ a<T, H> f16462a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ u9.b<H> f16463b;

        public b(a<T, H> aVar, u9.b<H> bVar) {
            this.f16462a = aVar;
            this.f16463b = bVar;
        }

        @Override // u9.b
        public final void b(@Nullable JSONObject jSONObject, boolean z10, @Nullable String str, boolean z11) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1641003517")) {
                iSurgeon.surgeon$dispatch("1641003517", new Object[]{this, jSONObject, Boolean.valueOf(z10), str, Boolean.valueOf(z11)});
            } else {
                a.a(this.f16462a, jSONObject, z10, str, this.f16463b);
            }
        }

        @Override // u9.b
        public final void c(@Nullable H h10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1801985630")) {
                iSurgeon.surgeon$dispatch("1801985630", new Object[]{this, h10});
            } else {
                u9.b.a.c(this, h10);
            }
        }

        @Override // u9.b
        public final void onFinish() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1259902628")) {
                iSurgeon.surgeon$dispatch("-1259902628", new Object[]{this});
            } else {
                this.f16463b.onFinish();
            }
        }
    }

    public static final void a(a aVar, JSONObject jSONObject, boolean z10, String str, u9.b bVar) {
        w9.b bVarF;
        ia.a aVar2;
        ia.a aVar3;
        aVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-188666866")) {
            iSurgeon.surgeon$dispatch("-188666866", new Object[]{aVar, jSONObject, Boolean.valueOf(z10), str, bVar});
            return;
        }
        if (!z10) {
            if (!tb.a.f16105a.a()) {
                Log.isLoggable("SearchFlowLog", 2);
            }
            ga.a<H> aVarF = aVar.f();
            bVarF = aVarF != null ? aVarF.f(jSONObject) : null;
            if (bVarF != null && bVarF.isSuccess() && (aVar2 = aVar.f16459a) != null) {
                aVar2.F();
            }
            h(aVar, jSONObject, bVar, false, 12);
            return;
        }
        ga.a<H> aVarF2 = aVar.f();
        bVarF = aVarF2 != null ? aVarF2.f(jSONObject) : null;
        if (i.a(str, "1") || str == null) {
            if (bVarF != null && bVarF.isSuccess() && (aVar3 = aVar.f16459a) != null) {
                aVar3.F();
            }
            h(aVar, jSONObject, bVar, false, 8);
        } else {
            aVar.i(bVarF, bVar, str);
        }
        tb.a.f16105a.a();
    }

    public static /* synthetic */ void h(a aVar, JSONObject jSONObject, u9.b bVar, boolean z10, int i10) {
        boolean z11 = (i10 & 4) == 0;
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        aVar.g(jSONObject, bVar, z11, z10);
    }

    public final void b(@NotNull u9.b<H> bVar, @NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-353959942")) {
            iSurgeon.surgeon$dispatch("-353959942", new Object[]{this, bVar, jSONObject});
            return;
        }
        i.f(bVar, "callBack");
        ia.a aVar = this.f16459a;
        if (aVar != null) {
            aVar.E(new C0208a((d) this, bVar));
        }
        if (!tb.a.f16105a.a()) {
            Log.isLoggable("SearchFlowLog", 2);
        }
        ia.a aVar2 = this.f16459a;
        if (aVar2 != null) {
            aVar2.d(jSONObject);
        }
    }

    public void c(@NotNull u9.b<H> bVar, boolean z10, boolean z11, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1568090809")) {
            iSurgeon.surgeon$dispatch("-1568090809", new Object[]{this, bVar, Boolean.valueOf(z10), Boolean.TRUE, Boolean.valueOf(z12)});
            return;
        }
        i.f(bVar, "callBack");
        ia.a aVar = this.f16459a;
        if (aVar != null) {
            aVar.E(new b(this, bVar));
        }
        if (!tb.a.f16105a.a()) {
            Log.isLoggable("SearchFlowLog", 2);
        }
        if (z10) {
            ia.a aVar2 = this.f16459a;
            if (aVar2 != null) {
                aVar2.e();
                return;
            }
            return;
        }
        ia.a aVar3 = this.f16459a;
        if (aVar3 != null) {
            aVar3.f();
        }
    }

    @Nullable
    public final T e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1473428009") ? (T) iSurgeon.surgeon$dispatch("1473428009", new Object[]{this}) : this.f16459a;
    }

    @Nullable
    public abstract ga.a<H> f();

    public abstract void g(@Nullable JSONObject jSONObject, @NotNull u9.b<H> bVar, boolean z10, boolean z11);

    public abstract void i(@Nullable w9.b bVar, @NotNull u9.b<H> bVar2, @Nullable String str);

    public final void j(@Nullable ia.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1725265989")) {
            iSurgeon.surgeon$dispatch("1725265989", new Object[]{this, aVar});
        } else {
            this.f16459a = aVar;
        }
    }
}
