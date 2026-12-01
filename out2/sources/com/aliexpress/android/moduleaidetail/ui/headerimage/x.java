package com.aliexpress.android.moduleaidetail.ui.headerimage;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.media.video.AEVideoPlayerView;
import com.aliexpress.component.media.video.controller.AEBaseVideoControllerView;
import java.util.HashMap;
import kotlin.TypeCastException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class x {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final kv1.p<Boolean, Boolean, Boolean> a;
    public boolean f;

    @NotNull
    public final HashMap b = new HashMap(1);

    @NotNull
    public final HashMap c = new HashMap(1);
    public boolean d = true;
    public boolean e = true;
    public int g = -1;

    /* JADX WARN: Multi-variable type inference failed */
    public x(@NotNull kv1.p<? super Boolean, ? super Boolean, Boolean> pVar) {
        this.a = pVar;
    }

    public final void a(@NotNull AEVideoPlayerView aEVideoPlayerView, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon, "-912094665");
        Integer numValueOf = Integer.valueOf(i);
        if (zSupport) {
            iSurgeon.surgeon$dispatch("-912094665", new Object[]{this, numValueOf, aEVideoPlayerView});
        } else {
            this.b.put(numValueOf, aEVideoPlayerView);
        }
    }

    public final void b(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1373464662")) {
            iSurgeon.surgeon$dispatch("1373464662", new Object[]{this, Integer.valueOf(i)});
        } else if (this.g == i) {
            this.g = -1;
        }
    }

    @Nullable
    public final AEVideoPlayerView c(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2142827661") ? (AEVideoPlayerView) iSurgeon.surgeon$dispatch("2142827661", new Object[]{this, Integer.valueOf(i)}) : (AEVideoPlayerView) this.b.get(Integer.valueOf(i));
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "734325378") ? ((Boolean) iSurgeon.surgeon$dispatch("734325378", new Object[]{this})).booleanValue() : this.f;
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1214358541")) {
            iSurgeon.surgeon$dispatch("1214358541", new Object[]{this});
        } else {
            this.f = true;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    public final boolean f(int i, @NotNull HeaderImagePagerAdapter$setPrimaryItem$startedPlayback$1 headerImagePagerAdapter$setPrimaryItem$startedPlayback$1) throws TypeCastException {
        AEVideoPlayerView aEVideoPlayerView;
        AEVideoPlayerView aEVideoPlayerView2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1805447453")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1805447453", new Object[]{this, Integer.valueOf(i), headerImagePagerAdapter$setPrimaryItem$startedPlayback$1})).booleanValue();
        }
        int i2 = this.g;
        HashMap map = this.b;
        HashMap map2 = this.c;
        if (i2 != -1 && i2 != i && (aEVideoPlayerView2 = (AEVideoPlayerView) map.get(Integer.valueOf(i2))) != null) {
            if (aEVideoPlayerView2.isPlaying() || aEVideoPlayerView2.isBufferingPlaying()) {
                aEVideoPlayerView2.pause();
                map2.put(Integer.valueOf(this.g), Boolean.TRUE);
            } else {
                map2.put(Integer.valueOf(this.g), Boolean.FALSE);
            }
        }
        this.g = i;
        if (this.e && (aEVideoPlayerView = (AEVideoPlayerView) map.get(Integer.valueOf(i))) != null) {
            if (kotlin.jvm.internal.i.a(map2.get(Integer.valueOf(i)), Boolean.TRUE)) {
                headerImagePagerAdapter$setPrimaryItem$startedPlayback$1.invoke();
                aEVideoPlayerView.resume();
                return true;
            }
            if (((Boolean) this.a.invoke(Boolean.valueOf(aEVideoPlayerView.isIdle()), Boolean.valueOf(this.d))).booleanValue()) {
                headerImagePagerAdapter$setPrimaryItem$startedPlayback$1.invoke();
                i(aEVideoPlayerView);
                this.d = false;
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    public final void g(int i, @NotNull HeaderImagePagerAdapter$onUserPlayClick$1 headerImagePagerAdapter$onUserPlayClick$1, @NotNull HeaderImagePagerAdapter$onUserPlayClick$2 headerImagePagerAdapter$onUserPlayClick$2) throws TypeCastException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "630237257")) {
            ((Boolean) iSurgeon.surgeon$dispatch("630237257", new Object[]{this, Integer.valueOf(i), headerImagePagerAdapter$onUserPlayClick$1, headerImagePagerAdapter$onUserPlayClick$2})).getClass();
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "578526714")) {
            iSurgeon2.surgeon$dispatch("578526714", new Object[]{this});
        } else {
            e();
        }
        headerImagePagerAdapter$onUserPlayClick$1.invoke();
        AEVideoPlayerView aEVideoPlayerView = (AEVideoPlayerView) this.b.get(Integer.valueOf(i));
        if (aEVideoPlayerView == null) {
            return;
        }
        headerImagePagerAdapter$onUserPlayClick$2.invoke();
        i(aEVideoPlayerView);
    }

    public final void h(boolean z) {
        AEVideoPlayerView aEVideoPlayerView;
        int i;
        AEVideoPlayerView aEVideoPlayerView2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1249584938")) {
            iSurgeon.surgeon$dispatch("-1249584938", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        if (this.e == z) {
            return;
        }
        this.e = z;
        HashMap map = this.c;
        HashMap map2 = this.b;
        if (z) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1370086339")) {
                iSurgeon2.surgeon$dispatch("-1370086339", new Object[]{this});
                return;
            } else {
                if (!this.e || (i = this.g) == -1 || (aEVideoPlayerView2 = (AEVideoPlayerView) map2.get(Integer.valueOf(i))) == null || !kotlin.jvm.internal.i.a(map.get(Integer.valueOf(this.g)), Boolean.TRUE)) {
                    return;
                }
                aEVideoPlayerView2.resume();
                return;
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1344276726")) {
            iSurgeon3.surgeon$dispatch("-1344276726", new Object[]{this});
            return;
        }
        int i2 = this.g;
        if (i2 == -1 || (aEVideoPlayerView = (AEVideoPlayerView) map2.get(Integer.valueOf(i2))) == null) {
            return;
        }
        if (aEVideoPlayerView.isPlaying() || aEVideoPlayerView.isBufferingPlaying()) {
            aEVideoPlayerView.pause();
            map.put(Integer.valueOf(this.g), Boolean.TRUE);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    public final void i(AEVideoPlayerView aEVideoPlayerView) throws TypeCastException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2074847950")) {
            iSurgeon.surgeon$dispatch("-2074847950", new Object[]{this, aEVideoPlayerView});
            return;
        }
        AEBaseVideoControllerView mController = aEVideoPlayerView.getMController();
        if (mController != null) {
            mController.setMute(true);
        }
        aEVideoPlayerView.start();
        if (mController != null) {
            mController.setMute(true);
        }
    }
}
