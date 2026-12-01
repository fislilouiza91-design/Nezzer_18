package com.alibaba.felin.optional.dialog;

import android.view.ViewTreeObserver;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MaterialDialog f10545a;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f10546a;

        public a(int i10) {
            this.f10546a = i10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            g gVar = g.this;
            gVar.f10545a.f10483d.requestFocus();
            gVar.f10545a.f10483d.setSelection(this.f10546a);
        }
    }

    public g(MaterialDialog materialDialog) {
        this.f10545a = materialDialog;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int iIntValue;
        MaterialDialog materialDialog = this.f10545a;
        materialDialog.f10483d.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        MaterialDialog.ListType listType = materialDialog.f10496q;
        MaterialDialog.ListType listType2 = MaterialDialog.ListType.SINGLE;
        if (listType == listType2 || listType == MaterialDialog.ListType.MULTI) {
            MaterialDialog.b bVar = materialDialog.f10482c;
            if (listType == listType2) {
                iIntValue = bVar.f10525z;
                if (iIntValue < 0) {
                    return;
                }
            } else {
                Integer[] numArr = bVar.A;
                if (numArr == null || numArr.length == 0) {
                    return;
                }
                List listAsList = Arrays.asList(numArr);
                Collections.sort(listAsList);
                iIntValue = ((Integer) listAsList.get(0)).intValue();
            }
            if (materialDialog.f10483d.getLastVisiblePosition() < iIntValue) {
                int lastVisiblePosition = iIntValue - ((materialDialog.f10483d.getLastVisiblePosition() - materialDialog.f10483d.getFirstVisiblePosition()) / 2);
                materialDialog.f10483d.post(new a(lastVisiblePosition >= 0 ? lastVisiblePosition : 0));
            }
        }
    }
}
