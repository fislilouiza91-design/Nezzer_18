package xh;

import android.content.Context;
import com.taobao.orange.OrangeConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface c {

    public static final class a {
        @Nullable
        public static String a(@NotNull String str, @NotNull zg0.d dVar) {
            String customConfig = OrangeConfig.getInstance().getCustomConfig(str, (String) null);
            OrangeConfig.getInstance().registerListener(new String[]{str}, new d(str, dVar), true);
            return customConfig;
        }
    }

    void init(@NotNull Context context);
}
