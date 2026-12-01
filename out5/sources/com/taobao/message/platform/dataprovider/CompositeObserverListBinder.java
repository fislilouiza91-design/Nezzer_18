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

    @Override // com.taobao.message.platform.dataprovider.ObserverListBinder
    public void onItemRangeChanged(k<SRC> kVar, int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "152884766")) {
            iSurgeon.surgeon$dispatch("152884766", new Object[]{this, kVar, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            onItemRangeChanged(kVar, this.mHeaderOffset, i, i2);
        }
    }

    @Override // com.taobao.message.platform.dataprovider.ObserverListBinder
    public void onItemRangeInserted(k<SRC> kVar, int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1652506928")) {
            iSurgeon.surgeon$dispatch("1652506928", new Object[]{this, kVar, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            onItemRangeInserted(kVar, this.mHeaderOffset, i, i2);
        }
    }

    @Override // com.taobao.message.platform.dataprovider.ObserverListBinder
    public void onItemRangeRemoved(k<SRC> kVar, int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1620462390")) {
            iSurgeon.surgeon$dispatch("-1620462390", new Object[]{this, kVar, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            onItemRangeRemoved(kVar, this.mHeaderOffset, i, i2);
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

    public void updateHeader(int i, DIST dist) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1433935868")) {
            iSurgeon.surgeon$dispatch("-1433935868", new Object[]{this, Integer.valueOf(i), dist});
        } else {
            if (i < 0 || i >= this.mHeaderOffset) {
                return;
            }
            this.distList.set(i, dist);
        }
    }

    public void addHeader(int i, DIST dist) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "302866388")) {
            iSurgeon.surgeon$dispatch("302866388", new Object[]{this, Integer.valueOf(i), dist});
        } else {
            this.distList.add(i, dist);
            this.mHeaderOffset++;
        }
    }

    public void removeHeader(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-376325085")) {
            iSurgeon.surgeon$dispatch("-376325085", new Object[]{this, Integer.valueOf(i)});
        } else {
            if (i < 0 || i >= this.mHeaderOffset) {
                return;
            }
            this.distList.remove(i);
            this.mHeaderOffset--;
        }
    }
}
