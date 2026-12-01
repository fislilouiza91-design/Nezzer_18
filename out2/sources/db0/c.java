package db0;

import android.app.Activity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.photopicker.PhotoPickerActivity;
import hc.f;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c extends f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String i;
    public String j;
    public int k;
    public int l;
    public boolean m;
    public String n;
    public String o;
    public boolean p;

    @Nullable
    public final Activity q;

    public c(int i, @Nullable Activity activity) {
        super(i);
        this.q = activity;
        this.k = 204800;
        this.l = SecExceptionCode.SEC_ERROR_ATLAS_ENC;
        this.m = true;
        this.o = InitSecurityBridge.BLANK_STRING;
        this.p = true;
    }

    public final hc.e f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "64059816")) {
            return (b) iSurgeon.surgeon$dispatch("64059816", new Object[]{this});
        }
        b bVar = new b(((b61.a) this).a, ((f) this).h, null, ((b61.a) this).c, ((b61.a) this).d);
        bVar.x = true;
        bVar.B = 204800;
        bVar.C = SecExceptionCode.SEC_ERROR_ATLAS_ENC;
        bVar.D(this.l).E(this.k).H(this.i).F(this.m).G().J(this.j).B(this.q).A(this.o).C(this.n).I().z(this.p).k(((b61.a) this).b);
        if (((b61.a) this).f != null) {
            bVar.m().putAll(((b61.a) this).f);
        }
        bVar.s(((b61.a) this).e);
        return bVar;
    }

    @NotNull
    public final c m(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-12312295")) {
            return (c) iSurgeon.surgeon$dispatch("-12312295", new Object[]{this, Boolean.valueOf(z)});
        }
        this.p = z;
        return this;
    }

    @NotNull
    public final c n(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "990920192")) {
            return (c) iSurgeon.surgeon$dispatch("990920192", new Object[]{this, str});
        }
        i.f(str, PhotoPickerActivity.BIZ_CODE);
        this.o = str;
        return this;
    }

    @NotNull
    public final c o(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2034883736")) {
            return (c) iSurgeon.surgeon$dispatch("2034883736", new Object[]{this, str});
        }
        i.f(str, "host");
        this.n = str;
        return this;
    }

    @NotNull
    public final c p(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1778669180")) {
            return (c) iSurgeon.surgeon$dispatch("1778669180", new Object[]{this, Integer.valueOf(i)});
        }
        this.l = i;
        return this;
    }

    @NotNull
    public final c q(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1236496244")) {
            return (c) iSurgeon.surgeon$dispatch("1236496244", new Object[]{this, Integer.valueOf(i)});
        }
        this.k = i;
        return this;
    }

    @NotNull
    public final c r(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-94794302")) {
            return (c) iSurgeon.surgeon$dispatch("-94794302", new Object[]{this, Boolean.valueOf(z)});
        }
        this.m = z;
        return this;
    }

    @NotNull
    public final c s(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-443078638")) {
            return (c) iSurgeon.surgeon$dispatch("-443078638", new Object[]{this, str});
        }
        this.i = str;
        return this;
    }

    @NotNull
    public final c t(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2013585537")) {
            return (c) iSurgeon.surgeon$dispatch("2013585537", new Object[]{this, str});
        }
        this.j = str;
        return this;
    }
}
