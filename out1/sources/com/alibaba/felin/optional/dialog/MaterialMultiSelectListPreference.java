package com.alibaba.felin.optional.dialog;

import android.annotation.TargetApi;
import android.app.Dialog;
import android.os.Bundle;
import android.preference.MultiSelectListPreference;
import android.preference.PreferenceManager;
import android.view.View;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@TargetApi(11)
public class MaterialMultiSelectListPreference extends MultiSelectListPreference {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaterialDialog f10530a;

    public class a {
        public a() {
        }
    }

    @Override // android.preference.DialogPreference
    public final Dialog getDialog() {
        return this.f10530a;
    }

    @Override // android.preference.DialogPreference, android.preference.PreferenceManager.OnActivityDestroyListener
    public final void onActivityDestroy() {
        super.onActivityDestroy();
        MaterialDialog materialDialog = this.f10530a;
        if (materialDialog == null || !materialDialog.isShowing()) {
            return;
        }
        this.f10530a.dismiss();
    }

    @Override // android.preference.MultiSelectListPreference
    public final void setEntries(CharSequence[] charSequenceArr) {
        super.setEntries(charSequenceArr);
        MaterialDialog materialDialog = this.f10530a;
        if (materialDialog != null) {
            materialDialog.d(charSequenceArr);
        }
    }

    @Override // android.preference.DialogPreference
    public final void showDialog(Bundle bundle) {
        ArrayList arrayList = new ArrayList();
        for (String str : getValues()) {
            if (findIndexOfValue(str) >= 0) {
                arrayList.add(Integer.valueOf(findIndexOfValue(str)));
            }
        }
        MaterialDialog.b bVar = new MaterialDialog.b(null);
        bVar.f10501b = getDialogTitle();
        bVar.f10509j = getDialogMessage();
        bVar.E = getDialogIcon();
        bVar.f10512m = getNegativeButtonText();
        bVar.f10511l = getPositiveButtonText();
        bVar.f10510k = getEntries();
        Integer[] numArr = (Integer[]) arrayList.toArray(new Integer[arrayList.size()]);
        a aVar = new a();
        bVar.A = numArr;
        bVar.f10519t = null;
        bVar.f10520u = aVar;
        bVar.H = this;
        View viewOnCreateDialogView = onCreateDialogView();
        if (viewOnCreateDialogView != null) {
            onBindDialogView(viewOnCreateDialogView);
            bVar.f10513n = viewOnCreateDialogView;
            bVar.J = false;
        } else {
            bVar.f10509j = getDialogMessage();
        }
        PreferenceManager preferenceManager = getPreferenceManager();
        try {
            Method declaredMethod = preferenceManager.getClass().getDeclaredMethod("registerOnActivityDestroyListener", PreferenceManager.OnActivityDestroyListener.class);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(preferenceManager, this);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        MaterialDialog materialDialog = new MaterialDialog(bVar);
        this.f10530a = materialDialog;
        if (bundle != null) {
            materialDialog.onRestoreInstanceState(bundle);
        }
        this.f10530a.show();
    }
}
