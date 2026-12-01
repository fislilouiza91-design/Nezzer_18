package com.google.android.material.datepicker;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentManager;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.shape.MaterialShapeDrawable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class MaterialDatePicker<S> extends androidx.fragment.app.n {
    public final LinkedHashSet<p<? super S>> a = new LinkedHashSet<>();
    public final LinkedHashSet<View.OnClickListener> b = new LinkedHashSet<>();
    public final LinkedHashSet<DialogInterface.OnCancelListener> c = new LinkedHashSet<>();
    public final LinkedHashSet<DialogInterface.OnDismissListener> d = new LinkedHashSet<>();

    @StyleRes
    public int e;

    @Nullable
    public DateSelector<S> f;
    public v<S> g;

    @Nullable
    public CalendarConstraints h;
    public MaterialCalendar<S> i;

    @StringRes
    public int j;
    public CharSequence k;
    public boolean l;
    public int m;
    public TextView n;
    public CheckableImageButton o;

    @Nullable
    public MaterialShapeDrawable p;
    public Button q;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public @interface InputMode {
    }

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MaterialDatePicker materialDatePicker = MaterialDatePicker.this;
            for (p<? super S> pVar : materialDatePicker.a) {
                materialDatePicker.f.getSelection();
                pVar.a();
            }
            materialDatePicker.dismiss();
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MaterialDatePicker materialDatePicker = MaterialDatePicker.this;
            Iterator<View.OnClickListener> it = materialDatePicker.b.iterator();
            while (it.hasNext()) {
                it.next().onClick(view);
            }
            materialDatePicker.dismiss();
        }
    }

    public class c extends u<S> {
        public c() {
        }

        @Override // com.google.android.material.datepicker.u
        public final void a() {
            MaterialDatePicker.this.q.setEnabled(false);
        }

        @Override // com.google.android.material.datepicker.u
        public final void b(S s) {
            MaterialDatePicker materialDatePicker = MaterialDatePicker.this;
            materialDatePicker.H2();
            materialDatePicker.q.setEnabled(materialDatePicker.f.isSelectionComplete());
        }
    }

    public static int E2(@NonNull Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(2131166088);
        Month month = new Month(b0.g());
        int dimensionPixelSize = resources.getDimensionPixelSize(2131166094);
        int dimensionPixelOffset2 = resources.getDimensionPixelOffset(2131166108);
        int i = month.d;
        return ((i - 1) * dimensionPixelOffset2) + (dimensionPixelSize * i) + (dimensionPixelOffset * 2);
    }

    public static boolean F2(int i, @NonNull Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(lj1.b.b(context, 2130969813, MaterialCalendar.class.getCanonicalName()), new int[]{i});
        boolean z = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        return z;
    }

    public final void G2() {
        v<S> qVar;
        Context contextRequireContext = requireContext();
        int defaultThemeResId = this.e;
        if (defaultThemeResId == 0) {
            defaultThemeResId = this.f.getDefaultThemeResId(contextRequireContext);
        }
        DateSelector<S> dateSelector = this.f;
        CalendarConstraints calendarConstraints = this.h;
        MaterialCalendar<S> materialCalendar = new MaterialCalendar<>();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", defaultThemeResId);
        bundle.putParcelable("GRID_SELECTOR_KEY", dateSelector);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", calendarConstraints);
        bundle.putParcelable("CURRENT_MONTH_KEY", calendarConstraints.getOpenAt());
        materialCalendar.setArguments(bundle);
        this.i = materialCalendar;
        if (this.o.isChecked()) {
            DateSelector<S> dateSelector2 = this.f;
            CalendarConstraints calendarConstraints2 = this.h;
            qVar = new q<>();
            Bundle bundle2 = new Bundle();
            bundle2.putInt("THEME_RES_ID_KEY", defaultThemeResId);
            bundle2.putParcelable("DATE_SELECTOR_KEY", dateSelector2);
            bundle2.putParcelable("CALENDAR_CONSTRAINTS_KEY", calendarConstraints2);
            qVar.setArguments(bundle2);
        } else {
            qVar = this.i;
        }
        this.g = qVar;
        H2();
        FragmentManager childFragmentManager = getChildFragmentManager();
        childFragmentManager.getClass();
        androidx.fragment.app.b bVar = new androidx.fragment.app.b(childFragmentManager);
        bVar.j(2131365113, this.g, (String) null);
        bVar.p();
        this.g.E2(new c());
    }

    public final void H2() {
        String selectionDisplayString = this.f.getSelectionDisplayString(getContext());
        this.n.setContentDescription(String.format(getString(2131889689), selectionDisplayString));
        this.n.setText(selectionDisplayString);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void I2(@NonNull CheckableImageButton checkableImageButton) {
        this.o.setContentDescription(this.o.isChecked() ? checkableImageButton.getContext().getString(2131889714) : checkableImageButton.getContext().getString(2131889716));
    }

    public final void onCancel(@NonNull DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnCancelListener> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().onCancel(dialogInterface);
        }
        super.onCancel(dialogInterface);
    }

    public final void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.e = bundle.getInt("OVERRIDE_THEME_RES_ID");
        this.f = (DateSelector) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.h = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.j = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.k = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.m = bundle.getInt("INPUT_MODE_KEY");
    }

    @NonNull
    public final Dialog onCreateDialog(@Nullable Bundle bundle) {
        Context contextRequireContext = requireContext();
        Context contextRequireContext2 = requireContext();
        int defaultThemeResId = this.e;
        if (defaultThemeResId == 0) {
            defaultThemeResId = this.f.getDefaultThemeResId(contextRequireContext2);
        }
        Dialog dialog = new Dialog(contextRequireContext, defaultThemeResId);
        Context context = dialog.getContext();
        this.l = F2(R.attr.windowFullscreen, context);
        int iB = lj1.b.b(context, 2130968962, MaterialDatePicker.class.getCanonicalName());
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(context, null, 2130969813, 2131952933);
        this.p = materialShapeDrawable;
        materialShapeDrawable.h(context);
        this.p.setFillColor(ColorStateList.valueOf(iB));
        MaterialShapeDrawable materialShapeDrawable2 = this.p;
        View decorView = dialog.getWindow().getDecorView();
        WeakHashMap weakHashMap = ViewCompat.a;
        materialShapeDrawable2.setElevation(ViewCompat.i.i(decorView));
        return dialog;
    }

    @NonNull
    public final View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(this.l ? 2131560166 : 2131560165, viewGroup);
        Context context = viewInflate.getContext();
        if (this.l) {
            viewInflate.findViewById(2131365113).setLayoutParams(new LinearLayout.LayoutParams(E2(context), -2));
        } else {
            View viewFindViewById = viewInflate.findViewById(2131365114);
            View viewFindViewById2 = viewInflate.findViewById(2131365113);
            viewFindViewById.setLayoutParams(new LinearLayout.LayoutParams(E2(context), -1));
            Resources resources = requireContext().getResources();
            int dimensionPixelOffset = resources.getDimensionPixelOffset(2131166110) + resources.getDimensionPixelOffset(2131166112) + resources.getDimensionPixelSize(2131166111);
            int dimensionPixelSize = resources.getDimensionPixelSize(2131166095);
            int i = r.f;
            viewFindViewById2.setMinimumHeight(dimensionPixelOffset + dimensionPixelSize + (resources.getDimensionPixelOffset(2131166109) * (i - 1)) + (resources.getDimensionPixelSize(2131166090) * i) + resources.getDimensionPixelOffset(2131166087));
        }
        TextView textView = (TextView) viewInflate.findViewById(2131365125);
        this.n = textView;
        WeakHashMap weakHashMap = ViewCompat.a;
        ViewCompat.g.f(textView, 1);
        this.o = (CheckableImageButton) viewInflate.findViewById(2131365127);
        TextView textView2 = (TextView) viewInflate.findViewById(2131365131);
        CharSequence charSequence = this.k;
        if (charSequence != null) {
            textView2.setText(charSequence);
        } else {
            textView2.setText(this.j);
        }
        this.o.setTag("TOGGLE_BUTTON_TAG");
        CheckableImageButton checkableImageButton = this.o;
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_checked}, AppCompatResources.getDrawable(context, 2131232973));
        stateListDrawable.addState(new int[0], AppCompatResources.getDrawable(context, 2131232975));
        checkableImageButton.setImageDrawable(stateListDrawable);
        this.o.setChecked(this.m != 0);
        ViewCompat.p(this.o, (androidx.core.view.a) null);
        I2(this.o);
        this.o.setOnClickListener(new o(this));
        this.q = (Button) viewInflate.findViewById(2131362897);
        if (this.f.isSelectionComplete()) {
            this.q.setEnabled(true);
        } else {
            this.q.setEnabled(false);
        }
        this.q.setTag("CONFIRM_BUTTON_TAG");
        this.q.setOnClickListener(new a());
        Button button = (Button) viewInflate.findViewById(2131362598);
        button.setTag("CANCEL_BUTTON_TAG");
        button.setOnClickListener(new b());
        return viewInflate;
    }

    public final void onDismiss(@NonNull DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnDismissListener> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) getView();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    public final void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.e);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f);
        CalendarConstraints calendarConstraints = this.h;
        CalendarConstraints.b bVar = new CalendarConstraints.b();
        int i = CalendarConstraints.b.c;
        int i2 = CalendarConstraints.b.c;
        bVar.b = DateValidatorPointForward.from(Long.MIN_VALUE);
        long j = calendarConstraints.start.f;
        long j2 = calendarConstraints.end.f;
        bVar.a = Long.valueOf(calendarConstraints.openAt.f);
        CalendarConstraints.DateValidator dateValidator = calendarConstraints.validator;
        bVar.b = dateValidator;
        Month month = this.i.e;
        if (month != null) {
            bVar.a = Long.valueOf(month.f);
        }
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("DEEP_COPY_VALIDATOR_KEY", dateValidator);
        Month monthD = Month.d(j);
        Month monthD2 = Month.d(j2);
        CalendarConstraints.DateValidator dateValidator2 = (CalendarConstraints.DateValidator) bundle2.getParcelable("DEEP_COPY_VALIDATOR_KEY");
        Long l = bVar.a;
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", new CalendarConstraints(monthD, monthD2, dateValidator2, l == null ? null : Month.d(l.longValue()), null));
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.j);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.k);
    }

    public final void onStart() {
        super.onStart();
        Window window = requireDialog().getWindow();
        if (this.l) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.p);
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = getResources().getDimensionPixelOffset(2131166096);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.p, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new gj1.a(requireDialog(), rect));
        }
        G2();
    }

    public final void onStop() {
        this.g.a.clear();
        super.onStop();
    }
}
