package com.alibaba.felin.optional.dialog;

import android.R;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.preference.EditTextPreference;
import android.preference.PreferenceManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class MaterialEditTextPreference extends EditTextPreference {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaterialDialog f10526a;

    public class a implements DialogInterface.OnShowListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnShowListener
        public final void onShow(DialogInterface dialogInterface) {
            MaterialEditTextPreference materialEditTextPreference = MaterialEditTextPreference.this;
            if (materialEditTextPreference.getEditText().getText().length() > 0) {
                materialEditTextPreference.getEditText().setSelection(materialEditTextPreference.getEditText().length());
            }
        }
    }

    @Override // android.preference.DialogPreference
    public final Dialog getDialog() {
        return this.f10526a;
    }

    @Override // android.preference.DialogPreference, android.preference.PreferenceManager.OnActivityDestroyListener
    public final void onActivityDestroy() {
        super.onActivityDestroy();
        MaterialDialog materialDialog = this.f10526a;
        if (materialDialog == null || !materialDialog.isShowing()) {
            return;
        }
        this.f10526a.dismiss();
    }

    @Override // android.preference.EditTextPreference
    public final void onAddEditTextToDialogView(@NonNull View view, @NonNull EditText editText) {
        if (editText.getParent() != null) {
            ((ViewGroup) getEditText().getParent()).removeView(editText);
        }
        ((ViewGroup) view).addView(editText, new LinearLayout.LayoutParams(-1, -2));
    }

    @Override // android.preference.EditTextPreference, android.preference.DialogPreference
    public final void onBindDialogView(@NonNull View view) {
        getEditText().setText(CodeInputView.EMPTY_TEXT);
        if (getText() != null) {
            getEditText().setText(getText());
        }
        ViewParent parent = getEditText().getParent();
        if (parent != view) {
            if (parent != null) {
                ((ViewGroup) parent).removeView(getEditText());
            }
            onAddEditTextToDialogView(view, getEditText());
        }
    }

    @Override // android.preference.EditTextPreference, android.preference.DialogPreference
    public final void showDialog(Bundle bundle) {
        MaterialDialog.b bVar = new MaterialDialog.b(getContext());
        bVar.f10501b = getDialogTitle();
        bVar.E = getDialogIcon();
        bVar.f10511l = getPositiveButtonText();
        bVar.f10512m = getNegativeButtonText();
        bVar.f10518s = null;
        bVar.H = this;
        bVar.f10509j = getDialogMessage();
        bVar.I = new a();
        View viewInflate = LayoutInflater.from(getContext()).inflate(2131559134, (ViewGroup) null);
        onBindDialogView(viewInflate);
        getEditText().setBackgroundTintList(ColorStateList.valueOf(0));
        TextView textView = (TextView) viewInflate.findViewById(R.id.message);
        if (getDialogMessage() == null || getDialogMessage().toString().length() <= 0) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            textView.setText(getDialogMessage());
        }
        bVar.f10513n = viewInflate;
        bVar.J = false;
        PreferenceManager preferenceManager = getPreferenceManager();
        try {
            Method declaredMethod = preferenceManager.getClass().getDeclaredMethod("registerOnActivityDestroyListener", PreferenceManager.OnActivityDestroyListener.class);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(preferenceManager, this);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        MaterialDialog materialDialog = new MaterialDialog(bVar);
        this.f10526a = materialDialog;
        if (bundle != null) {
            materialDialog.onRestoreInstanceState(bundle);
        }
        this.f10526a.getWindow().setSoftInputMode(5);
        this.f10526a.show();
    }
}
