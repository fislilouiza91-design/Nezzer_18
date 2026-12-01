package bv;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: bv.a$a, reason: collision with other inner class name */
    public static final class C0076a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final Integer a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2110439499")) {
                return (Integer) iSurgeon.surgeon$dispatch("-2110439499", new Object[]{this});
            }
            return 4;
        }

        @Nullable
        public final Integer b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-336521386")) {
                return (Integer) iSurgeon.surgeon$dispatch("-336521386", new Object[]{this});
            }
            return 3;
        }

        @Nullable
        public final Integer c() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1246173435")) {
                return (Integer) iSurgeon.surgeon$dispatch("1246173435", new Object[]{this});
            }
            return 70;
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final C0076a a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-783892028")) {
                return (C0076a) iSurgeon.surgeon$dispatch("-783892028", new Object[]{this});
            }
            return null;
        }
    }

    @Nullable
    public final b a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1776204643")) {
            return (b) iSurgeon.surgeon$dispatch("1776204643", new Object[]{this});
        }
        return null;
    }
}
