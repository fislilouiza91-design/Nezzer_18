package com.taobao.message.platform.dataprovider;

import androidx.databinding.ObservableArrayList;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ObservableArrayListEx<T> extends ObservableArrayList<T> implements ObservableTransmitList {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.taobao.message.platform.dataprovider.ObservableTransmitList
    public void removeRange(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-660858494")) {
            iSurgeon.surgeon$dispatch("-660858494", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            super.removeRange(i, i2);
        }
    }
}
