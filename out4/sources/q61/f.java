package q61;

import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.pojo.CountryInfo;
import com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class f implements e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // q61.e
    public Map<String, String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "555859378")) {
            return (Map) iSurgeon.surgeon$dispatch("555859378", new Object[]{this});
        }
        return null;
    }

    public String b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1864232427")) {
            return (String) iSurgeon.surgeon$dispatch("1864232427", new Object[]{this, str});
        }
        return null;
    }

    public int c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-478482436")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-478482436", new Object[]{this, str})).intValue();
        }
        return 0;
    }

    public void d(@NonNull SkyBaseTrackFragment skyBaseTrackFragment, int i, @NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1199750188")) {
            iSurgeon.surgeon$dispatch("1199750188", new Object[]{this, skyBaseTrackFragment, Integer.valueOf(i), str, null});
        }
    }

    public boolean e(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-145776794")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-145776794", new Object[]{this, str})).booleanValue();
        }
        return false;
    }

    @Nullable
    public CountryInfo f(int i, @Nullable Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "84820877")) {
            return (CountryInfo) iSurgeon.surgeon$dispatch("84820877", new Object[]{this, Integer.valueOf(i), intent});
        }
        return null;
    }
}
