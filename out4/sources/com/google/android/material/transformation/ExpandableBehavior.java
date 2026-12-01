package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Deprecated
public abstract class ExpandableBehavior extends CoordinatorLayout.Behavior<View> {
    public int a;

    public class a implements ViewTreeObserver.OnPreDrawListener {
        public final /* synthetic */ View a;
        public final /* synthetic */ int b;
        public final /* synthetic */ jj1.a c;

        public a(View view, int i, jj1.a aVar) {
            this.a = view;
            this.b = i;
            this.c = aVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            View view = this.a;
            view.getViewTreeObserver().removeOnPreDrawListener(this);
            ExpandableBehavior expandableBehavior = ExpandableBehavior.this;
            if (expandableBehavior.a == this.b) {
                jj1.a aVar = this.c;
                expandableBehavior.y((View) aVar, view, aVar.isExpanded(), false);
            }
            return false;
        }
    }

    public ExpandableBehavior() {
        this.a = 0;
    }

    public abstract boolean b(CoordinatorLayout coordinatorLayout, View view, View view2);

    /* JADX WARN: Multi-variable type inference failed */
    @CallSuper
    public final boolean d(CoordinatorLayout coordinatorLayout, View view, View view2) {
        jj1.a aVar = (jj1.a) view2;
        if (aVar.isExpanded()) {
            int i = this.a;
            if (i != 0 && i != 2) {
                return false;
            }
        } else if (this.a != 1) {
            return false;
        }
        this.a = aVar.isExpanded() ? 1 : 2;
        y((View) aVar, view, aVar.isExpanded(), true);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @CallSuper
    public final boolean h(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, int i) {
        jj1.a aVar;
        int i2;
        WeakHashMap weakHashMap = ViewCompat.a;
        if (!ViewCompat.g.c(view)) {
            List dependencies = coordinatorLayout.getDependencies(view);
            int size = dependencies.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    aVar = null;
                    break;
                }
                View view2 = (View) dependencies.get(i3);
                if (b(coordinatorLayout, view, view2)) {
                    aVar = (jj1.a) view2;
                    break;
                }
                i3++;
            }
            if (aVar != null && (!aVar.isExpanded() ? this.a == 1 : !((i2 = this.a) != 0 && i2 != 2))) {
                int i4 = aVar.isExpanded() ? 1 : 2;
                this.a = i4;
                view.getViewTreeObserver().addOnPreDrawListener(new a(view, i4, aVar));
            }
        }
        return false;
    }

    public abstract void y(View view, View view2, boolean z, boolean z2);

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = 0;
    }
}
