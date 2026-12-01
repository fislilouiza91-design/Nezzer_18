package com.aliexpress.framework.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.os.Build;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.ui.dialog.z;
import com.aliexpress.service.utils.l;
import com.aliexpress.service.utils.x;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class PlusMinusEditText extends LinearLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int STOCK_NODATA = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TextView f27655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f27656b;
    View bt_quantity_minus;
    View bt_quantity_minus_action;
    View bt_quantity_plus;
    View bt_quantity_plus_action;
    View bt_quantity_text_action;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f27657c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f27658d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Context f27659e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f27660f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public b f27661g;

    public class a implements TextView.OnEditorActionListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public final boolean onEditorAction(TextView textView, int i12, KeyEvent keyEvent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1157799791")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1157799791", new Object[]{this, textView, Integer.valueOf(i12), keyEvent})).booleanValue();
            }
            PlusMinusEditText plusMinusEditText = PlusMinusEditText.this;
            if (i12 != 6 || x.c(plusMinusEditText.f27655a.getText().toString())) {
                plusMinusEditText.setText(plusMinusEditText.f27656b);
                return false;
            }
            try {
                int i13 = Integer.parseInt(plusMinusEditText.f27655a.getText().toString());
                if (plusMinusEditText.f27657c != -1 && i13 > plusMinusEditText.f27657c) {
                    plusMinusEditText.f27656b = plusMinusEditText.f27657c;
                } else if (plusMinusEditText.f27656b > plusMinusEditText.f27658d) {
                    plusMinusEditText.f27656b = plusMinusEditText.f27658d;
                } else if (i13 < 1) {
                    plusMinusEditText.f27656b = 1;
                } else {
                    plusMinusEditText.f27656b = i13;
                }
            } catch (NumberFormatException e12) {
                l.d("", e12, new Object[0]);
            }
            ((InputMethodManager) plusMinusEditText.f27659e.getSystemService("input_method")).hideSoftInputFromWindow(plusMinusEditText.f27655a.getWindowToken(), 0);
            if (plusMinusEditText.f27661g != null) {
                plusMinusEditText.f27661g.a(plusMinusEditText.f27656b);
            }
            plusMinusEditText.setText(plusMinusEditText.f27656b);
            return true;
        }
    }

    public interface b {
        void a(int i12);
    }

    public PlusMinusEditText(Context context) {
        super(context);
        this.f27656b = 1;
        this.f27657c = -1;
        this.f27658d = 9999;
        c(context, null);
    }

    public static /* synthetic */ void a(PlusMinusEditText plusMinusEditText) {
        int i12 = plusMinusEditText.f27657c;
        int iMin = 9999;
        if (i12 != -1 && i12 > 0) {
            iMin = Math.min(9999, i12);
        }
        int i13 = plusMinusEditText.f27658d;
        if (i13 > 0) {
            iMin = Math.min(iMin, i13);
        }
        plusMinusEditText.f27656b++;
        plusMinusEditText.d();
        int i14 = plusMinusEditText.f27656b;
        if (i14 > iMin) {
            plusMinusEditText.f27656b = iMin;
        } else {
            b bVar = plusMinusEditText.f27661g;
            if (bVar != null) {
                bVar.a(i14);
            }
        }
        plusMinusEditText.setText(plusMinusEditText.f27656b);
        String str = plusMinusEditText.f27660f;
        if (str != null) {
            ke.i.F(str, "QuantityPlus", new HashMap());
        }
    }

    public static /* synthetic */ void b(PlusMinusEditText plusMinusEditText) {
        int i12 = plusMinusEditText.f27656b;
        if (i12 > 1) {
            int i13 = i12 - 1;
            plusMinusEditText.f27656b = i13;
            b bVar = plusMinusEditText.f27661g;
            if (bVar != null) {
                bVar.a(i13);
            }
        } else {
            plusMinusEditText.f27656b = 1;
        }
        plusMinusEditText.d();
        plusMinusEditText.setText(plusMinusEditText.f27656b);
        String str = plusMinusEditText.f27660f;
        if (str != null) {
            ke.i.F(str, "QuantityMinus", new HashMap());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setText(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1926463862")) {
            iSurgeon.surgeon$dispatch("-1926463862", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f27655a.setText(String.valueOf(i12));
        }
    }

    public final void c(Context context, AttributeSet attributeSet) {
        int i12 = 4;
        int i13 = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "929321048")) {
            iSurgeon.surgeon$dispatch("929321048", new Object[]{this, context, attributeSet});
            return;
        }
        this.f27659e = context;
        View viewInflate = ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(2131559746, (ViewGroup) null);
        this.bt_quantity_minus_action = viewInflate.findViewById(2131362440);
        this.bt_quantity_minus = viewInflate.findViewById(2131362439);
        this.bt_quantity_plus_action = viewInflate.findViewById(2131362442);
        this.bt_quantity_plus = viewInflate.findViewById(2131362441);
        this.bt_quantity_text_action = viewInflate.findViewById(2131367780);
        this.f27655a = (TextView) viewInflate.findViewById(2131367779);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-787158410")) {
            iSurgeon2.surgeon$dispatch("-787158410", new Object[]{this, context, attributeSet});
        } else if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.P2, 0, 0);
            if (typedArrayObtainStyledAttributes != null) {
                try {
                    if (!isInEditMode()) {
                        int color = typedArrayObtainStyledAttributes.getColor(0, getResources().getColor(2131100054));
                        float dimension = typedArrayObtainStyledAttributes.getDimension(2, getResources().getDimension(2131165472));
                        Typeface font = Typeface.DEFAULT;
                        try {
                            font = Build.VERSION.SDK_INT >= 26 ? typedArrayObtainStyledAttributes.getFont(1) : androidx.core.content.res.a.c(typedArrayObtainStyledAttributes.getResourceId(1, 0), context);
                        } catch (Exception e12) {
                            l.d("PlusMinusEditText", e12, new Object[0]);
                        }
                        this.f27655a.setTextColor(color);
                        this.f27655a.setTextSize(0, dimension);
                        this.f27655a.setTypeface(font);
                    }
                } catch (Throwable th2) {
                    typedArrayObtainStyledAttributes.recycle();
                    throw th2;
                }
            }
            if (typedArrayObtainStyledAttributes != null) {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
        setText(1);
        addView(viewInflate);
        this.bt_quantity_minus_action.setOnClickListener(new com.alibaba.global.payment.ui.widgets.h(this, i12));
        this.bt_quantity_plus_action.setOnClickListener(new com.alibaba.aliexpress.android.search.core.loadmore.a(this, i12));
        this.bt_quantity_text_action.setOnClickListener(new z(this, i13));
        this.f27655a.setOnEditorActionListener(new a());
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-17427169")) {
            iSurgeon.surgeon$dispatch("-17427169", new Object[]{this});
            return;
        }
        if (this.f27656b <= 1) {
            this.bt_quantity_minus_action.setEnabled(false);
            this.bt_quantity_minus.setEnabled(false);
        } else {
            this.bt_quantity_minus_action.setEnabled(true);
            this.bt_quantity_minus.setEnabled(true);
        }
        int i12 = this.f27657c;
        if ((i12 == -1 || i12 <= 0 || this.f27656b < i12) && this.f27656b < this.f27658d) {
            this.bt_quantity_plus_action.setEnabled(true);
            this.bt_quantity_plus.setEnabled(true);
        } else {
            this.bt_quantity_plus_action.setEnabled(false);
            this.bt_quantity_plus.setEnabled(false);
        }
        if (this.f27656b < this.f27658d) {
            this.bt_quantity_text_action.setEnabled(true);
        } else {
            this.bt_quantity_text_action.setEnabled(false);
        }
    }

    public int getNum() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1659680645") ? ((Integer) iSurgeon.surgeon$dispatch("1659680645", new Object[]{this})).intValue() : this.f27656b;
    }

    public void setData(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1083384156")) {
            iSurgeon.surgeon$dispatch("1083384156", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        this.f27657c = i13;
        if (i12 <= 0) {
            this.f27656b = 1;
        } else {
            this.f27656b = i12;
        }
        setText(this.f27656b);
        d();
    }

    public void setOnTextChangeListener(b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-331924365")) {
            iSurgeon.surgeon$dispatch("-331924365", new Object[]{this, bVar});
        } else {
            this.f27661g = bVar;
        }
    }

    public void setTrackPage(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "413600820")) {
            iSurgeon.surgeon$dispatch("413600820", new Object[]{this, str});
        } else {
            this.f27660f = str;
        }
    }

    public PlusMinusEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f27656b = 1;
        this.f27657c = -1;
        this.f27658d = 9999;
        c(context, attributeSet);
    }

    public void setData(int i12, int i13, int i14) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-774800089")) {
            iSurgeon.surgeon$dispatch("-774800089", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)});
            return;
        }
        if (i14 > 0) {
            this.f27658d = i14;
        }
        setData(i12, i13);
    }
}
