package com.aliexpress.android.moduleaisku.ui.component;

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
import com.alibaba.global.payment.ui.widgets.k0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.util.z;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.service.utils.l;
import com.aliexpress.service.utils.x;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AISkuQuantityModifyView extends LinearLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int STOCK_NODATA = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TextView f22457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f22458b;
    View bt_quantity_minus;
    View bt_quantity_minus_action;
    View bt_quantity_plus;
    View bt_quantity_plus_action;
    View bt_quantity_text_action;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f22459c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f22460d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f22461e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Context f22462f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f22463g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f22464h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f22465i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public b f22466j;

    public class a implements TextView.OnEditorActionListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public final boolean onEditorAction(TextView textView, int i12, KeyEvent keyEvent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1105035830")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1105035830", new Object[]{this, textView, Integer.valueOf(i12), keyEvent})).booleanValue();
            }
            AISkuQuantityModifyView aISkuQuantityModifyView = AISkuQuantityModifyView.this;
            if (i12 != 6 || x.c(aISkuQuantityModifyView.f22457a.getText().toString())) {
                aISkuQuantityModifyView.setText(aISkuQuantityModifyView.f22458b);
                return false;
            }
            try {
                int i13 = Integer.parseInt(aISkuQuantityModifyView.f22457a.getText().toString());
                if (aISkuQuantityModifyView.f22459c != -1 && i13 > aISkuQuantityModifyView.f22459c) {
                    aISkuQuantityModifyView.f22458b = aISkuQuantityModifyView.f22459c;
                } else if (aISkuQuantityModifyView.f22458b > aISkuQuantityModifyView.f22460d) {
                    aISkuQuantityModifyView.f22458b = aISkuQuantityModifyView.f22460d;
                } else if (i13 < 1) {
                    aISkuQuantityModifyView.f22458b = 1;
                } else {
                    aISkuQuantityModifyView.f22458b = i13;
                }
            } catch (NumberFormatException e12) {
                l.d("", e12, new Object[0]);
            }
            ((InputMethodManager) aISkuQuantityModifyView.f22462f.getSystemService("input_method")).hideSoftInputFromWindow(aISkuQuantityModifyView.f22457a.getWindowToken(), 0);
            if (aISkuQuantityModifyView.f22466j != null) {
                aISkuQuantityModifyView.f22466j.a(aISkuQuantityModifyView.f22458b);
            }
            aISkuQuantityModifyView.setText(aISkuQuantityModifyView.f22458b);
            return true;
        }
    }

    public interface b {
        void a(int i12);

        boolean b();

        void c(int i12);
    }

    public AISkuQuantityModifyView(Context context) {
        super(context);
        this.f22458b = 1;
        this.f22459c = -1;
        this.f22460d = 9999;
        this.f22461e = 1;
        this.f22464h = true;
        c(context, null);
    }

    public static /* synthetic */ void a(AISkuQuantityModifyView aISkuQuantityModifyView) {
        b bVar = aISkuQuantityModifyView.f22466j;
        if (bVar == null || !bVar.b()) {
            int i12 = aISkuQuantityModifyView.f22458b;
            if (i12 > aISkuQuantityModifyView.f22461e) {
                int i13 = i12 - 1;
                aISkuQuantityModifyView.f22458b = i13;
                b bVar2 = aISkuQuantityModifyView.f22466j;
                if (bVar2 != null) {
                    bVar2.a(i13);
                }
            } else {
                if (!TextUtils.isEmpty(aISkuQuantityModifyView.f22463g)) {
                    ToastUtil.b(aISkuQuantityModifyView.getContext(), 1, aISkuQuantityModifyView.f22463g);
                }
                aISkuQuantityModifyView.f22458b = aISkuQuantityModifyView.f22461e;
            }
            aISkuQuantityModifyView.d();
            aISkuQuantityModifyView.setText(aISkuQuantityModifyView.f22458b);
            String str = aISkuQuantityModifyView.f22465i;
            if (str != null) {
                ke.i.F(str, "QuantityMinus", new HashMap());
            }
        }
    }

    public static /* synthetic */ void b(AISkuQuantityModifyView aISkuQuantityModifyView) {
        b bVar = aISkuQuantityModifyView.f22466j;
        if (bVar == null || !bVar.b()) {
            int i12 = aISkuQuantityModifyView.f22459c;
            int iMin = 9999;
            if (i12 != -1 && i12 > 0) {
                iMin = Math.min(9999, i12);
            }
            int i13 = aISkuQuantityModifyView.f22460d;
            if (i13 > 0) {
                iMin = Math.min(iMin, i13);
            }
            int i14 = aISkuQuantityModifyView.f22458b + 1;
            aISkuQuantityModifyView.f22458b = i14;
            b bVar2 = aISkuQuantityModifyView.f22466j;
            if (bVar2 != null) {
                bVar2.c(i14);
            }
            z zVar = z.f23194a;
            if (!zVar.H()) {
                aISkuQuantityModifyView.d();
            }
            int i15 = aISkuQuantityModifyView.f22458b;
            if (i15 > iMin) {
                aISkuQuantityModifyView.f22458b = iMin;
            } else {
                b bVar3 = aISkuQuantityModifyView.f22466j;
                if (bVar3 != null) {
                    bVar3.a(i15);
                }
            }
            if (zVar.H()) {
                aISkuQuantityModifyView.d();
            }
            aISkuQuantityModifyView.setText(aISkuQuantityModifyView.f22458b);
            String str = aISkuQuantityModifyView.f22465i;
            if (str != null) {
                ke.i.F(str, "QuantityPlus", new HashMap());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setText(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "728400197")) {
            iSurgeon.surgeon$dispatch("728400197", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f22457a.setText(String.valueOf(i12));
        }
    }

    public final void c(Context context, AttributeSet attributeSet) {
        int i12 = 2;
        int i13 = 3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-564539117")) {
            iSurgeon.surgeon$dispatch("-564539117", new Object[]{this, context, attributeSet});
            return;
        }
        this.f22462f = context;
        View viewInflate = ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(2131560740, (ViewGroup) null);
        this.bt_quantity_minus_action = viewInflate.findViewById(2131362440);
        this.bt_quantity_minus = viewInflate.findViewById(2131362439);
        this.bt_quantity_plus_action = viewInflate.findViewById(2131362442);
        this.bt_quantity_plus = viewInflate.findViewById(2131362441);
        this.bt_quantity_text_action = viewInflate.findViewById(2131367780);
        this.f22457a = (TextView) viewInflate.findViewById(2131367779);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-920677071")) {
            iSurgeon2.surgeon$dispatch("-920677071", new Object[]{this, context, attributeSet});
        } else if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.f24996c, 0, 0);
            if (typedArrayObtainStyledAttributes != null) {
                try {
                    if (!isInEditMode()) {
                        int color = typedArrayObtainStyledAttributes.getColor(1, getResources().getColor(2131100054));
                        float dimension = typedArrayObtainStyledAttributes.getDimension(3, getResources().getDimension(2131165472));
                        this.f22464h = typedArrayObtainStyledAttributes.getBoolean(0, true);
                        Typeface font = Typeface.DEFAULT;
                        try {
                            font = Build.VERSION.SDK_INT >= 26 ? typedArrayObtainStyledAttributes.getFont(2) : androidx.core.content.res.a.c(typedArrayObtainStyledAttributes.getResourceId(2, 0), context);
                        } catch (Exception e12) {
                            l.d("AISkuQuantityModifyView", e12, new Object[0]);
                        }
                        this.f22457a.setTextColor(color);
                        this.f22457a.setTextSize(0, dimension);
                        this.f22457a.setTypeface(font);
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
        setText(this.f22461e);
        addView(viewInflate);
        this.bt_quantity_minus_action.setOnClickListener(new com.alibaba.aliexpress.android.search.image.presenter.e(this, i13));
        this.bt_quantity_plus_action.setOnClickListener(new com.alibaba.aliexpress.android.search.image.presenter.f(this, i13));
        this.bt_quantity_text_action.setOnClickListener(new k0(this, i12));
        this.f22457a.setOnEditorActionListener(new a());
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1374840252")) {
            iSurgeon.surgeon$dispatch("-1374840252", new Object[]{this});
            return;
        }
        if (this.f22458b == 1 && z.f23194a.H()) {
            this.bt_quantity_minus_action.setEnabled(false);
            this.bt_quantity_minus_action.setContentDescription("minus, disabled");
            this.bt_quantity_minus.setEnabled(false);
        } else if (this.f22458b <= this.f22461e) {
            this.bt_quantity_minus_action.setEnabled(!TextUtils.isEmpty(this.f22463g));
            this.bt_quantity_minus_action.setContentDescription("minus, disabled");
            this.bt_quantity_minus.setEnabled(false);
        } else {
            this.bt_quantity_minus_action.setEnabled(true);
            this.bt_quantity_minus_action.setContentDescription("minus, enabled");
            this.bt_quantity_minus.setEnabled(true);
        }
        int i12 = this.f22459c;
        if ((i12 == -1 || i12 <= 0 || this.f22458b < i12) && this.f22458b < this.f22460d) {
            this.bt_quantity_plus_action.setEnabled(true);
            this.bt_quantity_plus_action.setContentDescription("plus, enabled");
            this.bt_quantity_plus.setEnabled(true);
        } else {
            this.bt_quantity_plus_action.setEnabled(!this.f22464h);
            this.bt_quantity_plus_action.setContentDescription("plus, disabled");
            this.bt_quantity_plus.setEnabled(false);
        }
        if (this.f22458b < this.f22460d) {
            this.bt_quantity_text_action.setEnabled(true);
        } else {
            this.bt_quantity_text_action.setEnabled(false);
        }
    }

    public int getNum() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1555180800") ? ((Integer) iSurgeon.surgeon$dispatch("1555180800", new Object[]{this})).intValue() : this.f22458b;
    }

    public void setData(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1779791361")) {
            iSurgeon.surgeon$dispatch("1779791361", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        this.f22459c = i13;
        if (i12 <= 0) {
            this.f22458b = this.f22461e;
        } else {
            this.f22458b = i12;
        }
        setText(this.f22458b);
        d();
    }

    public void setLimitData(int i12, int i13, int i14) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "41063849")) {
            iSurgeon.surgeon$dispatch("41063849", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)});
            return;
        }
        if (i14 >= 0) {
            this.f22460d = i14;
        }
        this.f22461e = i13;
        setData(i12, i14);
    }

    public void setMinLimitToast(@NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1613432437")) {
            iSurgeon.surgeon$dispatch("-1613432437", new Object[]{this, str});
        } else {
            this.f22463g = str;
        }
    }

    public void setOnTextChangeListener(b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "87199133")) {
            iSurgeon.surgeon$dispatch("87199133", new Object[]{this, bVar});
        } else {
            this.f22466j = bVar;
        }
    }

    public void setTrackPage(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-372080465")) {
            iSurgeon.surgeon$dispatch("-372080465", new Object[]{this, str});
        } else {
            this.f22465i = str;
        }
    }

    public void setData(int i12, int i13, int i14) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-661013214")) {
            iSurgeon.surgeon$dispatch("-661013214", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)});
            return;
        }
        if (i14 >= 0) {
            this.f22460d = i14;
        }
        setData(i12, i13);
    }

    public AISkuQuantityModifyView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22458b = 1;
        this.f22459c = -1;
        this.f22460d = 9999;
        this.f22461e = 1;
        this.f22464h = true;
        c(context, attributeSet);
    }
}
