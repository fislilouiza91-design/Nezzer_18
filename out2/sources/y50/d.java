package y50;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class d {

    @NotNull
    public static final c a = new c();

    public static final class a extends d {

        @NotNull
        public static final a b = new a();
    }

    public static final class b extends d {

        @NotNull
        public static final b b = new b();
    }

    public static final class c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0052, code lost:
        
            if (r5.equals("all") == false) goto L30;
         */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @org.jetbrains.annotations.NotNull
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final y50.d a(@org.jetbrains.annotations.Nullable java.lang.String r5) {
            /*
                r4 = this;
                com.alibaba.surgeon.bridge.ISurgeon r0 = y50.d.c.$surgeonFlag
                java.lang.String r1 = "-1850722321"
                boolean r2 = com.alibaba.surgeon.instrument.InstrumentAPI.support(r0, r1)
                if (r2 == 0) goto L1a
                r2 = 2
                java.lang.Object[] r2 = new java.lang.Object[r2]
                r3 = 0
                r2[r3] = r4
                r3 = 1
                r2[r3] = r5
                java.lang.Object r5 = r0.surgeon$dispatch(r1, r2)
                y50.d r5 = (y50.d) r5
                return r5
            L1a:
                if (r5 == 0) goto L67
                int r0 = r5.hashCode()
                switch(r0) {
                    case -1835137305: goto L55;
                    case 96673: goto L4b;
                    case 94416770: goto L3e;
                    case 220498050: goto L31;
                    case 1627488849: goto L24;
                    default: goto L23;
                }
            L23:
                goto L5e
            L24:
                java.lang.String r0 = "mergedSku"
                boolean r0 = r5.equals(r0)
                if (r0 != 0) goto L2e
                goto L5e
            L2e:
                y50.d$d r5 = y50.d.C0234d.b
                return r5
            L31:
                java.lang.String r0 = "selectedSku"
                boolean r0 = r5.equals(r0)
                if (r0 != 0) goto L3b
                goto L5e
            L3b:
                y50.d$e r5 = y50.d.e.b
                return r5
            L3e:
                java.lang.String r0 = "cache"
                boolean r0 = r5.equals(r0)
                if (r0 != 0) goto L48
                goto L5e
            L48:
                y50.d$b r5 = y50.d.b.b
                return r5
            L4b:
                java.lang.String r0 = "all"
                boolean r0 = r5.equals(r0)
                if (r0 != 0) goto L67
                goto L5e
            L55:
                java.lang.String r0 = "skuPanel"
                boolean r0 = r5.equals(r0)
                if (r0 != 0) goto L64
            L5e:
                y50.d$g r0 = new y50.d$g
                r0.<init>(r5)
                return r0
            L64:
                y50.d$f r5 = y50.d.f.b
                return r5
            L67:
                y50.d$a r5 = y50.d.a.b
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: y50.d.c.a(java.lang.String):y50.d");
        }
    }

    /* JADX INFO: renamed from: y50.d$d, reason: collision with other inner class name */
    public static final class C0234d extends d {

        @NotNull
        public static final C0234d b = new C0234d();
    }

    public static final class e extends d {

        @NotNull
        public static final e b = new e();
    }

    public static final class f extends d {

        @NotNull
        public static final f b = new f();
    }

    public static final class g extends d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String b;

        public g(@NotNull String str) {
            kotlin.jvm.internal.i.f(str, "raw");
            this.b = str;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1937665928")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1937665928", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            return (obj instanceof g) && kotlin.jvm.internal.i.a(this.b, ((g) obj).b);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-592809153") ? ((Integer) iSurgeon.surgeon$dispatch("-592809153", new Object[]{this})).intValue() : this.b.hashCode();
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1049777829") ? (String) iSurgeon.surgeon$dispatch("1049777829", new Object[]{this}) : z0.b(new StringBuilder("Unknown(raw="), this.b, ')');
        }
    }
}
