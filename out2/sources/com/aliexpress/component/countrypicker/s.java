package com.aliexpress.component.countrypicker;

import android.view.View;
import android.widget.AdapterView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class s implements AdapterView.OnItemClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SelectProvinceFragment a;

    public s(SelectProvinceFragment selectProvinceFragment) {
        this.a = selectProvinceFragment;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1231642550")) {
            iSurgeon.surgeon$dispatch("-1231642550", new Object[]{this, adapterView, view, Integer.valueOf(i), Long.valueOf(j)});
            return;
        }
        SelectProvinceFragment selectProvinceFragment = this.a;
        SelectProvinceFragment.b bVar = selectProvinceFragment.l;
        if (bVar != null) {
            bVar.onProvinceSelected(selectProvinceFragment.g.get(i));
        }
        if (selectProvinceFragment.k) {
            SelectProvinceFragment.E2(selectProvinceFragment, selectProvinceFragment.g.get(i));
        }
    }
}
