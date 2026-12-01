package pu;

import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final Object f65987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final C0860a f65988b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f65989c;

    /* JADX INFO: renamed from: pu.a$a, reason: collision with other inner class name */
    public static final class C0860a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final String f65990a;

        public C0860a(String str) {
            this.f65990a = str;
        }

        public final int a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-46499702")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-46499702", new Object[]{this})).intValue();
            }
            return 1;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1179175793")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1179175793", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof C0860a) {
                    C0860a c0860a = (C0860a) obj;
                    c0860a.getClass();
                    if (!i.a(this.f65990a, c0860a.f65990a)) {
                    }
                }
                return false;
            }
            return true;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "521388328")) {
                return ((Integer) iSurgeon.surgeon$dispatch("521388328", new Object[]{this})).intValue();
            }
            String str = this.f65990a;
            return ((str != null ? str.hashCode() : 0) + 31) * 31;
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-988579876") ? (String) iSurgeon.surgeon$dispatch("-988579876", new Object[]{this}) : a0.b(new StringBuilder("ViewHolderInfo(itemType=1, aheTemplateName="), this.f65990a, ", dxTemplateName=null)");
        }
    }

    public a(@Nullable Object obj, @Nullable C0860a c0860a) {
        this.f65987a = obj;
        this.f65988b = c0860a;
    }

    @Nullable
    public final Object a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-467022179") ? iSurgeon.surgeon$dispatch("-467022179", new Object[]{this}) : this.f65987a;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-119449923") ? ((Boolean) iSurgeon.surgeon$dispatch("-119449923", new Object[]{this})).booleanValue() : this.f65989c;
    }

    @Nullable
    public final C0860a c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1219273979") ? (C0860a) iSurgeon.surgeon$dispatch("1219273979", new Object[]{this}) : this.f65988b;
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-348087481")) {
            iSurgeon.surgeon$dispatch("-348087481", new Object[]{this, Boolean.TRUE});
        } else {
            this.f65989c = true;
        }
    }
}
