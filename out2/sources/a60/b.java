package a60;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class b {

    public static final class a extends b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final String a;
        public final int b;

        @NotNull
        public final List<String> c;

        @Nullable
        public final String d;
        public final boolean e;
        public final boolean f;

        @Nullable
        public final h g;

        public a() {
            throw null;
        }

        public a(String str, int i, List list, String str2, boolean z, boolean z2, h hVar, int i2) {
            str2 = (i2 & 64) != 0 ? null : str2;
            z = (i2 & 128) != 0 ? false : z;
            z2 = (i2 & 256) != 0 ? false : z2;
            hVar = (i2 & 512) != 0 ? null : hVar;
            this.a = str;
            this.b = i;
            this.c = list;
            this.d = str2;
            this.e = z;
            this.f = z2;
            this.g = hVar;
        }

        public final int a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1187810134")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1187810134", new Object[]{this})).intValue();
            }
            return 0;
        }

        public final int b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "843342585")) {
                return ((Integer) iSurgeon.surgeon$dispatch("843342585", new Object[]{this})).intValue();
            }
            return 0;
        }

        @NotNull
        public final List<String> c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2093775957") ? (List) iSurgeon.surgeon$dispatch("2093775957", new Object[]{this}) : this.c;
        }

        public final int d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-655028933") ? ((Integer) iSurgeon.surgeon$dispatch("-655028933", new Object[]{this})).intValue() : this.b;
        }

        @Nullable
        public final String e() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1744827123")) {
                return (String) iSurgeon.surgeon$dispatch("1744827123", new Object[]{this});
            }
            return null;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1723611684")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1723611684", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof a) {
                    a aVar = (a) obj;
                    if (i.a(this.a, aVar.a) && this.b == aVar.b && i.a(this.c, aVar.c) && i.a(this.d, aVar.d) && this.e == aVar.e && this.f == aVar.f && i.a(this.g, aVar.g)) {
                    }
                }
                return false;
            }
            return true;
        }

        @Nullable
        public final h f() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1537603679") ? (h) iSurgeon.surgeon$dispatch("1537603679", new Object[]{this}) : this.g;
        }

        @Nullable
        public final String g() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1840966820") ? (String) iSurgeon.surgeon$dispatch("1840966820", new Object[]{this}) : this.d;
        }

        public final boolean h() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-228448936") ? ((Boolean) iSurgeon.surgeon$dispatch("-228448936", new Object[]{this})).booleanValue() : this.e;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v3 */
        /* JADX WARN: Type inference failed for: r3v11 */
        /* JADX WARN: Type inference failed for: r3v7, types: [int] */
        /* JADX WARN: Type inference failed for: r3v9 */
        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "564721115")) {
                return ((Integer) iSurgeon.surgeon$dispatch("564721115", new Object[]{this})).intValue();
            }
            String str = this.a;
            int iB = android.taobao.windvane.embed.a.b((((str == null ? 0 : str.hashCode()) * 31) + this.b) * 31, 923521, this.c);
            String str2 = this.d;
            int iHashCode = (iB + (str2 == null ? 0 : str2.hashCode())) * 31;
            boolean z = this.e;
            ?? r3 = z;
            if (z) {
                r3 = 1;
            }
            int i = (iHashCode + r3) * 31;
            boolean z2 = this.f;
            int i2 = (i + (z2 ? 1 : z2)) * 31;
            h hVar = this.g;
            return i2 + (hVar != null ? hVar.hashCode() : 0);
        }

        public final boolean i() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2089678177") ? ((Boolean) iSurgeon.surgeon$dispatch("2089678177", new Object[]{this})).booleanValue() : this.f;
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1290936439")) {
                return (String) iSurgeon.surgeon$dispatch("-1290936439", new Object[]{this});
            }
            return "OpenPicView(productId=" + this.a + ", position=" + this.b + ", imgUrls=" + this.c + ", imageHeight=0, imageWidth=0, scene=null, skuPropertyName=" + this.d + ", isSku=" + this.e + ", isSkuImageList=" + this.f + ", skuPropertyBO=" + this.g + ')';
        }
    }
}
