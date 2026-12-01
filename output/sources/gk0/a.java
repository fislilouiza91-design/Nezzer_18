package gk0;

import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final Object f53745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final C0565a f53746b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f53747c;

    /* JADX INFO: renamed from: gk0.a$a, reason: collision with other inner class name */
    public static final class C0565a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final String f53748a;

        public C0565a(String str) {
            this.f53748a = str;
        }

        public final int a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1780960250")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1780960250", new Object[]{this})).intValue();
            }
            return 1;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1555031691")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1555031691", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof C0565a) {
                    C0565a c0565a = (C0565a) obj;
                    c0565a.getClass();
                    if (!i.a(this.f53748a, c0565a.f53748a)) {
                    }
                }
                return false;
            }
            return true;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "803182380")) {
                return ((Integer) iSurgeon.surgeon$dispatch("803182380", new Object[]{this})).intValue();
            }
            String str = this.f53748a;
            return ((str != null ? str.hashCode() : 0) + 31) * 31;
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "150334040") ? (String) iSurgeon.surgeon$dispatch("150334040", new Object[]{this}) : a0.b(new StringBuilder("ViewHolderInfo(itemType=1, aheTemplateName="), this.f53748a, ", dxTemplateName=null)");
        }
    }

    public a(@Nullable Object obj, @Nullable C0565a c0565a) {
        this.f53745a = obj;
        this.f53746b = c0565a;
    }

    @Nullable
    public final Object a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-321341159") ? iSurgeon.surgeon$dispatch("-321341159", new Object[]{this}) : this.f53745a;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1931730495") ? ((Boolean) iSurgeon.surgeon$dispatch("-1931730495", new Object[]{this})).booleanValue() : this.f53747c;
    }

    @Nullable
    public final C0565a c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-664466084") ? (C0565a) iSurgeon.surgeon$dispatch("-664466084", new Object[]{this}) : this.f53746b;
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-694210365")) {
            iSurgeon.surgeon$dispatch("-694210365", new Object[]{this, Boolean.TRUE});
        } else {
            this.f53747c = true;
        }
    }
}
