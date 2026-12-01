package vo1;

import androidx.annotation.Nullable;
import com.lazada.msg.ui.model.ContentDiffer;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class a {
    @Nullable
    public static Object a(ContentDiffer contentDiffer, @Nullable Object obj) {
        return null;
    }

    public static boolean b(@Nullable List<? extends ContentDiffer> list, @Nullable List<? extends ContentDiffer> list2) {
        boolean z = true;
        if (list == list2) {
            return true;
        }
        if (list != null && list2 != null) {
            try {
                int size = list.size();
                if (size != list2.size()) {
                    z = false;
                }
                if (z) {
                    for (int i = 0; i < size; i++) {
                        if (!list.get(i).contentEquals(list2.get(i))) {
                            return false;
                        }
                    }
                }
                return z;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return false;
    }
}
