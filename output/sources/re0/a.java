package re0;

import com.alibaba.aliexpress.aeui.iconfont.AEFontType;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a extends qe0.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final C0890a f67188e = new C0890a();

    /* JADX INFO: renamed from: re0.a$a, reason: collision with other inner class name */
    public static final class C0890a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-851222012") ? (String) iSurgeon.surgeon$dispatch("-851222012", new Object[]{this}) : "extrabold";
        }

        @Nullable
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-300048549") ? (String) iSurgeon.surgeon$dispatch("-300048549", new Object[]{this}) : "italicRegular";
        }

        @Nullable
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1228486404") ? (String) iSurgeon.surgeon$dispatch("-1228486404", new Object[]{this}) : "medium";
        }

        @Nullable
        public final String d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "704818827") ? (String) iSurgeon.surgeon$dispatch("704818827", new Object[]{this}) : AEFontType.FONT_FAMILY_REGULAR;
        }

        @Nullable
        public final String e() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "723493716") ? (String) iSurgeon.surgeon$dispatch("723493716", new Object[]{this}) : AEFontType.FONT_FAMILY_BOLD;
        }

        @Nullable
        public final String f() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1623870079") ? (String) iSurgeon.surgeon$dispatch("1623870079", new Object[]{this}) : "italic";
        }
    }
}
