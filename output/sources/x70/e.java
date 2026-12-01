package x70;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class e {

    public static final class a extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final a f72850a = new a();
    }

    public static final class b extends e {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f72851a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final String f72852b;

        public b(@NotNull String str, @Nullable String str2) {
            this.f72851a = str;
            this.f72852b = str2;
        }

        @Nullable
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2057688702") ? (String) iSurgeon.surgeon$dispatch("-2057688702", new Object[]{this}) : this.f72852b;
        }

        @NotNull
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-803923653") ? (String) iSurgeon.surgeon$dispatch("-803923653", new Object[]{this}) : this.f72851a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1395482483")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1395482483", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return kotlin.jvm.internal.i.a(this.f72851a, bVar.f72851a) && kotlin.jvm.internal.i.a(this.f72852b, bVar.f72852b);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1219192534")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1219192534", new Object[]{this})).intValue();
            }
            int iHashCode = this.f72851a.hashCode() * 31;
            String str = this.f72852b;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1421960218")) {
                return (String) iSurgeon.surgeon$dispatch("1421960218", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("SwitchTab(statusTab=");
            sb2.append(this.f72851a);
            sb2.append(", previousCode=");
            return z0.b(sb2, this.f72852b, ')');
        }
    }
}
