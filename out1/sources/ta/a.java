package ta;

import com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends w9.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final int N0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "367407357")) {
            return ((Integer) iSurgeon.surgeon$dispatch("367407357", new Object[]{this})).intValue();
        }
        return 0;
    }

    public final int O0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-353415098")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-353415098", new Object[]{this})).intValue();
        }
        return 0;
    }

    public final boolean P0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1336838724")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1336838724", new Object[]{this})).booleanValue();
        }
        return false;
    }

    @Override // w9.a
    @Nullable
    public final BaseSearchBean getBean() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-272516813")) {
            return (BaseSearchBean) iSurgeon.surgeon$dispatch("-272516813", new Object[]{this});
        }
        return null;
    }
}
