package fr;

import android.net.Uri;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class b implements er.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public a.C0117a a;

    @NotNull
    public abstract String a();

    public boolean b(@NotNull Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1000111130")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1000111130", new Object[]{this, uri})).booleanValue();
        }
        i.f(uri, "uri");
        return true;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "693653788")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("693653788", new Object[]{this})).booleanValue();
        }
        a.C0117a c0117a = this.a;
        if (c0117a != null) {
            return c0117a.a();
        }
        return false;
    }

    @Nullable
    public abstract g d(@NotNull Uri uri);

    @Nullable
    public final g e(@NotNull Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2085286431")) {
            return (g) iSurgeon.surgeon$dispatch("2085286431", new Object[]{this, uri});
        }
        i.f(uri, "uri");
        if (!b(uri)) {
            return null;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "668018040")) {
            uri = (Uri) iSurgeon2.surgeon$dispatch("668018040", new Object[]{this, uri});
        }
        return d(uri);
    }

    public final void f(@Nullable a.C0117a c0117a) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "976154838")) {
            iSurgeon.surgeon$dispatch("976154838", new Object[]{this, c0117a});
        } else {
            this.a = c0117a;
        }
    }
}
