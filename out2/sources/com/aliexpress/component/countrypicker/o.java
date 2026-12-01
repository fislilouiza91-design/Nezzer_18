package com.aliexpress.component.countrypicker;

import android.view.View;
import android.widget.AdapterView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class o implements AdapterView.OnItemClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SelectCityFragment a;

    public o(SelectCityFragment selectCityFragment) {
        this.a = selectCityFragment;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-276499409")) {
            iSurgeon.surgeon$dispatch("-276499409", new Object[]{this, adapterView, view, Integer.valueOf(i), Long.valueOf(j)});
            return;
        }
        SelectCityFragment selectCityFragment = this.a;
        SelectCityFragment.b bVar = selectCityFragment.m;
        if (bVar != null) {
            bVar.onCitySelected(selectCityFragment.f.get(i));
        }
        if (selectCityFragment.l) {
            SelectCityFragment.E2(selectCityFragment, selectCityFragment.f.get(i));
        }
    }
}
