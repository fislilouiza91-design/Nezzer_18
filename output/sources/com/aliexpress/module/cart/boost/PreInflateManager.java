package com.aliexpress.module.cart.boost;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.SoftReference;
import java.lang.reflect.Field;
import java.util.LinkedList;
import kotlin.collections.v;
import kotlin.e;
import kotlin.f;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@SuppressLint({"DiscouragedPrivateApi"})
public final class PreInflateManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final PreInflateManager f29210a = new PreInflateManager();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final ViewCache f29211b = new ViewCache();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final a f29212c = a.f29217b.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f29213d = 5;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final SparseIntArray f29214e = new SparseIntArray();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final e f29215f = f.b(new kv1.a<Field>() { // from class: com.aliexpress.module.cart.boost.PreInflateManager$mContextField$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // kv1.a
        @Nullable
        public final Field invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-658606684")) {
                return (Field) iSurgeon.surgeon$dispatch("-658606684", new Object[]{this});
            }
            try {
                Field declaredField = View.class.getDeclaredField("mContext");
                declaredField.setAccessible(true);
                return declaredField;
            } catch (Exception e12) {
                e12.printStackTrace();
                return null;
            }
        }
    });

    @SourceDebugExtension({"SMAP\nPreInflateManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreInflateManager.kt\ncom/aliexpress/module/cart/boost/PreInflateManager$ViewCache\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,145:1\n1#2:146\n*E\n"})
    public static final class ViewCache {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final SparseArray<LinkedList<SoftReference<View>>> f29216a = new SparseArray<>();

        @Nullable
        public final View a(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1833407298")) {
                return (View) iSurgeon.surgeon$dispatch("-1833407298", new Object[]{this, Integer.valueOf(i12)});
            }
            LinkedList<SoftReference<View>> linkedListB = b(i12);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "464356923")) {
                return (View) iSurgeon2.surgeon$dispatch("464356923", new Object[]{this, linkedListB});
            }
            while (!linkedListB.isEmpty()) {
                View view = linkedListB.pop().get();
                if (view != null) {
                    return view;
                }
            }
            return null;
        }

        @NotNull
        public final LinkedList<SoftReference<View>> b(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1629701002")) {
                return (LinkedList) iSurgeon.surgeon$dispatch("-1629701002", new Object[]{this, Integer.valueOf(i12)});
            }
            SparseArray<LinkedList<SoftReference<View>>> sparseArray = this.f29216a;
            LinkedList<SoftReference<View>> linkedList = sparseArray.get(i12);
            if (linkedList != null) {
                return linkedList;
            }
            LinkedList<SoftReference<View>> linkedList2 = new LinkedList<>();
            sparseArray.put(i12, linkedList2);
            return linkedList2;
        }

        public final int c(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-806400495")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-806400495", new Object[]{this, Integer.valueOf(i12)})).intValue();
            }
            v.u(b(i12), new l<SoftReference<View>, Boolean>() { // from class: com.aliexpress.module.cart.boost.PreInflateManager$ViewCache$getViewPoolAvailableCount$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // kv1.l
                @NotNull
                public final Boolean invoke(@NotNull SoftReference<View> it) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1674023427")) {
                        return (Boolean) iSurgeon2.surgeon$dispatch("1674023427", new Object[]{this, it});
                    }
                    i.f(it, "it");
                    return Boolean.valueOf(it.get() == null);
                }
            });
            return b(i12).size();
        }

        public final void d(int i12, @Nullable View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-506477443")) {
                iSurgeon.surgeon$dispatch("-506477443", new Object[]{this, Integer.valueOf(i12), view});
            } else if (view != null) {
                b(i12).offer(new SoftReference<>(view));
            }
        }
    }

    @NotNull
    public final View a(@NotNull ViewGroup viewGroup, int i12, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "630443392")) {
            return (View) iSurgeon.surgeon$dispatch("630443392", new Object[]{this, viewGroup, Integer.valueOf(i12), Boolean.valueOf(z12)});
        }
        ViewCache viewCache = f29211b;
        View viewA = viewCache.a(i12);
        int i13 = f29213d;
        if (viewA == null) {
            if (i13 - viewCache.c(i12) > 0) {
                b(viewGroup, i12, i13 - viewCache.c(i12));
            }
            return f29212c.c(viewGroup, i12);
        }
        if (i13 - viewCache.c(i12) > 0) {
            b(viewGroup, i12, i13 - viewCache.c(i12));
        }
        if (z12) {
            Context context = viewGroup.getContext();
            i.e(context, "parent.context");
            c(context, viewA);
        }
        return viewA;
    }

    public final void b(@NotNull ViewGroup viewGroup, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1854958783")) {
            iSurgeon.surgeon$dispatch("1854958783", new Object[]{this, viewGroup, Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        int iC = f29211b.c(i12);
        SparseIntArray sparseIntArray = f29214e;
        int i14 = sparseIntArray.get(i12, 0) + iC;
        int i15 = f29213d;
        if (i14 >= i15) {
            return;
        }
        int iMin = i15 - i14;
        if (i13 > 0) {
            iMin = Math.min(i13, iMin);
        }
        for (int i16 = 0; i16 < iMin; i16++) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-829587026")) {
                iSurgeon2.surgeon$dispatch("-829587026", new Object[]{f29210a, viewGroup, Integer.valueOf(i12)});
            } else {
                sparseIntArray.put(i12, sparseIntArray.get(i12, 0) + 1);
                f29212c.b(viewGroup, i12, new b());
            }
        }
    }

    public final void c(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1461681865")) {
            iSurgeon.surgeon$dispatch("-1461681865", new Object[]{this, view, context});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-699287528")) {
            iSurgeon2.surgeon$dispatch("-699287528", new Object[]{this, view, context});
        } else {
            try {
                ISurgeon iSurgeon3 = $surgeonFlag;
                Field field = InstrumentAPI.support(iSurgeon3, "1021206460") ? (Field) iSurgeon3.surgeon$dispatch("1021206460", new Object[]{this}) : (Field) f29215f.getValue();
                if (field != null) {
                    field.set(view, context);
                }
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            for (int i12 = 0; i12 < childCount; i12++) {
                PreInflateManager preInflateManager = f29210a;
                View childAt = viewGroup.getChildAt(i12);
                i.e(childAt, "viewGroup.getChildAt(i)");
                preInflateManager.c(context, childAt);
            }
        }
    }
}
