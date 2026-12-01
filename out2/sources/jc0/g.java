package jc0;

import android.text.Editable;
import android.text.TextWatcher;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.countrypickerv3.SelectCountryFragmentV2;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g implements TextWatcher {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SelectCountryFragmentV2 a;

    public g(SelectCountryFragmentV2 selectCountryFragmentV2) {
        this.a = selectCountryFragmentV2;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-488513528")) {
            iSurgeon.surgeon$dispatch("-488513528", new Object[]{this, editable});
            return;
        }
        String strTrim = editable.toString().trim();
        SelectCountryFragmentV2 selectCountryFragmentV2 = this.a;
        if ("CommonSearch".equals(selectCountryFragmentV2.m.h) || "RegionSelectWithSearch".equals(selectCountryFragmentV2.m.h)) {
            SelectCountryFragmentV2.G2(selectCountryFragmentV2, strTrim);
        } else {
            SelectCountryFragmentV2.H2(selectCountryFragmentV2, strTrim);
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-372858565")) {
            iSurgeon.surgeon$dispatch("-372858565", new Object[]{this, charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1223677093")) {
            iSurgeon.surgeon$dispatch("-1223677093", new Object[]{this, charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
        }
    }
}
