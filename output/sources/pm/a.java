package pm;

import android.app.Activity;
import android.content.Context;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface a {
    void initApplication(@NotNull Context context);

    void logout();

    void snsAuthLogin(@Nullable Activity activity, @Nullable im.a aVar);
}
