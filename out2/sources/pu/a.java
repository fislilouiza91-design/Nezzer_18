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

    @Nullable
    public final Object a;

    @Nullable
    public final C0184a b;
    public boolean c;

    /* JADX INFO: renamed from: pu.a$a, reason: collision with other inner class name */
    public static final class C0184a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final String a;

        public C0184a(String str) {
            this.a = str;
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
                if (obj instanceof C0184a) {
                    C0184a c0184a = (C0184a) obj;
                    c0184a.getClass();
                    if (!i.a(this.a, c0184a.a)) {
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
            String str = this.a;
            return ((str != null ? str.hashCode() : 0) + 31) * 31;
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-988579876") ? (String) iSurgeon.surgeon$dispatch("-988579876", new Object[]{this}) : a0.b(new StringBuilder("ViewHolderInfo(itemType=1, aheTemplateName="), this.a, ", dxTemplateName=null)");
        }
    }

    public a(@Nullable Object obj, @Nullable C0184a c0184a) {
        this.a = obj;
        this.b = c0184a;
    }

    @Nullable
    public final Object a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-467022179") ? iSurgeon.surgeon$dispatch("-467022179", new Object[]{this}) : this.a;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-119449923") ? ((Boolean) iSurgeon.surgeon$dispatch("-119449923", new Object[]{this})).booleanValue() : this.c;
    }

    @Nullable
    public final C0184a c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1219273979") ? (C0184a) iSurgeon.surgeon$dispatch("1219273979", new Object[]{this}) : this.b;
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-348087481")) {
            iSurgeon.surgeon$dispatch("-348087481", new Object[]{this, Boolean.TRUE});
        } else {
            this.c = true;
        }
    }
}
