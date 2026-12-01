package com.google.android.material.navigation;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.view.menu.d;
import com.google.android.material.internal.ParcelableSparseArray;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class NavigationBarPresenter implements MenuPresenter {
    public NavigationBarMenuView a;
    public boolean b;
    public int c;

    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public int a;

        @Nullable
        public ParcelableSparseArray b;

        public static class a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            @NonNull
            public final SavedState createFromParcel(@NonNull Parcel parcel) {
                SavedState savedState = new SavedState();
                savedState.a = parcel.readInt();
                savedState.b = (ParcelableSparseArray) parcel.readParcelable(SavedState.class.getClassLoader());
                return savedState;
            }

            @Override // android.os.Parcelable.Creator
            @NonNull
            public final SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NonNull Parcel parcel, int i) {
            parcel.writeInt(this.a);
            parcel.writeParcelable(this.b, 0);
        }
    }

    public final boolean collapseItemActionView(@Nullable androidx.appcompat.view.menu.b bVar, @Nullable MenuItemImpl menuItemImpl) {
        return false;
    }

    public final boolean expandItemActionView(@Nullable androidx.appcompat.view.menu.b bVar, @Nullable MenuItemImpl menuItemImpl) {
        return false;
    }

    public final boolean flagActionItems() {
        return false;
    }

    public final int getId() {
        return this.c;
    }

    @Nullable
    public final MenuView getMenuView(@Nullable ViewGroup viewGroup) {
        return this.a;
    }

    public final void initForMenu(@NonNull Context context, @NonNull androidx.appcompat.view.menu.b bVar) {
        this.a.initialize(bVar);
    }

    public final void onCloseMenu(@Nullable androidx.appcompat.view.menu.b bVar, boolean z) {
    }

    public final void onRestoreInstanceState(@NonNull Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.a.tryRestoreSelectedItemId(savedState.a);
            this.a.setBadgeDrawables(com.google.android.material.badge.a.b(this.a.getContext(), savedState.b));
        }
    }

    @NonNull
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState();
        savedState.a = this.a.getSelectedItemId();
        savedState.b = com.google.android.material.badge.a.c(this.a.getBadgeDrawables());
        return savedState;
    }

    public final boolean onSubMenuSelected(@Nullable d dVar) {
        return false;
    }

    public final void setCallback(@Nullable MenuPresenter.Callback callback) {
    }

    public final void updateMenuView(boolean z) {
        if (this.b) {
            return;
        }
        if (z) {
            this.a.buildMenuView();
        } else {
            this.a.updateMenuView();
        }
    }
}
