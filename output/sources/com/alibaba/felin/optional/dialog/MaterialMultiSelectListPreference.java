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
    public MaterialDialog f12639a;

    public class a {
        public a() {
        }
    }

    @Override // android.preference.DialogPreference
    public final Dialog getDialog() {
        return this.f12639a;
    }

    @Override // android.preference.DialogPreference, android.preference.PreferenceManager.OnActivityDestroyListener
    public final void onActivityDestroy() {
        super.onActivityDestroy();
        MaterialDialog materialDialog = this.f12639a;
        if (materialDialog == null || !materialDialog.isShowing()) {
            return;
        }
        this.f12639a.dismiss();
    }

    @Override // android.preference.MultiSelectListPreference
    public final void setEntries(CharSequence[] charSequenceArr) {
        super.setEntries(charSequenceArr);
        MaterialDialog materialDialog = this.f12639a;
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
        bVar.f12610b = getDialogTitle();
        bVar.f12618j = getDialogMessage();
        bVar.E = getDialogIcon();
        bVar.f12621m = getNegativeButtonText();
        bVar.f12620l = getPositiveButtonText();
        bVar.f12619k = getEntries();
        Integer[] numArr = (Integer[]) arrayList.toArray(new Integer[arrayList.size()]);
        a aVar = new a();
        bVar.A = numArr;
        bVar.f12628t = null;
        bVar.f12629u = aVar;
        bVar.H = this;
        View viewOnCreateDialogView = onCreateDialogView();
        if (viewOnCreateDialogView != null) {
            onBindDialogView(viewOnCreateDialogView);
            bVar.f12622n = viewOnCreateDialogView;
            bVar.J = false;
        } else {
            bVar.f12618j = getDialogMessage();
        }
        PreferenceManager preferenceManager = getPreferenceManager();
        try {
            Method declaredMethod = preferenceManager.getClass().getDeclaredMethod("registerOnActivityDestroyListener", PreferenceManager.OnActivityDestroyListener.class);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(preferenceManager, this);
        } catch (Exception e12) {
            e12.printStackTrace();
        }
        MaterialDialog materialDialog = new MaterialDialog(bVar);
        this.f12639a = materialDialog;
        if (bundle != null) {
            materialDialog.onRestoreInstanceState(bundle);
        }
        this.f12639a.show();
    }
}
