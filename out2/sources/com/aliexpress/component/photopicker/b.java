package com.aliexpress.component.photopicker;

import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements AdapterView.OnItemClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ AlbumFragment a;

    public b(AlbumFragment albumFragment) {
        this.a = albumFragment;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2002323812")) {
            iSurgeon.surgeon$dispatch("-2002323812", new Object[]{this, adapterView, view, Integer.valueOf(i), Long.valueOf(j)});
            return;
        }
        AlbumFragment albumFragment = this.a;
        boolean z = albumFragment.O;
        if (z && i == 0) {
            albumFragment.O2();
            return;
        }
        if (z) {
            i--;
        }
        albumFragment.J = true;
        ImageView imageView = (ImageView) view.findViewById(2131364158);
        String str = ((a61.c) ((a61.b) albumFragment.f.getItem(i))).a;
        if (((a61.b) albumFragment.f.getItem(i)).c) {
            if (albumFragment.K2(str) < albumFragment.C) {
                return;
            }
            imageView.setSelected(false);
            ((a61.b) albumFragment.f.getItem(i)).c = false;
            if (albumFragment.h.contains(str)) {
                albumFragment.h.remove(str);
            }
        } else if (albumFragment.h.size() < 5) {
            imageView.setSelected(true);
            ((a61.b) albumFragment.f.getItem(i)).c = true;
            if (albumFragment.D) {
                albumFragment.h.clear();
                albumFragment.h.add(str);
            } else if (!albumFragment.h.contains(str)) {
                albumFragment.h.add(str);
            }
        } else {
            AlbumFragment.F2(albumFragment, albumFragment.getString(2131890683));
        }
        albumFragment.H2();
    }
}
