package com.aliexpress.sky.user.widgets;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.EditText;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.util.b0;
import v61.r;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class SkyPasswordEditTextWithEye extends EditText {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public Drawable a;
    public Drawable b;
    public boolean c;
    public a d;

    public interface a {
    }

    public SkyPasswordEditTextWithEye(Context context) {
        super(context);
        a();
    }

    public final void a() {
        Drawable drawable;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1494911626")) {
            iSurgeon.surgeon$dispatch("-1494911626", new Object[]{this});
            return;
        }
        this.c = false;
        this.a = getResources().getDrawable(2131234247);
        this.b = getResources().getDrawable(2131234246);
        Drawable drawable2 = this.a;
        if (drawable2 != null) {
            drawable2.setBounds(0, 0, drawable2.getIntrinsicWidth(), this.a.getIntrinsicHeight());
        }
        Drawable drawable3 = this.b;
        if (drawable3 != null) {
            drawable3.setBounds(0, 0, drawable3.getIntrinsicWidth(), this.b.getIntrinsicHeight());
        }
        if (this.c) {
            drawable = this.a;
            setTransformationMethod(HideReturnsTransformationMethod.getInstance());
        } else {
            drawable = this.b;
            setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
        if (b0.i()) {
            setCompoundDrawables(drawable, getCompoundDrawables()[1], getCompoundDrawables()[2], getCompoundDrawables()[3]);
        } else {
            setCompoundDrawables(getCompoundDrawables()[0], getCompoundDrawables()[1], drawable, getCompoundDrawables()[3]);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1553311365")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1553311365", new Object[]{this, motionEvent})).booleanValue();
        }
        if (b0.i()) {
            if (motionEvent.getAction() == 0 && getCompoundDrawables()[0] != null && motionEvent.getX() > getPaddingLeft() && motionEvent.getX() < getTotalPaddingLeft()) {
                if (this.c) {
                    this.c = false;
                    setCompoundDrawables(this.b, getCompoundDrawables()[1], getCompoundDrawables()[2], getCompoundDrawables()[3]);
                    setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    this.c = true;
                    setCompoundDrawables(this.a, getCompoundDrawables()[1], getCompoundDrawables()[2], getCompoundDrawables()[3]);
                    setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                }
                a aVar = this.d;
                if (aVar != null) {
                    ((r) aVar).a(this.c);
                }
            }
        } else if (motionEvent.getAction() == 0 && getCompoundDrawables()[2] != null && motionEvent.getX() > getWidth() - getTotalPaddingRight() && motionEvent.getX() < getWidth() - getPaddingRight()) {
            if (this.c) {
                this.c = false;
                setCompoundDrawables(getCompoundDrawables()[0], getCompoundDrawables()[1], this.b, getCompoundDrawables()[3]);
                setTransformationMethod(PasswordTransformationMethod.getInstance());
            } else {
                this.c = true;
                setCompoundDrawables(getCompoundDrawables()[0], getCompoundDrawables()[1], this.a, getCompoundDrawables()[3]);
                setTransformationMethod(HideReturnsTransformationMethod.getInstance());
            }
            a aVar2 = this.d;
            if (aVar2 != null) {
                ((r) aVar2).a(this.c);
            }
        }
        try {
            return super.onTouchEvent(motionEvent);
        } catch (Exception e) {
            com.aliexpress.service.utils.l.d("", e, new Object[0]);
            dm.j.a("SkyPasswordEditTextWithEye_OnTouchEvent_Error", e);
            return false;
        }
    }

    public void setOnShowedChangedListener(a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1232696478")) {
            iSurgeon.surgeon$dispatch("-1232696478", new Object[]{this, aVar});
        } else {
            this.d = aVar;
        }
    }

    public void setShowed(boolean z) {
        Drawable drawable;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1294048594")) {
            iSurgeon.surgeon$dispatch("-1294048594", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        this.c = z;
        if (z) {
            drawable = this.a;
            setTransformationMethod(HideReturnsTransformationMethod.getInstance());
        } else {
            drawable = this.b;
            setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
        setCompoundDrawables(getCompoundDrawables()[0], getCompoundDrawables()[1], drawable, getCompoundDrawables()[3]);
        a aVar = this.d;
        if (aVar != null) {
            ((r) aVar).a(this.c);
        }
    }

    public SkyPasswordEditTextWithEye(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public SkyPasswordEditTextWithEye(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a();
    }
}
