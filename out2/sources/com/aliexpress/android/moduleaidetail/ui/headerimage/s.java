package com.aliexpress.android.moduleaidetail.ui.headerimage;

import androidx.viewpager.widget.ViewPager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class s implements ViewPager.h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ HeaderImageProvider.HeaderImageHolder a;

    public s(HeaderImageProvider.HeaderImageHolder headerImageHolder) {
        this.a = headerImageHolder;
    }

    public final void onPageScrollStateChanged(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1557511812")) {
            iSurgeon.surgeon$dispatch("1557511812", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        HeaderImageProvider.HeaderImageHolder headerImageHolder = this.a;
        if (i == 0) {
            headerImageHolder.x = -1;
            headerImageHolder.v = false;
        } else {
            if (i != 1) {
                return;
            }
            headerImageHolder.x = headerImageHolder.e.getCurrentItem();
            headerImageHolder.v = true;
            b bVar = headerImageHolder.o;
            if (bVar != null) {
                bVar.v1();
            }
        }
    }

    public final void onPageScrolled(int i, float f, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-492499165")) {
            iSurgeon.surgeon$dispatch("-492499165", new Object[]{this, Integer.valueOf(i), Float.valueOf(f), Integer.valueOf(i2)});
        }
    }

    public final void onPageSelected(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1667943729")) {
            iSurgeon.surgeon$dispatch("-1667943729", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        HeaderImageProvider.HeaderImageHolder headerImageHolder = this.a;
        b bVar = headerImageHolder.o;
        if (bVar == null) {
            return;
        }
        int count = headerImageHolder.n.getCount();
        int i2 = count - 1;
        if (headerImageHolder.x == i2 && i == 0 && count > 1) {
            headerImageHolder.v = false;
            headerImageHolder.e.setCurrentItem(i2, false);
            return;
        }
        bVar.y1(i, headerImageHolder.v);
        headerImageHolder.v = false;
        headerImageHolder.E0(bVar);
        headerImageHolder.D0(bVar);
        headerImageHolder.y0();
        HeaderImageProvider.HeaderImageHolder.o0(headerImageHolder);
        HeaderImageProvider.HeaderImageHolder.p0(headerImageHolder, bVar, i);
    }
}
