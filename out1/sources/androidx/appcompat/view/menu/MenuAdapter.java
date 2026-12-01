package androidx.appcompat.view.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.annotation.RestrictTo;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class MenuAdapter extends BaseAdapter {
    b mAdapterMenu;
    private int mExpandedIndex = -1;
    private boolean mForceShowIcon;
    private final LayoutInflater mInflater;
    private final int mItemLayoutRes;
    private final boolean mOverflowOnly;

    public MenuAdapter(b bVar, LayoutInflater layoutInflater, boolean z10, int i10) {
        this.mOverflowOnly = z10;
        this.mInflater = layoutInflater;
        this.mAdapterMenu = bVar;
        this.mItemLayoutRes = i10;
        findExpandedIndex();
    }

    public void findExpandedIndex() {
        b bVar = this.mAdapterMenu;
        MenuItemImpl menuItemImpl = bVar.f731v;
        if (menuItemImpl != null) {
            bVar.j();
            ArrayList<MenuItemImpl> arrayList = bVar.f719j;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (arrayList.get(i10) == menuItemImpl) {
                    this.mExpandedIndex = i10;
                    return;
                }
            }
        }
        this.mExpandedIndex = -1;
    }

    public b getAdapterMenu() {
        return this.mAdapterMenu;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList<MenuItemImpl> arrayListM;
        if (this.mOverflowOnly) {
            b bVar = this.mAdapterMenu;
            bVar.j();
            arrayListM = bVar.f719j;
        } else {
            arrayListM = this.mAdapterMenu.m();
        }
        return this.mExpandedIndex < 0 ? arrayListM.size() : arrayListM.size() - 1;
    }

    public boolean getForceShowIcon() {
        return this.mForceShowIcon;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return i10;
    }

    @Override // android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.mInflater.inflate(this.mItemLayoutRes, viewGroup, false);
        }
        int groupId = getItem(i10).getGroupId();
        int i11 = i10 - 1;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        listMenuItemView.setGroupDividerEnabled(this.mAdapterMenu.n() && groupId != (i11 >= 0 ? getItem(i11).getGroupId() : groupId));
        MenuView.ItemView itemView = (MenuView.ItemView) view;
        if (this.mForceShowIcon) {
            listMenuItemView.setForceShowIcon(true);
        }
        itemView.initialize(getItem(i10), 0);
        return view;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        findExpandedIndex();
        super.notifyDataSetChanged();
    }

    public void setForceShowIcon(boolean z10) {
        this.mForceShowIcon = z10;
    }

    @Override // android.widget.Adapter
    public MenuItemImpl getItem(int i10) {
        ArrayList<MenuItemImpl> arrayListM;
        if (this.mOverflowOnly) {
            b bVar = this.mAdapterMenu;
            bVar.j();
            arrayListM = bVar.f719j;
        } else {
            arrayListM = this.mAdapterMenu.m();
        }
        int i11 = this.mExpandedIndex;
        if (i11 >= 0 && i10 >= i11) {
            i10++;
        }
        return arrayListM.get(i10);
    }
}
