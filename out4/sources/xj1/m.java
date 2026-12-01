package xj1;

import com.google.android.play.core.splitinstall.w;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class m implements w {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ ArrayList e;
    public final /* synthetic */ a f;

    public m(a aVar, ArrayList arrayList, ArrayList arrayList2, long j, boolean z, ArrayList arrayList3) {
        this.f = aVar;
        this.a = arrayList;
        this.b = arrayList2;
        this.c = j;
        this.d = z;
        this.e = arrayList3;
    }

    @Override // com.google.android.play.core.splitinstall.w
    public final void a(int i) {
        this.f.l(6, i, null, null, null, null, null);
    }

    @Override // com.google.android.play.core.splitinstall.w
    public final void zza() {
        ArrayList arrayList = this.a;
        ArrayList arrayList2 = this.b;
        a aVar = this.f;
        aVar.l.addAll(arrayList);
        aVar.m.addAll(arrayList2);
        Long lValueOf = Long.valueOf(this.c);
        aVar.l(5, 0, null, lValueOf, lValueOf, null, null);
    }

    @Override // com.google.android.play.core.splitinstall.w
    public final void zzc() {
        if (this.d) {
            return;
        }
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.a;
        ArrayList arrayList3 = this.b;
        a aVar = this.f;
        aVar.i.zza().a(arrayList, new m(aVar, arrayList2, arrayList3, this.c, true, arrayList));
    }
}
