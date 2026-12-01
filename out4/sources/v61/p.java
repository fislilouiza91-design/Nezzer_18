package v61;

import android.text.Editable;
import android.text.TextWatcher;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.ui.fragments.relogin.SkyReloginPassFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class p implements TextWatcher {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyReloginPassFragment a;

    public p(SkyReloginPassFragment skyReloginPassFragment) {
        this.a = skyReloginPassFragment;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2101255105")) {
            iSurgeon.surgeon$dispatch("-2101255105", new Object[]{this, editable});
        } else {
            SkyReloginPassFragment skyReloginPassFragment = this.a;
            skyReloginPassFragment.n = skyReloginPassFragment.j.getText().toString().trim();
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-86759580")) {
            iSurgeon.surgeon$dispatch("-86759580", new Object[]{this, charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "320941572")) {
            iSurgeon.surgeon$dispatch("320941572", new Object[]{this, charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
        }
    }
}
