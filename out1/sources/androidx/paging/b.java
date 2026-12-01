package androidx.paging;

import androidx.recyclerview.widget.AdapterListUpdateCallback;
import androidx.recyclerview.widget.DiffUtil;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f3115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f3116b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f3117c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f3118d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.a f3119e;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ DiffUtil.DiffResult f3120a;

        public a(DiffUtil.DiffResult diffResult) {
            this.f3120a = diffResult;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int iMax;
            int iConvertOldPositionToNew;
            b bVar = b.this;
            androidx.paging.a aVar = bVar.f3119e;
            if (aVar.f3112g == bVar.f3117c) {
                h hVar = bVar.f3116b;
                int i10 = bVar.f3115a.f3166e;
                h<T> hVar2 = aVar.f3111f;
                if (hVar2 == 0 || aVar.f3110e != null) {
                    throw new IllegalStateException("must be in snapshot state to apply diff");
                }
                h<T> hVar3 = bVar.f3118d;
                aVar.f3110e = hVar3;
                aVar.f3111f = null;
                j<T> jVar = hVar3.f3165d;
                j<T> jVar2 = hVar2.f3165d;
                int iC = jVar2.c();
                int iC2 = jVar.c();
                int iB = jVar2.b();
                int iB2 = jVar.b();
                AdapterListUpdateCallback adapterListUpdateCallback = aVar.f3106a;
                DiffUtil.DiffResult diffResult = this.f3120a;
                if (iC == 0 && iC2 == 0 && iB == 0 && iB2 == 0) {
                    diffResult.dispatchUpdatesTo(adapterListUpdateCallback);
                } else {
                    if (iC > iC2) {
                        int i11 = iC - iC2;
                        adapterListUpdateCallback.onRemoved(jVar2.size() - i11, i11);
                    } else if (iC < iC2) {
                        adapterListUpdateCallback.onInserted(jVar2.size(), iC2 - iC);
                    }
                    if (iB > iB2) {
                        adapterListUpdateCallback.onRemoved(0, iB - iB2);
                    } else if (iB < iB2) {
                        adapterListUpdateCallback.onInserted(0, iB2 - iB);
                    }
                    if (iB2 != 0) {
                        diffResult.dispatchUpdatesTo(new l(iB2, adapterListUpdateCallback));
                    } else {
                        diffResult.dispatchUpdatesTo(adapterListUpdateCallback);
                    }
                }
                hVar3.b(hVar, aVar.f3113h);
                int iB3 = jVar2.b();
                int i12 = i10 - iB3;
                int size = (jVar2.size() - iB3) - jVar2.c();
                j<T> jVar3 = hVar.f3165d;
                if (i12 >= 0 && i12 < size) {
                    int i13 = 0;
                    while (true) {
                        if (i13 >= 30) {
                            iMax = Math.max(0, Math.min(i10, jVar3.size() - 1));
                            break;
                        }
                        int i14 = ((i13 / 2) * (i13 % 2 == 1 ? -1 : 1)) + i12;
                        if (i14 >= 0 && i14 < jVar2.f3180e && (iConvertOldPositionToNew = diffResult.convertOldPositionToNew(i14)) != -1) {
                            iMax = iConvertOldPositionToNew + jVar3.f3176a;
                            break;
                        }
                        i13++;
                    }
                } else {
                    iMax = Math.max(0, Math.min(i10, jVar3.size() - 1));
                    break;
                }
                h<T> hVar4 = aVar.f3110e;
                hVar4.f3166e = Math.max(0, Math.min(hVar4.f3165d.size(), iMax));
                i.a aVar2 = aVar.f3108c;
                if (aVar2 != null) {
                    i.this.getClass();
                }
            }
        }
    }

    public b(androidx.paging.a aVar, h hVar, h hVar2, int i10, h hVar3) {
        this.f3119e = aVar;
        this.f3115a = hVar;
        this.f3116b = hVar2;
        this.f3117c = i10;
        this.f3118d = hVar3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j<T> jVar = this.f3115a.f3165d;
        h hVar = this.f3116b;
        DiffUtil.ItemCallback diffCallback = this.f3119e.f3107b.getDiffCallback();
        int iB = jVar.b();
        j<T> jVar2 = hVar.f3165d;
        f1.c.a().c(new a(DiffUtil.calculateDiff(new k(jVar, iB, jVar2, diffCallback, (jVar.size() - iB) - jVar.c(), (jVar2.size() - jVar2.b()) - jVar2.c()), true)));
    }
}
