package com.alibaba.felin.optional.dialog;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.text.method.LinkMovementMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.ColorRes;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import com.aliexpress.module.dispute.api.pojo.QueryCreateIssueResult;
import com.aliexpress.module.dispute.ui.ReturnMethodFragment;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class MaterialDialog extends ij.a implements View.OnClickListener, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MDRootLayout f10481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f10482c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ListView f10483d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ImageView f10484e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f10485f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final View f10486g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ProgressBar f10487h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextView f10488i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final TextView f10489j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final TextView f10490k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final EditText f10491l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final TextView f10492m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final MDButton f10493n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final MDButton f10494o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final MDButton f10495p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final ListType f10496q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ArrayList f10497r;

    public static class DialogException extends WindowManager.BadTokenException {
        public DialogException(String str) {
            super(str);
        }
    }

    public enum ListType {
        REGULAR,
        SINGLE,
        MULTI;

        public static int getLayoutForType(ListType listType) {
            int i10 = a.f10499b[listType.ordinal()];
            if (i10 == 1) {
                return 2131559124;
            }
            if (i10 == 2) {
                return 2131559126;
            }
            if (i10 == 3) {
                return 2131559125;
            }
            throw new IllegalArgumentException("Not a valid list type");
        }
    }

    public static class NotImplementedException extends Error {
        public NotImplementedException(String str) {
            super(str);
        }
    }

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f10498a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f10499b;

        static {
            int[] iArr = new int[ListType.values().length];
            f10499b = iArr;
            try {
                iArr[ListType.REGULAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10499b[ListType.SINGLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10499b[ListType.MULTI.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[DialogAction.values().length];
            f10498a = iArr2;
            try {
                iArr2[DialogAction.NEUTRAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f10498a[DialogAction.NEGATIVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f10498a[DialogAction.POSITIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public static class b {
        public Integer[] A;
        public boolean B;
        public Typeface C;
        public Typeface D;
        public Drawable E;
        public final int F;
        public BaseAdapter G;
        public DialogInterface.OnDismissListener H;
        public DialogInterface.OnShowListener I;
        public boolean J;
        public int K;
        public int L;
        public boolean M;
        public int N;
        public final int O;
        public final boolean P;
        public final boolean Q;
        public final boolean R;
        public final int S;
        public boolean T;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f10500a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public CharSequence f10501b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final GravityEnum f10502c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final GravityEnum f10503d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final GravityEnum f10504e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public GravityEnum f10505f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final GravityEnum f10506g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f10507h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f10508i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public CharSequence f10509j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public CharSequence[] f10510k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public CharSequence f10511l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public CharSequence f10512m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public View f10513n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f10514o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f10515p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f10516q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f10517r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public c f10518s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public d f10519t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public MaterialMultiSelectListPreference.a f10520u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public com.aliexpress.module.dispute.ui.d f10521v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public Theme f10522w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public boolean f10523x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final float f10524y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public int f10525z;

        public b(@NonNull Context context) {
            GravityEnum gravityEnum = GravityEnum.START;
            this.f10502c = gravityEnum;
            this.f10503d = gravityEnum;
            this.f10504e = GravityEnum.END;
            this.f10505f = gravityEnum;
            this.f10506g = gravityEnum;
            this.f10507h = -1;
            this.f10508i = -1;
            Theme theme = Theme.LIGHT;
            this.f10522w = theme;
            this.f10523x = true;
            this.f10524y = 1.2f;
            this.f10525z = -1;
            this.A = null;
            this.B = true;
            this.F = -1;
            this.N = -2;
            this.O = -1;
            this.P = true;
            this.Q = true;
            this.R = true;
            this.S = -1;
            this.T = false;
            this.f10500a = context;
            int iC = f.c(context, 2130968941, context.getResources().getColor(2131100153));
            this.f10514o = iC;
            int iC2 = f.c(context, R.attr.colorAccent, iC);
            this.f10514o = iC2;
            this.f10515p = iC2;
            this.f10516q = iC2;
            this.f10517r = iC2;
            this.f10522w = f.a(f.c(context, R.attr.textColorPrimary, 0)) ? theme : Theme.DARK;
            if (ij.c.a(false) != null) {
                ij.c cVarA = ij.c.a(true);
                cVarA.getClass();
                this.f10502c = cVarA.f14053a;
                this.f10503d = cVarA.f14054b;
                this.f10504e = cVarA.f14055c;
                this.f10505f = cVarA.f14056d;
                this.f10506g = cVarA.f14057e;
            }
            this.f10502c = f.e(context, 2130969187, this.f10502c);
            this.f10503d = f.e(context, 2130969172, this.f10503d);
            this.f10504e = f.e(context, 2130969169, this.f10504e);
            this.f10505f = f.e(context, 2130969180, this.f10505f);
            this.f10506g = f.e(context, 2130969170, this.f10506g);
        }

        public final void a(@StringRes int i10) {
            this.f10509j = this.f10500a.getText(i10);
        }

        public final void b() {
            this.f10508i = this.f10500a.getResources().getColor(2030370850);
            this.T = true;
        }

        public final void c(@ColorRes int i10) {
            this.f10516q = this.f10500a.getResources().getColor(i10);
        }

        public final void d(@StringRes int i10) {
            this.f10512m = this.f10500a.getText(i10);
        }

        public final void e(@ColorRes int i10) {
            this.f10515p = this.f10500a.getResources().getColor(i10);
        }

        public final void f(@StringRes int i10) {
            this.f10511l = this.f10500a.getText(i10);
        }

        public final MaterialDialog g() {
            MaterialDialog materialDialog = new MaterialDialog(this);
            materialDialog.show();
            return materialDialog;
        }

        public final void h(@StringRes int i10) {
            this.f10501b = this.f10500a.getText(i10);
        }
    }

    public interface d {
        boolean a(MaterialDialog materialDialog, View view, int i10, CharSequence charSequence);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @SuppressLint({"InflateParams"})
    public MaterialDialog(b bVar) {
        int i10;
        View view;
        CharSequence[] charSequenceArr;
        CharSequence charSequence;
        Context context = bVar.f10500a;
        Theme theme = bVar.f10522w;
        Theme theme2 = Theme.DARK;
        boolean zB = f.b(context, 2130969173, theme == theme2);
        bVar.f10522w = zB ? theme2 : Theme.LIGHT;
        super(context, zB ? 2131952055 : 2131952056);
        new Handler();
        this.f10482c = bVar;
        Context context2 = bVar.f10500a;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context2);
        if (bVar.f10513n != null) {
            i10 = 2131559119;
        } else {
            CharSequence[] charSequenceArr2 = bVar.f10510k;
            if ((charSequenceArr2 != null && charSequenceArr2.length > 0) || bVar.G != null) {
                i10 = 2131559121;
            } else if (bVar.N > -2) {
                i10 = 2131559122;
            } else {
                i10 = bVar.M ? 2131559123 : 2131559118;
            }
        }
        MDRootLayout mDRootLayout = (MDRootLayout) layoutInflaterFrom.inflate(i10, (ViewGroup) null);
        this.f10481b = mDRootLayout;
        if (bVar.D == null) {
            bVar.D = ij.d.a(getContext(), "Roboto-Medium");
        }
        if (bVar.C == null) {
            bVar.C = ij.d.a(getContext(), "Roboto-Regular");
        }
        setCancelable(bVar.f10523x);
        if (bVar.K == 0) {
            bVar.K = f.c(context2, 2130969164, 0);
        }
        int i11 = bVar.K;
        if (i11 != 0) {
            mDRootLayout.setBackgroundColor(i11);
        }
        bVar.f10515p = f.c(context2, 2130969184, bVar.f10515p);
        bVar.f10517r = f.c(context2, 2130969183, bVar.f10517r);
        bVar.f10516q = f.c(context2, 2130969182, bVar.f10516q);
        bVar.f10514o = f.c(context2, 2130969188, bVar.f10514o);
        int iC = f.c(context2, R.attr.textColorPrimary, 0);
        int iC2 = f.c(context2, 2130969186, iC);
        bVar.f10507h = iC2;
        if (iC2 == iC) {
            if (f.a(iC2)) {
                if (bVar.f10522w == theme2) {
                    bVar.f10507h = f.c(context2, R.attr.textColorPrimaryInverse, 0);
                }
            } else if (bVar.f10522w == Theme.LIGHT) {
                bVar.f10507h = f.c(context2, R.attr.textColorPrimaryInverse, 0);
            }
        }
        if (!bVar.T) {
            int iC3 = f.c(context2, R.attr.textColorSecondary, 0);
            int iC4 = f.c(context2, 2130969171, iC3);
            bVar.f10508i = iC4;
            if (iC4 == iC3) {
                if (f.a(iC4)) {
                    if (bVar.f10522w == theme2) {
                        bVar.f10508i = f.c(context2, R.attr.textColorSecondaryInverse, 0);
                    }
                } else if (bVar.f10522w == Theme.LIGHT) {
                    bVar.f10508i = f.c(context2, R.attr.textColorSecondaryInverse, 0);
                }
            }
        }
        bVar.L = f.c(context2, 2130969179, bVar.f10508i);
        this.f10485f = (TextView) mDRootLayout.findViewById(2131366812);
        this.f10484e = (ImageView) mDRootLayout.findViewById(2131363849);
        this.f10486g = mDRootLayout.findViewById(2131366816);
        this.f10490k = (TextView) mDRootLayout.findViewById(2131362924);
        this.f10483d = (ListView) mDRootLayout.findViewById(2131362925);
        this.f10493n = (MDButton) mDRootLayout.findViewById(2131362573);
        this.f10494o = (MDButton) mDRootLayout.findViewById(2131362572);
        this.f10495p = (MDButton) mDRootLayout.findViewById(2131362571);
        this.f10493n.setVisibility(bVar.f10511l != null ? 0 : 8);
        this.f10494o.setVisibility(8);
        this.f10495p.setVisibility(bVar.f10512m != null ? 0 : 8);
        if (bVar.E != null) {
            this.f10484e.setVisibility(0);
            this.f10484e.setImageDrawable(bVar.E);
        } else {
            Drawable drawableD = f.d(2130969176, context2);
            if (drawableD != null) {
                this.f10484e.setVisibility(0);
                this.f10484e.setImageDrawable(drawableD);
            } else {
                this.f10484e.setVisibility(8);
            }
        }
        int dimensionPixelSize = bVar.F;
        if (dimensionPixelSize == -1) {
            TypedArray typedArrayObtainStyledAttributes = context2.getTheme().obtainStyledAttributes(new int[]{2130969178});
            try {
                int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
                typedArrayObtainStyledAttributes.recycle();
                dimensionPixelSize = dimensionPixelSize2;
            } catch (Throwable th2) {
                typedArrayObtainStyledAttributes.recycle();
                throw th2;
            }
        }
        dimensionPixelSize = f.b(context2, 2130969177, false) ? context2.getResources().getDimensionPixelSize(2131165617) : dimensionPixelSize;
        if (dimensionPixelSize > -1) {
            this.f10484e.setAdjustViewBounds(true);
            this.f10484e.setMaxHeight(dimensionPixelSize);
            this.f10484e.setMaxWidth(dimensionPixelSize);
            this.f10484e.requestLayout();
        }
        mDRootLayout.setDividerColor(f.c(context2, 2130969175, f.c(getContext(), 2130969174, 0)));
        CharSequence charSequence2 = bVar.f10501b;
        if (charSequence2 == null) {
            this.f10486g.setVisibility(8);
        } else {
            this.f10485f.setText(charSequence2);
            e(this.f10485f, bVar.D);
            this.f10485f.setTextColor(bVar.f10507h);
            this.f10485f.setGravity(bVar.f10502c.getGravityInt());
            this.f10485f.setTextAlignment(bVar.f10502c.getTextAlignment());
        }
        TextView textView = this.f10490k;
        if (textView != null && (charSequence = bVar.f10509j) != null) {
            textView.setText(charSequence);
            this.f10490k.setMovementMethod(new LinkMovementMethod());
            e(this.f10490k, bVar.C);
            this.f10490k.setLineSpacing(0.0f, bVar.f10524y);
            int i12 = bVar.f10515p;
            if (i12 == 0) {
                this.f10490k.setLinkTextColor(f.c(getContext(), R.attr.textColorPrimary, 0));
            } else {
                this.f10490k.setLinkTextColor(i12);
            }
            this.f10490k.setTextColor(bVar.f10508i);
            this.f10490k.setGravity(bVar.f10503d.getGravityInt());
            this.f10490k.setTextAlignment(bVar.f10503d.getTextAlignment());
        } else if (textView != null) {
            textView.setVisibility(8);
        }
        mDRootLayout.setButtonGravity(bVar.f10506g);
        mDRootLayout.setButtonStackedGravity(bVar.f10504e);
        mDRootLayout.setForceStack(false);
        boolean zB2 = f.b(context2, R.attr.textAllCaps, true);
        zB2 = zB2 ? f.b(context2, 2130970411, true) : zB2;
        MDButton mDButton = this.f10493n;
        e(mDButton, bVar.D);
        mDButton.setAllCapsCompat(zB2);
        mDButton.setText(bVar.f10511l);
        mDButton.setTextColor(com.alibaba.felin.optional.dialog.c.a(bVar.f10515p, context2));
        MDButton mDButton2 = this.f10493n;
        DialogAction dialogAction = DialogAction.POSITIVE;
        mDButton2.setStackedSelector(c(dialogAction, true));
        this.f10493n.setDefaultSelector(c(dialogAction, false));
        this.f10493n.setTag(dialogAction);
        this.f10493n.setOnClickListener(this);
        this.f10493n.setVisibility(0);
        MDButton mDButton3 = this.f10495p;
        e(mDButton3, bVar.D);
        mDButton3.setAllCapsCompat(zB2);
        mDButton3.setText(bVar.f10512m);
        mDButton3.setTextColor(com.alibaba.felin.optional.dialog.c.a(bVar.f10516q, context2));
        MDButton mDButton4 = this.f10495p;
        DialogAction dialogAction2 = DialogAction.NEGATIVE;
        mDButton4.setStackedSelector(c(dialogAction2, true));
        this.f10495p.setDefaultSelector(c(dialogAction2, false));
        this.f10495p.setTag(dialogAction2);
        this.f10495p.setOnClickListener(this);
        this.f10495p.setVisibility(0);
        MDButton mDButton5 = this.f10494o;
        e(mDButton5, bVar.D);
        mDButton5.setAllCapsCompat(zB2);
        mDButton5.setText((CharSequence) null);
        mDButton5.setTextColor(com.alibaba.felin.optional.dialog.c.a(bVar.f10517r, context2));
        MDButton mDButton6 = this.f10494o;
        DialogAction dialogAction3 = DialogAction.NEUTRAL;
        mDButton6.setStackedSelector(c(dialogAction3, true));
        this.f10494o.setDefaultSelector(c(dialogAction3, false));
        this.f10494o.setTag(dialogAction3);
        this.f10494o.setOnClickListener(this);
        this.f10494o.setVisibility(0);
        if (bVar.f10520u != null) {
            this.f10497r = new ArrayList();
        }
        ListView listView = this.f10483d;
        if (listView != null && (((charSequenceArr = bVar.f10510k) != null && charSequenceArr.length > 0) || bVar.G != null)) {
            Drawable drawableD2 = f.d(2130969181, context2);
            listView.setSelector(drawableD2 == null ? f.d(2130969181, getContext()) : drawableD2);
            BaseAdapter baseAdapter = bVar.G;
            if (baseAdapter == null) {
                if (bVar.f10519t != null) {
                    this.f10496q = ListType.SINGLE;
                } else if (bVar.f10520u != null) {
                    this.f10496q = ListType.MULTI;
                    if (bVar.A != null) {
                        this.f10497r = new ArrayList(Arrays.asList(bVar.A));
                    }
                } else {
                    this.f10496q = ListType.REGULAR;
                }
                bVar.G = new i(this, ListType.getLayoutForType(this.f10496q), bVar.f10510k);
            } else if (baseAdapter instanceof j) {
                j jVar = (j) baseAdapter;
                jVar.f10552a = this;
                jVar.notifyDataSetChanged();
            }
        }
        if (bVar.M || bVar.N > -2) {
            ProgressBar progressBar = (ProgressBar) mDRootLayout.findViewById(R.id.progress);
            this.f10487h = progressBar;
            if (progressBar != null) {
                ColorStateList colorStateListValueOf = ColorStateList.valueOf(bVar.f10514o);
                progressBar.setProgressTintList(colorStateListValueOf);
                progressBar.setSecondaryProgressTintList(colorStateListValueOf);
                progressBar.setIndeterminateTintList(colorStateListValueOf);
                if (!bVar.M) {
                    this.f10487h.setProgress(0);
                    this.f10487h.setMax(0);
                    TextView textView2 = (TextView) mDRootLayout.findViewById(2131364480);
                    this.f10488i = textView2;
                    textView2.setTextColor(bVar.f10508i);
                    e(this.f10488i, bVar.D);
                    TextView textView3 = (TextView) mDRootLayout.findViewById(2131365056);
                    this.f10489j = textView3;
                    textView3.setTextColor(bVar.f10508i);
                    e(this.f10489j, bVar.C);
                    this.f10489j.setVisibility(8);
                    this.f10488i.setText("0%");
                }
            }
        }
        this.f10491l = (EditText) mDRootLayout.findViewById(R.id.input);
        this.f10492m = (TextView) mDRootLayout.findViewById(2131363953);
        TextView textView4 = this.f10491l;
        if (textView4 != null) {
            e(textView4, bVar.C);
            EditText editText = this.f10491l;
            if (editText != null) {
                editText.addTextChangedListener(new h(this));
            }
            this.f10491l.setHint((CharSequence) null);
            this.f10491l.setSingleLine();
            this.f10491l.setTextColor(bVar.f10508i);
            EditText editText2 = this.f10491l;
            int i13 = bVar.f10508i;
            editText2.setHintTextColor(Color.argb(Math.round(Color.alpha(i13) * 0.3f), Color.red(i13), Color.green(i13), Color.blue(i13)));
            EditText editText3 = this.f10491l;
            boolean z10 = bVar.P;
            boolean z11 = bVar.Q;
            boolean z12 = bVar.R;
            si.b bVar2 = new si.b();
            bVar2.f15896c = z11;
            bVar2.f15895b = z10;
            bVar2.f15897d = z12;
            SoftReference<EditText> softReference = new SoftReference<>(editText3);
            bVar2.f15894a = softReference;
            EditText editText4 = softReference.get();
            if (editText4 != null) {
                editText4.addTextChangedListener(new si.a(bVar2));
            }
            this.f10491l.setBackgroundTintList(ColorStateList.valueOf(bVar.f10514o));
            int i14 = bVar.O;
            if (i14 != -1) {
                this.f10491l.setInputType(i14);
                if ((i14 & 128) == 128) {
                    this.f10491l.setTransformationMethod(PasswordTransformationMethod.getInstance());
                }
            }
        }
        if (bVar.f10513n != null) {
            FrameLayout frameLayout = (FrameLayout) mDRootLayout.findViewById(2131363022);
            View view2 = bVar.f10513n;
            if (bVar.J) {
                Resources resources = getContext().getResources();
                int dimensionPixelSize3 = resources.getDimensionPixelSize(2131165612);
                ScrollView scrollView = new ScrollView(getContext());
                int dimensionPixelSize4 = resources.getDimensionPixelSize(2131165609);
                int dimensionPixelSize5 = resources.getDimensionPixelSize(2131165608);
                scrollView.setClipToPadding(false);
                if (view2 instanceof EditText) {
                    view = view2;
                    scrollView.setPadding(dimensionPixelSize3, dimensionPixelSize4, dimensionPixelSize3, dimensionPixelSize5);
                } else {
                    view = view2;
                    scrollView.setPadding(0, dimensionPixelSize4, 0, dimensionPixelSize5);
                    view2.setPadding(dimensionPixelSize3, 0, dimensionPixelSize3, 0);
                }
                scrollView.addView(view2, new FrameLayout.LayoutParams(-1, -2));
                view = scrollView;
            }
            view = view2;
            frameLayout.addView(view, new ViewGroup.LayoutParams(-1, -2));
        }
        a();
        DialogInterface.OnShowListener onShowListener = bVar.I;
        if (onShowListener != null) {
            this.f14051a = onShowListener;
        }
        DialogInterface.OnDismissListener onDismissListener = bVar.H;
        if (onDismissListener != null) {
            setOnDismissListener(onDismissListener);
        }
        CharSequence[] charSequenceArr3 = bVar.f10510k;
        if ((charSequenceArr3 != null && charSequenceArr3.length != 0) || bVar.G != null) {
            this.f10483d.setAdapter((ListAdapter) bVar.G);
            if (this.f10496q != null || bVar.f10521v != null) {
                this.f10483d.setOnItemClickListener(this);
            }
        }
        setContentView(mDRootLayout);
        ListView listView2 = this.f10483d;
        if (listView2 == null) {
            return;
        }
        listView2.getViewTreeObserver().addOnGlobalLayoutListener(new g(this));
    }

    public final View b(@NonNull DialogAction dialogAction) {
        int i10 = a.f10498a[dialogAction.ordinal()];
        MDRootLayout mDRootLayout = this.f10481b;
        if (i10 != 1) {
            return i10 != 2 ? mDRootLayout.findViewById(2131362573) : mDRootLayout.findViewById(2131362571);
        }
        return mDRootLayout.findViewById(2131362572);
    }

    public final Drawable c(DialogAction dialogAction, boolean z10) {
        b bVar = this.f10482c;
        if (z10) {
            bVar.getClass();
            Drawable drawableD = f.d(2130969168, bVar.f10500a);
            return drawableD != null ? drawableD : f.d(2130969168, getContext());
        }
        int i10 = a.f10498a[dialogAction.ordinal()];
        if (i10 == 1) {
            bVar.getClass();
            Drawable drawableD2 = f.d(2130969166, bVar.f10500a);
            return drawableD2 != null ? drawableD2 : f.d(2130969166, getContext());
        }
        if (i10 != 2) {
            bVar.getClass();
            Drawable drawableD3 = f.d(2130969167, bVar.f10500a);
            return drawableD3 != null ? drawableD3 : f.d(2130969167, getContext());
        }
        bVar.getClass();
        Drawable drawableD4 = f.d(2130969165, bVar.f10500a);
        return drawableD4 != null ? drawableD4 : f.d(2130969165, getContext());
    }

    public final void d(CharSequence[] charSequenceArr) {
        b bVar = this.f10482c;
        BaseAdapter baseAdapter = bVar.G;
        if (baseAdapter == null) {
            throw new IllegalStateException("This MaterialDialog instance does not yet have an adapter set to it. You cannot use setItems().");
        }
        if (!(baseAdapter instanceof i)) {
            throw new IllegalStateException("When using a custom adapter, setItems() cannot be used. Set items through the adapter instead.");
        }
        i iVar = new i(this, ListType.getLayoutForType(this.f10496q), charSequenceArr);
        bVar.G = iVar;
        bVar.f10510k = charSequenceArr;
        this.f10483d.setAdapter((ListAdapter) iVar);
    }

    public final void e(TextView textView, Typeface typeface) {
        if (typeface == null) {
            return;
        }
        textView.setPaintFlags(textView.getPaintFlags() | 128);
        textView.setTypeface(typeface);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i10 = a.f10498a[((DialogAction) view.getTag()).ordinal()];
        b bVar = this.f10482c;
        if (i10 == 1) {
            c cVar = bVar.f10518s;
            if (cVar != null) {
                cVar.b();
            }
            if (bVar.B) {
                dismiss();
                return;
            }
            return;
        }
        if (i10 == 2) {
            c cVar2 = bVar.f10518s;
            if (cVar2 != null) {
                cVar2.a(this);
            }
            if (bVar.B) {
                dismiss();
                return;
            }
            return;
        }
        if (i10 != 3) {
            return;
        }
        c cVar3 = bVar.f10518s;
        if (cVar3 != null) {
            cVar3.c(this);
        }
        if (bVar.f10519t != null) {
            int i11 = bVar.f10525z;
            bVar.f10519t.a(this, view, i11, i11 >= 0 ? bVar.f10510k[i11] : null);
        }
        if (bVar.f10520u != null) {
            Collections.sort(this.f10497r);
            ArrayList arrayList = new ArrayList();
            Iterator it = this.f10497r.iterator();
            while (it.hasNext()) {
                arrayList.add(bVar.f10510k[((Integer) it.next()).intValue()]);
            }
            MaterialMultiSelectListPreference.a aVar = bVar.f10520u;
            ArrayList arrayList2 = this.f10497r;
            Integer[] numArr = (Integer[]) arrayList2.toArray(new Integer[arrayList2.size()]);
            MaterialMultiSelectListPreference materialMultiSelectListPreference = MaterialMultiSelectListPreference.this;
            materialMultiSelectListPreference.onClick(null, -1);
            dismiss();
            HashSet hashSet = new HashSet();
            for (Integer num : numArr) {
                hashSet.add(materialMultiSelectListPreference.getEntryValues()[num.intValue()].toString());
            }
            if (materialMultiSelectListPreference.callChangeListener(hashSet)) {
                materialMultiSelectListPreference.setValues(hashSet);
            }
        }
        if (bVar.B) {
            dismiss();
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
        b bVar = this.f10482c;
        if (bVar.f10521v != null) {
            if (view instanceof TextView) {
                ((TextView) view).getText();
            }
            com.aliexpress.module.dispute.ui.d dVar = bVar.f10521v;
            ReturnMethodFragment.E2(dVar.b).d.m((QueryCreateIssueResult.ReturnGoodsMethod) dVar.a.get(i10));
            dismiss();
            return;
        }
        ListType listType = this.f10496q;
        if (listType == null || listType == ListType.REGULAR) {
            if (bVar.B) {
                dismiss();
                return;
            }
            return;
        }
        if (listType == ListType.MULTI) {
            boolean zContains = this.f10497r.contains(Integer.valueOf(i10));
            CheckBox checkBox = (CheckBox) ((LinearLayout) view).getChildAt(0);
            if (zContains) {
                this.f10497r.remove(Integer.valueOf(i10));
                checkBox.setChecked(false);
                return;
            } else {
                this.f10497r.add(Integer.valueOf(i10));
                checkBox.setChecked(true);
                return;
            }
        }
        if (listType == ListType.SINGLE) {
            if (bVar.B && bVar.f10511l == null) {
                dismiss();
                bVar.f10525z = i10;
                int i11 = bVar.f10525z;
                bVar.f10519t.a(this, view, i11, i11 >= 0 ? bVar.f10510k[i11] : null);
                return;
            }
            if (bVar.f10525z != i10) {
                bVar.f10525z = i10;
                ((i) bVar.G).notifyDataSetChanged();
            }
        }
    }

    @Override // ij.a, android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        super.onShow(dialogInterface);
        EditText editText = this.f10491l;
        if (editText != null) {
            editText.post(new com.alibaba.felin.optional.dialog.d(this, this.f10482c));
            if (this.f10491l.getText().length() > 0) {
                EditText editText2 = this.f10491l;
                editText2.setSelection(editText2.getText().length());
            }
        }
    }

    @Override // android.app.Dialog
    public final void onStop() {
        super.onStop();
        EditText editText = this.f10491l;
        if (editText != null) {
            editText.post(new e(this, this.f10482c));
        }
    }

    @Override // android.app.Dialog
    public final void setTitle(@NonNull CharSequence charSequence) {
        this.f10485f.setText(charSequence);
    }

    @Override // android.app.Dialog
    public final void show() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new IllegalStateException("Dialogs can only be shown from the UI thread.");
        }
        try {
            super.show();
        } catch (RuntimeException unused) {
        }
    }

    public static abstract class c {
        public void a(MaterialDialog materialDialog) {
        }

        public abstract void c(MaterialDialog materialDialog);

        public final Object clone() throws CloneNotSupportedException {
            return super.clone();
        }

        public void b() {
        }
    }
}
