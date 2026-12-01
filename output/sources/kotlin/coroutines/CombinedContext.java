package kotlin.coroutines;

import aa0.z0;
import com.ahe.android.hybridengine.expression.ExepressionEvaluation.AHECanIUseDataParser;
import com.ahe.jscore.sdk.render.common.Constants;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SinceKotlin(version = "1.3")
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003:\u0001+B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J*\u0010\u0018\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0015*\u00020\u00052\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u0016H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J7\u0010\u001e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u001a2\u0006\u0010\u001b\u001a\u00028\u00002\u0018\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001b\u0010 \u001a\u00020\u00012\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u0016H\u0016¢\u0006\u0004\b \u0010!J\u001a\u0010#\u001a\u00020\f2\b\u0010\"\u001a\u0004\u0018\u00010\u0012H\u0096\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\tH\u0016¢\u0006\u0004\b%\u0010\u000bJ\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0004\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010)R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010*¨\u0006,"}, d2 = {"Lkotlin/coroutines/CombinedContext;", "Lkotlin/coroutines/h;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", Constants.Event.PARAM_DIRECTION_LEFT, "Lkotlin/coroutines/h$a;", AHECanIUseDataParser.AHE_ELEMENT_TYPE, "<init>", "(Lkotlin/coroutines/h;Lkotlin/coroutines/h$a;)V", "", "size", "()I", "", "contains", "(Lkotlin/coroutines/h$a;)Z", "context", "containsAll", "(Lkotlin/coroutines/CombinedContext;)Z", "", "writeReplace", "()Ljava/lang/Object;", "E", "Lkotlin/coroutines/h$b;", "key", "get", "(Lkotlin/coroutines/h$b;)Lkotlin/coroutines/h$a;", "R", "initial", "Lkotlin/Function2;", "operation", "fold", "(Ljava/lang/Object;Lkv1/p;)Ljava/lang/Object;", "minusKey", "(Lkotlin/coroutines/h$b;)Lkotlin/coroutines/h;", CyPrCtPickerV2ResultParams.TYPE_OTHER, "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "Lkotlin/coroutines/h;", "Lkotlin/coroutines/h$a;", "Serialized", "kotlin-stdlib"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCoroutineContextImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineContextImpl.kt\nkotlin/coroutines/CombinedContext\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,196:1\n1#2:197\n*E\n"})
public final class CombinedContext implements h, Serializable {

    @NotNull
    private final h.a element;

    @NotNull
    private final h left;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\b\b\u0002\u0018\u0000 \u000e2\u00060\u0001j\u0002`\u0002:\u0001\u000fB\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lkotlin/coroutines/CombinedContext$Serialized;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "", "Lkotlin/coroutines/h;", "elements", "<init>", "([Lkotlin/coroutines/h;)V", "", "readResolve", "()Ljava/lang/Object;", "[Lkotlin/coroutines/h;", "getElements", "()[Lkotlin/coroutines/h;", "Companion", "a", "kotlin-stdlib"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCoroutineContextImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineContextImpl.kt\nkotlin/coroutines/CombinedContext$Serialized\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,196:1\n12883#2,3:197\n*S KotlinDebug\n*F\n+ 1 CoroutineContextImpl.kt\nkotlin/coroutines/CombinedContext$Serialized\n*L\n193#1:197,3\n*E\n"})
    public static final class Serialized implements Serializable {
        private static final long serialVersionUID = 0;

        @NotNull
        private final h[] elements;

        public Serialized(@NotNull h[] elements) {
            i.f(elements, "elements");
            this.elements = elements;
        }

        private final Object readResolve() {
            h[] hVarArr = this.elements;
            h hVarPlus = EmptyCoroutineContext.INSTANCE;
            for (h hVar : hVarArr) {
                hVarPlus = hVarPlus.plus(hVar);
            }
            return hVarPlus;
        }

        @NotNull
        public final h[] getElements() {
            return this.elements;
        }
    }

    public CombinedContext(@NotNull h left, @NotNull h.a element) {
        i.f(left, "left");
        i.f(element, "element");
        this.left = left;
        this.element = element;
    }

    private final boolean contains(h.a element) {
        return i.a(get(element.getKey()), element);
    }

    private final boolean containsAll(CombinedContext context) {
        while (contains(context.element)) {
            h hVar = context.left;
            if (!(hVar instanceof CombinedContext)) {
                i.d(hVar, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                return contains((h.a) hVar);
            }
            context = (CombinedContext) hVar;
        }
        return false;
    }

    private final int size() {
        int i12 = 2;
        CombinedContext combinedContext = this;
        while (true) {
            h hVar = combinedContext.left;
            combinedContext = hVar instanceof CombinedContext ? (CombinedContext) hVar : null;
            if (combinedContext == null) {
                return i12;
            }
            i12++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String toString$lambda$2(String acc, h.a element) {
        i.f(acc, "acc");
        i.f(element, "element");
        if (acc.length() == 0) {
            return element.toString();
        }
        return acc + AVFSCacheConstants.COMMA_SEP + element;
    }

    private final Object writeReplace() {
        int size = size();
        final h[] hVarArr = new h[size];
        final Ref$IntRef ref$IntRef = new Ref$IntRef();
        fold(l.f58020a, new p() { // from class: kotlin.coroutines.c
            @Override // kv1.p
            /* JADX INFO: renamed from: invoke */
            public final Object mo0invoke(Object obj, Object obj2) {
                return CombinedContext.writeReplace$lambda$3(hVarArr, ref$IntRef, (l) obj, (h.a) obj2);
            }
        });
        if (ref$IntRef.element == size) {
            return new Serialized(hVarArr);
        }
        throw new IllegalStateException("Check failed.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l writeReplace$lambda$3(h[] hVarArr, Ref$IntRef ref$IntRef, l lVar, h.a element) {
        i.f(lVar, "<unused var>");
        i.f(element, "element");
        int i12 = ref$IntRef.element;
        ref$IntRef.element = i12 + 1;
        hVarArr[i12] = element;
        return l.f58020a;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CombinedContext)) {
            return false;
        }
        CombinedContext combinedContext = (CombinedContext) other;
        return combinedContext.size() == size() && combinedContext.containsAll(this);
    }

    @Override // kotlin.coroutines.h
    public <R> R fold(R initial, @NotNull p<? super R, ? super h.a, ? extends R> operation) {
        i.f(operation, "operation");
        return operation.mo0invoke((Object) this.left.fold(initial, operation), this.element);
    }

    @Override // kotlin.coroutines.h
    @Nullable
    public <E extends h.a> E get(@NotNull h.b<E> key) {
        i.f(key, "key");
        CombinedContext combinedContext = this;
        while (true) {
            E e12 = (E) combinedContext.element.get(key);
            if (e12 != null) {
                return e12;
            }
            h hVar = combinedContext.left;
            if (!(hVar instanceof CombinedContext)) {
                return (E) hVar.get(key);
            }
            combinedContext = (CombinedContext) hVar;
        }
    }

    public int hashCode() {
        return this.element.hashCode() + this.left.hashCode();
    }

    @Override // kotlin.coroutines.h
    @NotNull
    public h minusKey(@NotNull h.b<?> key) {
        i.f(key, "key");
        if (this.element.get(key) != null) {
            return this.left;
        }
        h hVarMinusKey = this.left.minusKey(key);
        if (hVarMinusKey == this.left) {
            return this;
        }
        return hVarMinusKey == EmptyCoroutineContext.INSTANCE ? this.element : new CombinedContext(hVarMinusKey, this.element);
    }

    @Override // kotlin.coroutines.h
    @NotNull
    public h plus(@NotNull h context) {
        i.f(context, "context");
        return context == EmptyCoroutineContext.INSTANCE ? this : (h) context.fold(this, new g());
    }

    @NotNull
    public String toString() {
        return z0.b(new StringBuilder("["), (String) fold("", new d()), ']');
    }
}
