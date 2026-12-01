package com.taobao.message.platform.dataprovider;

import androidx.databinding.ObservableArrayList;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ObservableArrayListEx<T> extends ObservableArrayList<T> implements ObservableTransmitList {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // androidx.databinding.ObservableArrayList, java.util.ArrayList, java.util.AbstractList
    public void removeRange(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-660858494")) {
            iSurgeon.surgeon$dispatch("-660858494", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
        } else {
            super.removeRange(i12, i13);
        }
    }
}
