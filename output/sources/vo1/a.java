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
        boolean z12 = true;
        if (list == list2) {
            return true;
        }
        if (list != null && list2 != null) {
            try {
                int size = list.size();
                if (size != list2.size()) {
                    z12 = false;
                }
                if (z12) {
                    for (int i12 = 0; i12 < size; i12++) {
                        if (!list.get(i12).contentEquals(list2.get(i12))) {
                            return false;
                        }
                    }
                }
                return z12;
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
        return false;
    }
}
