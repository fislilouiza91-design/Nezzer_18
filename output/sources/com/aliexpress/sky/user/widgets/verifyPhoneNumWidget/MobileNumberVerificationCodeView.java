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
import com.ahe.android.hybridengine.widget.o;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.d;
import com.uc.webview.export.extension.UCCore;
import dm.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class MobileNumberVerificationCodeView extends LinearLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinearLayout f40343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final VerifyCodeCustomEditText f40344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f40345c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f40346d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f40347e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f40348f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f40349g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Drawable f40350h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Drawable f40351i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f40352j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public TextView[] f40353k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final a f40354l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public b f40355m;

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
        public final void beforeTextChanged(CharSequence charSequence, int i12, int i13, int i14) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1781759460")) {
                iSurgeon.surgeon$dispatch("-1781759460", new Object[]{this, charSequence, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)});
            }
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i12, int i13, int i14) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1982047420")) {
                iSurgeon.surgeon$dispatch("1982047420", new Object[]{this, charSequence, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)});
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
        for (int length = mobileNumberVerificationCodeView.f40353k.length - 1; length >= 0; length--) {
            TextView textView = mobileNumberVerificationCodeView.f40353k[length];
            if (!textView.getText().toString().trim().equals("")) {
                textView.setText("");
                b bVar = mobileNumberVerificationCodeView.f40355m;
                if (bVar != null) {
                    bVar.a();
                }
                textView.setBackgroundDrawable(mobileNumberVerificationCodeView.f40350h);
                if (length < mobileNumberVerificationCodeView.f40345c - 1) {
                    mobileNumberVerificationCodeView.f40353k[length + 1].setBackgroundDrawable(mobileNumberVerificationCodeView.f40351i);
                    return;
                }
                return;
            }
        }
    }

    private void setText(String str) {
        int i12 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "234863084")) {
            iSurgeon.surgeon$dispatch("234863084", new Object[]{this, str});
            return;
        }
        while (true) {
            TextView[] textViewArr = this.f40353k;
            if (i12 >= textViewArr.length) {
                return;
            }
            TextView textView = textViewArr[i12];
            if (textView.getText().toString().trim().equals("")) {
                textView.setText(str);
                b bVar = this.f40355m;
                if (bVar != null) {
                    bVar.b();
                }
                textView.setBackgroundDrawable(this.f40351i);
                if (i12 < this.f40345c - 1) {
                    this.f40353k[i12 + 1].setBackgroundDrawable(this.f40350h);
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
        LinearLayout linearLayout = this.f40343a;
        VerifyCodeCustomEditText verifyCodeCustomEditText = this.f40344b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-703696912")) {
            iSurgeon.surgeon$dispatch("-703696912", new Object[]{this});
            return;
        }
        Context context = getContext();
        int i12 = this.f40345c;
        int i13 = this.f40346d;
        int i14 = this.f40347e;
        float f12 = this.f40349g;
        int i15 = this.f40348f;
        boolean z12 = this.f40352j;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1332745526")) {
            iSurgeon2.surgeon$dispatch("1332745526", new Object[]{this, context, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Float.valueOf(f12), Integer.valueOf(i15), Boolean.valueOf(z12)});
        } else {
            verifyCodeCustomEditText.setCursorVisible(false);
            verifyCodeCustomEditText.setFocusable(true);
            verifyCodeCustomEditText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(i12)});
            this.f40353k = new TextView[i12];
            for (int i16 = 0; i16 < this.f40353k.length; i16++) {
                TextView textView = new TextView(context);
                textView.setTextSize(0, f12);
                textView.setTextColor(i15);
                if (z12) {
                    textView.setTypeface(Typeface.defaultFromStyle(1));
                }
                textView.setWidth(i13);
                textView.setHeight(i14);
                if (i16 == 0) {
                    textView.setBackgroundDrawable(this.f40350h);
                } else {
                    textView.setBackgroundDrawable(this.f40351i);
                }
                textView.setGravity(17);
                this.f40353k[i16] = textView;
            }
        }
        View[] viewArr = this.f40353k;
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
                } catch (Exception e12) {
                    j.a("MobileNumberVerificationCodeView_initEtContainer", e12);
                }
            }
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-483727685")) {
            iSurgeon4.surgeon$dispatch("-483727685", new Object[]{this});
        } else {
            verifyCodeCustomEditText.addTextChangedListener(this.f40354l);
            verifyCodeCustomEditText.setOnKeyListener(new c71.b(this));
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
        for (TextView textView : this.f40353k) {
            textView.setBackground(drawable);
        }
    }

    public void clearInputContent() {
        int i12 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1453050613")) {
            iSurgeon.surgeon$dispatch("1453050613", new Object[]{this});
            return;
        }
        while (true) {
            TextView[] textViewArr = this.f40353k;
            if (i12 >= textViewArr.length) {
                return;
            }
            if (i12 == 0) {
                textViewArr[i12].setBackgroundDrawable(this.f40350h);
            } else {
                textViewArr[i12].setBackgroundDrawable(this.f40351i);
            }
            this.f40353k[i12].setText("");
            i12++;
        }
    }

    public float convertSp2Px(float f12, Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1508220743") ? ((Float) iSurgeon.surgeon$dispatch("1508220743", new Object[]{this, Float.valueOf(f12), context})).floatValue() : o.b(context, 2, f12);
    }

    public float convertdp2px(float f12, Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "102411638") ? ((Float) iSurgeon.surgeon$dispatch("102411638", new Object[]{this, Float.valueOf(f12), context})).floatValue() : o.b(context, 1, f12);
    }

    public int getEditNumber() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-929297381") ? ((Integer) iSurgeon.surgeon$dispatch("-929297381", new Object[]{this})).intValue() : this.f40345c;
    }

    public EditText getEditText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1906648333") ? (EditText) iSurgeon.surgeon$dispatch("-1906648333", new Object[]{this}) : this.f40344b;
    }

    public String getInputContent() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1599600556")) {
            return (String) iSurgeon.surgeon$dispatch("-1599600556", new Object[]{this});
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (TextView textView : this.f40353k) {
            stringBuffer.append(textView.getText().toString().trim());
        }
        return stringBuffer.toString();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2131854770")) {
            iSurgeon.surgeon$dispatch("2131854770", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        if (View.MeasureSpec.getMode(i13) == Integer.MIN_VALUE) {
            i13 = View.MeasureSpec.makeMeasureSpec((int) convertdp2px(50.0f, getContext()), UCCore.VERIFY_POLICY_QUICK);
        }
        super.onMeasure(i12, i13);
    }

    public void setEditNumber(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "316429287")) {
            iSurgeon.surgeon$dispatch("316429287", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        this.f40345c = i12;
        this.f40344b.removeTextChangedListener(this.f40354l);
        this.f40343a.removeAllViews();
        a();
    }

    public void setInputCompleteListener(b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "567242367")) {
            iSurgeon.surgeon$dispatch("567242367", new Object[]{this, bVar});
        } else {
            this.f40355m = bVar;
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
        for (int i12 = 0; i12 < strArrSplit.length && i12 <= this.f40345c; i12++) {
            setText(strArrSplit[i12]);
            this.f40344b.setText("");
        }
    }

    public MobileNumberVerificationCodeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MobileNumberVerificationCodeView(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f40354l = new a();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1915107724")) {
            iSurgeon.surgeon$dispatch("-1915107724", new Object[]{this, context, attributeSet, Integer.valueOf(i12)});
            return;
        }
        LayoutInflater.from(context).inflate(2131560795, this);
        this.f40343a = (LinearLayout) findViewById(2131363201);
        this.f40344b = (VerifyCodeCustomEditText) findViewById(2131363221);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.f25104w2, i12, 0);
        this.f40345c = typedArrayObtainStyledAttributes.getInteger(4, 1);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, 42);
        this.f40346d = dimensionPixelSize;
        this.f40347e = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, dimensionPixelSize);
        this.f40349g = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, (int) convertSp2Px(16.0f, context));
        this.f40348f = typedArrayObtainStyledAttributes.getColor(5, -16777216);
        this.f40350h = typedArrayObtainStyledAttributes.getDrawable(0);
        this.f40351i = typedArrayObtainStyledAttributes.getDrawable(1);
        this.f40352j = typedArrayObtainStyledAttributes.getBoolean(2, false);
        typedArrayObtainStyledAttributes.recycle();
        if (this.f40350h == null) {
            this.f40350h = context.getResources().getDrawable(2131234295);
        }
        if (this.f40351i == null) {
            this.f40351i = context.getResources().getDrawable(2131234296);
        }
        a();
    }
}
