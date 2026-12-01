package com.alibaba.felin.optional.dialog;

import android.app.Dialog;
import android.os.Bundle;
import android.preference.ListPreference;
import android.preference.PreferenceManager;
import android.view.View;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class MaterialListPreference extends ListPreference {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaterialDialog f10528a;

    public class a implements MaterialDialog.d {
        public a() {
        }

        @Override // com.alibaba.felin.optional.dialog.MaterialDialog.d
        public final boolean a(MaterialDialog materialDialog, View view, int i10, CharSequence charSequence) {
            MaterialListPreference materialListPreference = MaterialListPreference.this;
            materialListPreference.onClick(null, -1);
            if (i10 < 0 || materialListPreference.getEntryValues() == null) {
                return true;
            }
            String string = materialListPreference.getEntryValues()[i10].toString();
            if (!materialListPreference.callChangeListener(string) || !materialListPreference.isPersistent()) {
                return true;
            }
            materialListPreference.setValue(string);
            return true;
        }
    }

    @Override // android.preference.DialogPreference
    public final Dialog getDialog() {
        return this.f10528a;
    }

    @Override // android.preference.DialogPreference, android.preference.PreferenceManager.OnActivityDestroyListener
    public final void onActivityDestroy() {
        super.onActivityDestroy();
        MaterialDialog materialDialog = this.f10528a;
        if (materialDialog == null || !materialDialog.isShowing()) {
            return;
        }
        this.f10528a.dismiss();
    }

    @Override // android.preference.ListPreference
    public final void setEntries(CharSequence[] charSequenceArr) {
        super.setEntries(charSequenceArr);
        MaterialDialog materialDialog = this.f10528a;
        if (materialDialog != null) {
            materialDialog.d(charSequenceArr);
        }
    }

    @Override // android.preference.DialogPreference
    public final void showDialog(Bundle bundle) {
        if (getEntries() == null || getEntryValues() == null) {
            throw new IllegalStateException("ListPreference requires an entries array and an entryValues array.");
        }
        int iFindIndexOfValue = findIndexOfValue(getValue());
        MaterialDialog.b bVar = new MaterialDialog.b(null);
        bVar.f10501b = getDialogTitle();
        bVar.f10509j = getDialogMessage();
        bVar.E = getDialogIcon();
        bVar.f10512m = getNegativeButtonText();
        bVar.f10510k = getEntries();
        bVar.B = true;
        a aVar = new a();
        bVar.f10525z = iFindIndexOfValue;
        bVar.f10519t = aVar;
        bVar.f10520u = null;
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
        this.f10528a = materialDialog;
        if (bundle != null) {
            materialDialog.onRestoreInstanceState(bundle);
        }
        this.f10528a.show();
    }
}
