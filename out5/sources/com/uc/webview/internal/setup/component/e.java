package com.uc.webview.internal.setup.component;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e implements p1 {
    public final /* synthetic */ g a;

    public e(g gVar) {
        this.a = gVar;
    }

    @Override // com.uc.webview.internal.setup.component.p1
    public final void a(HashSet hashSet) {
        this.a.a(-300, new w(hashSet));
    }

    @Override // com.uc.webview.internal.setup.component.p1
    public final void a(boolean z, Set set) {
        this.a.a(z ? -302 : -301, new w(set));
        com.uc.webview.base.w.a(0, "tryDLBaseCount");
    }

    @Override // com.uc.webview.internal.setup.component.p1
    public final void a(int i, v vVar) {
        this.a.a(i, vVar);
    }
}
