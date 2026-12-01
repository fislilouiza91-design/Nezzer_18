package yy;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lyy/b;", "Lwx/a;", "harness-ae-recommend_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class b extends wx.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final kz.a e;

    @NotNull
    public final String f;

    @NotNull
    public String g;
    public boolean h;

    public b() {
        this(new kz.a(0));
    }

    @NotNull
    public final kz.a T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "223117992") ? (kz.a) iSurgeon.surgeon$dispatch("223117992", new Object[]{this}) : this.e;
    }

    public final boolean U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2039320518") ? ((Boolean) iSurgeon.surgeon$dispatch("-2039320518", new Object[]{this})).booleanValue() : i.a(this.g, "error");
    }

    public final boolean V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1565005474") ? ((Boolean) iSurgeon.surgeon$dispatch("-1565005474", new Object[]{this})).booleanValue() : i.a(this.g, "finished");
    }

    public final boolean W0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1838011974") ? ((Boolean) iSurgeon.surgeon$dispatch("1838011974", new Object[]{this})).booleanValue() : i.a(this.g, "loading");
    }

    public final boolean X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-7074422")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-7074422", new Object[]{this})).booleanValue();
        }
        return this.g.length() == 0 && this.h;
    }

    public final void Y0(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "742640331")) {
            iSurgeon.surgeon$dispatch("742640331", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.h = z;
        }
    }

    public final void Z0(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-624775839")) {
            iSurgeon.surgeon$dispatch("-624775839", new Object[]{this, str});
        } else {
            this.g = str;
        }
    }

    @Override // wx.a, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a, wx.b
    @NotNull
    public final String getViewTypeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "35929948") ? (String) iSurgeon.surgeon$dispatch("35929948", new Object[]{this}) : this.f;
    }

    public b(@NotNull kz.a aVar) {
        i.f(aVar, ManifestProperty.FetchType.CONFIG);
        this.e = aVar;
        this.f = "nt_rcmd_bottom_compliance_cell";
        this.g = InitSecurityBridge.BLANK_STRING;
        this.h = true;
    }
}
