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
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.uc.webview.export.extension.UCCore;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class MobileNumberVerificationCodeView extends LinearLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinearLayout f14201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final VerifyCodeCustomEditText f14202b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14203c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f14204d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f14205e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f14206f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Drawable f14207g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Drawable f14208h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f14209i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public TextView[] f14210j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final a f14211k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public b f14212l;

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
                String[] strArrSplit = string.split("");
                for (int i12 = 0; i12 < strArrSplit.length && i12 <= mobileNumberVerificationCodeView.f14203c; i12++) {
                    mobileNumberVerificationCodeView.setText(strArrSplit[i12]);
                    mobileNumberVerificationCodeView.f14202b.setText("");
                }
            }
            mobileNumberVerificationCodeView.f14212l.c(string);
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i12, int i13, int i14) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-770328502")) {
                iSurgeon.surgeon$dispatch("-770328502", new Object[]{this, charSequence, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)});
            }
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i12, int i13, int i14) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "166404586")) {
                iSurgeon.surgeon$dispatch("166404586", new Object[]{this, charSequence, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)});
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
        for (int length = mobileNumberVerificationCodeView.f14210j.length - 1; length >= 0; length--) {
            TextView textView = mobileNumberVerificationCodeView.f14210j[length];
            if (!textView.getText().toString().trim().equals("")) {
                textView.setText("");
                b bVar = mobileNumberVerificationCodeView.f14212l;
                if (bVar != null) {
                    bVar.a();
                }
                textView.setBackgroundDrawable(mobileNumberVerificationCodeView.f14207g);
                if (length < mobileNumberVerificationCodeView.f14203c - 1) {
                    mobileNumberVerificationCodeView.f14210j[length + 1].setBackgroundDrawable(mobileNumberVerificationCodeView.f14208h);
                    return;
                }
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setText(String str) {
        int i12 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1213880578")) {
            iSurgeon.surgeon$dispatch("-1213880578", new Object[]{this, str});
            return;
        }
        while (true) {
            TextView[] textViewArr = this.f14210j;
            if (i12 >= textViewArr.length) {
                return;
            }
            TextView textView = textViewArr[i12];
            if (textView.getText().toString().trim().equals("")) {
                textView.setText(str);
                b bVar = this.f14212l;
                if (bVar != null) {
                    bVar.b();
                }
                textView.setBackgroundDrawable(this.f14208h);
                if (i12 < this.f14203c - 1) {
                    this.f14210j[i12 + 1].setBackgroundDrawable(this.f14207g);
                    return;
                }
                return;
            }
            i12++;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void a() {
        LinearLayout linearLayout = this.f14201a;
        VerifyCodeCustomEditText verifyCodeCustomEditText = this.f14202b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "979517726")) {
            iSurgeon.surgeon$dispatch("979517726", new Object[]{this});
            return;
        }
        Context context = getContext();
        int i12 = this.f14203c;
        int i13 = this.f14204d;
        float f12 = this.f14206f;
        int i14 = this.f14205e;
        boolean z12 = this.f14209i;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2038387621")) {
            iSurgeon2.surgeon$dispatch("-2038387621", new Object[]{this, context, Integer.valueOf(i12), Integer.valueOf(i13), Float.valueOf(f12), Integer.valueOf(i14), Boolean.valueOf(z12)});
        } else {
            verifyCodeCustomEditText.setCursorVisible(false);
            verifyCodeCustomEditText.setFocusable(true);
            verifyCodeCustomEditText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(i12)});
            this.f14210j = new TextView[i12];
            for (int i15 = 0; i15 < this.f14210j.length; i15++) {
                TextView textView = new TextView(context);
                textView.setTextSize(0, f12);
                textView.setTextColor(i14);
                if (z12) {
                    textView.setTypeface(Typeface.defaultFromStyle(1));
                }
                textView.setWidth(i13);
                textView.setHeight(i13);
                if (i15 == 0) {
                    textView.setBackgroundDrawable(this.f14207g);
                } else {
                    textView.setBackgroundDrawable(this.f14208h);
                }
                textView.setGravity(17);
                this.f14210j[i15] = textView;
            }
        }
        View[] viewArr = this.f14210j;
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
            verifyCodeCustomEditText.addTextChangedListener(this.f14211k);
            verifyCodeCustomEditText.setOnKeyListener(new u0(this));
        }
    }

    public void clearInputContent() {
        int i12 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2130766343")) {
            iSurgeon.surgeon$dispatch("2130766343", new Object[]{this});
            return;
        }
        while (true) {
            TextView[] textViewArr = this.f14210j;
            if (i12 >= textViewArr.length) {
                return;
            }
            if (i12 == 0) {
                textViewArr[i12].setBackgroundDrawable(this.f14207g);
            } else {
                textViewArr[i12].setBackgroundDrawable(this.f14208h);
            }
            this.f14210j[i12].setText("");
            i12++;
        }
    }

    public float convertSp2Px(float f12, Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2040594293") ? ((Float) iSurgeon.surgeon$dispatch("2040594293", new Object[]{this, Float.valueOf(f12), context})).floatValue() : com.ahe.android.hybridengine.widget.o.b(context, 2, f12);
    }

    public float convertdp2px(float f12, Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "634785188") ? ((Float) iSurgeon.surgeon$dispatch("634785188", new Object[]{this, Float.valueOf(f12), context})).floatValue() : com.ahe.android.hybridengine.widget.o.b(context, 1, f12);
    }

    public int getEditNumber() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-25197523") ? ((Integer) iSurgeon.surgeon$dispatch("-25197523", new Object[]{this})).intValue() : this.f14203c;
    }

    public EditText getEditText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1599150469") ? (EditText) iSurgeon.surgeon$dispatch("1599150469", new Object[]{this}) : this.f14202b;
    }

    public String getInputContent() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2017287422")) {
            return (String) iSurgeon.surgeon$dispatch("-2017287422", new Object[]{this});
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (TextView textView : this.f14210j) {
            stringBuffer.append(textView.getText().toString().trim());
        }
        return stringBuffer.toString();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1523066300")) {
            iSurgeon.surgeon$dispatch("-1523066300", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        if (View.MeasureSpec.getMode(i13) == Integer.MIN_VALUE) {
            i13 = View.MeasureSpec.makeMeasureSpec((int) convertdp2px(50.0f, getContext()), UCCore.VERIFY_POLICY_QUICK);
        }
        super.onMeasure(i12, i13);
    }

    public void setEditNumber(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1721246187")) {
            iSurgeon.surgeon$dispatch("-1721246187", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        this.f14203c = i12;
        this.f14202b.removeTextChangedListener(this.f14211k);
        this.f14201a.removeAllViews();
        a();
    }

    public void setInputCompleteListener(b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "277799727")) {
            iSurgeon.surgeon$dispatch("277799727", new Object[]{this, bVar});
        } else {
            this.f14212l = bVar;
        }
    }

    public MobileNumberVerificationCodeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MobileNumberVerificationCodeView(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f14211k = new a();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-172561530")) {
            iSurgeon.surgeon$dispatch("-172561530", new Object[]{this, context, attributeSet, Integer.valueOf(i12)});
            return;
        }
        LayoutInflater.from(context).inflate(2131560366, this);
        this.f14201a = (LinearLayout) findViewById(2131363201);
        this.f14202b = (VerifyCodeCustomEditText) findViewById(2131363221);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.f25104w2, i12, 0);
        this.f14203c = typedArrayObtainStyledAttributes.getInteger(4, 1);
        this.f14204d = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, 42);
        this.f14206f = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, (int) convertSp2Px(16.0f, context));
        this.f14205e = typedArrayObtainStyledAttributes.getColor(5, -16777216);
        this.f14207g = typedArrayObtainStyledAttributes.getDrawable(0);
        this.f14208h = typedArrayObtainStyledAttributes.getDrawable(1);
        this.f14209i = typedArrayObtainStyledAttributes.getBoolean(2, false);
        typedArrayObtainStyledAttributes.recycle();
        if (this.f14207g == null) {
            this.f14207g = context.getResources().getDrawable(2131234000);
        }
        if (this.f14208h == null) {
            this.f14208h = context.getResources().getDrawable(2131234001);
        }
        a();
    }
}
