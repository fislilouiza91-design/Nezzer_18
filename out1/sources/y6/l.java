package y6;

import android.annotation.TargetApi;
import android.graphics.Matrix;
import android.graphics.Path;
import com.airbnb.lottie.model.content.MergePaths;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@TargetApi(19)
public final class l implements m, j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f17179a = new Path();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path f17180b = new Path();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Path f17181c = new Path();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f17182d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MergePaths f17183e;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f17184a;

        static {
            int[] iArr = new int[MergePaths.MergePathsMode.values().length];
            f17184a = iArr;
            try {
                iArr[MergePaths.MergePathsMode.MERGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17184a[MergePaths.MergePathsMode.ADD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17184a[MergePaths.MergePathsMode.SUBTRACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f17184a[MergePaths.MergePathsMode.INTERSECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f17184a[MergePaths.MergePathsMode.EXCLUDE_INTERSECTIONS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public l(MergePaths mergePaths) {
        mergePaths.getName();
        this.f17183e = mergePaths;
    }

    @Override // y6.j
    public final void a(ListIterator<c> listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            c cVarPrevious = listIterator.previous();
            if (cVarPrevious instanceof m) {
                this.f17182d.add((m) cVarPrevious);
                listIterator.remove();
            }
        }
    }

    @TargetApi(19)
    public final void b(Path.Op op) {
        Matrix matrixE;
        Matrix matrixE2;
        Path path = this.f17180b;
        path.reset();
        Path path2 = this.f17179a;
        path2.reset();
        ArrayList arrayList = this.f17182d;
        for (int size = arrayList.size() - 1; size >= 1; size--) {
            m mVar = (m) arrayList.get(size);
            if (mVar instanceof d) {
                d dVar = (d) mVar;
                ArrayList arrayList2 = (ArrayList) dVar.a();
                for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                    Path path3 = ((m) arrayList2.get(size2)).getPath();
                    z6.o oVar = dVar.f17131k;
                    if (oVar != null) {
                        matrixE2 = oVar.e();
                    } else {
                        matrixE2 = dVar.f17123c;
                        matrixE2.reset();
                    }
                    path3.transform(matrixE2);
                    path.addPath(path3);
                }
            } else {
                path.addPath(mVar.getPath());
            }
        }
        int i10 = 0;
        m mVar2 = (m) arrayList.get(0);
        if (mVar2 instanceof d) {
            d dVar2 = (d) mVar2;
            List<m> listA = dVar2.a();
            while (true) {
                ArrayList arrayList3 = (ArrayList) listA;
                if (i10 >= arrayList3.size()) {
                    break;
                }
                Path path4 = ((m) arrayList3.get(i10)).getPath();
                z6.o oVar2 = dVar2.f17131k;
                if (oVar2 != null) {
                    matrixE = oVar2.e();
                } else {
                    matrixE = dVar2.f17123c;
                    matrixE.reset();
                }
                path4.transform(matrixE);
                path2.addPath(path4);
                i10++;
            }
        } else {
            path2.set(mVar2.getPath());
        }
        this.f17181c.op(path2, path, op);
    }

    @Override // y6.m
    public final Path getPath() {
        Path path = this.f17181c;
        path.reset();
        MergePaths mergePaths = this.f17183e;
        if (!mergePaths.isHidden()) {
            int i10 = a.f17184a[mergePaths.getMode().ordinal()];
            if (i10 == 1) {
                int i11 = 0;
                while (true) {
                    ArrayList arrayList = this.f17182d;
                    if (i11 >= arrayList.size()) {
                        break;
                    }
                    path.addPath(((m) arrayList.get(i11)).getPath());
                    i11++;
                }
            } else {
                if (i10 == 2) {
                    b(Path.Op.UNION);
                    return path;
                }
                if (i10 == 3) {
                    b(Path.Op.REVERSE_DIFFERENCE);
                    return path;
                }
                if (i10 == 4) {
                    b(Path.Op.INTERSECT);
                    return path;
                }
                if (i10 == 5) {
                    b(Path.Op.XOR);
                    return path;
                }
            }
        }
        return path;
    }

    @Override // y6.c
    public final void setContents(List<c> list, List<c> list2) {
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f17182d;
            if (i10 >= arrayList.size()) {
                return;
            }
            ((m) arrayList.get(i10)).setContents(list, list2);
            i10++;
        }
    }
}
