package ia;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import ke.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class d extends w9.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public JSONObject f14024c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public Object f14025d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public String f14026e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public r8.a f14027f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f14028g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f14029h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f14030i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public String f14031j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f14032k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final HashMap<String, String> f14022a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final HashMap<String, String> f14023b = new HashMap<>();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public Boolean f14033l = Boolean.FALSE;

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "217865595") ? ((Integer) iSurgeon.surgeon$dispatch("217865595", new Object[]{this})).intValue() : this.f14032k;
    }

    @NotNull
    public final HashMap<String, String> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1133513305") ? (HashMap) iSurgeon.surgeon$dispatch("1133513305", new Object[]{this}) : this.f14022a;
    }

    @Nullable
    public final JSONObject c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2046002085") ? (JSONObject) iSurgeon.surgeon$dispatch("-2046002085", new Object[]{this}) : this.f14024c;
    }

    @Nullable
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1772470814") ? (String) iSurgeon.surgeon$dispatch("-1772470814", new Object[]{this}) : this.f14026e;
    }

    @Nullable
    public final Boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-577176686") ? (Boolean) iSurgeon.surgeon$dispatch("-577176686", new Object[]{this}) : this.f14033l;
    }

    @NotNull
    public final HashMap<String, String> f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1251312566") ? (HashMap) iSurgeon.surgeon$dispatch("-1251312566", new Object[]{this}) : this.f14023b;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, ke.f] */
    @Nullable
    public final f g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1377833156") ? (f) iSurgeon.surgeon$dispatch("1377833156", new Object[]{this}) : this.f14025d;
    }

    @Nullable
    public final r8.a h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1376808111") ? (r8.a) iSurgeon.surgeon$dispatch("-1376808111", new Object[]{this}) : this.f14027f;
    }

    @Nullable
    public final String i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1631363916") ? (String) iSurgeon.surgeon$dispatch("1631363916", new Object[]{this}) : this.f14031j;
    }

    public final boolean j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-37436825") ? ((Boolean) iSurgeon.surgeon$dispatch("-37436825", new Object[]{this})).booleanValue() : this.f14028g;
    }

    public final boolean k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2093531758") ? ((Boolean) iSurgeon.surgeon$dispatch("-2093531758", new Object[]{this})).booleanValue() : this.f14029h;
    }

    public final boolean l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "662460570") ? ((Boolean) iSurgeon.surgeon$dispatch("662460570", new Object[]{this})).booleanValue() : this.f14030i;
    }

    public final void m(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1515080485")) {
            iSurgeon.surgeon$dispatch("1515080485", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.f14028g = z10;
        }
    }

    public final void n(@Nullable Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1676303724")) {
            iSurgeon.surgeon$dispatch("1676303724", new Object[]{this, bool});
        }
    }

    public final void o(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-916037649")) {
            iSurgeon.surgeon$dispatch("-916037649", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f14032k = i10;
        }
    }

    public final void p(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1061040759")) {
            iSurgeon.surgeon$dispatch("-1061040759", new Object[]{this, jSONObject});
        } else {
            this.f14024c = jSONObject;
        }
    }

    public final void q(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1411971628")) {
            iSurgeon.surgeon$dispatch("-1411971628", new Object[]{this, str});
        } else {
            this.f14026e = str;
        }
    }

    public final void r(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1403448626")) {
            iSurgeon.surgeon$dispatch("1403448626", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.f14029h = z10;
        }
    }

    public final void s(@Nullable Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1744507364")) {
            iSurgeon.surgeon$dispatch("1744507364", new Object[]{this, bool});
        } else {
            this.f14033l = bool;
        }
    }

    public final void t(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "939864874")) {
            iSurgeon.surgeon$dispatch("939864874", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.f14030i = z10;
        }
    }

    public final void u(@Nullable f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-493831530")) {
            iSurgeon.surgeon$dispatch("-493831530", new Object[]{this, fVar});
        } else {
            this.f14025d = fVar;
        }
    }

    public final void v(@Nullable r8.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1285583649")) {
            iSurgeon.surgeon$dispatch("1285583649", new Object[]{this, aVar});
        } else {
            this.f14027f = aVar;
        }
    }

    public final void w(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-849653998")) {
            iSurgeon.surgeon$dispatch("-849653998", new Object[]{this, str});
        } else {
            this.f14031j = str;
        }
    }
}
