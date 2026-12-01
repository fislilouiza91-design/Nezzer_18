package com.aliexpress.sky.user.widgets;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class SkyEditTextWithGreyClear extends EditText {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList<View.OnFocusChangeListener> f40291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Drawable f40292b;

    public class a implements TextWatcher {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-775136603")) {
                iSurgeon.surgeon$dispatch("-775136603", new Object[]{this, editable});
            }
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i12, int i13, int i14) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-129941314")) {
                iSurgeon.surgeon$dispatch("-129941314", new Object[]{this, charSequence, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)});
            }
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i12, int i13, int i14) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1519057826")) {
                iSurgeon.surgeon$dispatch("-1519057826", new Object[]{this, charSequence, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)});
                return;
            }
            int length = charSequence.length();
            SkyEditTextWithGreyClear skyEditTextWithGreyClear = SkyEditTextWithGreyClear.this;
            Drawable drawable = length > 0 ? skyEditTextWithGreyClear.f40292b : null;
            if ((charSequence.length() <= 0 || skyEditTextWithGreyClear.getCompoundDrawables()[2] != null) && (charSequence.length() > 0 || skyEditTextWithGreyClear.getCompoundDrawables()[2] == null)) {
                return;
            }
            skyEditTextWithGreyClear.setCompoundDrawables(skyEditTextWithGreyClear.getCompoundDrawables()[0], skyEditTextWithGreyClear.getCompoundDrawables()[1], drawable, skyEditTextWithGreyClear.getCompoundDrawables()[3]);
        }
    }

    public class b implements View.OnFocusChangeListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public final void onFocusChange(View view, boolean z12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-766274429")) {
                iSurgeon.surgeon$dispatch("-766274429", new Object[]{this, view, Boolean.valueOf(z12)});
                return;
            }
            SkyEditTextWithGreyClear skyEditTextWithGreyClear = SkyEditTextWithGreyClear.this;
            if (!z12 || ((EditText) view).getText().length() <= 0) {
                skyEditTextWithGreyClear.setCompoundDrawables(skyEditTextWithGreyClear.getCompoundDrawables()[0], skyEditTextWithGreyClear.getCompoundDrawables()[1], null, skyEditTextWithGreyClear.getCompoundDrawables()[3]);
            } else {
                skyEditTextWithGreyClear.setCompoundDrawables(skyEditTextWithGreyClear.getCompoundDrawables()[0], skyEditTextWithGreyClear.getCompoundDrawables()[1], skyEditTextWithGreyClear.f40292b, skyEditTextWithGreyClear.getCompoundDrawables()[3]);
            }
            if (skyEditTextWithGreyClear.f40291a != null) {
                for (View.OnFocusChangeListener onFocusChangeListener : skyEditTextWithGreyClear.f40291a) {
                    if (onFocusChangeListener != null) {
                        onFocusChangeListener.onFocusChange(view, z12);
                    }
                }
            }
        }
    }

    public SkyEditTextWithGreyClear(Context context) {
        super(context);
        a();
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1214705442")) {
            iSurgeon.surgeon$dispatch("-1214705442", new Object[]{this});
            return;
        }
        Drawable drawable = getCompoundDrawables()[2];
        this.f40292b = drawable;
        if (drawable == null) {
            Drawable drawable2 = getResources().getDrawable(2131234244);
            this.f40292b = drawable2;
            if (drawable2 == null) {
                return;
            }
        }
        Drawable drawable3 = this.f40292b;
        drawable3.setBounds(0, 0, drawable3.getIntrinsicWidth(), this.f40292b.getIntrinsicHeight());
        addTextChangedListener(new a());
        setOnFocusChangeListener(new b());
    }

    public void addFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1266073082")) {
            iSurgeon.surgeon$dispatch("-1266073082", new Object[]{this, onFocusChangeListener});
            return;
        }
        if (this.f40291a == null) {
            this.f40291a = new ArrayList<>();
        }
        this.f40291a.add(onFocusChangeListener);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2068813843")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2068813843", new Object[]{this, motionEvent})).booleanValue();
        }
        if (motionEvent.getAction() == 0 && getCompoundDrawables()[2] != null && motionEvent.getX() > getWidth() - getTotalPaddingRight() && motionEvent.getX() < getWidth() - getPaddingRight()) {
            setText("");
        }
        try {
            return super.onTouchEvent(motionEvent);
        } catch (Exception e12) {
            dm.j.a("SkyAutoCompleteTextViewWithClear_onTouchEvent", e12);
            return false;
        }
    }

    public void removeClearButton() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1495096063")) {
            iSurgeon.surgeon$dispatch("-1495096063", new Object[]{this});
        } else {
            this.f40292b = null;
        }
    }

    public void removeFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        int iIndexOf;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1928618859")) {
            iSurgeon.surgeon$dispatch("-1928618859", new Object[]{this, onFocusChangeListener});
            return;
        }
        ArrayList<View.OnFocusChangeListener> arrayList = this.f40291a;
        if (arrayList == null || (iIndexOf = arrayList.indexOf(onFocusChangeListener)) < 0) {
            return;
        }
        this.f40291a.remove(iIndexOf);
    }

    public SkyEditTextWithGreyClear(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public SkyEditTextWithGreyClear(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        a();
    }
}
