package com.bumptech.glide.manager;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f41786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b.a f41787b;

    public d(@NonNull Context context, @NonNull b.a aVar) {
        this.f41786a = context.getApplicationContext();
        this.f41787b = aVar;
    }

    @Override // com.bumptech.glide.manager.k
    public final void onDestroy() {
    }

    @Override // com.bumptech.glide.manager.k
    public final void onStart() {
        q qVarA = q.a(this.f41786a);
        b.a aVar = this.f41787b;
        synchronized (qVarA) {
            qVarA.f41809b.add(aVar);
            if (!qVarA.f41810c && !qVarA.f41809b.isEmpty()) {
                qVarA.f41810c = qVarA.f41808a.register();
            }
        }
    }

    @Override // com.bumptech.glide.manager.k
    public final void onStop() {
        q qVarA = q.a(this.f41786a);
        b.a aVar = this.f41787b;
        synchronized (qVarA) {
            qVarA.f41809b.remove(aVar);
            if (qVarA.f41810c && qVarA.f41809b.isEmpty()) {
                qVarA.f41808a.unregister();
                qVarA.f41810c = false;
            }
        }
    }
}
