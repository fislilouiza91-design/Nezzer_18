package eu;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.types.scene.CartScene;
import java.util.List;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final boolean a;

    @NotNull
    public final List<CartScene> b;

    @Nullable
    public final CartScene.Default c;

    public a(boolean z, @NotNull List list, @Nullable CartScene.Default r4) {
        i.f(list, "influenced");
        this.a = z;
        this.b = list;
        this.c = r4;
    }

    @Nullable
    public final CartScene a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1005102473") ? (CartScene) iSurgeon.surgeon$dispatch("-1005102473", new Object[]{this}) : this.c;
    }

    @NotNull
    public final List<CartScene> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1875889102") ? (List) iSurgeon.surgeon$dispatch("-1875889102", new Object[]{this}) : this.b;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1695897103") ? ((Boolean) iSurgeon.surgeon$dispatch("-1695897103", new Object[]{this})).booleanValue() : this.a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-648478607")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-648478607", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (this.a == aVar.a && i.a(this.b, aVar.b) && i.a(this.c, aVar.c)) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5 */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-80873944")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-80873944", new Object[]{this})).intValue();
        }
        boolean z = this.a;
        int iB = android.taobao.windvane.embed.a.b((z ? 1 : z) * 31, 31, this.b);
        CartScene.Default r2 = this.c;
        return iB + (r2 != null ? r2.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1811291428")) {
            return (String) iSurgeon.surgeon$dispatch("-1811291428", new Object[]{this});
        }
        return "CartSceneConfig(persistent=" + this.a + ", influenced=" + this.b + ", borrowData=" + this.c + ')';
    }
}
