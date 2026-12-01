package kotlin.io.path;

import java.nio.file.Path;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlin/sequences/k;", "Ljava/nio/file/Path;", "Lkotlin/l;", "<anonymous>", "(Lkotlin/sequences/k;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "kotlin.io.path.PathTreeWalk$bfsIterator$1", f = "PathTreeWalk.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1}, l = {191, 197}, m = "invokeSuspend", n = {"$this$iterator", "queue", "entriesReader", "pathNode", "this_$iv", "path$iv", "$this$iterator", "queue", "entriesReader"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2"})
@SourceDebugExtension({"SMAP\nPathTreeWalk.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathTreeWalk.kt\nkotlin/io/path/PathTreeWalk$bfsIterator$1\n+ 2 PathTreeWalk.kt\nkotlin/io/path/PathTreeWalk\n*L\n1#1,180:1\n44#2,19:181\n*S KotlinDebug\n*F\n+ 1 PathTreeWalk.kt\nkotlin/io/path/PathTreeWalk$bfsIterator$1\n*L\n101#1:181,19\n*E\n"})
final class PathTreeWalk$bfsIterator$1 extends RestrictedSuspendLambda implements kv1.p<kotlin.sequences.k<? super Path>, kotlin.coroutines.e<? super kotlin.l>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final /* synthetic */ n this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PathTreeWalk$bfsIterator$1(n nVar, kotlin.coroutines.e<? super PathTreeWalk$bfsIterator$1> eVar) {
        super(2, eVar);
        this.this$0 = nVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.e<kotlin.l> create(Object obj, kotlin.coroutines.e<?> eVar) {
        PathTreeWalk$bfsIterator$1 pathTreeWalk$bfsIterator$1 = new PathTreeWalk$bfsIterator$1(this.this$0, eVar);
        pathTreeWalk$bfsIterator$1.L$0 = obj;
        return pathTreeWalk$bfsIterator$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            kotlin.g.b(obj);
            new kotlin.collections.j();
            this.this$0.getClass();
            kotlin.collections.o.k(PathWalkOption.FOLLOW_LINKS, null);
            throw null;
        }
        if (i == 1) {
            n nVar = (n) this.L$4;
            kotlin.g.b(obj);
            nVar.getClass();
            int i2 = d.a;
            kotlin.collections.o.k(PathWalkOption.FOLLOW_LINKS, null);
            throw null;
        }
        if (i != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.collections.j jVar = (kotlin.collections.j) this.L$1;
        kotlin.g.b(obj);
        if (jVar.isEmpty()) {
            return kotlin.l.a;
        }
        e eVar = (e) jVar.removeFirst();
        n nVar2 = this.this$0;
        eVar.getClass();
        nVar2.getClass();
        int i3 = d.a;
        kotlin.collections.o.k(PathWalkOption.FOLLOW_LINKS, null);
        throw null;
    }

    @Override // kv1.p
    public final Object invoke(kotlin.sequences.k<? super Path> kVar, kotlin.coroutines.e<? super kotlin.l> eVar) {
        return ((PathTreeWalk$bfsIterator$1) create(kVar, eVar)).invokeSuspend(kotlin.l.a);
    }
}
