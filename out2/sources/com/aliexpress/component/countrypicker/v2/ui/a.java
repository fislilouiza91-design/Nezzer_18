package com.aliexpress.component.countrypicker.v2.ui;

import android.view.View;
import android.widget.AdapterView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements AdapterView.OnItemClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SelectProvinceFragmentV2 a;

    public a(SelectProvinceFragmentV2 selectProvinceFragmentV2) {
        this.a = selectProvinceFragmentV2;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2035649158")) {
            iSurgeon.surgeon$dispatch("2035649158", new Object[]{this, adapterView, view, Integer.valueOf(i), Long.valueOf(j)});
            return;
        }
        SelectProvinceFragmentV2 selectProvinceFragmentV2 = this.a;
        SelectProvinceFragmentV2.b bVar = selectProvinceFragmentV2.l;
        if (bVar != null) {
            bVar.onProvinceSelected(selectProvinceFragmentV2.g.get(i));
        }
        if (selectProvinceFragmentV2.k) {
            SelectProvinceFragmentV2.E2(selectProvinceFragmentV2, selectProvinceFragmentV2.g.get(i));
        }
    }
}
