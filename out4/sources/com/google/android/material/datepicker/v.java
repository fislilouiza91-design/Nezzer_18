package com.google.android.material.datepicker;

import androidx.fragment.app.Fragment;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class v<S> extends Fragment {
    public final LinkedHashSet<u<S>> a = new LinkedHashSet<>();

    public void E2(MaterialDatePicker.c cVar) {
        this.a.add(cVar);
    }
}
