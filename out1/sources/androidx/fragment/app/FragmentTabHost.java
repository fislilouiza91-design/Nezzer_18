package androidx.fragment.app;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TabHost;
import android.widget.TabWidget;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Deprecated
public class FragmentTabHost extends TabHost implements TabHost.OnTabChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<b> f2533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public FrameLayout f2534b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f2535c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public FragmentManager f2536d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2537e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TabHost.OnTabChangeListener f2538f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public b f2539g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2540h;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f2541a;

        public class a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            public final SavedState createFromParcel(Parcel parcel) {
                SavedState savedState = new SavedState(parcel);
                savedState.f2541a = parcel.readString();
                return savedState;
            }

            @Override // android.os.Parcelable.Creator
            public final SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        @NonNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("FragmentTabHost.SavedState{");
            sb2.append(Integer.toHexString(System.identityHashCode(this)));
            sb2.append(" curTab=");
            return aq0.a0.b(sb2, this.f2541a, "}");
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeString(this.f2541a);
        }
    }

    public static class a implements TabHost.TabContentFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f2542a;

        public a(Context context) {
            this.f2542a = context;
        }

        @Override // android.widget.TabHost.TabContentFactory
        public final View createTabContent(String str) {
            View view = new View(this.f2542a);
            view.setMinimumWidth(0);
            view.setMinimumHeight(0);
            return view;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final String f2543a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NonNull
        public final Class<?> f2544b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final Bundle f2545c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Fragment f2546d;

        public b(@Nullable Bundle bundle, @NonNull String str, @NonNull Class cls) {
            this.f2543a = str;
            this.f2544b = cls;
            this.f2545c = bundle;
        }
    }

    @Deprecated
    public FragmentTabHost(@NonNull Context context) {
        super(context, null);
        this.f2533a = new ArrayList<>();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, new int[]{R.attr.inflatedId}, 0, 0);
        this.f2537e = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        super.setOnTabChangedListener(this);
    }

    @Nullable
    public final p0 a(@Nullable String str, @Nullable androidx.fragment.app.b bVar) {
        b bVar2;
        Fragment fragment;
        ArrayList<b> arrayList = this.f2533a;
        int size = arrayList.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                bVar2 = null;
                break;
            }
            bVar2 = arrayList.get(i10);
            if (bVar2.f2543a.equals(str)) {
                break;
            }
            i10++;
        }
        if (this.f2539g != bVar2) {
            if (bVar == null) {
                FragmentManager fragmentManager = this.f2536d;
                bVar = androidx.appcompat.app.t.a(fragmentManager, fragmentManager);
            }
            b bVar3 = this.f2539g;
            if (bVar3 != null && (fragment = bVar3.f2546d) != null) {
                bVar.f(fragment);
            }
            if (bVar2 != null) {
                Fragment fragment2 = bVar2.f2546d;
                if (fragment2 == null) {
                    x xVarG = this.f2536d.G();
                    this.f2535c.getClassLoader();
                    Fragment fragmentA = xVarG.a(bVar2.f2544b.getName());
                    bVar2.f2546d = fragmentA;
                    fragmentA.setArguments(bVar2.f2545c);
                    bVar.g(this.f2537e, bVar2.f2546d, bVar2.f2543a, 1);
                } else {
                    bVar.c(new p0.a(fragment2, 7));
                }
            }
            this.f2539g = bVar2;
        }
        return bVar;
    }

    @Deprecated
    public void addTab(@NonNull TabHost.TabSpec tabSpec, @NonNull Class<?> cls, @Nullable Bundle bundle) {
        tabSpec.setContent(new a(this.f2535c));
        String tag = tabSpec.getTag();
        b bVar = new b(bundle, tag, cls);
        if (this.f2540h) {
            Fragment fragmentB = this.f2536d.B(tag);
            bVar.f2546d = fragmentB;
            if (fragmentB != null && !fragmentB.isDetached()) {
                FragmentManager fragmentManager = this.f2536d;
                androidx.fragment.app.b bVarA = androidx.appcompat.app.t.a(fragmentManager, fragmentManager);
                bVarA.f(bVar.f2546d);
                bVarA.o(false);
            }
        }
        this.f2533a.add(bVar);
        addTab(tabSpec);
    }

    public final void b() {
        if (this.f2534b == null) {
            FrameLayout frameLayout = (FrameLayout) findViewById(this.f2537e);
            this.f2534b = frameLayout;
            if (frameLayout != null) {
                return;
            }
            throw new IllegalStateException("No tab content FrameLayout found for id " + this.f2537e);
        }
    }

    public final void c(Context context) {
        if (findViewById(R.id.tabs) == null) {
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            addView(linearLayout, new FrameLayout.LayoutParams(-1, -1));
            TabWidget tabWidget = new TabWidget(context);
            tabWidget.setId(R.id.tabs);
            tabWidget.setOrientation(0);
            linearLayout.addView(tabWidget, new LinearLayout.LayoutParams(-1, -2, 0.0f));
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.setId(R.id.tabcontent);
            linearLayout.addView(frameLayout, new LinearLayout.LayoutParams(0, 0, 0.0f));
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.f2534b = frameLayout2;
            frameLayout2.setId(this.f2537e);
            linearLayout.addView(frameLayout2, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    @Deprecated
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String currentTabTag = getCurrentTabTag();
        ArrayList<b> arrayList = this.f2533a;
        int size = arrayList.size();
        androidx.fragment.app.b bVarA = null;
        for (int i10 = 0; i10 < size; i10++) {
            b bVar = arrayList.get(i10);
            Fragment fragmentB = this.f2536d.B(bVar.f2543a);
            bVar.f2546d = fragmentB;
            if (fragmentB != null && !fragmentB.isDetached()) {
                if (bVar.f2543a.equals(currentTabTag)) {
                    this.f2539g = bVar;
                } else {
                    if (bVarA == null) {
                        FragmentManager fragmentManager = this.f2536d;
                        bVarA = androidx.appcompat.app.t.a(fragmentManager, fragmentManager);
                    }
                    bVarA.f(bVar.f2546d);
                }
            }
        }
        this.f2540h = true;
        p0 p0VarA = a(currentTabTag, bVarA);
        if (p0VarA != null) {
            ((androidx.fragment.app.b) p0VarA).o(false);
            FragmentManager fragmentManager2 = this.f2536d;
            fragmentManager2.x(true);
            fragmentManager2.C();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    @Deprecated
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f2540h = false;
    }

    @Override // android.view.View
    @Deprecated
    public void onRestoreInstanceState(@SuppressLint({"UnknownNullness"}) Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setCurrentTabByTag(savedState.f2541a);
    }

    @Override // android.view.View
    @NonNull
    @Deprecated
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f2541a = getCurrentTabTag();
        return savedState;
    }

    @Override // android.widget.TabHost.OnTabChangeListener
    @Deprecated
    public void onTabChanged(@Nullable String str) {
        p0 p0VarA;
        if (this.f2540h && (p0VarA = a(str, null)) != null) {
            ((androidx.fragment.app.b) p0VarA).o(false);
        }
        TabHost.OnTabChangeListener onTabChangeListener = this.f2538f;
        if (onTabChangeListener != null) {
            onTabChangeListener.onTabChanged(str);
        }
    }

    @Override // android.widget.TabHost
    @Deprecated
    public void setOnTabChangedListener(@Nullable TabHost.OnTabChangeListener onTabChangeListener) {
        this.f2538f = onTabChangeListener;
    }

    @Override // android.widget.TabHost
    @Deprecated
    public void setup() {
        throw new IllegalStateException("Must call setup() that takes a Context and FragmentManager");
    }

    @Deprecated
    public void setup(@NonNull Context context, @NonNull FragmentManager fragmentManager) {
        c(context);
        super.setup();
        this.f2535c = context;
        this.f2536d = fragmentManager;
        b();
    }

    @Deprecated
    public FragmentTabHost(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2533a = new ArrayList<>();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.inflatedId}, 0, 0);
        this.f2537e = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        super.setOnTabChangedListener(this);
    }

    @Deprecated
    public void setup(@NonNull Context context, @NonNull FragmentManager fragmentManager, int i10) {
        c(context);
        super.setup();
        this.f2535c = context;
        this.f2536d = fragmentManager;
        this.f2537e = i10;
        b();
        this.f2534b.setId(i10);
        if (getId() == -1) {
            setId(R.id.tabhost);
        }
    }
}
