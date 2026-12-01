package androidx.paging;

import androidx.annotation.Nullable;
import androidx.recyclerview.widget.DiffUtil;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k extends DiffUtil.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f3184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f3185b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f3186c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DiffUtil.ItemCallback f3187d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f3188e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f3189f;

    public k(j jVar, int i10, j jVar2, DiffUtil.ItemCallback itemCallback, int i11, int i12) {
        this.f3184a = jVar;
        this.f3185b = i10;
        this.f3186c = jVar2;
        this.f3187d = itemCallback;
        this.f3188e = i11;
        this.f3189f = i12;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areContentsTheSame(int i10, int i11) {
        Object obj = this.f3184a.get(i10 + this.f3185b);
        j jVar = this.f3186c;
        Object obj2 = jVar.get(i11 + jVar.f3176a);
        if (obj == obj2) {
            return true;
        }
        if (obj == null || obj2 == null) {
            return false;
        }
        return this.f3187d.areContentsTheSame(obj, obj2);
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areItemsTheSame(int i10, int i11) {
        Object obj = this.f3184a.get(i10 + this.f3185b);
        j jVar = this.f3186c;
        Object obj2 = jVar.get(i11 + jVar.f3176a);
        if (obj == obj2) {
            return true;
        }
        if (obj == null || obj2 == null) {
            return false;
        }
        return this.f3187d.areItemsTheSame(obj, obj2);
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    @Nullable
    public final Object getChangePayload(int i10, int i11) {
        Object obj = this.f3184a.get(i10 + this.f3185b);
        j jVar = this.f3186c;
        Object obj2 = jVar.get(i11 + jVar.f3176a);
        if (obj == null || obj2 == null) {
            return null;
        }
        return this.f3187d.getChangePayload(obj, obj2);
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final int getNewListSize() {
        return this.f3189f;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final int getOldListSize() {
        return this.f3188e;
    }
}
