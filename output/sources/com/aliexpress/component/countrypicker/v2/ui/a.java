package com.aliexpress.component.countrypicker.v2.ui;

import android.view.View;
import android.widget.AdapterView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements AdapterView.OnItemClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SelectProvinceFragmentV2 f25998a;

    public a(SelectProvinceFragmentV2 selectProvinceFragmentV2) {
        this.f25998a = selectProvinceFragmentV2;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i12, long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2035649158")) {
            iSurgeon.surgeon$dispatch("2035649158", new Object[]{this, adapterView, view, Integer.valueOf(i12), Long.valueOf(j12)});
            return;
        }
        SelectProvinceFragmentV2 selectProvinceFragmentV2 = this.f25998a;
        SelectProvinceFragmentV2.b bVar = selectProvinceFragmentV2.f25987l;
        if (bVar != null) {
            bVar.onProvinceSelected(selectProvinceFragmentV2.f25982g.get(i12));
        }
        if (selectProvinceFragmentV2.f25986k) {
            SelectProvinceFragmentV2.E2(selectProvinceFragmentV2, selectProvinceFragmentV2.f25982g.get(i12));
        }
    }
}
