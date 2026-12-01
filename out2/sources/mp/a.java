package mp;

import android.app.Activity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import java.util.Map;
import ke.f;
import ke.g;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public String a;

    @NotNull
    public final ch0.b b = new ch0.b();

    public a(@Nullable String str) {
        this.a = str;
    }

    public final void generateNewPageId() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1943409931")) {
            iSurgeon.surgeon$dispatch("-1943409931", new Object[]{this});
        } else {
            this.b.a();
        }
    }

    @Nullable
    public final Activity getHostActivity() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1866905333")) {
            return (Activity) iSurgeon.surgeon$dispatch("-1866905333", new Object[]{this});
        }
        return null;
    }

    @NotNull
    public final Map<String, String> getKvMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1415370170") ? (Map) iSurgeon.surgeon$dispatch("1415370170", new Object[]{this}) : new LinkedHashMap();
    }

    @NotNull
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-152359109")) {
            return (String) iSurgeon.surgeon$dispatch("-152359109", new Object[]{this});
        }
        String str = this.a;
        return str == null ? "adc" : str;
    }

    @NotNull
    public final String getPageId() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-398741258")) {
            return (String) iSurgeon.surgeon$dispatch("-398741258", new Object[]{this});
        }
        String strB = this.b.b();
        i.e(strB, "mTrackerHelper.pageId");
        return strB;
    }

    public final /* synthetic */ String getSPM_A() {
        return null;
    }

    public final /* synthetic */ String getSPM_B() {
        return null;
    }

    @NotNull
    public final g getSpmTracker() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1079060427")) {
            return (g) iSurgeon.surgeon$dispatch("1079060427", new Object[]{this});
        }
        g gVarC = this.b.c(this);
        i.e(gVarC, "mTrackerHelper.getSpmTracker(this)");
        return gVarC;
    }

    public final /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
    }

    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-446203527")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-446203527", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final void setPage(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-720921853")) {
            iSurgeon.surgeon$dispatch("-720921853", new Object[]{this, str});
        } else {
            this.a = str;
        }
    }

    public final /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }
}
