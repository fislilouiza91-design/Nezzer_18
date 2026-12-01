package w60;

import aa0.z0;
import anet.channel.session.h;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: w60.a$a, reason: collision with other inner class name */
    public static final class C0225a extends a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;

        public C0225a(@NotNull String str) {
            this.a = str;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1323770938")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1323770938", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            return (obj instanceof C0225a) && i.a(this.a, ((C0225a) obj).a);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1668356989") ? ((Integer) iSurgeon.surgeon$dispatch("1668356989", new Object[]{this})).intValue() : this.a.hashCode();
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1270517209") ? (String) iSurgeon.surgeon$dispatch("-1270517209", new Object[]{this}) : z0.b(new StringBuilder("Failure(resultMsg="), this.a, ')');
        }
    }

    public static final class b extends a {

        @NotNull
        public static final b a = new b();
    }

    public static final class c extends a {

        @NotNull
        public static final c a = new c();
    }

    public static final class d extends a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final Object a;

        public d(@Nullable Object obj) {
            this.a = obj;
        }

        @Nullable
        public final Object a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1612660175") ? iSurgeon.surgeon$dispatch("-1612660175", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1631562733")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1631562733", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            return (obj instanceof d) && i.a(this.a, ((d) obj).a);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1634933156")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1634933156", new Object[]{this})).intValue();
            }
            Object obj = this.a;
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "150513376") ? (String) iSurgeon.surgeon$dispatch("150513376", new Object[]{this}) : h.c(new StringBuilder("Success(resultData="), this.a, ')');
        }

        public d() {
            this(null);
        }
    }
}
