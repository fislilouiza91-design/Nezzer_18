package kotlin.io.path;

import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.y;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final /* synthetic */ class PathsKt__PathRecursiveFunctionsKt$copyToRecursively$5$2 extends FunctionReferenceImpl implements kv1.p<Path, BasicFileAttributes, FileVisitResult> {
    final /* synthetic */ kv1.q<Object, Path, Path, CopyActionResult> $copyAction;
    final /* synthetic */ Path $normalizedTarget;
    final /* synthetic */ kv1.q<Path, Path, Exception, OnErrorResult> $onError;
    final /* synthetic */ ArrayList<Path> $stack;
    final /* synthetic */ Path $target;
    final /* synthetic */ Path $this_copyToRecursively;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PathsKt__PathRecursiveFunctionsKt$copyToRecursively$5$2(ArrayList<Path> arrayList, kv1.q<Object, ? super Path, ? super Path, ? extends CopyActionResult> qVar, Path path, Path path2, Path path3, kv1.q<? super Path, ? super Path, ? super Exception, ? extends OnErrorResult> qVar2) {
        super(2, kotlin.jvm.internal.i.a.class, "copy", "copyToRecursively$copy$PathsKt__PathRecursiveFunctionsKt(Ljava/util/ArrayList;Lkotlin/jvm/functions/Function3;Ljava/nio/file/Path;Ljava/nio/file/Path;Ljava/nio/file/Path;Lkotlin/jvm/functions/Function3;Ljava/nio/file/Path;Ljava/nio/file/attribute/BasicFileAttributes;)Ljava/nio/file/FileVisitResult;", 0);
        this.$stack = arrayList;
        this.$copyAction = qVar;
        this.$this_copyToRecursively = path;
        this.$target = path2;
        this.$normalizedTarget = path3;
        this.$onError = qVar2;
    }

    @Override // kv1.p
    public /* bridge */ /* synthetic */ FileVisitResult invoke(Path path, BasicFileAttributes basicFileAttributes) {
        return invoke2(p.a(path), ah.f.b(basicFileAttributes));
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final FileVisitResult invoke2(Path p0, BasicFileAttributes p1) {
        kotlin.jvm.internal.i.f(p0, "p0");
        kotlin.jvm.internal.i.f(p1, "p1");
        ArrayList<Path> arrayList = this.$stack;
        kv1.q<Object, Path, Path, CopyActionResult> qVar = this.$copyAction;
        Path path = this.$this_copyToRecursively;
        Path path2 = this.$target;
        Path path3 = this.$normalizedTarget;
        kv1.q<Path, Path, Exception, OnErrorResult> qVar2 = this.$onError;
        try {
            if (!arrayList.isEmpty()) {
                t.a(p0);
                Object objP = y.P(arrayList);
                kotlin.jvm.internal.i.e(objP, "last(...)");
                Path pathA = p.a(objP);
                if (!Files.isSymbolicLink(p0) && ah.d.c(p0, pathA)) {
                    ah.c.a();
                    throw s.a(p0.toString());
                }
            }
            int i = t.a.a[qVar.invoke(a.a, p0, t.b(path, path2, path3, p0)).ordinal()];
            if (i == 1) {
                return ah.e.a();
            }
            if (i == 2) {
                return com.aliexpress.component.ahe.view.g.a();
            }
            if (i == 3) {
                return FileVisitResult.SKIP_SUBTREE;
            }
            throw new NoWhenBranchMatchedException();
        } catch (Exception e) {
            return t.c(qVar2, path, path2, path3, p0, e);
        }
    }
}
