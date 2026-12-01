package as;

import android.graphics.Bitmap;
import android.webkit.ConsoleMessage;
import android.webkit.PermissionRequest;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface d {
    void a(@NotNull g gVar, @Nullable String str);

    void b(@Nullable PermissionRequest permissionRequest);

    void c(@NotNull g gVar, @Nullable Bitmap bitmap);

    boolean d(@Nullable ConsoleMessage consoleMessage);

    void m(@NotNull g gVar, int i12);
}
