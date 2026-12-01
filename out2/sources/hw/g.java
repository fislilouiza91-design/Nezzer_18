package hw;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.modules.searchBar.SearchBarModule$fetchShadingOnVisible$1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface g {

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final /* synthetic */ a a = new a();

        /* JADX INFO: renamed from: hw.g$a$a, reason: collision with other inner class name */
        public static final class C0139a implements g {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // hw.g
            public final void a(@NotNull SearchBarModule$fetchShadingOnVisible$1 searchBarModule$fetchShadingOnVisible$1) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1188414741")) {
                    iSurgeon.surgeon$dispatch("-1188414741", new Object[]{this, "index", Boolean.TRUE, searchBarModule$fetchShadingOnVisible$1});
                } else {
                    searchBarModule$fetchShadingOnVisible$1.invoke((Object) null, (Object) null);
                }
            }
        }

        @NotNull
        public final g a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2090164630") ? (g) iSurgeon.surgeon$dispatch("-2090164630", new Object[]{this}) : new C0139a();
        }
    }

    void a(@NotNull SearchBarModule$fetchShadingOnVisible$1 searchBarModule$fetchShadingOnVisible$1);
}
