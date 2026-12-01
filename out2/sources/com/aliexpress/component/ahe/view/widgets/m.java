package com.aliexpress.component.ahe.view.widgets;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.Ref;
import kotlin.text.w;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class m implements TextWatcher {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ Ref.BooleanRef a;
    public final /* synthetic */ TextView b;
    public final /* synthetic */ ShopCounterView c;
    public final /* synthetic */ EditText d;

    public m(Ref.BooleanRef booleanRef, TextView textView, ShopCounterView shopCounterView, EditText editText) {
        this.a = booleanRef;
        this.b = textView;
        this.c = shopCounterView;
        this.d = editText;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(@Nullable Editable editable) {
        TextView textView = this.b;
        Ref.BooleanRef booleanRef = this.a;
        ShopCounterView shopCounterView = this.c;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1774830775")) {
            iSurgeon.surgeon$dispatch("-1774830775", new Object[]{this, editable});
            return;
        }
        try {
            if (booleanRef.element) {
                return;
            }
            String string = w.X(String.valueOf(editable)).toString();
            if (string.length() > 0) {
                textView.setVisibility(8);
                int i = shopCounterView.c;
                int i2 = shopCounterView.d;
                EditText editText = this.d;
                if (i < i2) {
                    booleanRef.element = true;
                    editText.setText(String.valueOf(shopCounterView.d));
                    editText.setSelection(editText.getText().length());
                    booleanRef.element = false;
                    return;
                }
                if (shopCounterView.getToSafeInt(string) <= shopCounterView.c) {
                    if (shopCounterView.getToSafeInt(string) <= shopCounterView.e) {
                        booleanRef.element = true;
                        editText.setText(String.valueOf(shopCounterView.e));
                        editText.setSelection(editText.getText().length());
                        booleanRef.element = false;
                        return;
                    }
                    return;
                }
                booleanRef.element = true;
                editText.setText(String.valueOf(shopCounterView.c));
                editText.setSelection(editText.getText().length());
                booleanRef.element = false;
                if (shopCounterView.getMaxLimitTip().length() > 0) {
                    textView.setVisibility(0);
                    textView.setText(shopCounterView.getMaxLimitTip());
                }
            }
        } catch (Exception unused) {
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-488757606")) {
            iSurgeon.surgeon$dispatch("-488757606", new Object[]{this, charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1850161210")) {
            iSurgeon.surgeon$dispatch("1850161210", new Object[]{this, charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
        }
    }
}
