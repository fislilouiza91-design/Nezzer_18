package com.alibaba.felin.optional.dialog;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ListView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class PickerListView extends ListView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaterialPickerViewDialog f10534a;

    public PickerListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.widget.ListView, android.widget.AbsListView
    public void layoutChildren() {
        super.layoutChildren();
        MaterialPickerViewDialog materialPickerViewDialog = this.f10534a;
        if (materialPickerViewDialog != null) {
            materialPickerViewDialog.getClass();
        }
    }

    public void setCallback(MaterialPickerViewDialog materialPickerViewDialog) {
        this.f10534a = materialPickerViewDialog;
    }
}
