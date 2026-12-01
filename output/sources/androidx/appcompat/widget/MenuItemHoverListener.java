package androidx.appcompat.widget;

import android.view.MenuItem;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public interface MenuItemHoverListener {
    void onItemHoverEnter(@NonNull androidx.appcompat.view.menu.b bVar, @NonNull MenuItem menuItem);

    void onItemHoverExit(@NonNull androidx.appcompat.view.menu.b bVar, @NonNull MenuItem menuItem);
}
