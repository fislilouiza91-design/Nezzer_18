package com.aliexpress.component.photopicker;

import android.view.View;
import android.widget.AdapterView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class z implements AdapterView.OnItemClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ VideoFragment a;

    public z(VideoFragment videoFragment) {
        this.a = videoFragment;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1366081808")) {
            iSurgeon.surgeon$dispatch("1366081808", new Object[]{this, adapterView, view, Integer.valueOf(i), Long.valueOf(j)});
            return;
        }
        VideoFragment videoFragment = this.a;
        boolean z = videoFragment.Q;
        if (z && i == 0) {
            videoFragment.M2();
            return;
        }
        int i2 = z ? i - 1 : i;
        videoFragment.F = true;
        i iVar = (i) videoFragment.f.getItem(i);
        String str = ((a61.c) ((i) videoFragment.f.getItem(i2))).a;
        if (((i) videoFragment.f.getItem(i2)).c) {
            if (videoFragment.I2(str) < 0) {
                return;
            }
            ((i) videoFragment.f.getItem(i2)).c = false;
            if (videoFragment.h.contains(str)) {
                videoFragment.h.remove(str);
            }
            videoFragment.D = null;
        } else if (videoFragment.h.size() < 5) {
            videoFragment.D = iVar;
            ((i) videoFragment.f.getItem(i2)).c = true;
            if (videoFragment.B) {
                videoFragment.h.clear();
                videoFragment.h.add(str);
            } else if (!videoFragment.h.contains(str)) {
                videoFragment.h.add(str);
            }
        } else {
            VideoFragment.F2(videoFragment, videoFragment.getString(2131890683));
        }
        videoFragment.H2();
    }
}
