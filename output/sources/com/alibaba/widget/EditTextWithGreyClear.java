package com.alibaba.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class EditTextWithGreyClear extends EditText {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Drawable f14960a;

    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i12, int i13, int i14) {
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i12, int i13, int i14) {
            int length = charSequence.length();
            EditTextWithGreyClear editTextWithGreyClear = EditTextWithGreyClear.this;
            Drawable drawable = length > 0 ? editTextWithGreyClear.f14960a : null;
            if ((charSequence.length() <= 0 || editTextWithGreyClear.getCompoundDrawables()[2] != null) && (charSequence.length() > 0 || editTextWithGreyClear.getCompoundDrawables()[2] == null)) {
                return;
            }
            editTextWithGreyClear.setCompoundDrawables(editTextWithGreyClear.getCompoundDrawables()[0], editTextWithGreyClear.getCompoundDrawables()[1], drawable, editTextWithGreyClear.getCompoundDrawables()[3]);
        }
    }

    public class b implements View.OnFocusChangeListener {
        public b() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public final void onFocusChange(View view, boolean z12) {
            EditTextWithGreyClear editTextWithGreyClear = EditTextWithGreyClear.this;
            if (!z12 || ((EditText) view).getText().length() <= 0) {
                editTextWithGreyClear.setCompoundDrawables(editTextWithGreyClear.getCompoundDrawables()[0], editTextWithGreyClear.getCompoundDrawables()[1], null, editTextWithGreyClear.getCompoundDrawables()[3]);
            } else {
                editTextWithGreyClear.setCompoundDrawables(editTextWithGreyClear.getCompoundDrawables()[0], editTextWithGreyClear.getCompoundDrawables()[1], editTextWithGreyClear.f14960a, editTextWithGreyClear.getCompoundDrawables()[3]);
            }
        }
    }

    public EditTextWithGreyClear(Context context) {
        super(context);
        a();
    }

    public final void a() {
        Drawable drawable = getCompoundDrawables()[2];
        this.f14960a = drawable;
        if (drawable == null) {
            Drawable drawable2 = getResources().getDrawable(2131234244);
            this.f14960a = drawable2;
            if (drawable2 == null) {
                return;
            }
        }
        Drawable drawable3 = this.f14960a;
        drawable3.setBounds(0, 0, drawable3.getIntrinsicWidth(), this.f14960a.getIntrinsicHeight());
        addTextChangedListener(new a());
        setOnFocusChangeListener(new b());
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && getCompoundDrawables()[2] != null && motionEvent.getX() > getWidth() - getTotalPaddingRight() && motionEvent.getX() < getWidth() - getPaddingRight()) {
            setText("");
        }
        try {
            return super.onTouchEvent(motionEvent);
        } catch (Exception unused) {
            return false;
        }
    }

    public void removeClearButton() {
        this.f14960a = null;
    }

    public EditTextWithGreyClear(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public EditTextWithGreyClear(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        a();
    }
}
