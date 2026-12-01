package fu0;

import android.os.Bundle;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class e0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final a f53058e = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final JSONObject f53059a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f53060b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f53061c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final String f53062d;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final e0 a(@Nullable Bundle bundle) {
            JSONObject jSONObject;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1043898562")) {
                return (e0) iSurgeon.surgeon$dispatch("1043898562", new Object[]{this, bundle});
            }
            Serializable serializable = bundle != null ? bundle.getSerializable("uri_ext") : null;
            if (!(serializable instanceof JSONObject)) {
                serializable = null;
            }
            JSONObject jSONObject2 = (JSONObject) serializable;
            return new e0(jSONObject2 != null ? jSONObject2.getString("useNewMtop") : null, bundle != null ? bundle.getString("starNum") : null, (jSONObject2 == null || (jSONObject = jSONObject2.getJSONObject("reviewParams")) == null) ? null : jSONObject.getString("popTargetId"), jSONObject2);
        }
    }

    public e0(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable JSONObject jSONObject) {
        this.f53059a = jSONObject;
        this.f53060b = str;
        this.f53061c = str2;
        this.f53062d = str3;
    }

    @Nullable
    public final JSONObject a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-645261035") ? (JSONObject) iSurgeon.surgeon$dispatch("-645261035", new Object[]{this}) : this.f53059a;
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1484971012") ? (String) iSurgeon.surgeon$dispatch("1484971012", new Object[]{this}) : this.f53061c;
    }

    @Nullable
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-920966105") ? (String) iSurgeon.surgeon$dispatch("-920966105", new Object[]{this}) : this.f53062d;
    }

    @Nullable
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-34292595") ? (String) iSurgeon.surgeon$dispatch("-34292595", new Object[]{this}) : this.f53060b;
    }

    public e0() {
        this(null, null, null, null);
    }
}
