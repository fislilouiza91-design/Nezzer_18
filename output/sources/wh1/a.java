package wh1;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.c;
import com.google.android.datatransport.Priority;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseArray<Priority> f72098a = new SparseArray<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap<Priority, Integer> f72099b;

    static {
        HashMap<Priority, Integer> map = new HashMap<>();
        f72099b = map;
        map.put(Priority.DEFAULT, 0);
        map.put(Priority.VERY_LOW, 1);
        map.put(Priority.HIGHEST, 2);
        for (Priority priority : map.keySet()) {
            f72098a.append(f72099b.get(priority).intValue(), priority);
        }
    }

    public static int a(@NonNull Priority priority) {
        Integer num = f72099b.get(priority);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + priority);
    }

    @NonNull
    public static Priority b(int i12) {
        Priority priority = f72098a.get(i12);
        if (priority != null) {
            return priority;
        }
        throw new IllegalArgumentException(c.a(i12, "Unknown Priority for value "));
    }
}
