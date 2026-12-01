package lj;

import android.app.Activity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements ke.f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final com.alibaba.global.verifysdk.base.a f14615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public ke.g f14616b;

    public a(@NotNull com.alibaba.global.verifysdk.base.a aVar) {
        this.f14615a = aVar;
    }

    @Override // ke.e
    public final void generateNewPageId() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-132123708")) {
            iSurgeon.surgeon$dispatch("-132123708", new Object[]{this});
        } else {
            this.f14615a.generateNewPageId();
        }
    }

    @Override // ke.e
    @Nullable
    public final Activity getHostActivity() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1617782820") ? (Activity) iSurgeon.surgeon$dispatch("-1617782820", new Object[]{this}) : this.f14615a.getHostActivity();
    }

    @Override // ke.e
    @Nullable
    public final Map<String, String> getKvMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-98109877") ? (Map) iSurgeon.surgeon$dispatch("-98109877", new Object[]{this}) : this.f14615a.getKvMap();
    }

    @Override // ke.e
    @Nullable
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1387229068") ? (String) iSurgeon.surgeon$dispatch("1387229068", new Object[]{this}) : this.f14615a.getPage();
    }

    @Override // ke.e
    @Nullable
    public final String getPageId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1676747015") ? (String) iSurgeon.surgeon$dispatch("1676747015", new Object[]{this}) : this.f14615a.getPageId();
    }

    @Override // ke.f
    @NotNull
    public final String getSPM_A() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1004848181") ? (String) iSurgeon.surgeon$dispatch("-1004848181", new Object[]{this}) : "a1z65";
    }

    @Override // ke.f
    @Nullable
    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-793497268") ? (String) iSurgeon.surgeon$dispatch("-793497268", new Object[]{this}) : this.f14615a.getSPM_B();
    }

    @Override // ke.f
    @Nullable
    public final ke.g getSpmTracker() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "559445530")) {
            return (ke.g) iSurgeon.surgeon$dispatch("559445530", new Object[]{this});
        }
        if (this.f14616b == null) {
            this.f14616b = new ke.g(this);
        }
        return this.f14616b;
    }

    @Override // ke.f
    public final /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
    }

    @Override // ke.e
    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "977191240")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("977191240", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Override // ke.e
    public final void setPage(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-238328622")) {
            iSurgeon.surgeon$dispatch("-238328622", new Object[]{this, str});
        }
    }

    @Override // ke.e
    public final /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }
}
