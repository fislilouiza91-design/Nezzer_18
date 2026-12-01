package com.aliexpress.sky.user.widgets;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class SkyAutoCompleteTextViewWithClear extends AutoCompleteTextView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList<View.OnFocusChangeListener> f40232a;
    public Drawable ic_clear;

    public class a implements TextWatcher {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1163516447")) {
                iSurgeon.surgeon$dispatch("-1163516447", new Object[]{this, editable});
            }
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i12, int i13, int i14) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2100370178")) {
                iSurgeon.surgeon$dispatch("2100370178", new Object[]{this, charSequence, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)});
            }
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i12, int i13, int i14) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-673931102")) {
                iSurgeon.surgeon$dispatch("-673931102", new Object[]{this, charSequence, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)});
                return;
            }
            int length = charSequence.length();
            SkyAutoCompleteTextViewWithClear skyAutoCompleteTextViewWithClear = SkyAutoCompleteTextViewWithClear.this;
            Drawable drawable = length > 0 ? skyAutoCompleteTextViewWithClear.ic_clear : null;
            if ((charSequence.length() <= 0 || skyAutoCompleteTextViewWithClear.getCompoundDrawables()[2] != null) && (charSequence.length() > 0 || skyAutoCompleteTextViewWithClear.getCompoundDrawables()[2] == null)) {
                return;
            }
            skyAutoCompleteTextViewWithClear.setCompoundDrawables(skyAutoCompleteTextViewWithClear.getCompoundDrawables()[0], skyAutoCompleteTextViewWithClear.getCompoundDrawables()[1], drawable, skyAutoCompleteTextViewWithClear.getCompoundDrawables()[3]);
        }
    }

    public class b implements View.OnFocusChangeListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0049 A[Catch: Exception -> 0x0047, TryCatch #0 {Exception -> 0x0047, blocks: (B:8:0x0022, B:10:0x002f, B:14:0x005f, B:16:0x0065, B:17:0x006d, B:19:0x0073, B:21:0x007b, B:13:0x0049), top: B:25:0x0022 }] */
        @Override // android.view.View.OnFocusChangeListener
        public final void onFocusChange(View view, boolean z12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1471841089")) {
                iSurgeon.surgeon$dispatch("-1471841089", new Object[]{this, view, Boolean.valueOf(z12)});
                return;
            }
            SkyAutoCompleteTextViewWithClear skyAutoCompleteTextViewWithClear = SkyAutoCompleteTextViewWithClear.this;
            if (z12) {
                try {
                    if (((EditText) view).getText().length() > 0) {
                        skyAutoCompleteTextViewWithClear.setCompoundDrawables(skyAutoCompleteTextViewWithClear.getCompoundDrawables()[0], skyAutoCompleteTextViewWithClear.getCompoundDrawables()[1], skyAutoCompleteTextViewWithClear.ic_clear, skyAutoCompleteTextViewWithClear.getCompoundDrawables()[3]);
                    } else {
                        skyAutoCompleteTextViewWithClear.setCompoundDrawables(skyAutoCompleteTextViewWithClear.getCompoundDrawables()[0], skyAutoCompleteTextViewWithClear.getCompoundDrawables()[1], null, skyAutoCompleteTextViewWithClear.getCompoundDrawables()[3]);
                    }
                } catch (Exception e12) {
                    dm.j.a("SkyAutoCompleteTextViewWithClear_onFocusChange", e12);
                    return;
                }
            } else {
                skyAutoCompleteTextViewWithClear.setCompoundDrawables(skyAutoCompleteTextViewWithClear.getCompoundDrawables()[0], skyAutoCompleteTextViewWithClear.getCompoundDrawables()[1], null, skyAutoCompleteTextViewWithClear.getCompoundDrawables()[3]);
            }
            if (skyAutoCompleteTextViewWithClear.f40232a != null) {
                for (View.OnFocusChangeListener onFocusChangeListener : skyAutoCompleteTextViewWithClear.f40232a) {
                    if (onFocusChangeListener != null) {
                        onFocusChangeListener.onFocusChange(view, z12);
                    }
                }
            }
        }
    }

    public SkyAutoCompleteTextViewWithClear(Context context) {
        super(context);
        init();
    }

    public void addFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1019787330")) {
            iSurgeon.surgeon$dispatch("1019787330", new Object[]{this, onFocusChangeListener});
            return;
        }
        if (this.f40232a == null) {
            this.f40232a = new ArrayList<>();
        }
        this.f40232a.add(onFocusChangeListener);
    }

    public void init() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1156431838")) {
            iSurgeon.surgeon$dispatch("-1156431838", new Object[]{this});
            return;
        }
        Drawable drawable = getCompoundDrawables()[2];
        this.ic_clear = drawable;
        if (drawable == null) {
            Drawable drawable2 = getResources().getDrawable(2131234244);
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
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2035235279")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2035235279", new Object[]{this, motionEvent})).booleanValue();
        }
        if (motionEvent.getAction() == 0 && getCompoundDrawables()[2] != null && motionEvent.getX() > getWidth() - getTotalPaddingRight() && motionEvent.getX() < getWidth() - getPaddingRight()) {
            setText("");
        }
        try {
            return super.onTouchEvent(motionEvent);
        } catch (Exception e12) {
            e12.printStackTrace();
            dm.j.a("SkyEditTextWithGreyClear_onTouchEvent", e12);
            return false;
        }
    }

    public void removeFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        int iIndexOf;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-567563047")) {
            iSurgeon.surgeon$dispatch("-567563047", new Object[]{this, onFocusChangeListener});
            return;
        }
        ArrayList<View.OnFocusChangeListener> arrayList = this.f40232a;
        if (arrayList == null || (iIndexOf = arrayList.indexOf(onFocusChangeListener)) < 0) {
            return;
        }
        this.f40232a.remove(iIndexOf);
    }

    public SkyAutoCompleteTextViewWithClear(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    public SkyAutoCompleteTextViewWithClear(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        init();
    }
}
