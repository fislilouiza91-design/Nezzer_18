package dr;

import android.net.Uri;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.router.process.dispatcher.RenderType;
import com.aliexpress.module.global.payment.wallet.widget.MMYYInputEditText;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final JSONObject f51527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public Uri f51528b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Uri f51529c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final RenderType f51530d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f51531e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f51532f;

    public g(@NotNull fr.f urlInfo, @Nullable JSONObject jSONObject) {
        i.f(urlInfo, "urlInfo");
        this.f51527a = jSONObject;
        this.f51528b = urlInfo.c();
        this.f51529c = urlInfo.a();
        this.f51530d = urlInfo.b();
        this.f51531e = urlInfo.d();
        c cVarA = a.f51516a.a();
        boolean z12 = false;
        if (cVarA != null && cVarA.b(this.f51528b)) {
            z12 = true;
        }
        this.f51532f = z12;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-371175730")) {
            return (String) iSurgeon.surgeon$dispatch("-371175730", new Object[]{this});
        }
        try {
            List listM = w.M(g(), new String[]{MMYYInputEditText.Separator}, 0, 6);
            if (!listM.isEmpty()) {
                return (String) listM.get(0);
            }
            Result.m197constructorimpl(l.f58020a);
            return "";
        } catch (Throwable th2) {
            Result.m197constructorimpl(kotlin.g.a(th2));
            return "";
        }
    }

    @Nullable
    public final JSONObject b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "450255000") ? (JSONObject) iSurgeon.surgeon$dispatch("450255000", new Object[]{this}) : this.f51527a;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2088347103") ? ((Boolean) iSurgeon.surgeon$dispatch("-2088347103", new Object[]{this})).booleanValue() : this.f51532f;
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1878803227")) {
            return (String) iSurgeon.surgeon$dispatch("1878803227", new Object[]{this});
        }
        String string = this.f51529c.toString();
        i.e(string, "originUri.toString()");
        return string;
    }

    @NotNull
    public final Uri e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-554672071") ? (Uri) iSurgeon.surgeon$dispatch("-554672071", new Object[]{this}) : this.f51528b;
    }

    @NotNull
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1546198625")) {
            return (String) iSurgeon.surgeon$dispatch("1546198625", new Object[]{this});
        }
        String string = this.f51528b.toString();
        i.e(string, "uri.toString()");
        return string;
    }

    @NotNull
    public final String g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-648674132")) {
            return (String) iSurgeon.surgeon$dispatch("-648674132", new Object[]{this});
        }
        String queryParameter = this.f51528b.getQueryParameter("wh_pid");
        return queryParameter == null ? "" : queryParameter;
    }

    public final boolean h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1762232905")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1762232905", new Object[]{this})).booleanValue();
        }
        return i.a(this.f51528b.getQueryParameter("adc_scenetype"), "embed") || i.a(this.f51528b.getQueryParameter("embed"), MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
    }

    public final boolean i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-37121191") ? ((Boolean) iSurgeon.surgeon$dispatch("-37121191", new Object[]{this})).booleanValue() : this.f51531e;
    }

    public final boolean j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "814265834") ? ((Boolean) iSurgeon.surgeon$dispatch("814265834", new Object[]{this})).booleanValue() : i.a(this.f51528b.getQueryParameter("adc_scenetype"), "tabbar");
    }

    public final boolean k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "761858812") ? ((Boolean) iSurgeon.surgeon$dispatch("761858812", new Object[]{this})).booleanValue() : true ^ h();
    }

    public final boolean l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1126216652") ? ((Boolean) iSurgeon.surgeon$dispatch("1126216652", new Object[]{this})).booleanValue() : i.a(this.f51528b.getQueryParameter("adc_popup"), MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
    }

    public final boolean m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-252213961")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-252213961", new Object[]{this})).booleanValue();
        }
        try {
            JSONObject jSONObject = this.f51527a;
            Boolean bool = jSONObject != null ? jSONObject.getBoolean("adc_preload") : null;
            if (bool == null) {
                return false;
            }
            return bool.booleanValue();
        } catch (Throwable th2) {
            Result.m197constructorimpl(kotlin.g.a(th2));
            return false;
        }
    }

    public final boolean n() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "814062528") ? ((Boolean) iSurgeon.surgeon$dispatch("814062528", new Object[]{this})).booleanValue() : er.a.J(this.f51528b);
    }

    public final boolean o() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1138908949") ? ((Boolean) iSurgeon.surgeon$dispatch("-1138908949", new Object[]{this})).booleanValue() : er.a.f52380a.L(this.f51528b.toString());
    }

    public final boolean p() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "636425909")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("636425909", new Object[]{this})).booleanValue();
        }
        if (i.a(this.f51528b.getQueryParameter("wh_html"), "ssr")) {
            return true;
        }
        if (i.a(this.f51528b.getQueryParameter("wh_html"), "csr")) {
            return false;
        }
        if (this.f51530d == RenderType.SSR) {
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
            this.f51528b = uri;
        }
    }
}
