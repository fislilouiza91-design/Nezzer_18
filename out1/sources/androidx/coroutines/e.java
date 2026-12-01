package androidx.coroutines;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public abstract class e {
    @NonNull
    public List<e> collectDependencies() {
        return Collections.EMPTY_LIST;
    }

    public abstract String convertBrIdToString(int i10);

    public abstract ViewDataBinding getDataBinder(f fVar, View view, int i10);

    public abstract ViewDataBinding getDataBinder(f fVar, View[] viewArr, int i10);

    public abstract int getLayoutId(String str);
}
