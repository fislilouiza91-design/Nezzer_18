package dr;

import android.net.Uri;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.router.process.dispatcher.RenderType;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.List;
import kotlin.Result;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final JSONObject a;

    @NotNull
    public Uri b;

    @NotNull
    public final Uri c;

    @Nullable
    public final RenderType d;
    public final boolean e;
    public final boolean f;

    public g(@NotNull fr.f fVar, @Nullable JSONObject jSONObject) {
        i.f(fVar, "urlInfo");
        this.a = jSONObject;
        this.b = fVar.c();
        this.c = fVar.a();
        this.d = fVar.b();
        this.e = fVar.d();
        c cVarA = a.a.a();
        boolean z = false;
        if (cVarA != null && cVarA.b(this.b)) {
            z = true;
        }
        this.f = z;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-371175730")) {
            return (String) iSurgeon.surgeon$dispatch("-371175730", new Object[]{this});
        }
        try {
            List listM = w.M(g(), new String[]{"/"}, 0, 6);
            if (!listM.isEmpty()) {
                return (String) listM.get(0);
            }
            Result.constructor-impl(l.a);
            return InitSecurityBridge.BLANK_STRING;
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
            return InitSecurityBridge.BLANK_STRING;
        }
    }

    @Nullable
    public final JSONObject b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "450255000") ? (JSONObject) iSurgeon.surgeon$dispatch("450255000", new Object[]{this}) : this.a;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2088347103") ? ((Boolean) iSurgeon.surgeon$dispatch("-2088347103", new Object[]{this})).booleanValue() : this.f;
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1878803227")) {
            return (String) iSurgeon.surgeon$dispatch("1878803227", new Object[]{this});
        }
        String string = this.c.toString();
        i.e(string, "originUri.toString()");
        return string;
    }

    @NotNull
    public final Uri e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-554672071") ? (Uri) iSurgeon.surgeon$dispatch("-554672071", new Object[]{this}) : this.b;
    }

    @NotNull
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1546198625")) {
            return (String) iSurgeon.surgeon$dispatch("1546198625", new Object[]{this});
        }
        String string = this.b.toString();
        i.e(string, "uri.toString()");
        return string;
    }

    @NotNull
    public final String g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-648674132")) {
            return (String) iSurgeon.surgeon$dispatch("-648674132", new Object[]{this});
        }
        String queryParameter = this.b.getQueryParameter("wh_pid");
        return queryParameter == null ? InitSecurityBridge.BLANK_STRING : queryParameter;
    }

    public final boolean h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1762232905")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1762232905", new Object[]{this})).booleanValue();
        }
        return i.a(this.b.getQueryParameter("adc_scenetype"), "embed") || i.a(this.b.getQueryParameter("embed"), "true");
    }

    public final boolean i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-37121191") ? ((Boolean) iSurgeon.surgeon$dispatch("-37121191", new Object[]{this})).booleanValue() : this.e;
    }

    public final boolean j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "814265834") ? ((Boolean) iSurgeon.surgeon$dispatch("814265834", new Object[]{this})).booleanValue() : i.a(this.b.getQueryParameter("adc_scenetype"), "tabbar");
    }

    public final boolean k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "761858812") ? ((Boolean) iSurgeon.surgeon$dispatch("761858812", new Object[]{this})).booleanValue() : true ^ h();
    }

    public final boolean l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1126216652") ? ((Boolean) iSurgeon.surgeon$dispatch("1126216652", new Object[]{this})).booleanValue() : i.a(this.b.getQueryParameter("adc_popup"), "true");
    }

    public final boolean m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-252213961")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-252213961", new Object[]{this})).booleanValue();
        }
        try {
            JSONObject jSONObject = this.a;
            Boolean bool = jSONObject != null ? jSONObject.getBoolean("adc_preload") : null;
            if (bool == null) {
                return false;
            }
            return bool.booleanValue();
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
            return false;
        }
    }

    public final boolean n() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "814062528") ? ((Boolean) iSurgeon.surgeon$dispatch("814062528", new Object[]{this})).booleanValue() : er.a.J(this.b);
    }

    public final boolean o() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1138908949") ? ((Boolean) iSurgeon.surgeon$dispatch("-1138908949", new Object[]{this})).booleanValue() : er.a.a.L(this.b.toString());
    }

    public final boolean p() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "636425909")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("636425909", new Object[]{this})).booleanValue();
        }
        if (i.a(this.b.getQueryParameter("wh_html"), "ssr")) {
            return true;
        }
        if (i.a(this.b.getQueryParameter("wh_html"), "csr")) {
            return false;
        }
        if (this.d == RenderType.SSR) {
            return true;
        }
        RenderType renderType = RenderType.SSR;
        return false;
    }

    public final void q(@NotNull Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1312408569")) {
            iSurgeon.surgeon$dispatch("1312408569", new Object[]{this, uri});
        } else {
            this.b = uri;
        }
    }
}
