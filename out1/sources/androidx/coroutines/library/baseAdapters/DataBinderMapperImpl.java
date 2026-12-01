package androidx.coroutines.library.baseAdapters;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.coroutines.ViewDataBinding;
import androidx.coroutines.e;
import androidx.coroutines.f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class DataBinderMapperImpl extends e {
    private static final SparseIntArray INTERNAL_LAYOUT_ID_LOOKUP = new SparseIntArray(0);

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final SparseArray<String> f2253a;

        static {
            SparseArray<String> sparseArray = new SparseArray<>(1);
            f2253a = sparseArray;
            sparseArray.put(0, "_all");
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final HashMap<String, Integer> f2254a = new HashMap<>(0);
    }

    @Override // androidx.coroutines.e
    public List<e> collectDependencies() {
        return new ArrayList(0);
    }

    @Override // androidx.coroutines.e
    public String convertBrIdToString(int i10) {
        return a.f2253a.get(i10);
    }

    @Override // androidx.coroutines.e
    public ViewDataBinding getDataBinder(f fVar, View view, int i10) {
        if (INTERNAL_LAYOUT_ID_LOOKUP.get(i10) <= 0 || view.getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }

    @Override // androidx.coroutines.e
    public int getLayoutId(String str) {
        Integer num;
        if (str == null || (num = b.f2254a.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }

    @Override // androidx.coroutines.e
    public ViewDataBinding getDataBinder(f fVar, View[] viewArr, int i10) {
        if (viewArr == null || viewArr.length == 0 || INTERNAL_LAYOUT_ID_LOOKUP.get(i10) <= 0 || viewArr[0].getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }
}
