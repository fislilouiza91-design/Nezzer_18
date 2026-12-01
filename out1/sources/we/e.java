package we;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.bumptech.glide.i;
import com.bumptech.glide.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e extends j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    @CheckResult
    public final i a(@NonNull Class cls) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1748866138") ? (d) iSurgeon.surgeon$dispatch("-1748866138", new Object[]{this, cls}) : new d(((j) this).a, this, cls, ((j) this).b);
    }

    @NonNull
    @CheckResult
    public final i b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1850614114") ? (d) iSurgeon.surgeon$dispatch("-1850614114", new Object[]{this}) : (d) super.b();
    }

    @NonNull
    @CheckResult
    public final i k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-761736307") ? (d) iSurgeon.surgeon$dispatch("-761736307", new Object[]{this}) : (d) a(Drawable.class);
    }

    @NonNull
    @CheckResult
    public final i l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1174377053") ? (d) iSurgeon.surgeon$dispatch("1174377053", new Object[]{this}) : (d) super.l();
    }

    @NonNull
    @CheckResult
    public final i o(@Nullable Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2066688664") ? (d) iSurgeon.surgeon$dispatch("-2066688664", new Object[]{this, uri}) : (d) super.o(uri);
    }

    @NonNull
    @CheckResult
    public final i p(@Nullable @DrawableRes @RawRes Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "484147384") ? (d) iSurgeon.surgeon$dispatch("484147384", new Object[]{this, num}) : (d) super.p(num);
    }

    @NonNull
    @CheckResult
    public final i q(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "205021415") ? (d) iSurgeon.surgeon$dispatch("205021415", new Object[]{this, obj}) : (d) super.q(obj);
    }

    @NonNull
    @CheckResult
    public final i r(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "715497785") ? (d) iSurgeon.surgeon$dispatch("715497785", new Object[]{this, str}) : (d) super.r(str);
    }

    @NonNull
    public final j u(@NonNull com.bumptech.glide.request.g gVar) {
        synchronized (this) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1016243985")) {
                return (e) iSurgeon.surgeon$dispatch("-1016243985", new Object[]{this, gVar});
            }
            super.u(gVar);
            return this;
        }
    }

    public final void v(@NonNull com.bumptech.glide.request.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1219413254")) {
            iSurgeon.surgeon$dispatch("1219413254", new Object[]{this, gVar});
        } else if (gVar instanceof c) {
            super.v(gVar);
        } else {
            super.v(new c().a(gVar));
        }
    }
}
