package kd0;

import androidx.viewpager.widget.ViewPager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import ke.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements ViewPager.h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void onPageScrollStateChanged(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "224976896")) {
            iSurgeon.surgeon$dispatch("224976896", new Object[]{this, Integer.valueOf(i)});
        }
    }

    public final void onPageScrolled(int i, float f, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1614844769")) {
            iSurgeon.surgeon$dispatch("-1614844769", new Object[]{this, Integer.valueOf(i), Float.valueOf(f), Integer.valueOf(i2)});
        }
    }

    public final void onPageSelected(int i) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1637826741")) {
            iSurgeon.surgeon$dispatch("-1637826741", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        if (i == 0) {
            str = "wishlist_click";
        } else {
            str = i == 1 ? "cart_click" : "orders_click";
        }
        i.D("select_photo_page", str);
    }
}
