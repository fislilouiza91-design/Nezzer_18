package androidx.transition;

import androidx.annotation.NonNull;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f3533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f3534b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f3535c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f3536d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f3537e;

    public c(b bVar, Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2) {
        this.f3537e = bVar;
        this.f3533a = obj;
        this.f3534b = arrayList;
        this.f3535c = obj2;
        this.f3536d = arrayList2;
    }

    @Override // androidx.transition.d, androidx.transition.Transition.d
    public final void b(@NonNull Transition transition) {
        b bVar = this.f3537e;
        Object obj = this.f3533a;
        if (obj != null) {
            bVar.s(obj, this.f3534b, null);
        }
        Object obj2 = this.f3535c;
        if (obj2 != null) {
            bVar.s(obj2, this.f3536d, null);
        }
    }

    @Override // androidx.transition.Transition.d
    public final void d(@NonNull Transition transition) {
        transition.z(this);
    }
}
