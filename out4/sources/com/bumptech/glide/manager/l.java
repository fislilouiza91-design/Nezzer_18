package com.bumptech.glide.manager;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import com.bumptech.glide.Glide;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class l {
    public final HashMap a = new HashMap();

    @NonNull
    public final n.b b;

    public class a implements k {
        public final /* synthetic */ Lifecycle a;

        public a(Lifecycle lifecycle) {
            this.a = lifecycle;
        }

        @Override // com.bumptech.glide.manager.k
        public final void onDestroy() {
            l.this.a.remove(this.a);
        }

        @Override // com.bumptech.glide.manager.k
        public final void onStart() {
        }

        @Override // com.bumptech.glide.manager.k
        public final void onStop() {
        }
    }

    public final class b implements o {
    }

    public l(@NonNull n.b bVar) {
        this.b = bVar;
    }

    public final com.bumptech.glide.j a(Context context, Glide glide, Lifecycle lifecycle, FragmentManager fragmentManager, boolean z) {
        uf1.m.a();
        uf1.m.a();
        HashMap map = this.a;
        com.bumptech.glide.j jVar = (com.bumptech.glide.j) map.get(lifecycle);
        if (jVar != null) {
            return jVar;
        }
        LifecycleLifecycle lifecycleLifecycle = new LifecycleLifecycle(lifecycle);
        com.bumptech.glide.j jVarA = this.b.a(glide, lifecycleLifecycle, new b(), context);
        map.put(lifecycle, jVarA);
        lifecycleLifecycle.b(new a(lifecycle));
        if (z) {
            jVarA.onStart();
        }
        return jVarA;
    }
}
