package com.alibaba.felin.core.edit;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import androidx.appcompat.widget.AppCompatAutoCompleteTextView;
import com.alibaba.global.verifysdk.widget.CodeInputView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AutoCompleteTextViewWithClear extends AppCompatAutoCompleteTextView {
    public Drawable ic_clear;

    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            int length = charSequence.length();
            AutoCompleteTextViewWithClear autoCompleteTextViewWithClear = AutoCompleteTextViewWithClear.this;
            Drawable drawable = length > 0 ? autoCompleteTextViewWithClear.ic_clear : null;
            if ((charSequence.length() <= 0 || autoCompleteTextViewWithClear.getCompoundDrawables()[2] != null) && (charSequence.length() > 0 || autoCompleteTextViewWithClear.getCompoundDrawables()[2] == null)) {
                return;
            }
            autoCompleteTextViewWithClear.setCompoundDrawables(autoCompleteTextViewWithClear.getCompoundDrawables()[0], autoCompleteTextViewWithClear.getCompoundDrawables()[1], drawable, autoCompleteTextViewWithClear.getCompoundDrawables()[3]);
        }
    }

    public class b implements View.OnFocusChangeListener {
        public b() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public final void onFocusChange(View view, boolean z10) {
            AutoCompleteTextViewWithClear autoCompleteTextViewWithClear = AutoCompleteTextViewWithClear.this;
            if (!z10 || ((EditText) view).getText().length() <= 0) {
                autoCompleteTextViewWithClear.setCompoundDrawables(autoCompleteTextViewWithClear.getCompoundDrawables()[0], autoCompleteTextViewWithClear.getCompoundDrawables()[1], null, autoCompleteTextViewWithClear.getCompoundDrawables()[3]);
            } else {
                autoCompleteTextViewWithClear.setCompoundDrawables(autoCompleteTextViewWithClear.getCompoundDrawables()[0], autoCompleteTextViewWithClear.getCompoundDrawables()[1], autoCompleteTextViewWithClear.ic_clear, autoCompleteTextViewWithClear.getCompoundDrawables()[3]);
            }
        }
    }

    public AutoCompleteTextViewWithClear(Context context) {
        super(context);
        init();
    }

    public void init() {
        Drawable drawable = getCompoundDrawables()[2];
        this.ic_clear = drawable;
        if (drawable == null) {
            Drawable drawable2 = getResources().getDrawable(2131232260);
            this.ic_clear = drawable2;
            if (drawable2 == null) {
                return;
            }
        }
        Drawable drawable3 = this.ic_clear;
        drawable3.setBounds(0, 0, drawable3.getIntrinsicWidth(), this.ic_clear.getIntrinsicHeight());
        addTextChangedListener(new a());
        setOnFocusChangeListener(new b());
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && getCompoundDrawables()[2] != null && motionEvent.getX() > getWidth() - getTotalPaddingRight() && motionEvent.getX() < getWidth() - getPaddingRight()) {
            setText(CodeInputView.EMPTY_TEXT);
        }
        try {
            return super.onTouchEvent(motionEvent);
        } catch (Exception unused) {
            return false;
        }
    }

    public AutoCompleteTextViewWithClear(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    public AutoCompleteTextViewWithClear(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        init();
    }
}
