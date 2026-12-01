package com.bumptech.glide.manager;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d implements b {
    public final Context a;
    public final b.a b;

    public d(@NonNull Context context, @NonNull b.a aVar) {
        this.a = context.getApplicationContext();
        this.b = aVar;
    }

    @Override // com.bumptech.glide.manager.k
    public final void onDestroy() {
    }

    @Override // com.bumptech.glide.manager.k
    public final void onStart() {
        q qVarA = q.a(this.a);
        b.a aVar = this.b;
        synchronized (qVarA) {
            qVarA.b.add(aVar);
            if (!qVarA.c && !qVarA.b.isEmpty()) {
                qVarA.c = qVarA.a.register();
            }
        }
    }

    @Override // com.bumptech.glide.manager.k
    public final void onStop() {
        q qVarA = q.a(this.a);
        b.a aVar = this.b;
        synchronized (qVarA) {
            qVarA.b.remove(aVar);
            if (qVarA.c && qVarA.b.isEmpty()) {
                qVarA.a.unregister();
                qVarA.c = false;
            }
        }
    }
}
