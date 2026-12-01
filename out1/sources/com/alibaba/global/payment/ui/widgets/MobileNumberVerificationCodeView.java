package com.alibaba.global.payment.ui.widgets;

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
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class MobileNumberVerificationCodeView extends LinearLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinearLayout f12084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final VerifyCodeCustomEditText f12085b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12086c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f12087d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f12088e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f12089f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Drawable f12090g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Drawable f12091h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f12092i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public TextView[] f12093j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final a f12094k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public b f12095l;

    public class a implements TextWatcher {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "110517145")) {
                iSurgeon.surgeon$dispatch("110517145", new Object[]{this, editable});
                return;
            }
            String string = editable.toString();
            boolean zIsEmpty = TextUtils.isEmpty(string);
            MobileNumberVerificationCodeView mobileNumberVerificationCodeView = MobileNumberVerificationCodeView.this;
            if (!zIsEmpty) {
                String[] strArrSplit = string.split(CodeInputView.EMPTY_TEXT);
                for (int i10 = 0; i10 < strArrSplit.length && i10 <= mobileNumberVerificationCodeView.f12086c; i10++) {
                    mobileNumberVerificationCodeView.setText(strArrSplit[i10]);
                    mobileNumberVerificationCodeView.f12085b.setText(CodeInputView.EMPTY_TEXT);
                }
            }
            mobileNumberVerificationCodeView.f12095l.c(string);
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-770328502")) {
                iSurgeon.surgeon$dispatch("-770328502", new Object[]{this, charSequence, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)});
            }
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "166404586")) {
                iSurgeon.surgeon$dispatch("166404586", new Object[]{this, charSequence, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)});
            }
        }
    }

    public interface b {
        void a();

        void b();

        void c(String str);
    }

    public MobileNumberVerificationCodeView(Context context) {
        this(context, null);
    }

    public static void access$100(MobileNumberVerificationCodeView mobileNumberVerificationCodeView) {
        mobileNumberVerificationCodeView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1930833768")) {
            iSurgeon.surgeon$dispatch("-1930833768", new Object[]{mobileNumberVerificationCodeView});
            return;
        }
        for (int length = mobileNumberVerificationCodeView.f12093j.length - 1; length >= 0; length--) {
            TextView textView = mobileNumberVerificationCodeView.f12093j[length];
            if (!textView.getText().toString().trim().equals(CodeInputView.EMPTY_TEXT)) {
                textView.setText(CodeInputView.EMPTY_TEXT);
                b bVar = mobileNumberVerificationCodeView.f12095l;
                if (bVar != null) {
                    bVar.a();
                }
                textView.setBackgroundDrawable(mobileNumberVerificationCodeView.f12090g);
                if (length < mobileNumberVerificationCodeView.f12086c - 1) {
                    mobileNumberVerificationCodeView.f12093j[length + 1].setBackgroundDrawable(mobileNumberVerificationCodeView.f12091h);
                    return;
                }
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setText(String str) {
        int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1213880578")) {
            iSurgeon.surgeon$dispatch("-1213880578", new Object[]{this, str});
            return;
        }
        while (true) {
            TextView[] textViewArr = this.f12093j;
            if (i10 >= textViewArr.length) {
                return;
            }
            TextView textView = textViewArr[i10];
            if (textView.getText().toString().trim().equals(CodeInputView.EMPTY_TEXT)) {
                textView.setText(str);
                b bVar = this.f12095l;
                if (bVar != null) {
                    bVar.b();
                }
                textView.setBackgroundDrawable(this.f12091h);
                if (i10 < this.f12086c - 1) {
                    this.f12093j[i10 + 1].setBackgroundDrawable(this.f12090g);
                    return;
                }
                return;
            }
            i10++;
        }
    }

    public final void a() {
        LinearLayout linearLayout = this.f12084a;
        VerifyCodeCustomEditText verifyCodeCustomEditText = this.f12085b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "979517726")) {
            iSurgeon.surgeon$dispatch("979517726", new Object[]{this});
            return;
        }
        Context context = getContext();
        int i10 = this.f12086c;
        int i11 = this.f12087d;
        float f10 = this.f12089f;
        int i12 = this.f12088e;
        boolean z10 = this.f12092i;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2038387621")) {
            iSurgeon2.surgeon$dispatch("-2038387621", new Object[]{this, context, Integer.valueOf(i10), Integer.valueOf(i11), Float.valueOf(f10), Integer.valueOf(i12), Boolean.valueOf(z10)});
        } else {
            verifyCodeCustomEditText.setCursorVisible(false);
            verifyCodeCustomEditText.setFocusable(true);
            verifyCodeCustomEditText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(i10)});
            this.f12093j = new TextView[i10];
            for (int i13 = 0; i13 < this.f12093j.length; i13++) {
                TextView textView = new TextView(context);
                textView.setTextSize(0, f10);
                textView.setTextColor(i12);
                if (z10) {
                    textView.setTypeface(Typeface.defaultFromStyle(1));
                }
                textView.setWidth(i11);
                textView.setHeight(i11);
                if (i13 == 0) {
                    textView.setBackgroundDrawable(this.f12090g);
                } else {
                    textView.setBackgroundDrawable(this.f12091h);
                }
                textView.setGravity(17);
                this.f12093j[i13] = textView;
            }
        }
        View[] viewArr = this.f12093j;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-328174416")) {
            iSurgeon3.surgeon$dispatch("-328174416", new Object[]{this, viewArr});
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
                } catch (Exception unused) {
                }
            }
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "156318541")) {
            iSurgeon4.surgeon$dispatch("156318541", new Object[]{this});
        } else {
            verifyCodeCustomEditText.addTextChangedListener(this.f12094k);
            verifyCodeCustomEditText.setOnKeyListener(new u0(this));
        }
    }

    public void clearInputContent() {
        int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2130766343")) {
            iSurgeon.surgeon$dispatch("2130766343", new Object[]{this});
            return;
        }
        while (true) {
            TextView[] textViewArr = this.f12093j;
            if (i10 >= textViewArr.length) {
                return;
            }
            if (i10 == 0) {
                textViewArr[i10].setBackgroundDrawable(this.f12090g);
            } else {
                textViewArr[i10].setBackgroundDrawable(this.f12091h);
            }
            this.f12093j[i10].setText(CodeInputView.EMPTY_TEXT);
            i10++;
        }
    }

    public float convertSp2Px(float f10, Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2040594293") ? ((Float) iSurgeon.surgeon$dispatch("2040594293", new Object[]{this, Float.valueOf(f10), context})).floatValue() : com.ahe.android.hybridengine.widget.o.b(context, 2, f10);
    }

    public float convertdp2px(float f10, Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "634785188") ? ((Float) iSurgeon.surgeon$dispatch("634785188", new Object[]{this, Float.valueOf(f10), context})).floatValue() : com.ahe.android.hybridengine.widget.o.b(context, 1, f10);
    }

    public int getEditNumber() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-25197523") ? ((Integer) iSurgeon.surgeon$dispatch("-25197523", new Object[]{this})).intValue() : this.f12086c;
    }

    public EditText getEditText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1599150469") ? (EditText) iSurgeon.surgeon$dispatch("1599150469", new Object[]{this}) : this.f12085b;
    }

    public String getInputContent() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2017287422")) {
            return (String) iSurgeon.surgeon$dispatch("-2017287422", new Object[]{this});
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (TextView textView : this.f12093j) {
            stringBuffer.append(textView.getText().toString().trim());
        }
        return stringBuffer.toString();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1523066300")) {
            iSurgeon.surgeon$dispatch("-1523066300", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        if (View.MeasureSpec.getMode(i11) == Integer.MIN_VALUE) {
            i11 = View.MeasureSpec.makeMeasureSpec((int) convertdp2px(50.0f, getContext()), 1073741824);
        }
        super.onMeasure(i10, i11);
    }

    public void setEditNumber(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1721246187")) {
            iSurgeon.surgeon$dispatch("-1721246187", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        this.f12086c = i10;
        this.f12085b.removeTextChangedListener(this.f12094k);
        this.f12084a.removeAllViews();
        a();
    }

    public void setInputCompleteListener(b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "277799727")) {
            iSurgeon.surgeon$dispatch("277799727", new Object[]{this, bVar});
        } else {
            this.f12095l = bVar;
        }
    }

    public MobileNumberVerificationCodeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MobileNumberVerificationCodeView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f12094k = new a();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-172561530")) {
            iSurgeon.surgeon$dispatch("-172561530", new Object[]{this, context, attributeSet, Integer.valueOf(i10)});
            return;
        }
        LayoutInflater.from(context).inflate(2131560366, this);
        this.f12084a = (LinearLayout) findViewById(2131363201);
        this.f12085b = (VerifyCodeCustomEditText) findViewById(2131363221);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.w2, i10, 0);
        this.f12086c = typedArrayObtainStyledAttributes.getInteger(4, 1);
        this.f12087d = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, 42);
        this.f12089f = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, (int) convertSp2Px(16.0f, context));
        this.f12088e = typedArrayObtainStyledAttributes.getColor(5, -16777216);
        this.f12090g = typedArrayObtainStyledAttributes.getDrawable(0);
        this.f12091h = typedArrayObtainStyledAttributes.getDrawable(1);
        this.f12092i = typedArrayObtainStyledAttributes.getBoolean(2, false);
        typedArrayObtainStyledAttributes.recycle();
        if (this.f12090g == null) {
            this.f12090g = context.getResources().getDrawable(2131234000);
        }
        if (this.f12091h == null) {
            this.f12091h = context.getResources().getDrawable(2131234001);
        }
        a();
    }
}
