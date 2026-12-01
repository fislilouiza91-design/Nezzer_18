package com.aliexpress.sky.user.widgets.verifyPhoneNumWidget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import com.ahe.android.hybridengine.widget.o;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.d;
import dm.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class MobileNumberVerificationCodeView extends LinearLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final LinearLayout a;
    public final VerifyCodeCustomEditText b;
    public int c;
    public final int d;
    public final int e;
    public final int f;
    public final float g;
    public final Drawable h;
    public final Drawable i;
    public final boolean j;
    public TextView[] k;
    public final a l;
    public b m;

    public class a implements TextWatcher {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1632029049")) {
                iSurgeon.surgeon$dispatch("-1632029049", new Object[]{this, editable});
            } else {
                MobileNumberVerificationCodeView.this.updateInputStr(editable.toString());
            }
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1781759460")) {
                iSurgeon.surgeon$dispatch("-1781759460", new Object[]{this, charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
            }
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1982047420")) {
                iSurgeon.surgeon$dispatch("1982047420", new Object[]{this, charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
            }
        }
    }

    public interface b {
        void a();

        void b();
    }

    public MobileNumberVerificationCodeView(Context context) {
        this(context, null);
    }

    public static void access$100(MobileNumberVerificationCodeView mobileNumberVerificationCodeView) {
        mobileNumberVerificationCodeView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1724087302")) {
            iSurgeon.surgeon$dispatch("1724087302", new Object[]{mobileNumberVerificationCodeView});
            return;
        }
        for (int length = mobileNumberVerificationCodeView.k.length - 1; length >= 0; length--) {
            TextView textView = mobileNumberVerificationCodeView.k[length];
            if (!textView.getText().toString().trim().equals("")) {
                textView.setText("");
                b bVar = mobileNumberVerificationCodeView.m;
                if (bVar != null) {
                    bVar.a();
                }
                textView.setBackgroundDrawable(mobileNumberVerificationCodeView.h);
                if (length < mobileNumberVerificationCodeView.c - 1) {
                    mobileNumberVerificationCodeView.k[length + 1].setBackgroundDrawable(mobileNumberVerificationCodeView.i);
                    return;
                }
                return;
            }
        }
    }

    private void setText(String str) {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "234863084")) {
            iSurgeon.surgeon$dispatch("234863084", new Object[]{this, str});
            return;
        }
        while (true) {
            TextView[] textViewArr = this.k;
            if (i >= textViewArr.length) {
                return;
            }
            TextView textView = textViewArr[i];
            if (textView.getText().toString().trim().equals("")) {
                textView.setText(str);
                b bVar = this.m;
                if (bVar != null) {
                    bVar.b();
                }
                textView.setBackgroundDrawable(this.i);
                if (i < this.c - 1) {
                    this.k[i + 1].setBackgroundDrawable(this.h);
                    return;
                }
                return;
            }
            i++;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void a() {
        LinearLayout linearLayout = this.a;
        AppCompatEditText appCompatEditText = this.b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-703696912")) {
            iSurgeon.surgeon$dispatch("-703696912", new Object[]{this});
            return;
        }
        Context context = getContext();
        int i = this.c;
        int i2 = this.d;
        int i3 = this.e;
        float f = this.g;
        int i4 = this.f;
        boolean z = this.j;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1332745526")) {
            iSurgeon2.surgeon$dispatch("1332745526", new Object[]{this, context, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Float.valueOf(f), Integer.valueOf(i4), Boolean.valueOf(z)});
        } else {
            appCompatEditText.setCursorVisible(false);
            appCompatEditText.setFocusable(true);
            appCompatEditText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(i)});
            this.k = new TextView[i];
            for (int i5 = 0; i5 < this.k.length; i5++) {
                TextView textView = new TextView(context);
                textView.setTextSize(0, f);
                textView.setTextColor(i4);
                if (z) {
                    textView.setTypeface(Typeface.defaultFromStyle(1));
                }
                textView.setWidth(i2);
                textView.setHeight(i3);
                if (i5 == 0) {
                    textView.setBackgroundDrawable(this.h);
                } else {
                    textView.setBackgroundDrawable(this.i);
                }
                textView.setGravity(17);
                this.k[i5] = textView;
            }
        }
        View[] viewArr = this.k;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1045621662")) {
            iSurgeon3.surgeon$dispatch("1045621662", new Object[]{this, viewArr});
        } else {
            linearLayout.setLayoutDirection(0);
            for (View view : viewArr) {
                linearLayout.addView(view);
                try {
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
                    layoutParams.setMargins(8, 8, 8, 8);
                    layoutParams.setLayoutDirection(1);
                    layoutParams.setMarginStart(8);
                    layoutParams.setMarginEnd(8);
                    view.setLayoutParams(layoutParams);
                } catch (Exception e) {
                    j.a("MobileNumberVerificationCodeView_initEtContainer", e);
                }
            }
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-483727685")) {
            iSurgeon4.surgeon$dispatch("-483727685", new Object[]{this});
        } else {
            appCompatEditText.addTextChangedListener(this.l);
            appCompatEditText.setOnKeyListener(new c71.b(this));
        }
    }

    public void changeAllEditTextBackground(Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-492057857")) {
            iSurgeon.surgeon$dispatch("-492057857", new Object[]{this, drawable});
            return;
        }
        if (drawable == null) {
            return;
        }
        for (TextView textView : this.k) {
            textView.setBackground(drawable);
        }
    }

    public void clearInputContent() {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1453050613")) {
            iSurgeon.surgeon$dispatch("1453050613", new Object[]{this});
            return;
        }
        while (true) {
            TextView[] textViewArr = this.k;
            if (i >= textViewArr.length) {
                return;
            }
            if (i == 0) {
                textViewArr[i].setBackgroundDrawable(this.h);
            } else {
                textViewArr[i].setBackgroundDrawable(this.i);
            }
            this.k[i].setText("");
            i++;
        }
    }

    public float convertSp2Px(float f, Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1508220743") ? ((Float) iSurgeon.surgeon$dispatch("1508220743", new Object[]{this, Float.valueOf(f), context})).floatValue() : o.b(context, 2, f);
    }

    public float convertdp2px(float f, Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "102411638") ? ((Float) iSurgeon.surgeon$dispatch("102411638", new Object[]{this, Float.valueOf(f), context})).floatValue() : o.b(context, 1, f);
    }

    public int getEditNumber() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-929297381") ? ((Integer) iSurgeon.surgeon$dispatch("-929297381", new Object[]{this})).intValue() : this.c;
    }

    public EditText getEditText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1906648333") ? (EditText) iSurgeon.surgeon$dispatch("-1906648333", new Object[]{this}) : this.b;
    }

    public String getInputContent() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1599600556")) {
            return (String) iSurgeon.surgeon$dispatch("-1599600556", new Object[]{this});
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (TextView textView : this.k) {
            stringBuffer.append(textView.getText().toString().trim());
        }
        return stringBuffer.toString();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2131854770")) {
            iSurgeon.surgeon$dispatch("2131854770", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        if (View.MeasureSpec.getMode(i2) == Integer.MIN_VALUE) {
            i2 = View.MeasureSpec.makeMeasureSpec((int) convertdp2px(50.0f, getContext()), 1073741824);
        }
        super.onMeasure(i, i2);
    }

    public void setEditNumber(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "316429287")) {
            iSurgeon.surgeon$dispatch("316429287", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        this.c = i;
        this.b.removeTextChangedListener(this.l);
        this.a.removeAllViews();
        a();
    }

    public void setInputCompleteListener(b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "567242367")) {
            iSurgeon.surgeon$dispatch("567242367", new Object[]{this, bVar});
        } else {
            this.m = bVar;
        }
    }

    public void updateInputStr(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "793550163")) {
            iSurgeon.surgeon$dispatch("793550163", new Object[]{this, str});
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String[] strArrSplit = str.split("");
        for (int i = 0; i < strArrSplit.length && i <= this.c; i++) {
            setText(strArrSplit[i]);
            this.b.setText("");
        }
    }

    public MobileNumberVerificationCodeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MobileNumberVerificationCodeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.l = new a();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1915107724")) {
            iSurgeon.surgeon$dispatch("-1915107724", new Object[]{this, context, attributeSet, Integer.valueOf(i)});
            return;
        }
        LayoutInflater.from(context).inflate(2131560795, this);
        this.a = (LinearLayout) findViewById(2131363201);
        this.b = (VerifyCodeCustomEditText) findViewById(2131363221);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.w2, i, 0);
        this.c = typedArrayObtainStyledAttributes.getInteger(4, 1);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, 42);
        this.d = dimensionPixelSize;
        this.e = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, dimensionPixelSize);
        this.g = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, (int) convertSp2Px(16.0f, context));
        this.f = typedArrayObtainStyledAttributes.getColor(5, -16777216);
        this.h = typedArrayObtainStyledAttributes.getDrawable(0);
        this.i = typedArrayObtainStyledAttributes.getDrawable(1);
        this.j = typedArrayObtainStyledAttributes.getBoolean(2, false);
        typedArrayObtainStyledAttributes.recycle();
        if (this.h == null) {
            this.h = context.getResources().getDrawable(2131234295);
        }
        if (this.i == null) {
            this.i = context.getResources().getDrawable(2131234296);
        }
        a();
    }
}
