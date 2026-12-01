package com.aliexpress.android.moduleaidetail.ui.bottombar;

import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface f0 {

    public static final class a {
        public static /* synthetic */ void a(f0 f0Var, String str, String str2, int i12) {
            if ((i12 & 4) != 0) {
                str2 = null;
            }
            f0Var.a(str, str2, kotlin.collections.i0.e());
        }
    }

    void a(@NotNull String str, @Nullable String str2, @NotNull Map map);

    void b(@NotNull String str, @Nullable String str2, @NotNull Map map);
}
