package ud0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.view.ai.AHEAIRatingWidgetNode;
import com.aliexpress.component.photopickerv2.activity.multi.config.CustomImgPickerPresenter;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public int a = AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR;
    public boolean b;
    public int c;
    public CustomImgPickerPresenter.a d;

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1480023214")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1480023214", new Object[]{this})).intValue();
        }
        return 1;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1940797669")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1940797669", new Object[]{this})).intValue();
        }
        return 0;
    }

    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1872424752") ? ((Integer) iSurgeon.surgeon$dispatch("-1872424752", new Object[]{this})).intValue() : this.a;
    }

    public final c d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "310652444") ? (c) iSurgeon.surgeon$dispatch("310652444", new Object[]{this}) : this.d;
    }

    public final int e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "90243340") ? ((Integer) iSurgeon.surgeon$dispatch("90243340", new Object[]{this})).intValue() : AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR;
    }

    public final int f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1556987209") ? ((Integer) iSurgeon.surgeon$dispatch("-1556987209", new Object[]{this})).intValue() : this.c;
    }

    public final boolean g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1719905174")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1719905174", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final boolean h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "666684454") ? ((Boolean) iSurgeon.surgeon$dispatch("666684454", new Object[]{this})).booleanValue() : this.b;
    }

    public final void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1228097252")) {
            iSurgeon.surgeon$dispatch("-1228097252", new Object[]{this, 1});
        }
    }

    public final void j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "100637775")) {
            iSurgeon.surgeon$dispatch("100637775", new Object[]{this, 0});
        }
    }

    public final void k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-972433862")) {
            iSurgeon.surgeon$dispatch("-972433862", new Object[]{this, -1});
        } else {
            this.a = -1;
        }
    }

    public final void l(CustomImgPickerPresenter.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1977185010")) {
            iSurgeon.surgeon$dispatch("1977185010", new Object[]{this, aVar});
        } else {
            this.d = aVar;
        }
    }

    public final void m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-691256216")) {
            iSurgeon.surgeon$dispatch("-691256216", new Object[]{this, Boolean.TRUE});
        } else {
            this.b = true;
        }
    }

    public final void n(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1514277579")) {
            iSurgeon.surgeon$dispatch("1514277579", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.c = i;
        }
    }
}
