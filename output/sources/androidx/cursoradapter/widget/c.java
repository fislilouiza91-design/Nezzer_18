package androidx.cursoradapter.widget;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class c extends a {
    private int mDropDownLayout;
    private LayoutInflater mInflater;
    private int mLayout;

    @Deprecated
    public c(Context context, int i12, Cursor cursor) {
        super(context, cursor);
        this.mDropDownLayout = i12;
        this.mLayout = i12;
        this.mInflater = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // androidx.cursoradapter.widget.a
    public View newDropDownView(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.mInflater.inflate(this.mDropDownLayout, viewGroup, false);
    }

    @Override // androidx.cursoradapter.widget.a
    public View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.mInflater.inflate(this.mLayout, viewGroup, false);
    }

    public void setDropDownViewResource(int i12) {
        this.mDropDownLayout = i12;
    }

    public void setViewResource(int i12) {
        this.mLayout = i12;
    }

    @Deprecated
    public c(Context context, int i12, Cursor cursor, boolean z12) {
        super(context, cursor, z12);
        this.mDropDownLayout = i12;
        this.mLayout = i12;
        this.mInflater = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    public c(Context context, int i12, Cursor cursor, int i13) {
        super(context, cursor, i13);
        this.mDropDownLayout = i12;
        this.mLayout = i12;
        this.mInflater = (LayoutInflater) context.getSystemService("layout_inflater");
    }
}
