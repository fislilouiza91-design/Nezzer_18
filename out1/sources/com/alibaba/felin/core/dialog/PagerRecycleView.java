package com.alibaba.felin.core.dialog;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class PagerRecycleView extends RecyclerView {

    public class a extends RecyclerView.ViewHolder implements View.OnClickListener {
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }

    public class b extends RecyclerView.Adapter<a> {
        public b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemCount() {
            PagerRecycleView.access$000(PagerRecycleView.this);
            return 0;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i10) {
            PagerRecycleView.access$000(PagerRecycleView.this);
            throw null;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
            View viewInflate = LayoutInflater.from(PagerRecycleView.this.getContext()).inflate(2131559398, viewGroup, false);
            a aVar = new a(viewInflate);
            viewInflate.setOnClickListener(aVar);
            return aVar;
        }
    }

    public PagerRecycleView(Context context) {
        super(context);
    }

    public static /* synthetic */ ri.b access$000(PagerRecycleView pagerRecycleView) {
        pagerRecycleView.getClass();
        return null;
    }

    public void setPageIndexAndAdapter(int i10, ri.b bVar) {
        setAdapter(new b());
    }

    public PagerRecycleView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public PagerRecycleView(Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
