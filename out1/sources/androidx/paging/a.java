package androidx.paging;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.AdapterListUpdateCallback;
import androidx.recyclerview.widget.AsyncDifferConfig;
import androidx.recyclerview.widget.DiffUtil;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AdapterListUpdateCallback f3106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AsyncDifferConfig<T> f3107b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public i.a f3108c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f3109d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public h<T> f3110e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public h<T> f3111f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3112g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C0025a f3113h = new C0025a();

    /* JADX INFO: renamed from: androidx.paging.a$a, reason: collision with other inner class name */
    public class C0025a extends h.a {
        public C0025a() {
        }

        @Override // androidx.paging.h.a
        public final void a(int i10, int i11) {
            a.this.f3106a.onChanged(i10, i11, null);
        }

        @Override // androidx.paging.h.a
        public final void b(int i10, int i11) {
            a.this.f3106a.onInserted(i10, i11);
        }
    }

    public a(@NonNull i iVar, @NonNull DiffUtil.ItemCallback itemCallback) {
        this.f3106a = new AdapterListUpdateCallback(iVar);
        this.f3107b = new AsyncDifferConfig.Builder(itemCallback).build();
    }

    public final int a() {
        h<T> hVar = this.f3110e;
        if (hVar != null) {
            return hVar.f3165d.size();
        }
        h<T> hVar2 = this.f3111f;
        if (hVar2 == null) {
            return 0;
        }
        return hVar2.f3165d.size();
    }
}
