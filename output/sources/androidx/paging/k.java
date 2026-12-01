package androidx.paging;

import androidx.annotation.Nullable;
import androidx.recyclerview.widget.DiffUtil;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k extends DiffUtil.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f3712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f3713b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f3714c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DiffUtil.ItemCallback f3715d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f3716e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f3717f;

    public k(j jVar, int i12, j jVar2, DiffUtil.ItemCallback itemCallback, int i13, int i14) {
        this.f3712a = jVar;
        this.f3713b = i12;
        this.f3714c = jVar2;
        this.f3715d = itemCallback;
        this.f3716e = i13;
        this.f3717f = i14;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areContentsTheSame(int i12, int i13) {
        Object obj = this.f3712a.get(i12 + this.f3713b);
        j jVar = this.f3714c;
        Object obj2 = jVar.get(i13 + jVar.f3704a);
        if (obj == obj2) {
            return true;
        }
        if (obj == null || obj2 == null) {
            return false;
        }
        return this.f3715d.areContentsTheSame(obj, obj2);
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areItemsTheSame(int i12, int i13) {
        Object obj = this.f3712a.get(i12 + this.f3713b);
        j jVar = this.f3714c;
        Object obj2 = jVar.get(i13 + jVar.f3704a);
        if (obj == obj2) {
            return true;
        }
        if (obj == null || obj2 == null) {
            return false;
        }
        return this.f3715d.areItemsTheSame(obj, obj2);
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    @Nullable
    public final Object getChangePayload(int i12, int i13) {
        Object obj = this.f3712a.get(i12 + this.f3713b);
        j jVar = this.f3714c;
        Object obj2 = jVar.get(i13 + jVar.f3704a);
        if (obj == null || obj2 == null) {
            return null;
        }
        return this.f3715d.getChangePayload(obj, obj2);
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final int getNewListSize() {
        return this.f3717f;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final int getOldListSize() {
        return this.f3716e;
    }
}
