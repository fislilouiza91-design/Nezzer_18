package androidx.gridlayout.widget;

import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final GridLayout.i[] f2797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final GridLayout.i[][] f2799c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f2800d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ GridLayout.j f2801e;

    public b(GridLayout.j jVar, GridLayout.i[] iVarArr) {
        this.f2801e = jVar;
        int length = iVarArr.length;
        this.f2797a = new GridLayout.i[length];
        this.f2798b = length - 1;
        int iF = jVar.f() + 1;
        GridLayout.i[][] iVarArr2 = new GridLayout.i[iF][];
        int[] iArr = new int[iF];
        for (GridLayout.i iVar : iVarArr) {
            int i10 = iVar.f2754a.f2784a;
            iArr[i10] = iArr[i10] + 1;
        }
        for (int i11 = 0; i11 < iF; i11++) {
            iVarArr2[i11] = new GridLayout.i[iArr[i11]];
        }
        Arrays.fill(iArr, 0);
        for (GridLayout.i iVar2 : iVarArr) {
            int i12 = iVar2.f2754a.f2784a;
            GridLayout.i[] iVarArr3 = iVarArr2[i12];
            int i13 = iArr[i12];
            iArr[i12] = i13 + 1;
            iVarArr3[i13] = iVar2;
        }
        this.f2799c = iVarArr2;
        this.f2800d = new int[this.f2801e.f() + 1];
    }

    public final void a(int i10) {
        int[] iArr = this.f2800d;
        if (iArr[i10] != 0) {
            return;
        }
        iArr[i10] = 1;
        for (GridLayout.i iVar : this.f2799c[i10]) {
            a(iVar.f2754a.f2785b);
            int i11 = this.f2798b;
            this.f2798b = i11 - 1;
            this.f2797a[i11] = iVar;
        }
        iArr[i10] = 2;
    }
}
