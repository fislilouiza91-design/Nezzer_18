package mz;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.category.module.searchbar.CategorySearchBarModule;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface b {

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static boolean a(@NotNull CategorySearchBarModule.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "364163407")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("364163407", new Object[]{aVar})).booleanValue();
            }
            return false;
        }

        public static boolean b(@NotNull CategorySearchBarModule.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1622012372")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1622012372", new Object[]{aVar, null})).booleanValue();
            }
            return false;
        }

        public static boolean c(@NotNull CategorySearchBarModule.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-429748119")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-429748119", new Object[]{aVar})).booleanValue();
            }
            return false;
        }

        public static boolean d(@NotNull CategorySearchBarModule.a aVar, @Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-667104010")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-667104010", new Object[]{aVar, str})).booleanValue();
            }
            return false;
        }
    }

    boolean a();

    boolean b();

    boolean c(@Nullable String str);

    boolean d();

    boolean e();
}
