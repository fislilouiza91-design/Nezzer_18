package uo1;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.AdapterListUpdateCallback;
import androidx.recyclerview.widget.BatchingListUpdateCallback;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public LinkedList a;

    /* JADX INFO: renamed from: uo1.a$a, reason: collision with other inner class name */
    public static class C0133a {
        public final int a;
        public final int b;
        public final int c;

        @Nullable
        public final Object d;

        public C0133a(int i, int i2, int i3, @Nullable Object obj) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = obj;
        }
    }

    public final a a(int i, @Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1017216025")) {
            return (a) iSurgeon.surgeon$dispatch("1017216025", new Object[]{this, Integer.valueOf(i), 1, obj});
        }
        if (this.a == null) {
            this.a = new LinkedList();
        }
        this.a.add(new C0133a(4, i, 1, obj));
        return this;
    }

    public final a b(@NonNull DiffUtil.DiffResult diffResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-733951037")) {
            return (a) iSurgeon.surgeon$dispatch("-733951037", new Object[]{this, diffResult});
        }
        if (this.a == null) {
            this.a = new LinkedList();
        }
        this.a.add(new C0133a(5, 0, 0, diffResult));
        return this;
    }

    public final void c(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-48474353")) {
            return;
        }
        if (this.a == null) {
            this.a = new LinkedList();
        }
        this.a.add(new C0133a(1, i, 1, null));
    }

    public final a d(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "728687137")) {
            return (a) iSurgeon.surgeon$dispatch("728687137", new Object[]{this, Integer.valueOf(i), 1});
        }
        if (this.a == null) {
            this.a = new LinkedList();
        }
        this.a.add(new C0133a(2, i, 1, null));
        return this;
    }

    public final void e(@NonNull RecyclerView.Adapter<?> adapter) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1534980524")) {
            iSurgeon.surgeon$dispatch("1534980524", new Object[]{this, adapter});
            return;
        }
        AdapterListUpdateCallback adapterListUpdateCallback = new AdapterListUpdateCallback(adapter);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1913608943")) {
            iSurgeon2.surgeon$dispatch("1913608943", new Object[]{this, adapterListUpdateCallback});
            return;
        }
        LinkedList<C0133a> linkedList = this.a;
        if (linkedList == null || linkedList.isEmpty()) {
            return;
        }
        BatchingListUpdateCallback batchingListUpdateCallback = new BatchingListUpdateCallback(adapterListUpdateCallback);
        for (C0133a c0133a : linkedList) {
            int i = c0133a.a;
            int i2 = c0133a.c;
            int i3 = c0133a.b;
            if (i == 1) {
                batchingListUpdateCallback.onInserted(i3, i2);
            } else if (i == 2) {
                batchingListUpdateCallback.onRemoved(i3, i2);
            } else if (i != 3) {
                Object obj = c0133a.d;
                if (i == 4) {
                    batchingListUpdateCallback.onChanged(i3, i2, obj);
                } else if (i == 5 && (obj instanceof DiffUtil.DiffResult)) {
                    ((DiffUtil.DiffResult) obj).dispatchUpdatesTo(batchingListUpdateCallback);
                }
            } else {
                batchingListUpdateCallback.onMoved(i3, i2);
            }
        }
        batchingListUpdateCallback.dispatchLastEvent();
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1511415277")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1511415277", new Object[]{this})).booleanValue();
        }
        LinkedList linkedList = this.a;
        return (linkedList == null || linkedList.isEmpty()) ? false : true;
    }
}
