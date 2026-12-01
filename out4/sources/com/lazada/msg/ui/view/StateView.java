package com.lazada.msg.ui.view;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.google.android.material.button.MaterialButton;
import com.lazada.msg.ui.model.StateData;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class StateView extends ConstraintLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int STATE_EMPTY = 1;
    public static final int STATE_ERROR = 2;
    public static final int STATE_HIDE = 0;
    public static final int STATE_NO_NETWORK = 3;
    public CharSequence A;
    public CharSequence B;
    public CharSequence C;
    public CharSequence D;
    public CharSequence E;
    public CharSequence F;
    public AppCompatImageView G;
    public AppCompatTextView H;
    public AppCompatTextView I;
    public MaterialButton J;
    public float K;
    public a L;
    public boolean m;

    @DrawableRes
    public int n;
    public Drawable o;
    public boolean p;

    @DrawableRes
    public int q;
    public Drawable r;
    public boolean s;

    @DrawableRes
    public int t;
    public Drawable u;
    public boolean v;

    @State
    public int w;
    public CharSequence x;
    public CharSequence y;
    public CharSequence z;

    public @interface State {
    }

    public interface a {
        void onStateActionClick(@NonNull View view, @State int i);
    }

    public StateView(@NonNull Context context) {
        this(context, null);
    }

    private void setState(@State int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "331111104")) {
            iSurgeon.surgeon$dispatch("331111104", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        if (i == 1) {
            showEmpty();
            return;
        }
        if (i == 2) {
            showError();
        } else if (i == 3) {
            showNoNetwork();
        } else {
            hide();
        }
    }

    public final void c(@DrawableRes int i, @Nullable CharSequence charSequence, @Nullable CharSequence charSequence2, @Nullable CharSequence charSequence3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-733253926")) {
            iSurgeon.surgeon$dispatch("-733253926", new Object[]{this, Integer.valueOf(i), charSequence, charSequence2, charSequence3});
            return;
        }
        setVisibility(0);
        this.G.setImageResource(i);
        e(charSequence, charSequence2, charSequence3);
    }

    public final void d(@Nullable Drawable drawable, @Nullable CharSequence charSequence, @Nullable CharSequence charSequence2, @Nullable CharSequence charSequence3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "227077189")) {
            iSurgeon.surgeon$dispatch("227077189", new Object[]{this, drawable, charSequence, charSequence2, charSequence3});
            return;
        }
        setVisibility(0);
        this.G.setImageDrawable(drawable);
        e(charSequence, charSequence2, charSequence3);
    }

    public final void e(@Nullable CharSequence charSequence, @Nullable CharSequence charSequence2, @Nullable CharSequence charSequence3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-8119141")) {
            iSurgeon.surgeon$dispatch("-8119141", new Object[]{this, charSequence, charSequence2, charSequence3});
            return;
        }
        if (TextUtils.isEmpty(charSequence)) {
            this.H.setVisibility(8);
        } else {
            this.H.setVisibility(0);
            this.H.setText(charSequence);
        }
        if (TextUtils.isEmpty(charSequence2)) {
            this.I.setVisibility(8);
        } else {
            this.I.setVisibility(0);
            this.I.setText(charSequence2);
        }
        if (TextUtils.isEmpty(charSequence3)) {
            this.J.setVisibility(8);
        } else {
            this.J.setVisibility(0);
            this.J.setText(charSequence3);
        }
    }

    @State
    public int getCurrentState() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1718950941") ? ((Integer) iSurgeon.surgeon$dispatch("1718950941", new Object[]{this})).intValue() : this.w;
    }

    public void hide() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "867525200")) {
            iSurgeon.surgeon$dispatch("867525200", new Object[]{this});
        } else {
            this.w = 0;
            setVisibility(8);
        }
    }

    public void setDefaultEmptyActionText(@StringRes int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-101084804")) {
            iSurgeon.surgeon$dispatch("-101084804", new Object[]{this, Integer.valueOf(i)});
        } else {
            setDefaultEmptyActionText(getResources().getString(i));
        }
    }

    public void setDefaultEmptyDrawable(@DrawableRes int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1349973719")) {
            iSurgeon.surgeon$dispatch("1349973719", new Object[]{this, Integer.valueOf(i)});
        } else {
            if (this.q == i) {
                return;
            }
            this.q = i;
            this.s = true;
        }
    }

    public void setDefaultEmptyText(@StringRes int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1400707430")) {
            iSurgeon.surgeon$dispatch("1400707430", new Object[]{this, Integer.valueOf(i)});
        } else {
            setDefaultEmptyText(getResources().getString(i));
        }
    }

    public void setDefaultEmptyTitleText(@StringRes int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1143803304")) {
            iSurgeon.surgeon$dispatch("1143803304", new Object[]{this, Integer.valueOf(i)});
        } else {
            setDefaultEmptyTitleText(getResources().getString(i));
        }
    }

    public void setDefaultErrorActionText(@StringRes int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1790084361")) {
            iSurgeon.surgeon$dispatch("-1790084361", new Object[]{this, Integer.valueOf(i)});
        } else {
            setDefaultErrorActionText(getResources().getString(i));
        }
    }

    public void setDefaultErrorDrawable(@DrawableRes int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2099053330")) {
            iSurgeon.surgeon$dispatch("2099053330", new Object[]{this, Integer.valueOf(i)});
        } else {
            if (this.n == i) {
                return;
            }
            this.n = i;
            this.p = true;
        }
    }

    public void setDefaultErrorText(@StringRes int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-797934815")) {
            iSurgeon.surgeon$dispatch("-797934815", new Object[]{this, Integer.valueOf(i)});
        } else {
            setDefaultErrorText(getResources().getString(i));
        }
    }

    public void setDefaultErrorTitleText(@StringRes int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1404532531")) {
            iSurgeon.surgeon$dispatch("-1404532531", new Object[]{this, Integer.valueOf(i)});
        } else {
            setDefaultErrorTitleText(getResources().getString(i));
        }
    }

    public void setDefaultNoNetworkActionText(@StringRes int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2099043932")) {
            iSurgeon.surgeon$dispatch("2099043932", new Object[]{this, Integer.valueOf(i)});
        } else {
            setDefaultNoNetworkActionText(getResources().getString(i));
        }
    }

    public void setDefaultNoNetworkDrawable(@DrawableRes int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1674050487")) {
            iSurgeon.surgeon$dispatch("1674050487", new Object[]{this, Integer.valueOf(i)});
        } else {
            if (this.t == i) {
                return;
            }
            this.t = i;
            this.v = true;
        }
    }

    public void setDefaultNoNetworkText(@StringRes int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1831629242")) {
            iSurgeon.surgeon$dispatch("-1831629242", new Object[]{this, Integer.valueOf(i)});
        } else {
            setDefaultNoNetworkText(getResources().getString(i));
        }
    }

    public void setDefaultNoNetworkTitleText(@StringRes int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1694718776")) {
            iSurgeon.surgeon$dispatch("-1694718776", new Object[]{this, Integer.valueOf(i)});
        } else {
            setDefaultNoNetworkTitleText(getResources().getString(i));
        }
    }

    public void setOnStateClickListener(a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "892858936")) {
            iSurgeon.surgeon$dispatch("892858936", new Object[]{this, aVar});
        } else {
            this.L = aVar;
        }
    }

    public void setVerticalBias(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1494018841")) {
            iSurgeon.surgeon$dispatch("1494018841", new Object[]{this, Float.valueOf(f)});
            return;
        }
        if (this.K == f) {
            return;
        }
        this.K = f;
        AppCompatImageView appCompatImageView = this.G;
        if (appCompatImageView != null) {
            ViewGroup.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) appCompatImageView.getLayoutParams();
            if (((ConstraintLayout.LayoutParams) layoutParams).A != f) {
                ((ConstraintLayout.LayoutParams) layoutParams).A = f;
                this.G.setLayoutParams(layoutParams);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r6v18, types: [android.view.View, com.google.android.material.button.MaterialButton] */
    public void setVisibility(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1208354721")) {
            iSurgeon.surgeon$dispatch("-1208354721", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        super/*android.view.ViewGroup*/.setVisibility(i);
        if (i == 0 || i == 4) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-450196308")) {
                iSurgeon2.surgeon$dispatch("-450196308", new Object[]{this});
                return;
            }
            if (this.m) {
                return;
            }
            this.m = true;
            LayoutInflater.from(getContext()).inflate(2131560137, (ViewGroup) this, true);
            AppCompatImageView appCompatImageView = (AppCompatImageView) findViewById(2131366523);
            this.G = appCompatImageView;
            ((ConstraintLayout.LayoutParams) appCompatImageView.getLayoutParams()).A = this.K;
            this.H = (AppCompatTextView) findViewById(2131366527);
            this.I = (AppCompatTextView) findViewById(2131366522);
            ?? r6 = (MaterialButton) findViewById(2131361915);
            this.J = r6;
            r6.setOnClickListener(new k(this));
        }
    }

    public void showEmpty() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1228060648")) {
            iSurgeon.surgeon$dispatch("1228060648", new Object[]{this});
        } else {
            showEmpty(this.B);
        }
    }

    public void showError() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1423043917")) {
            iSurgeon.surgeon$dispatch("1423043917", new Object[]{this});
        } else {
            showError(this.y);
        }
    }

    public void showErrorOrDefault(@Nullable CharSequence charSequence) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-113407805")) {
            iSurgeon.surgeon$dispatch("-113407805", new Object[]{this, charSequence});
        } else if (TextUtils.isEmpty(charSequence)) {
            showError(this.x, this.y, this.z);
        } else {
            showError(this.x, charSequence, this.z);
        }
    }

    public void showNoNetwork() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1847678968")) {
            iSurgeon.surgeon$dispatch("-1847678968", new Object[]{this});
        } else {
            showNoNetwork(this.E);
        }
    }

    public void showState(@Nullable StateData stateData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2078699315")) {
            iSurgeon.surgeon$dispatch("-2078699315", new Object[]{this, stateData});
            return;
        }
        if (stateData == null) {
            hide();
            return;
        }
        Context context = getContext();
        if (!stateData.showDefault) {
            if (stateData.isError) {
                showError(stateData.iconResId, stateData.getTitle(context), stateData.getHint(context), stateData.showRefresh ? this.z : null);
                return;
            } else {
                showEmpty(stateData.iconResId, stateData.getTitle(context), stateData.getHint(context), stateData.showRefresh ? this.C : null);
                return;
            }
        }
        if (stateData.isError) {
            CharSequence title = stateData.getTitle(context);
            if (TextUtils.isEmpty(title)) {
                title = this.x;
            }
            CharSequence hint = stateData.getHint(context);
            if (TextUtils.isEmpty(hint)) {
                hint = this.y;
            }
            int i = stateData.iconResId;
            if (i == 0) {
                showError(title, hint, stateData.showRefresh ? this.z : null);
                return;
            } else {
                showError(i, title, hint, stateData.showRefresh ? this.z : null);
                return;
            }
        }
        CharSequence title2 = stateData.getTitle(context);
        if (TextUtils.isEmpty(title2)) {
            title2 = this.A;
        }
        CharSequence hint2 = stateData.getHint(context);
        if (TextUtils.isEmpty(hint2)) {
            hint2 = this.B;
        }
        int i2 = stateData.iconResId;
        if (i2 == 0) {
            showEmpty(title2, hint2, stateData.showRefresh ? this.C : null);
        } else {
            showEmpty(i2, title2, hint2, stateData.showRefresh ? this.C : null);
        }
    }

    public StateView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 2130970309);
    }

    public void setDefaultEmptyActionText(CharSequence charSequence) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-144077301")) {
            iSurgeon.surgeon$dispatch("-144077301", new Object[]{this, charSequence});
        } else {
            this.C = charSequence;
        }
    }

    public void setDefaultEmptyText(CharSequence charSequence) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-968179999")) {
            iSurgeon.surgeon$dispatch("-968179999", new Object[]{this, charSequence});
        } else {
            this.B = charSequence;
        }
    }

    public void setDefaultEmptyTitleText(CharSequence charSequence) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-179363745")) {
            iSurgeon.surgeon$dispatch("-179363745", new Object[]{this, charSequence});
        } else {
            this.A = charSequence;
        }
    }

    public void setDefaultErrorActionText(@Nullable CharSequence charSequence) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-830526928")) {
            iSurgeon.surgeon$dispatch("-830526928", new Object[]{this, charSequence});
        } else {
            this.z = charSequence;
        }
    }

    public void setDefaultErrorText(CharSequence charSequence) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "339581638")) {
            iSurgeon.surgeon$dispatch("339581638", new Object[]{this, charSequence});
        } else {
            this.y = charSequence;
        }
    }

    public void setDefaultErrorTitleText(@Nullable CharSequence charSequence) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-894243942")) {
            iSurgeon.surgeon$dispatch("-894243942", new Object[]{this, charSequence});
        } else {
            this.x = charSequence;
        }
    }

    public void setDefaultNoNetworkActionText(CharSequence charSequence) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1800551125")) {
            iSurgeon.surgeon$dispatch("-1800551125", new Object[]{this, charSequence});
        } else {
            this.F = charSequence;
        }
    }

    public void setDefaultNoNetworkText(CharSequence charSequence) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-598815231")) {
            iSurgeon.surgeon$dispatch("-598815231", new Object[]{this, charSequence});
        } else {
            this.E = charSequence;
        }
    }

    public void setDefaultNoNetworkTitleText(CharSequence charSequence) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-786987713")) {
            iSurgeon.surgeon$dispatch("-786987713", new Object[]{this, charSequence});
        } else {
            this.D = charSequence;
        }
    }

    public void showEmpty(@StringRes int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-584796133")) {
            iSurgeon.surgeon$dispatch("-584796133", new Object[]{this, Integer.valueOf(i)});
        } else {
            showEmpty(getResources().getString(i));
        }
    }

    public void showError(@StringRes int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1164717910")) {
            iSurgeon.surgeon$dispatch("1164717910", new Object[]{this, Integer.valueOf(i)});
        } else {
            showError(getResources().getString(i));
        }
    }

    public void showNoNetwork(@StringRes int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1443443717")) {
            iSurgeon.surgeon$dispatch("-1443443717", new Object[]{this, Integer.valueOf(i)});
        } else {
            showNoNetwork(getResources().getString(i));
        }
    }

    public StateView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 2131952768);
    }

    public void showEmpty(@Nullable CharSequence charSequence) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1946903692")) {
            iSurgeon.surgeon$dispatch("1946903692", new Object[]{this, charSequence});
        } else {
            showEmpty(this.A, charSequence, this.C);
        }
    }

    public void showError(@Nullable CharSequence charSequence) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2041182961")) {
            iSurgeon.surgeon$dispatch("2041182961", new Object[]{this, charSequence});
        } else {
            showError(this.x, charSequence, this.z);
        }
    }

    public void showNoNetwork(@Nullable CharSequence charSequence) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-101649236")) {
            iSurgeon.surgeon$dispatch("-101649236", new Object[]{this, charSequence});
        } else {
            showNoNetwork(this.D, charSequence, this.F);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StateView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.p = true;
        this.s = true;
        this.v = true;
        setClickable(true);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, com.aliexpress.app.d.y3, i, i2);
        this.n = typedArrayObtainStyledAttributes.getResourceId(5, 0);
        this.x = typedArrayObtainStyledAttributes.getString(7);
        this.y = typedArrayObtainStyledAttributes.getString(6);
        this.z = typedArrayObtainStyledAttributes.getString(4);
        this.q = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        this.A = typedArrayObtainStyledAttributes.getString(3);
        this.B = typedArrayObtainStyledAttributes.getString(2);
        this.C = typedArrayObtainStyledAttributes.getString(0);
        this.t = typedArrayObtainStyledAttributes.getResourceId(9, 0);
        this.D = typedArrayObtainStyledAttributes.getString(11);
        this.E = typedArrayObtainStyledAttributes.getString(10);
        this.F = typedArrayObtainStyledAttributes.getString(8);
        this.K = typedArrayObtainStyledAttributes.getFloat(13, this.K);
        int i3 = typedArrayObtainStyledAttributes.getInt(12, 0);
        typedArrayObtainStyledAttributes.recycle();
        setState(i3);
    }

    public void setDefaultEmptyDrawable(Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1641255216")) {
            iSurgeon.surgeon$dispatch("-1641255216", new Object[]{this, drawable});
        } else {
            this.r = drawable;
        }
    }

    public void setDefaultErrorDrawable(@Nullable Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1090314421")) {
            iSurgeon.surgeon$dispatch("1090314421", new Object[]{this, drawable});
        } else {
            this.o = drawable;
        }
    }

    public void setDefaultNoNetworkDrawable(Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "896417264")) {
            iSurgeon.surgeon$dispatch("896417264", new Object[]{this, drawable});
        } else {
            this.u = drawable;
        }
    }

    public void showEmpty(@StringRes int i, @StringRes int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-948781496")) {
            iSurgeon.surgeon$dispatch("-948781496", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            Resources resources = getResources();
            showEmpty(resources.getString(i), resources.getString(i2), this.C);
        }
    }

    public void showError(@StringRes int i, @StringRes int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1746546285")) {
            iSurgeon.surgeon$dispatch("1746546285", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            Resources resources = getResources();
            showError(resources.getString(i), resources.getString(i2), this.z);
        }
    }

    public void showNoNetwork(@StringRes int i, @StringRes int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1797052824")) {
            iSurgeon.surgeon$dispatch("-1797052824", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            Resources resources = getResources();
            showNoNetwork(resources.getString(i), resources.getString(i2), this.F);
        }
    }

    public void showEmpty(@Nullable CharSequence charSequence, @Nullable CharSequence charSequence2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1181653712")) {
            iSurgeon.surgeon$dispatch("-1181653712", new Object[]{this, charSequence, charSequence2});
        } else {
            showEmpty(charSequence, charSequence2, this.C);
        }
    }

    public void showError(@Nullable CharSequence charSequence, @Nullable CharSequence charSequence2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1185129323")) {
            iSurgeon.surgeon$dispatch("-1185129323", new Object[]{this, charSequence, charSequence2});
        } else {
            showError(charSequence, charSequence2, this.z);
        }
    }

    public void showNoNetwork(@Nullable CharSequence charSequence, @Nullable CharSequence charSequence2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-774859440")) {
            iSurgeon.surgeon$dispatch("-774859440", new Object[]{this, charSequence, charSequence2});
        } else {
            showNoNetwork(charSequence, charSequence2, this.F);
        }
    }

    public void showEmpty(@StringRes int i, @StringRes int i2, @StringRes int i3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "652574139")) {
            iSurgeon.surgeon$dispatch("652574139", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
        } else {
            Resources resources = getResources();
            showEmpty(resources.getString(i), resources.getString(i2), resources.getString(i3));
        }
    }

    public void showError(@StringRes int i, @StringRes int i2, @StringRes int i3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1691610570")) {
            iSurgeon.surgeon$dispatch("-1691610570", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
        } else {
            Resources resources = getResources();
            showError(resources.getString(i), resources.getString(i2), resources.getString(i3));
        }
    }

    public void showNoNetwork(@StringRes int i, @StringRes int i2, @StringRes int i3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "125966747")) {
            iSurgeon.surgeon$dispatch("125966747", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
        } else {
            Resources resources = getResources();
            showNoNetwork(resources.getString(i), resources.getString(i2), resources.getString(i3));
        }
    }

    public void showEmpty(@Nullable CharSequence charSequence, @Nullable CharSequence charSequence2, @Nullable CharSequence charSequence3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-66537004")) {
            iSurgeon.surgeon$dispatch("-66537004", new Object[]{this, charSequence, charSequence2, charSequence3});
            return;
        }
        if (this.s) {
            this.s = false;
            this.r = this.q == 0 ? null : AppCompatResources.getDrawable(getContext(), this.q);
        }
        this.w = 1;
        d(this.r, charSequence, charSequence2, charSequence3);
    }

    public void showError(@Nullable CharSequence charSequence, @Nullable CharSequence charSequence2, @Nullable CharSequence charSequence3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2133660217")) {
            iSurgeon.surgeon$dispatch("2133660217", new Object[]{this, charSequence, charSequence2, charSequence3});
            return;
        }
        if (this.p) {
            this.p = false;
            this.o = this.n == 0 ? null : AppCompatResources.getDrawable(getContext(), this.n);
        }
        this.w = 2;
        d(this.o, charSequence, charSequence2, charSequence3);
    }

    public void showNoNetwork(@Nullable CharSequence charSequence, @Nullable CharSequence charSequence2, @Nullable CharSequence charSequence3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1681815052")) {
            iSurgeon.surgeon$dispatch("-1681815052", new Object[]{this, charSequence, charSequence2, charSequence3});
            return;
        }
        if (this.v) {
            this.v = false;
            this.u = this.t == 0 ? null : AppCompatResources.getDrawable(getContext(), this.t);
        }
        this.w = 3;
        d(this.u, charSequence, charSequence2, charSequence3);
    }

    public void showEmpty(@DrawableRes int i, @Nullable CharSequence charSequence, @Nullable CharSequence charSequence2, @Nullable CharSequence charSequence3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1789280505")) {
            iSurgeon.surgeon$dispatch("-1789280505", new Object[]{this, Integer.valueOf(i), charSequence, charSequence2, charSequence3});
        } else {
            this.w = 1;
            c(i, charSequence, charSequence2, charSequence3);
        }
    }

    public void showError(@DrawableRes int i, @Nullable CharSequence charSequence, @Nullable CharSequence charSequence2, @Nullable CharSequence charSequence3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1992323906")) {
            iSurgeon.surgeon$dispatch("1992323906", new Object[]{this, Integer.valueOf(i), charSequence, charSequence2, charSequence3});
        } else {
            this.w = 2;
            c(i, charSequence, charSequence2, charSequence3);
        }
    }

    public void showNoNetwork(@DrawableRes int i, @Nullable CharSequence charSequence, @Nullable CharSequence charSequence2, @Nullable CharSequence charSequence3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-323292441")) {
            iSurgeon.surgeon$dispatch("-323292441", new Object[]{this, Integer.valueOf(i), charSequence, charSequence2, charSequence3});
        } else {
            this.w = 3;
            c(i, charSequence, charSequence2, charSequence3);
        }
    }

    public void showState(@DrawableRes int i, @Nullable CharSequence charSequence, @Nullable CharSequence charSequence2, @Nullable CharSequence charSequence3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1914509387")) {
            iSurgeon.surgeon$dispatch("1914509387", new Object[]{this, Integer.valueOf(i), charSequence, charSequence2, charSequence3});
        } else {
            this.w = -1;
            c(i, charSequence, charSequence2, charSequence3);
        }
    }

    public void showState(@Nullable Drawable drawable, @Nullable CharSequence charSequence, @Nullable CharSequence charSequence2, @Nullable CharSequence charSequence3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1647740212")) {
            iSurgeon.surgeon$dispatch("1647740212", new Object[]{this, drawable, charSequence, charSequence2, charSequence3});
        } else {
            this.w = -1;
            d(drawable, charSequence, charSequence2, charSequence3);
        }
    }
}
