package com.alibaba.widget;

import android.content.Context;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.EditText;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class ExtendedEditText extends EditText {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList<TextWatcher> f14963a;

    public ExtendedEditText(Context context) {
        super(context);
        this.f14963a = null;
    }

    @Override // android.widget.TextView
    public void addTextChangedListener(TextWatcher textWatcher) {
        if (this.f14963a == null) {
            this.f14963a = new ArrayList<>();
        }
        this.f14963a.add(textWatcher);
        super.addTextChangedListener(textWatcher);
    }

    public void clearTextChangedListeners() {
        ArrayList<TextWatcher> arrayList = this.f14963a;
        if (arrayList != null) {
            Iterator<TextWatcher> it = arrayList.iterator();
            while (it.hasNext()) {
                super.removeTextChangedListener(it.next());
            }
            this.f14963a.clear();
            this.f14963a = null;
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        clearTextChangedListeners();
        super.onDetachedFromWindow();
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView
    public void removeTextChangedListener(TextWatcher textWatcher) {
        int iIndexOf;
        ArrayList<TextWatcher> arrayList = this.f14963a;
        if (arrayList != null && (iIndexOf = arrayList.indexOf(textWatcher)) >= 0) {
            this.f14963a.remove(iIndexOf);
        }
        super.removeTextChangedListener(textWatcher);
    }

    public ExtendedEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f14963a = null;
    }

    public ExtendedEditText(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f14963a = null;
    }
}
