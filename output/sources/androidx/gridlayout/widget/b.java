package androidx.gridlayout.widget;

import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final GridLayout.i[] f3325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final GridLayout.i[][] f3327c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f3328d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ GridLayout.j f3329e;

    public b(GridLayout.j jVar, GridLayout.i[] iVarArr) {
        this.f3329e = jVar;
        int length = iVarArr.length;
        this.f3325a = new GridLayout.i[length];
        this.f3326b = length - 1;
        int iF = jVar.f() + 1;
        GridLayout.i[][] iVarArr2 = new GridLayout.i[iF][];
        int[] iArr = new int[iF];
        for (GridLayout.i iVar : iVarArr) {
            int i12 = iVar.f3282a.f3312a;
            iArr[i12] = iArr[i12] + 1;
        }
        for (int i13 = 0; i13 < iF; i13++) {
            iVarArr2[i13] = new GridLayout.i[iArr[i13]];
        }
        Arrays.fill(iArr, 0);
        for (GridLayout.i iVar2 : iVarArr) {
            int i14 = iVar2.f3282a.f3312a;
            GridLayout.i[] iVarArr3 = iVarArr2[i14];
            int i15 = iArr[i14];
            iArr[i14] = i15 + 1;
            iVarArr3[i15] = iVar2;
        }
        this.f3327c = iVarArr2;
        this.f3328d = new int[this.f3329e.f() + 1];
    }

    public final void a(int i12) {
        int[] iArr = this.f3328d;
        if (iArr[i12] != 0) {
            return;
        }
        iArr[i12] = 1;
        for (GridLayout.i iVar : this.f3327c[i12]) {
            a(iVar.f3282a.f3313b);
            int i13 = this.f3326b;
            this.f3326b = i13 - 1;
            this.f3325a[i13] = iVar;
        }
        iArr[i12] = 2;
    }
}
