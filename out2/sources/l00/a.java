package l00;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final float a(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1441160105")) {
            return ((Float) iSurgeon.surgeon$dispatch("-1441160105", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)})).floatValue();
        }
        if (i2 <= 0 || i <= 0) {
            return 1.0f;
        }
        return i >= i2 ? CommonSearchBar.STYLE_ALPHA_TRANSPARENT : 1.0f - (i / i2);
    }

    public final int b(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "719721808") ? ((Integer) iSurgeon.surgeon$dispatch("719721808", new Object[]{this, 0, Integer.valueOf(i)})).intValue() : -i;
    }

    public final int c(int i, int i2, int i3) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2087203990") ? ((Integer) iSurgeon.surgeon$dispatch("-2087203990", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)})).intValue() : i + i2 + i3;
    }

    public final boolean d(@Nullable k00.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1029688890")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1029688890", new Object[]{this, aVar})).booleanValue();
        }
        return aVar != null && aVar.b();
    }
}
