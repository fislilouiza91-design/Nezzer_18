package androidx.databinding;

import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface k<T> extends List<T> {

    public static abstract class a<T extends k> {
        public abstract void onChanged(T t7);

        public abstract void onItemRangeChanged(T t7, int i12, int i13);

        public abstract void onItemRangeInserted(T t7, int i12, int i13);

        public abstract void onItemRangeMoved(T t7, int i12, int i13, int i14);

        public abstract void onItemRangeRemoved(T t7, int i12, int i13);
    }

    void addOnListChangedCallback(a<? extends k<T>> aVar);

    void removeOnListChangedCallback(a<? extends k<T>> aVar);
}
