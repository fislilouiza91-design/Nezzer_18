package com.lazada.msg.ui.model;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000*\u0004\b\u0000\u0010\u00012\u0012\u0012\u0004\u0012\u00028\u00000\u0002j\b\u0012\u0004\u0012\u00028\u0000`\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\t\b\u0016¢\u0006\u0004\b\u0006\u0010\bB\u0019\b\u0016\u0012\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\t¢\u0006\u0004\b\u0006\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/lazada/msg/ui/model/IMArrayList;", "T", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "", "initialCapacity", "<init>", "(I)V", "()V", "", "c", "(Ljava/util/Collection;)V", "fromIndex", "toIndex", "Lkotlin/l;", "removeRange", "(II)V", "", "isRefresh", "Z", "msg-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class IMArrayList<T> extends ArrayList<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JvmField
    public boolean isRefresh;

    public IMArrayList(int i) {
        super(i);
    }

    public /* bridge */ int getSize() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-595722357") ? ((Integer) iSurgeon.surgeon$dispatch("-595722357", new Object[]{this})).intValue() : super.size();
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ T remove(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1791038470") ? (T) iSurgeon.surgeon$dispatch("1791038470", new Object[]{this, Integer.valueOf(i)}) : (T) removeAt(i);
    }

    public /* bridge */ Object removeAt(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2130819821") ? iSurgeon.surgeon$dispatch("-2130819821", new Object[]{this, Integer.valueOf(i)}) : super.remove(i);
    }

    @Override // java.util.ArrayList, java.util.AbstractList
    public void removeRange(int fromIndex, int toIndex) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1672816534")) {
            iSurgeon.surgeon$dispatch("1672816534", new Object[]{this, Integer.valueOf(fromIndex), Integer.valueOf(toIndex)});
        } else {
            super.removeRange(fromIndex, toIndex);
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1584091635") ? ((Integer) iSurgeon.surgeon$dispatch("-1584091635", new Object[]{this})).intValue() : getSize();
    }

    public IMArrayList() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMArrayList(@NotNull Collection<? extends T> collection) {
        super(collection);
        i.f(collection, "c");
    }
}
