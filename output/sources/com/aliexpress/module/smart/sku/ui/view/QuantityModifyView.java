package com.aliexpress.module.smart.sku.ui.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.service.utils.x;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class QuantityModifyView extends LinearLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int STOCK_NODATA = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TextView f38390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f38391b;
    View bt_quantity_minus;
    View bt_quantity_minus_action;
    View bt_quantity_plus;
    View bt_quantity_plus_action;
    View bt_quantity_text_action;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f38392c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f38393d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f38394e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Context f38395f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f38396g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f38397h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f38398i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public b f38399j;

    public class a implements TextView.OnEditorActionListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public final boolean onEditorAction(TextView textView, int i12, KeyEvent keyEvent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1569289583")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1569289583", new Object[]{this, textView, Integer.valueOf(i12), keyEvent})).booleanValue();
            }
            QuantityModifyView quantityModifyView = QuantityModifyView.this;
            if (i12 != 6 || x.c(quantityModifyView.f38390a.getText().toString())) {
                quantityModifyView.setText(quantityModifyView.f38391b);
                return false;
            }
            try {
                int i13 = Integer.parseInt(quantityModifyView.f38390a.getText().toString());
                if (quantityModifyView.f38392c != -1 && i13 > quantityModifyView.f38392c) {
                    quantityModifyView.f38391b = quantityModifyView.f38392c;
                } else if (quantityModifyView.f38391b > quantityModifyView.f38393d) {
                    quantityModifyView.f38391b = quantityModifyView.f38393d;
                } else if (i13 < 1) {
                    quantityModifyView.f38391b = 1;
                } else {
                    quantityModifyView.f38391b = i13;
                }
            } catch (NumberFormatException e12) {
                com.aliexpress.service.utils.l.d("", e12, new Object[0]);
            }
            ((InputMethodManager) quantityModifyView.f38395f.getSystemService("input_method")).hideSoftInputFromWindow(quantityModifyView.f38390a.getWindowToken(), 0);
            if (quantityModifyView.f38399j != null) {
                quantityModifyView.f38399j.a(quantityModifyView.f38391b);
            }
            quantityModifyView.setText(quantityModifyView.f38391b);
            return true;
        }
    }

    public interface b {
        void a(int i12);

        boolean b();

        void c(int i12);
    }

    public QuantityModifyView(Context context) {
        super(context);
        this.f38391b = 1;
        this.f38392c = -1;
        this.f38393d = 9999;
        this.f38394e = 1;
        this.f38397h = true;
        c(context, null);
    }

    public static /* synthetic */ void a(QuantityModifyView quantityModifyView) {
        b bVar = quantityModifyView.f38399j;
        if (bVar == null || !bVar.b()) {
            int i12 = quantityModifyView.f38391b;
            if (i12 > quantityModifyView.f38394e) {
                int i13 = i12 - 1;
                quantityModifyView.f38391b = i13;
                b bVar2 = quantityModifyView.f38399j;
                if (bVar2 != null) {
                    bVar2.a(i13);
                }
            } else {
                if (!TextUtils.isEmpty(quantityModifyView.f38396g)) {
                    ToastUtil.b(quantityModifyView.getContext(), 1, quantityModifyView.f38396g);
                }
                quantityModifyView.f38391b = quantityModifyView.f38394e;
            }
            quantityModifyView.d();
            quantityModifyView.setText(quantityModifyView.f38391b);
            String str = quantityModifyView.f38398i;
            if (str != null) {
                ke.i.F(str, "QuantityMinus", new HashMap());
            }
        }
    }

    public static /* synthetic */ void b(QuantityModifyView quantityModifyView) {
        b bVar = quantityModifyView.f38399j;
        if (bVar == null || !bVar.b()) {
            int i12 = quantityModifyView.f38392c;
            int iMin = 9999;
            if (i12 != -1 && i12 > 0) {
                iMin = Math.min(9999, i12);
            }
            int i13 = quantityModifyView.f38393d;
            if (i13 > 0) {
                iMin = Math.min(iMin, i13);
            }
            int i14 = quantityModifyView.f38391b + 1;
            quantityModifyView.f38391b = i14;
            b bVar2 = quantityModifyView.f38399j;
            if (bVar2 != null) {
                bVar2.c(i14);
            }
            s21.b bVar3 = s21.b.f67852k;
            if (!bVar3.V()) {
                quantityModifyView.d();
            }
            int i15 = quantityModifyView.f38391b;
            if (i15 > iMin) {
                quantityModifyView.f38391b = iMin;
            } else {
                b bVar4 = quantityModifyView.f38399j;
                if (bVar4 != null) {
                    bVar4.a(i15);
                }
            }
            if (bVar3.V()) {
                quantityModifyView.d();
            }
            quantityModifyView.setText(quantityModifyView.f38391b);
            String str = quantityModifyView.f38398i;
            if (str != null) {
                ke.i.F(str, "QuantityPlus", new HashMap());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setText(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-727706486")) {
            iSurgeon.surgeon$dispatch("-727706486", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f38390a.setText(String.valueOf(i12));
        }
    }

    public final void c(Context context, AttributeSet attributeSet) {
        int i12 = 2;
        int i13 = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1293149784")) {
            iSurgeon.surgeon$dispatch("1293149784", new Object[]{this, context, attributeSet});
            return;
        }
        this.f38395f = context;
        View viewInflate = ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(2131560740, (ViewGroup) null);
        this.bt_quantity_minus_action = viewInflate.findViewById(2131362440);
        this.bt_quantity_minus = viewInflate.findViewById(2131362439);
        this.bt_quantity_plus_action = viewInflate.findViewById(2131362442);
        this.bt_quantity_plus = viewInflate.findViewById(2131362441);
        this.bt_quantity_text_action = viewInflate.findViewById(2131367780);
        this.f38390a = (TextView) viewInflate.findViewById(2131367779);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "819495030")) {
            iSurgeon2.surgeon$dispatch("819495030", new Object[]{this, context, attributeSet});
        } else if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.T2, 0, 0);
            if (typedArrayObtainStyledAttributes != null) {
                try {
                    if (!isInEditMode()) {
                        int color = typedArrayObtainStyledAttributes.getColor(1, getResources().getColor(2131100054));
                        float dimension = typedArrayObtainStyledAttributes.getDimension(3, getResources().getDimension(2131165472));
                        this.f38397h = typedArrayObtainStyledAttributes.getBoolean(0, true);
                        Typeface font = Typeface.DEFAULT;
                        try {
                            font = Build.VERSION.SDK_INT >= 26 ? typedArrayObtainStyledAttributes.getFont(2) : androidx.core.content.res.a.c(typedArrayObtainStyledAttributes.getResourceId(2, 0), context);
                        } catch (Exception e12) {
                            com.aliexpress.service.utils.l.d("QuantityModifyView", e12, new Object[0]);
                        }
                        this.f38390a.setTextColor(color);
                        this.f38390a.setTextSize(0, dimension);
                        this.f38390a.setTypeface(font);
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
        setText(this.f38394e);
        addView(viewInflate);
        this.bt_quantity_minus_action.setOnClickListener(new com.aliexpress.android.moduleaidetail.ui.headerimage.p(this, i12));
        this.bt_quantity_plus_action.setOnClickListener(new com.aliexpress.android.aeaicart.ui.dialog.l(this, i13));
        this.bt_quantity_text_action.setOnClickListener(new com.aliexpress.android.aeaicart.ui.dialog.n(this, 5));
        this.f38390a.setOnEditorActionListener(new a());
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1635369185")) {
            iSurgeon.surgeon$dispatch("-1635369185", new Object[]{this});
            return;
        }
        if (this.f38391b == 1 && s21.b.f67852k.V()) {
            this.bt_quantity_minus_action.setEnabled(false);
            this.bt_quantity_minus_action.setContentDescription("minus, disabled");
            this.bt_quantity_minus.setEnabled(false);
        } else if (this.f38391b <= this.f38394e) {
            this.bt_quantity_minus_action.setEnabled(!TextUtils.isEmpty(this.f38396g));
            this.bt_quantity_minus_action.setContentDescription("minus, disabled");
            this.bt_quantity_minus.setEnabled(false);
        } else {
            this.bt_quantity_minus_action.setEnabled(true);
            this.bt_quantity_minus_action.setContentDescription("minus, enabled");
            this.bt_quantity_minus.setEnabled(true);
        }
        int i12 = this.f38392c;
        if ((i12 == -1 || i12 <= 0 || this.f38391b < i12) && this.f38391b < this.f38393d) {
            this.bt_quantity_plus_action.setEnabled(true);
            this.bt_quantity_plus_action.setContentDescription("plus, enabled");
            this.bt_quantity_plus.setEnabled(true);
        } else {
            this.bt_quantity_plus_action.setEnabled(!this.f38397h);
            this.bt_quantity_plus_action.setContentDescription("plus, disabled");
            this.bt_quantity_plus.setEnabled(false);
        }
        if (this.f38391b < this.f38393d) {
            this.bt_quantity_text_action.setEnabled(true);
        } else {
            this.bt_quantity_text_action.setEnabled(false);
        }
    }

    public int getNum() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-28455547") ? ((Integer) iSurgeon.surgeon$dispatch("-28455547", new Object[]{this})).intValue() : this.f38391b;
    }

    public void setData(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-409842852")) {
            iSurgeon.surgeon$dispatch("-409842852", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        this.f38392c = i13;
        if (i12 <= 0) {
            this.f38391b = this.f38394e;
        } else {
            this.f38391b = i12;
        }
        setText(this.f38391b);
        d();
    }

    public void setLimitData(int i12, int i13, int i14) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-804078908")) {
            iSurgeon.surgeon$dispatch("-804078908", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)});
            return;
        }
        if (i14 >= 0) {
            this.f38393d = i14;
        }
        this.f38394e = i13;
        setData(i12, i14);
    }

    public void setMinLimitToast(@NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2143137648")) {
            iSurgeon.surgeon$dispatch("-2143137648", new Object[]{this, str});
        } else {
            this.f38396g = str;
        }
    }

    public void setOnTextChangeListener(b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1523396516")) {
            iSurgeon.surgeon$dispatch("-1523396516", new Object[]{this, bVar});
        } else {
            this.f38399j = bVar;
        }
    }

    public void setTrackPage(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "128328244")) {
            iSurgeon.surgeon$dispatch("128328244", new Object[]{this, str});
        } else {
            this.f38398i = str;
        }
    }

    public void setData(int i12, int i13, int i14) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "179802919")) {
            iSurgeon.surgeon$dispatch("179802919", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)});
            return;
        }
        if (i14 >= 0) {
            this.f38393d = i14;
        }
        setData(i12, i13);
    }

    public QuantityModifyView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f38391b = 1;
        this.f38392c = -1;
        this.f38393d = 9999;
        this.f38394e = 1;
        this.f38397h = true;
        c(context, attributeSet);
    }
}
