package wb0;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.n;
import com.ahe.jscore.sdk.context.AHEJSContext;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.dataparser.AHEDataParserNewIsRtl;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @JvmStatic
        @Nullable
        public final AHERuntimeContext a(@Nullable AHEJSContext aHEJSContext) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1861588486")) {
                return (AHERuntimeContext) iSurgeon.surgeon$dispatch("1861588486", new Object[]{this, aHEJSContext});
            }
            if (aHEJSContext instanceof n) {
                return ((n) aHEJSContext).b();
            }
            return null;
        }

        @JvmStatic
        public final boolean b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "724542129")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("724542129", new Object[]{this})).booleanValue();
            }
            try {
                return AHEDataParserNewIsRtl.isNewRtl();
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
                return false;
            }
        }
    }

    @JvmStatic
    public static final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1129020457") ? ((Boolean) iSurgeon.surgeon$dispatch("1129020457", new Object[0])).booleanValue() : a.b();
    }
}
