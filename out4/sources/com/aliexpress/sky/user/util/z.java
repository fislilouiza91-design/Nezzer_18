package com.aliexpress.sky.user.util;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.widget.EditText;
import com.alibaba.sky.auth.user.pojo.RegisterCheckRules;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class z implements TextWatcher {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public EditText a;

    @Nullable
    public List<? extends RegisterCheckRules.ShowRules> b;

    @NotNull
    public String c;

    @Override // android.text.TextWatcher
    public final void afterTextChanged(@Nullable Editable editable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1451936418")) {
            iSurgeon.surgeon$dispatch("-1451936418", new Object[]{this, editable});
            return;
        }
        String string = editable != null ? editable.toString() : "";
        String strA = SkyServerMatchedReg.INSTANCE.a(kotlin.text.t.p(kotlin.text.t.p(string, ".", ""), "-", ""), this.b);
        String str = strA != null ? strA : "";
        if (TextUtils.equals(string, str) || TextUtils.equals(str, this.c)) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "-1803690339");
        EditText editText = this.a;
        if (zSupport) {
            iSurgeon2.surgeon$dispatch("-1803690339", new Object[]{this, str});
        } else {
            editText.removeTextChangedListener(this);
            editText.setText(str);
            editText.addTextChangedListener(this);
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        editText.setSelection(str.length() > 0 ? str.length() : 0);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-440323675")) {
            iSurgeon.surgeon$dispatch("-440323675", new Object[]{this, charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
        } else {
            this.c = TextUtils.isEmpty(charSequence) ? "" : String.valueOf(charSequence);
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1025015611")) {
            iSurgeon.surgeon$dispatch("-1025015611", new Object[]{this, charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
        }
    }
}
