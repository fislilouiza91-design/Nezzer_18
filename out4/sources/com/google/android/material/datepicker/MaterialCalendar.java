package com.google.android.material.datepicker;

import android.R;
import android.content.Context;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class MaterialCalendar<S> extends v<S> {

    @StyleRes
    public int b;

    @Nullable
    public DateSelector<S> c;

    @Nullable
    public CalendarConstraints d;

    @Nullable
    public Month e;
    public CalendarSelector f;
    public com.google.android.material.datepicker.b g;
    public RecyclerView h;
    public RecyclerView i;
    public View j;
    public View k;

    public enum CalendarSelector {
        DAY,
        YEAR
    }

    public class a extends androidx.core.view.a {
        public final void onInitializeAccessibilityNodeInfo(View view, @NonNull v1.w wVar) {
            super.onInitializeAccessibilityNodeInfo(view, wVar);
            wVar.l((v1.w.c) null);
        }
    }

    public class b extends w {
        public final /* synthetic */ int a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context, int i, int i2) {
            super(context, i, false);
            this.a = i2;
        }

        public final void calculateExtraLayoutSpace(@NonNull RecyclerView.State state, @NonNull int[] iArr) {
            int i = this.a;
            MaterialCalendar materialCalendar = MaterialCalendar.this;
            if (i == 0) {
                iArr[0] = materialCalendar.i.getWidth();
                iArr[1] = materialCalendar.i.getWidth();
            } else {
                iArr[0] = materialCalendar.i.getHeight();
                iArr[1] = materialCalendar.i.getHeight();
            }
        }
    }

    public class c {
        public c() {
        }
    }

    @Override // com.google.android.material.datepicker.v
    public final void E2(@NonNull MaterialDatePicker.c cVar) {
        this.a.add(cVar);
    }

    public final void F2(Month month) {
        t tVar = (t) this.i.getAdapter();
        int iK = tVar.b.getStart().k(month);
        int iK2 = iK - tVar.b.getStart().k(this.e);
        boolean z = Math.abs(iK2) > 3;
        boolean z2 = iK2 > 0;
        this.e = month;
        if (z && z2) {
            this.i.scrollToPosition(iK - 3);
            this.i.post(new h(this, iK));
        } else if (!z) {
            this.i.post(new h(this, iK));
        } else {
            this.i.scrollToPosition(iK + 3);
            this.i.post(new h(this, iK));
        }
    }

    public final void G2(CalendarSelector calendarSelector) {
        this.f = calendarSelector;
        if (calendarSelector == CalendarSelector.YEAR) {
            this.h.getLayoutManager().scrollToPosition(this.e.c - ((d0) this.h.getAdapter()).a.d.getStart().c);
            this.j.setVisibility(0);
            this.k.setVisibility(8);
            return;
        }
        if (calendarSelector == CalendarSelector.DAY) {
            this.j.setVisibility(8);
            this.k.setVisibility(0);
            F2(this.e);
        }
    }

    public final void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.b = bundle.getInt("THEME_RES_ID_KEY");
        this.c = (DateSelector) bundle.getParcelable("GRID_SELECTOR_KEY");
        this.d = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.e = (Month) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [android.view.View, android.widget.TextView, com.google.android.material.button.MaterialButton] */
    @NonNull
    public final View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        int i;
        int i2;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(getContext(), this.b);
        this.g = new com.google.android.material.datepicker.b(contextThemeWrapper);
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        Month start = this.d.getStart();
        if (MaterialDatePicker.F2(R.attr.windowFullscreen, contextThemeWrapper)) {
            i = 2131560159;
            i2 = 1;
        } else {
            i = 2131560154;
            i2 = 0;
        }
        View viewInflate = layoutInflaterCloneInContext.inflate(i, viewGroup, false);
        GridView gridView = (GridView) viewInflate.findViewById(2131365112);
        ViewCompat.p(gridView, new a());
        gridView.setAdapter((ListAdapter) new g());
        gridView.setNumColumns(start.d);
        gridView.setEnabled(false);
        this.i = viewInflate.findViewById(2131365115);
        this.i.setLayoutManager(new b(getContext(), i2, i2));
        this.i.setTag("MONTHS_VIEW_GROUP_TAG");
        t tVar = new t(contextThemeWrapper, this.c, this.d, new c());
        this.i.setAdapter(tVar);
        int integer = contextThemeWrapper.getResources().getInteger(2131427360);
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(2131365118);
        this.h = recyclerViewFindViewById;
        if (recyclerViewFindViewById != null) {
            recyclerViewFindViewById.setHasFixedSize(true);
            this.h.setLayoutManager(new GridLayoutManager(contextThemeWrapper, integer, 1, false));
            this.h.setAdapter(new d0(this));
            this.h.addItemDecoration(new i(this));
        }
        if (viewInflate.findViewById(2131365073) != null) {
            ?? r0 = (MaterialButton) viewInflate.findViewById(2131365073);
            r0.setTag("SELECTOR_TOGGLE_TAG");
            ViewCompat.p((View) r0, new j(this));
            AppCompatButton appCompatButton = (MaterialButton) viewInflate.findViewById(2131365075);
            appCompatButton.setTag("NAVIGATION_PREV_TAG");
            AppCompatButton appCompatButton2 = (MaterialButton) viewInflate.findViewById(2131365074);
            appCompatButton2.setTag("NAVIGATION_NEXT_TAG");
            this.j = viewInflate.findViewById(2131365118);
            this.k = viewInflate.findViewById(2131365111);
            G2(CalendarSelector.DAY);
            r0.setText(this.e.j(viewInflate.getContext()));
            this.i.addOnScrollListener(new k(this, tVar, r0));
            r0.setOnClickListener(new l(this));
            appCompatButton2.setOnClickListener(new m(this, tVar));
            appCompatButton.setOnClickListener(new n(this, tVar));
        }
        if (!MaterialDatePicker.F2(R.attr.windowFullscreen, contextThemeWrapper)) {
            new PagerSnapHelper().attachToRecyclerView(this.i);
        }
        this.i.scrollToPosition(tVar.b.getStart().k(this.e));
        return viewInflate;
    }

    public final void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.b);
        bundle.putParcelable("GRID_SELECTOR_KEY", this.c);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.d);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.e);
    }
}
