package cj;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface b<VH extends RecyclerView.ViewHolder, T> {
    void a(RecyclerView.ViewHolder viewHolder, Object obj);

    VH b(LayoutInflater layoutInflater, ViewGroup viewGroup);
}
