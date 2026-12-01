package androidx.appcompat.view.menu;

import android.content.Context;
import android.os.Parcelable;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public interface MenuPresenter {

    public interface Callback {
        void onCloseMenu(@NonNull b bVar, boolean z12);

        boolean onOpenSubMenu(@NonNull b bVar);
    }

    boolean collapseItemActionView(b bVar, MenuItemImpl menuItemImpl);

    boolean expandItemActionView(b bVar, MenuItemImpl menuItemImpl);

    boolean flagActionItems();

    int getId();

    MenuView getMenuView(ViewGroup viewGroup);

    void initForMenu(Context context, b bVar);

    void onCloseMenu(b bVar, boolean z12);

    void onRestoreInstanceState(Parcelable parcelable);

    Parcelable onSaveInstanceState();

    boolean onSubMenuSelected(d dVar);

    void setCallback(Callback callback);

    void updateMenuView(boolean z12);
}
