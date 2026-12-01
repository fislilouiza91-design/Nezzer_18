package a50;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final y40.c a;
    public final long b;
    public volatile boolean c;
    public volatile float d;
    public volatile float e;

    public h(y40.c cVar, long j) {
        this.a = cVar;
        this.b = j;
    }

    public final void a(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "155934154")) {
            iSurgeon.surgeon$dispatch("155934154", new Object[]{this, Float.valueOf(f)});
            return;
        }
        this.e = f;
        y40.c cVar = this.a;
        if (cVar != null) {
            cVar.b((this.d + this.e) / 2.0f);
            if (this.c) {
                this.a.a();
            }
        }
        c.e("mAudioProgress:" + this.e, new Object[0]);
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1865219016")) {
            iSurgeon.surgeon$dispatch("1865219016", new Object[]{this});
            return;
        }
        this.c = true;
        if (this.a == null || this.e != 1.0f) {
            return;
        }
        this.a.a();
    }

    public final void c(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "220749483")) {
            iSurgeon.surgeon$dispatch("220749483", new Object[]{this, Long.valueOf(j)});
            return;
        }
        if (this.a == null) {
            return;
        }
        float f = ((j / 1000.0f) - 0) / this.b;
        if (f < CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
            f = CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
        }
        if (f > 1.0f) {
            f = 1.0f;
        }
        this.d = f;
        this.a.b((this.d + this.e) / 2.0f);
        c.e("mEncodeProgress:" + this.d, new Object[0]);
    }
}
