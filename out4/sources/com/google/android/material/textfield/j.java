package com.google.android.material.textfield;

import android.view.MotionEvent;
import android.view.View;
import android.widget.AutoCompleteTextView;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j implements View.OnTouchListener {
    public final /* synthetic */ AutoCompleteTextView a;
    public final /* synthetic */ h b;

    public j(h hVar, AutoCompleteTextView autoCompleteTextView) {
        this.b = hVar;
        this.a = autoCompleteTextView;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(@NonNull View view, @NonNull MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            h hVar = this.b;
            hVar.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis() - hVar.k;
            if (jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300) {
                hVar.i = false;
            }
            h.d(hVar, this.a);
        }
        return false;
    }
}
