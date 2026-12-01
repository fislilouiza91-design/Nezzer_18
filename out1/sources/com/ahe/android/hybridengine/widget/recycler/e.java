package com.ahe.android.hybridengine.widget.recycler;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface e {
    boolean a(int i10);

    void c(RecyclerView.ViewHolder viewHolder, int i10);

    int d(int i10);

    int f(int i10);

    int getItemViewType(int i10);

    boolean j(int i10);

    List<Integer> m();

    void o(int i10, boolean z10);

    RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10);
}
