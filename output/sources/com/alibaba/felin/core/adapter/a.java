package com.alibaba.felin.core.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class a<T> extends BaseAdapter {
    protected Context mContext;
    protected List<T> mData = new ArrayList();
    protected LayoutInflater mInflater;

    public a(Context context) {
        this.mContext = context;
        try {
            this.mInflater = (LayoutInflater) context.getSystemService("layout_inflater");
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    public void addItem(T t7) {
        addItem((Object) t7, true);
    }

    public void addItemsToHead(List<T> list) {
        this.mData.addAll(0, list);
        notifyDataSetChanged();
    }

    public void addItemsToTail(List<T> list) {
        this.mData.addAll(list);
        notifyDataSetChanged();
    }

    public void clearItems() {
        clearItems(true);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.mData.size();
    }

    public List<T> getData() {
        return this.mData;
    }

    @Override // android.widget.Adapter
    public T getItem(int i12) {
        if (i12 < this.mData.size()) {
            return this.mData.get(i12);
        }
        return null;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i12) {
        return i12;
    }

    @Override // android.widget.Adapter
    public abstract View getView(int i12, View view, ViewGroup viewGroup);

    public T removeItem(int i12) {
        return removeItem(i12, true);
    }

    public void setData(List<T> list) {
        this.mData = list;
    }

    public void addItem(T t7, boolean z12) {
        this.mData.add(t7);
        if (z12) {
            notifyDataSetChanged();
        }
    }

    public void clearItems(boolean z12) {
        this.mData.clear();
        if (z12) {
            notifyDataSetChanged();
        }
    }

    public T removeItem(int i12, boolean z12) {
        if (i12 >= this.mData.size()) {
            return null;
        }
        T tRemove = this.mData.remove(i12);
        if (z12) {
            notifyDataSetChanged();
        }
        return tRemove;
    }

    public void addItem(int i12, T t7) {
        addItem(i12, t7, true);
    }

    public void addItem(int i12, T t7, boolean z12) {
        this.mData.add(i12, t7);
        if (z12) {
            notifyDataSetChanged();
        }
    }
}
