package nz;

import android.content.Context;
import android.view.View;
import java.util.Map;
import kotlin.collections.i0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface a {

    /* JADX INFO: renamed from: nz.a$a, reason: collision with other inner class name */
    public static final class C0804a {
        public static /* synthetic */ boolean a(a aVar, Map map, int i12) {
            if ((i12 & 1) != 0) {
                map = i0.e();
            }
            return aVar.b(map);
        }
    }

    boolean b(@NotNull Map map);

    @NotNull
    View c(@NotNull Context context);
}
