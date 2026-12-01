package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import androidx.core.view.d1;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SuppressLint({"UnknownNullness"})
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public abstract class v0 {
    public static void d(View view, List list) {
        int size = list.size();
        for (int i12 = 0; i12 < size; i12++) {
            if (list.get(i12) == view) {
                return;
            }
        }
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
        if (ViewCompat.i.k(view) != null) {
            list.add(view);
        }
        for (int i13 = size; i13 < list.size(); i13++) {
            View view2 = (View) list.get(i13);
            if (view2 instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view2;
                int childCount = viewGroup.getChildCount();
                for (int i14 = 0; i14 < childCount; i14++) {
                    View childAt = viewGroup.getChildAt(i14);
                    int i15 = 0;
                    while (true) {
                        if (i15 >= size) {
                            if (ViewCompat.i.k(childAt) == null) {
                                break;
                            }
                            list.add(childAt);
                            break;
                        } else if (list.get(i15) == childAt) {
                            break;
                        } else {
                            i15++;
                        }
                    }
                }
            }
        }
    }

    public static void g(View view, Rect rect) {
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
        if (ViewCompat.g.b(view)) {
            RectF rectF = new RectF();
            rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
            view.getMatrix().mapRect(rectF);
            rectF.offset(view.getLeft(), view.getTop());
            Object parent = view.getParent();
            while (parent instanceof View) {
                View view2 = (View) parent;
                rectF.offset(-view2.getScrollX(), -view2.getScrollY());
                view2.getMatrix().mapRect(rectF);
                rectF.offset(view2.getLeft(), view2.getTop());
                parent = view2.getParent();
            }
            int[] iArr = new int[2];
            view.getRootView().getLocationOnScreen(iArr);
            rectF.offset(iArr[0], iArr[1]);
            rect.set(Math.round(rectF.left), Math.round(rectF.top), Math.round(rectF.right), Math.round(rectF.bottom));
        }
    }

    public static boolean h(List list) {
        return list == null || list.isEmpty();
    }

    public abstract void a(@NonNull View view, @NonNull Object obj);

    public abstract void b(@NonNull Object obj, @NonNull ArrayList<View> arrayList);

    public abstract void c(@NonNull ViewGroup viewGroup, @Nullable Object obj);

    public abstract boolean e(@NonNull Object obj);

    public abstract Object f(@Nullable Object obj);

    public abstract Object i(@Nullable Object obj, @Nullable Object obj2, @Nullable Object obj3);

    public abstract Object j(@Nullable Object obj, @Nullable Object obj2);

    public abstract void k(@NonNull Object obj, @NonNull View view, @NonNull ArrayList<View> arrayList);

    public abstract void l(@NonNull Object obj, @Nullable Object obj2, @Nullable ArrayList arrayList, @Nullable Object obj3, @Nullable ArrayList arrayList2);

    public abstract void m(@Nullable View view, @NonNull Object obj);

    public abstract void n(@NonNull Object obj, @NonNull Rect rect);

    public void o(@NonNull Object obj, @NonNull i iVar) {
        iVar.run();
    }

    public abstract void p(@NonNull Object obj, @NonNull View view, @NonNull ArrayList<View> arrayList);

    public abstract void q(@Nullable Object obj, @Nullable ArrayList<View> arrayList, @Nullable ArrayList<View> arrayList2);

    public abstract Object r(@Nullable Object obj);
}
