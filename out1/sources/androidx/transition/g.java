package androidx.transition;

import android.animation.Animator;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f3554a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f3555b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f3556c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Visibility f3557d;

    public g(Visibility visibility, ViewGroup viewGroup, View view, View view2) {
        this.f3557d = visibility;
        this.f3554a = viewGroup;
        this.f3555b = view;
        this.f3556c = view2;
    }

    @Override // androidx.transition.d, androidx.transition.Transition.d
    public final void a(@NonNull Transition transition) {
        View view = this.f3555b;
        if (view.getParent() == null) {
            this.f3554a.getOverlay().add(view);
            return;
        }
        Visibility visibility = this.f3557d;
        ArrayList<Animator> arrayList = visibility.f3496m;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            arrayList.get(size).cancel();
        }
        ArrayList<Transition.d> arrayList2 = visibility.f3500q;
        if (arrayList2 == null || arrayList2.size() <= 0) {
            return;
        }
        ArrayList arrayList3 = (ArrayList) visibility.f3500q.clone();
        int size2 = arrayList3.size();
        for (int i10 = 0; i10 < size2; i10++) {
            ((Transition.d) arrayList3.get(i10)).e(visibility);
        }
    }

    @Override // androidx.transition.d, androidx.transition.Transition.d
    public final void c(@NonNull Transition transition) {
        this.f3554a.getOverlay().remove(this.f3555b);
    }

    @Override // androidx.transition.Transition.d
    public final void d(@NonNull Transition transition) {
        this.f3556c.setTag(2131366187, null);
        this.f3554a.getOverlay().remove(this.f3555b);
        transition.z(this);
    }
}
