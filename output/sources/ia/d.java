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
    public JSONObject f55883c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public Object f55884d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public String f55885e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public r8.a f55886f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f55887g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f55888h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f55889i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public String f55890j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f55891k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final HashMap<String, String> f55881a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final HashMap<String, String> f55882b = new HashMap<>();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public Boolean f55892l = Boolean.FALSE;

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "217865595") ? ((Integer) iSurgeon.surgeon$dispatch("217865595", new Object[]{this})).intValue() : this.f55891k;
    }

    @NotNull
    public final HashMap<String, String> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1133513305") ? (HashMap) iSurgeon.surgeon$dispatch("1133513305", new Object[]{this}) : this.f55881a;
    }

    @Nullable
    public final JSONObject c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2046002085") ? (JSONObject) iSurgeon.surgeon$dispatch("-2046002085", new Object[]{this}) : this.f55883c;
    }

    @Nullable
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1772470814") ? (String) iSurgeon.surgeon$dispatch("-1772470814", new Object[]{this}) : this.f55885e;
    }

    @Nullable
    public final Boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-577176686") ? (Boolean) iSurgeon.surgeon$dispatch("-577176686", new Object[]{this}) : this.f55892l;
    }

    @NotNull
    public final HashMap<String, String> f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1251312566") ? (HashMap) iSurgeon.surgeon$dispatch("-1251312566", new Object[]{this}) : this.f55882b;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, ke.f] */
    @Nullable
    public final f g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1377833156") ? (f) iSurgeon.surgeon$dispatch("1377833156", new Object[]{this}) : this.f55884d;
    }

    @Nullable
    public final r8.a h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1376808111") ? (r8.a) iSurgeon.surgeon$dispatch("-1376808111", new Object[]{this}) : this.f55886f;
    }

    @Nullable
    public final String i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1631363916") ? (String) iSurgeon.surgeon$dispatch("1631363916", new Object[]{this}) : this.f55890j;
    }

    public final boolean j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-37436825") ? ((Boolean) iSurgeon.surgeon$dispatch("-37436825", new Object[]{this})).booleanValue() : this.f55887g;
    }

    public final boolean k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2093531758") ? ((Boolean) iSurgeon.surgeon$dispatch("-2093531758", new Object[]{this})).booleanValue() : this.f55888h;
    }

    public final boolean l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "662460570") ? ((Boolean) iSurgeon.surgeon$dispatch("662460570", new Object[]{this})).booleanValue() : this.f55889i;
    }

    public final void m(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1515080485")) {
            iSurgeon.surgeon$dispatch("1515080485", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f55887g = z12;
        }
    }

    public final void n(@Nullable Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1676303724")) {
            iSurgeon.surgeon$dispatch("1676303724", new Object[]{this, bool});
        }
    }

    public final void o(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-916037649")) {
            iSurgeon.surgeon$dispatch("-916037649", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f55891k = i12;
        }
    }

    public final void p(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1061040759")) {
            iSurgeon.surgeon$dispatch("-1061040759", new Object[]{this, jSONObject});
        } else {
            this.f55883c = jSONObject;
        }
    }

    public final void q(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1411971628")) {
            iSurgeon.surgeon$dispatch("-1411971628", new Object[]{this, str});
        } else {
            this.f55885e = str;
        }
    }

    public final void r(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1403448626")) {
            iSurgeon.surgeon$dispatch("1403448626", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f55888h = z12;
        }
    }

    public final void s(@Nullable Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1744507364")) {
            iSurgeon.surgeon$dispatch("1744507364", new Object[]{this, bool});
        } else {
            this.f55892l = bool;
        }
    }

    public final void t(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "939864874")) {
            iSurgeon.surgeon$dispatch("939864874", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f55889i = z12;
        }
    }

    public final void u(@Nullable f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-493831530")) {
            iSurgeon.surgeon$dispatch("-493831530", new Object[]{this, fVar});
        } else {
            this.f55884d = fVar;
        }
    }

    public final void v(@Nullable r8.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1285583649")) {
            iSurgeon.surgeon$dispatch("1285583649", new Object[]{this, aVar});
        } else {
            this.f55886f = aVar;
        }
    }

    public final void w(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-849653998")) {
            iSurgeon.surgeon$dispatch("-849653998", new Object[]{this, str});
        } else {
            this.f55890j = str;
        }
    }
}
