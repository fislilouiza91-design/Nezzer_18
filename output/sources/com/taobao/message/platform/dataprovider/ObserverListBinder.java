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

    public void enableTransitive(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1613404728")) {
            iSurgeon.surgeon$dispatch("-1613404728", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.transitive = z12;
        }
    }

    @Override // androidx.databinding.k.a
    public void onChanged(k<SRC> kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-845496763")) {
            iSurgeon.surgeon$dispatch("-845496763", new Object[]{this, kVar});
        } else if (Env.isDebug()) {
            throw new IllegalStateException("onChanged not support");
        }
    }

    @Override // androidx.databinding.k.a
    public void onItemRangeChanged(k<SRC> kVar, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1882296165")) {
            iSurgeon.surgeon$dispatch("-1882296165", new Object[]{this, kVar, Integer.valueOf(i12), Integer.valueOf(i13)});
        } else {
            onItemRangeChanged(kVar, 0, i12, i13);
        }
    }

    @Override // androidx.databinding.k.a
    public void onItemRangeInserted(k<SRC> kVar, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1308559789")) {
            iSurgeon.surgeon$dispatch("-1308559789", new Object[]{this, kVar, Integer.valueOf(i12), Integer.valueOf(i13)});
        } else {
            onItemRangeInserted(kVar, 0, i12, i13);
        }
    }

    @Override // androidx.databinding.k.a
    public void onItemRangeMoved(k<SRC> kVar, int i12, int i13, int i14) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "103328489")) {
            iSurgeon.surgeon$dispatch("103328489", new Object[]{this, kVar, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)});
        } else if (Env.isDebug()) {
            throw new IllegalStateException("onItemRangeMoved not support");
        }
    }

    @Override // androidx.databinding.k.a
    public void onItemRangeRemoved(k<SRC> kVar, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "639323975")) {
            iSurgeon.surgeon$dispatch("639323975", new Object[]{this, kVar, Integer.valueOf(i12), Integer.valueOf(i13)});
        } else {
            onItemRangeRemoved(kVar, 0, i12, i13);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void onItemRangeChanged(k<SRC> kVar, @IntRange(from = 0) int i12, int i13, int i14) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1778390472")) {
            iSurgeon.surgeon$dispatch("1778390472", new Object[]{this, kVar, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)});
            return;
        }
        for (int i15 = 0; i15 < i14; i15++) {
            int i16 = i13 + i15;
            int i17 = i16 + i12;
            if (i16 >= 0 && i16 < this.srcList.size() && i17 < this.distList.size()) {
                this.distList.set(i17, convert(this.srcList.get(i16)));
            } else if (Env.isDebug()) {
                StringBuilder sbB = b.b(i12, "onItemRangeChanged out of size. distOffset: ", i13, " positionStart: ", " itemCount: ");
                sbB.append(i14);
                sbB.append(" listSize: ");
                sbB.append(this.srcList.size());
                throw new IllegalArgumentException(sbB.toString());
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void onItemRangeInserted(k<SRC> kVar, @IntRange(from = 0) int i12, int i13, int i14) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1910618352")) {
            iSurgeon.surgeon$dispatch("-1910618352", new Object[]{this, kVar, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)});
            return;
        }
        if (i14 <= 1) {
            if (i13 < this.srcList.size()) {
                this.distList.add(i12 + i13, convert(this.srcList.get(i13)));
                return;
            } else {
                if (Env.isDebug()) {
                    StringBuilder sbB = b.b(i13, "onItemRangeInserted out of size. positionStart: ", i12, " distOffset: ", " itemCount: ");
                    sbB.append(i14);
                    sbB.append(" listSize: ");
                    sbB.append(this.srcList.size());
                    throw new IllegalArgumentException(sbB.toString());
                }
                return;
            }
        }
        ArrayList arrayList = new ArrayList(i14);
        for (int i15 = 0; i15 < i14; i15++) {
            int i16 = i13 + i15;
            if (i16 < this.srcList.size()) {
                arrayList.add(convert(this.srcList.get(i16)));
            } else if (Env.isDebug()) {
                StringBuilder sbB2 = b.b(i13, "onItemRangeInserted out of size. positionStart: ", i12, " distOffset: ", " itemCount: ");
                sbB2.append(i14);
                sbB2.append(" listSize: ");
                sbB2.append(this.srcList.size());
                throw new IllegalArgumentException(sbB2.toString());
            }
        }
        this.distList.addAll(i13 + i12, arrayList);
    }

    public void onItemRangeRemoved(k<SRC> kVar, @IntRange(from = 0) int i12, int i13, int i14) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1655763812")) {
            iSurgeon.surgeon$dispatch("-1655763812", new Object[]{this, kVar, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)});
            return;
        }
        if (i14 <= 1) {
            int i15 = i13 + i12;
            if (i15 >= 0 && i15 < this.distList.size()) {
                this.distList.remove(i15);
                return;
            } else {
                if (Env.isDebug()) {
                    StringBuilder sbB = b.b(i13, "onItemRangeInserted out of size. positionStart: ", i12, " distOffset: ", " itemCount: ");
                    sbB.append(i14);
                    sbB.append(" listSize: ");
                    sbB.append(this.srcList.size());
                    throw new IllegalArgumentException(sbB.toString());
                }
                return;
            }
        }
        int i16 = i13 + i12;
        int i17 = i16 + i14;
        if (i16 < 0 || i17 > this.distList.size()) {
            if (Env.isDebug()) {
                StringBuilder sbB2 = b.b(i13, "onItemRangeInserted out of size. positionStart: ", i12, " distOffset: ", " itemCount: ");
                sbB2.append(i14);
                sbB2.append(" listSize: ");
                sbB2.append(this.srcList.size());
                throw new IllegalArgumentException(sbB2.toString());
            }
            return;
        }
        List<DIST> list = this.distList;
        if (list instanceof ObservableTransmitList) {
            ((ObservableTransmitList) list).removeRange(i16, i17);
        } else {
            if (this.transitive) {
                throw new IllegalStateException("not support transitive. please check distList.");
            }
            ArrayList arrayList = new ArrayList(i14);
            arrayList.addAll(this.distList.subList(i16, i17));
            this.distList.removeAll(arrayList);
        }
    }
}
