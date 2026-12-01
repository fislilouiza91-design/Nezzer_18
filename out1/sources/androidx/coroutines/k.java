package androidx.coroutines;

import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface k<T> extends List<T> {

    public static abstract class a<T extends k> {
        public abstract void onChanged(T t7);

        public abstract void onItemRangeChanged(T t7, int i10, int i11);

        public abstract void onItemRangeInserted(T t7, int i10, int i11);

        public abstract void onItemRangeMoved(T t7, int i10, int i11, int i12);

        public abstract void onItemRangeRemoved(T t7, int i10, int i11);
    }

    void addOnListChangedCallback(a<? extends k<T>> aVar);

    void removeOnListChangedCallback(a<? extends k<T>> aVar);
}
