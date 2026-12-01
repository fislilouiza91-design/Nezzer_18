package hx;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class l {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final List<m> a;

    @NotNull
    public final String b;

    public l(@NotNull List list, @NotNull String str) {
        this.a = list;
        this.b = str;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-574545473")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-574545473", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof l) {
                l lVar = (l) obj;
                lVar.getClass();
                if (this.a.equals(lVar.a) && this.b.equals(lVar.b)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-93424778") ? ((Integer) iSurgeon.surgeon$dispatch("-93424778", new Object[]{this})).intValue() : this.b.hashCode() + android.taobao.windvane.embed.a.b(-1986401549, 31, this.a);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "480635726")) {
            return (String) iSurgeon.surgeon$dispatch("480635726", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("CategoryTabFloor(tItemType=nt_category_tab, items=");
        sb.append(this.a);
        sb.append(", selectedTab=");
        return z0.b(sb, this.b, ')');
    }
}
