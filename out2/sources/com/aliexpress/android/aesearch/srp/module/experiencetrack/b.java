package com.aliexpress.android.aesearch.srp.module.experiencetrack;

import androidx.lifecycle.a1;
import androidx.lifecycle.v0;
import androidx.lifecycle.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import i2.c;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v00.f;
import v00.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends j00.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final w00.a c;

    @NotNull
    public final String d = "experience_track";

    @NotNull
    public g e = new g(4095, 0, null, null);

    public static final class a implements z0.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final w00.a a = new w00.a();

        public final /* synthetic */ v0 a(Class cls, c cVar) {
            return a1.a(this, cls, cVar);
        }

        @NotNull
        public final <T extends v0> T b(@NotNull Class<T> cls) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "36294704")) {
                return (T) iSurgeon.surgeon$dispatch("36294704", new Object[]{this, cls});
            }
            i.f(cls, "modelClass");
            if (cls.isAssignableFrom(b.class)) {
                return new b(this.a);
            }
            throw new IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}");
        }
    }

    public b(@NotNull w00.a aVar) {
        this.c = aVar;
    }

    @Nullable
    public final v00.a P0(@NotNull v00.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1338052440") ? (v00.a) iSurgeon.surgeon$dispatch("-1338052440", new Object[]{this, bVar}) : this.c.b(this.e, bVar);
    }

    @Nullable
    public final f S0(@NotNull ExperienceTrackModule$commitSuccess$params$1 experienceTrackModule$commitSuccess$params$1, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-942222010") ? (f) iSurgeon.surgeon$dispatch("-942222010", new Object[]{this, experienceTrackModule$commitSuccess$params$1, Integer.valueOf(i)}) : this.c.c(this.e, experienceTrackModule$commitSuccess$params$1, i);
    }

    @NotNull
    public final g T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "90233852") ? (g) iSurgeon.surgeon$dispatch("90233852", new Object[]{this}) : this.e;
    }

    public final boolean U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1065599759") ? ((Boolean) iSurgeon.surgeon$dispatch("1065599759", new Object[]{this})).booleanValue() : this.c.e(this.e);
    }

    public final void V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1546944680")) {
            iSurgeon.surgeon$dispatch("-1546944680", new Object[]{this});
        } else {
            this.e = g.a(this.e, 0L, null, 0L, 0L, 0L, 4094);
        }
    }

    public final void W0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1713243263")) {
            iSurgeon.surgeon$dispatch("-1713243263", new Object[]{this});
        } else {
            this.e = new g(4095, 0L, null, null);
        }
    }

    public final void X0(@NotNull g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1079990082")) {
            iSurgeon.surgeon$dispatch("1079990082", new Object[]{this, gVar});
        } else {
            i.f(gVar, "<set-?>");
            this.e = gVar;
        }
    }

    public final boolean Y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1001027656") ? ((Boolean) iSurgeon.surgeon$dispatch("1001027656", new Object[]{this})).booleanValue() : this.c.f(this.e);
    }

    @Override // wx.b
    @NotNull
    public final String getViewTypeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1684701303") ? (String) iSurgeon.surgeon$dispatch("-1684701303", new Object[]{this}) : this.d;
    }
}
