package androidx.databinding;

import androidx.annotation.Nullable;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ObservableField<T> extends b implements Serializable {
    static final long serialVersionUID = 1;
    private T mValue;

    public ObservableField(T t7) {
        this.mValue = t7;
    }

    @Nullable
    public T get() {
        return this.mValue;
    }

    public void set(T t7) {
        if (t7 != this.mValue) {
            this.mValue = t7;
            notifyChange();
        }
    }

    public ObservableField() {
    }

    public ObservableField(j... jVarArr) {
        super(jVarArr);
    }
}
