package androidx.core.widget;

import android.widget.ListView;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RequiresApi(19)
public final class k {
    @DoNotInline
    public static boolean a(ListView listView, int i12) {
        return listView.canScrollList(i12);
    }

    @DoNotInline
    public static void b(ListView listView, int i12) {
        listView.scrollListBy(i12);
    }
}
