package com.taobao.message.platform.dataprovider;

import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.databinding.k;
import androidx.recyclerview.widget.b;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.Env;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class ObserverListBinder<SRC, DIST> extends k.a<k<SRC>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final boolean LOG_SWITCH = false;
    private static final String TAG = "ObserverListBinder";

    @NonNull
    protected final List<DIST> distList;

    @NonNull
    protected final List<SRC> srcList;
    private boolean transitive = true;

    public ObserverListBinder(@NonNull List<SRC> list, @NonNull List<DIST> list2) {
        this.srcList = list;
        this.distList = list2;
    }

    public abstract DIST convert(SRC src);

    public void enableTransitive(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1613404728")) {
            iSurgeon.surgeon$dispatch("-1613404728", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.transitive = z;
        }
    }

    public void onChanged(k<SRC> kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-845496763")) {
            iSurgeon.surgeon$dispatch("-845496763", new Object[]{this, kVar});
        } else if (Env.isDebug()) {
            throw new IllegalStateException("onChanged not support");
        }
    }

    public void onItemRangeChanged(k<SRC> kVar, int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1882296165")) {
            iSurgeon.surgeon$dispatch("-1882296165", new Object[]{this, kVar, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            onItemRangeChanged(kVar, 0, i, i2);
        }
    }

    public void onItemRangeInserted(k<SRC> kVar, int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1308559789")) {
            iSurgeon.surgeon$dispatch("-1308559789", new Object[]{this, kVar, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            onItemRangeInserted(kVar, 0, i, i2);
        }
    }

    public void onItemRangeMoved(k<SRC> kVar, int i, int i2, int i3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "103328489")) {
            iSurgeon.surgeon$dispatch("103328489", new Object[]{this, kVar, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
        } else if (Env.isDebug()) {
            throw new IllegalStateException("onItemRangeMoved not support");
        }
    }

    public void onItemRangeRemoved(k<SRC> kVar, int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "639323975")) {
            iSurgeon.surgeon$dispatch("639323975", new Object[]{this, kVar, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            onItemRangeRemoved(kVar, 0, i, i2);
        }
    }

    public void onItemRangeChanged(k<SRC> kVar, @IntRange(from = 0) int i, int i2, int i3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1778390472")) {
            iSurgeon.surgeon$dispatch("1778390472", new Object[]{this, kVar, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
            return;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = i2 + i4;
            int i6 = i5 + i;
            if (i5 >= 0 && i5 < this.srcList.size() && i6 < this.distList.size()) {
                this.distList.set(i6, convert(this.srcList.get(i5)));
            } else if (Env.isDebug()) {
                StringBuilder sbB = b.b(i, "onItemRangeChanged out of size. distOffset: ", i2, " positionStart: ", " itemCount: ");
                sbB.append(i3);
                sbB.append(" listSize: ");
                sbB.append(this.srcList.size());
                throw new IllegalArgumentException(sbB.toString());
            }
        }
    }

    public void onItemRangeInserted(k<SRC> kVar, @IntRange(from = 0) int i, int i2, int i3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1910618352")) {
            iSurgeon.surgeon$dispatch("-1910618352", new Object[]{this, kVar, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
            return;
        }
        if (i3 <= 1) {
            if (i2 < this.srcList.size()) {
                this.distList.add(i + i2, convert(this.srcList.get(i2)));
                return;
            } else {
                if (Env.isDebug()) {
                    StringBuilder sbB = b.b(i2, "onItemRangeInserted out of size. positionStart: ", i, " distOffset: ", " itemCount: ");
                    sbB.append(i3);
                    sbB.append(" listSize: ");
                    sbB.append(this.srcList.size());
                    throw new IllegalArgumentException(sbB.toString());
                }
                return;
            }
        }
        ArrayList arrayList = new ArrayList(i3);
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = i2 + i4;
            if (i5 < this.srcList.size()) {
                arrayList.add(convert(this.srcList.get(i5)));
            } else if (Env.isDebug()) {
                StringBuilder sbB2 = b.b(i2, "onItemRangeInserted out of size. positionStart: ", i, " distOffset: ", " itemCount: ");
                sbB2.append(i3);
                sbB2.append(" listSize: ");
                sbB2.append(this.srcList.size());
                throw new IllegalArgumentException(sbB2.toString());
            }
        }
        this.distList.addAll(i2 + i, arrayList);
    }

    public void onItemRangeRemoved(k<SRC> kVar, @IntRange(from = 0) int i, int i2, int i3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1655763812")) {
            iSurgeon.surgeon$dispatch("-1655763812", new Object[]{this, kVar, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
            return;
        }
        if (i3 <= 1) {
            int i4 = i2 + i;
            if (i4 >= 0 && i4 < this.distList.size()) {
                this.distList.remove(i4);
                return;
            } else {
                if (Env.isDebug()) {
                    StringBuilder sbB = b.b(i2, "onItemRangeInserted out of size. positionStart: ", i, " distOffset: ", " itemCount: ");
                    sbB.append(i3);
                    sbB.append(" listSize: ");
                    sbB.append(this.srcList.size());
                    throw new IllegalArgumentException(sbB.toString());
                }
                return;
            }
        }
        int i5 = i2 + i;
        int i6 = i5 + i3;
        if (i5 < 0 || i6 > this.distList.size()) {
            if (Env.isDebug()) {
                StringBuilder sbB2 = b.b(i2, "onItemRangeInserted out of size. positionStart: ", i, " distOffset: ", " itemCount: ");
                sbB2.append(i3);
                sbB2.append(" listSize: ");
                sbB2.append(this.srcList.size());
                throw new IllegalArgumentException(sbB2.toString());
            }
            return;
        }
        List<DIST> list = this.distList;
        if (list instanceof ObservableTransmitList) {
            ((ObservableTransmitList) list).removeRange(i5, i6);
        } else {
            if (this.transitive) {
                throw new IllegalStateException("not support transitive. please check distList.");
            }
            ArrayList arrayList = new ArrayList(i3);
            arrayList.addAll(this.distList.subList(i5, i6));
            this.distList.removeAll(arrayList);
        }
    }
}
