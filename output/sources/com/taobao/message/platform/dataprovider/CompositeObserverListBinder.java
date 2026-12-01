package com.taobao.message.platform.dataprovider;

import androidx.databinding.k;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class CompositeObserverListBinder<SRC, DIST> extends ObserverListBinder<SRC, DIST> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private int mHeaderOffset;

    public CompositeObserverListBinder(List<SRC> list, List<DIST> list2) {
        super(list, list2);
        this.mHeaderOffset = 0;
    }

    public void addHeader(DIST dist) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "466029959")) {
            iSurgeon.surgeon$dispatch("466029959", new Object[]{this, dist});
        } else {
            this.distList.add(this.mHeaderOffset, dist);
            this.mHeaderOffset++;
        }
    }

    public int getHeaderOffset() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1879525622") ? ((Integer) iSurgeon.surgeon$dispatch("1879525622", new Object[]{this})).intValue() : this.mHeaderOffset;
    }

    @Override // com.taobao.message.platform.dataprovider.ObserverListBinder, androidx.databinding.k.a
    public void onItemRangeChanged(k<SRC> kVar, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "152884766")) {
            iSurgeon.surgeon$dispatch("152884766", new Object[]{this, kVar, Integer.valueOf(i12), Integer.valueOf(i13)});
        } else {
            onItemRangeChanged(kVar, this.mHeaderOffset, i12, i13);
        }
    }

    @Override // com.taobao.message.platform.dataprovider.ObserverListBinder, androidx.databinding.k.a
    public void onItemRangeInserted(k<SRC> kVar, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1652506928")) {
            iSurgeon.surgeon$dispatch("1652506928", new Object[]{this, kVar, Integer.valueOf(i12), Integer.valueOf(i13)});
        } else {
            onItemRangeInserted(kVar, this.mHeaderOffset, i12, i13);
        }
    }

    @Override // com.taobao.message.platform.dataprovider.ObserverListBinder, androidx.databinding.k.a
    public void onItemRangeRemoved(k<SRC> kVar, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1620462390")) {
            iSurgeon.surgeon$dispatch("-1620462390", new Object[]{this, kVar, Integer.valueOf(i12), Integer.valueOf(i13)});
        } else {
            onItemRangeRemoved(kVar, this.mHeaderOffset, i12, i13);
        }
    }

    public void removeHeader(DIST dist) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1417016644")) {
            iSurgeon.surgeon$dispatch("-1417016644", new Object[]{this, dist});
        } else if (this.distList.remove(dist)) {
            this.mHeaderOffset--;
        }
    }

    public void updateHeader(int i12, DIST dist) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1433935868")) {
            iSurgeon.surgeon$dispatch("-1433935868", new Object[]{this, Integer.valueOf(i12), dist});
        } else {
            if (i12 < 0 || i12 >= this.mHeaderOffset) {
                return;
            }
            this.distList.set(i12, dist);
        }
    }

    public void addHeader(int i12, DIST dist) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "302866388")) {
            iSurgeon.surgeon$dispatch("302866388", new Object[]{this, Integer.valueOf(i12), dist});
        } else {
            this.distList.add(i12, dist);
            this.mHeaderOffset++;
        }
    }

    public void removeHeader(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-376325085")) {
            iSurgeon.surgeon$dispatch("-376325085", new Object[]{this, Integer.valueOf(i12)});
        } else {
            if (i12 < 0 || i12 >= this.mHeaderOffset) {
                return;
            }
            this.distList.remove(i12);
            this.mHeaderOffset--;
        }
    }
}
