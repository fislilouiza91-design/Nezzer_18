package androidx.recyclerview.widget;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AEViewHolderHelper {
    @Nullable
    public static RecyclerView.ViewHolder findParentViewHolder(@NonNull RecyclerView.ViewHolder viewHolder) {
        View ownerRecyclerView = getOwnerRecyclerView(viewHolder);
        if (ownerRecyclerView == null) {
            return null;
        }
        Object parent = ownerRecyclerView.getParent();
        while (true) {
            View view = (View) parent;
            View view2 = ownerRecyclerView;
            ownerRecyclerView = view;
            if (ownerRecyclerView == null) {
                return null;
            }
            if (ownerRecyclerView instanceof RecyclerView) {
                return ((RecyclerView) ownerRecyclerView).getChildViewHolder(view2);
            }
            parent = ownerRecyclerView.getParent();
        }
    }

    @Nullable
    public static RecyclerView.ViewHolder findViewHolder(@NonNull View view) {
        Object parent = view.getParent();
        while (true) {
            View view2 = (View) parent;
            View view3 = view;
            view = view2;
            if (view == null) {
                return null;
            }
            if (view instanceof RecyclerView) {
                return ((RecyclerView) view).getChildViewHolder(view3);
            }
            parent = view.getParent();
        }
    }

    @Nullable
    public static RecyclerView.Adapter<?> getOwnerAdapter(@NonNull RecyclerView.ViewHolder viewHolder) {
        RecyclerView ownerRecyclerView = getOwnerRecyclerView(viewHolder);
        if (ownerRecyclerView == null) {
            return null;
        }
        return ownerRecyclerView.getAdapter();
    }

    @Nullable
    public static RecyclerView getOwnerRecyclerView(@NonNull RecyclerView.ViewHolder viewHolder) {
        return viewHolder.mOwnerRecyclerView;
    }
}
