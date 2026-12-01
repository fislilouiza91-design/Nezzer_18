package tk1;

import android.content.Context;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class d implements wk1.a {
    public final /* synthetic */ Context a;
    public final /* synthetic */ String b;

    public /* synthetic */ d(Context context, String str) {
        this.a = context;
        this.b = str;
    }

    @Override // wk1.a
    public final Object get() {
        return new j(this.a, this.b);
    }
}
