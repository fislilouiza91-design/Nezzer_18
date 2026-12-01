package androidx.p002lifecycle;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import androidx.annotation.RestrictTo;
import androidx.core.os.e;
import androidx.core.os.f;
import androidx.p003savedstate.b;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlinx.coroutines.flow.l1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nSavedStateHandle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SavedStateHandle.kt\nandroidx/lifecycle/SavedStateHandle\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,450:1\n361#2,3:451\n364#2,4:455\n1#3:454\n*S KotlinDebug\n*F\n+ 1 SavedStateHandle.kt\nandroidx/lifecycle/SavedStateHandle\n*L\n198#1:451,3\n198#1:455,4\n*E\n"})
public final class o0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final Class<? extends Object>[] f2932f = {Boolean.TYPE, boolean[].class, Double.TYPE, double[].class, Integer.TYPE, int[].class, Long.TYPE, long[].class, String.class, String[].class, Binder.class, Bundle.class, Byte.TYPE, byte[].class, Character.TYPE, char[].class, CharSequence.class, CharSequence[].class, ArrayList.class, Float.TYPE, float[].class, Parcelable.class, Parcelable[].class, Serializable.class, Short.TYPE, short[].class, SparseArray.class, Size.class, SizeF.class};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f2933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f2934b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f2935c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f2936d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final b.InterfaceC0029b f2937e;

    public static final class a {
        @JvmStatic
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        @NotNull
        public static o0 a(@Nullable Bundle bundle, @Nullable Bundle bundle2) {
            if (bundle == null) {
                if (bundle2 == null) {
                    return new o0();
                }
                HashMap map = new HashMap();
                for (String str : bundle2.keySet()) {
                    i.e(str, "key");
                    map.put(str, bundle2.get(str));
                }
                return new o0(map);
            }
            ArrayList parcelableArrayList = bundle.getParcelableArrayList("keys");
            ArrayList parcelableArrayList2 = bundle.getParcelableArrayList("values");
            if (parcelableArrayList == null || parcelableArrayList2 == null || parcelableArrayList.size() != parcelableArrayList2.size()) {
                throw new IllegalStateException("Invalid bundle passed as restored state");
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int size = parcelableArrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                Object obj = parcelableArrayList.get(i10);
                i.d(obj, "null cannot be cast to non-null type kotlin.String");
                linkedHashMap.put((String) obj, parcelableArrayList2.get(i10));
            }
            return new o0(linkedHashMap);
        }
    }

    public o0(@NotNull HashMap map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f2933a = linkedHashMap;
        this.f2934b = new LinkedHashMap();
        this.f2935c = new LinkedHashMap();
        this.f2936d = new LinkedHashMap();
        this.f2937e = new b.InterfaceC0029b() { // from class: androidx.lifecycle.n0
            @Override // androidx.p003savedstate.b.InterfaceC0029b
            public final Bundle saveState() {
                return o0.a(this.f2931a);
            }
        };
        linkedHashMap.putAll(map);
    }

    public static Bundle a(o0 o0Var) {
        i.f(o0Var, "this$0");
        Iterator it = i0.q(o0Var.f2934b).entrySet().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            LinkedHashMap linkedHashMap = o0Var.f2933a;
            if (!zHasNext) {
                Set<String> setKeySet = linkedHashMap.keySet();
                ArrayList arrayList = new ArrayList(setKeySet.size());
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                for (String str : setKeySet) {
                    arrayList.add(str);
                    arrayList2.add(linkedHashMap.get(str));
                }
                Pair[] pairArr = {new Pair("keys", arrayList), new Pair("values", arrayList2)};
                Bundle bundle = new Bundle(2);
                for (int i10 = 0; i10 < 2; i10++) {
                    Pair pair = pairArr[i10];
                    String str2 = (String) pair.component1();
                    Object objComponent2 = pair.component2();
                    if (objComponent2 == null) {
                        bundle.putString(str2, null);
                    } else if (objComponent2 instanceof Boolean) {
                        bundle.putBoolean(str2, ((Boolean) objComponent2).booleanValue());
                    } else if (objComponent2 instanceof Byte) {
                        bundle.putByte(str2, ((Number) objComponent2).byteValue());
                    } else if (objComponent2 instanceof Character) {
                        bundle.putChar(str2, ((Character) objComponent2).charValue());
                    } else if (objComponent2 instanceof Double) {
                        bundle.putDouble(str2, ((Number) objComponent2).doubleValue());
                    } else if (objComponent2 instanceof Float) {
                        bundle.putFloat(str2, ((Number) objComponent2).floatValue());
                    } else if (objComponent2 instanceof Integer) {
                        bundle.putInt(str2, ((Number) objComponent2).intValue());
                    } else if (objComponent2 instanceof Long) {
                        bundle.putLong(str2, ((Number) objComponent2).longValue());
                    } else if (objComponent2 instanceof Short) {
                        bundle.putShort(str2, ((Number) objComponent2).shortValue());
                    } else if (objComponent2 instanceof Bundle) {
                        bundle.putBundle(str2, (Bundle) objComponent2);
                    } else if (objComponent2 instanceof CharSequence) {
                        bundle.putCharSequence(str2, (CharSequence) objComponent2);
                    } else if (objComponent2 instanceof Parcelable) {
                        bundle.putParcelable(str2, (Parcelable) objComponent2);
                    } else if (objComponent2 instanceof boolean[]) {
                        bundle.putBooleanArray(str2, (boolean[]) objComponent2);
                    } else if (objComponent2 instanceof byte[]) {
                        bundle.putByteArray(str2, (byte[]) objComponent2);
                    } else if (objComponent2 instanceof char[]) {
                        bundle.putCharArray(str2, (char[]) objComponent2);
                    } else if (objComponent2 instanceof double[]) {
                        bundle.putDoubleArray(str2, (double[]) objComponent2);
                    } else if (objComponent2 instanceof float[]) {
                        bundle.putFloatArray(str2, (float[]) objComponent2);
                    } else if (objComponent2 instanceof int[]) {
                        bundle.putIntArray(str2, (int[]) objComponent2);
                    } else if (objComponent2 instanceof long[]) {
                        bundle.putLongArray(str2, (long[]) objComponent2);
                    } else if (objComponent2 instanceof short[]) {
                        bundle.putShortArray(str2, (short[]) objComponent2);
                    } else if (objComponent2 instanceof Object[]) {
                        Class<?> componentType = objComponent2.getClass().getComponentType();
                        i.c(componentType);
                        if (Parcelable.class.isAssignableFrom(componentType)) {
                            bundle.putParcelableArray(str2, (Parcelable[]) objComponent2);
                        } else if (String.class.isAssignableFrom(componentType)) {
                            bundle.putStringArray(str2, (String[]) objComponent2);
                        } else if (CharSequence.class.isAssignableFrom(componentType)) {
                            bundle.putCharSequenceArray(str2, (CharSequence[]) objComponent2);
                        } else {
                            if (!Serializable.class.isAssignableFrom(componentType)) {
                                throw new IllegalArgumentException("Illegal value array type " + componentType.getCanonicalName() + " for key \"" + str2 + '\"');
                            }
                            bundle.putSerializable(str2, (Serializable) objComponent2);
                        }
                    } else if (objComponent2 instanceof Serializable) {
                        bundle.putSerializable(str2, (Serializable) objComponent2);
                    } else if (objComponent2 instanceof IBinder) {
                        e.a(bundle, str2, (IBinder) objComponent2);
                    } else if (objComponent2 instanceof Size) {
                        f.a(bundle, str2, (Size) objComponent2);
                    } else {
                        if (!(objComponent2 instanceof SizeF)) {
                            throw new IllegalArgumentException("Illegal value type " + objComponent2.getClass().getCanonicalName() + " for key \"" + str2 + '\"');
                        }
                        f.b(bundle, str2, (SizeF) objComponent2);
                    }
                }
                return bundle;
            }
            Map.Entry entry = (Map.Entry) it.next();
            String str3 = (String) entry.getKey();
            Bundle bundleSaveState = ((b.InterfaceC0029b) entry.getValue()).saveState();
            i.f(str3, "key");
            if (bundleSaveState != null) {
                Class<? extends Object>[] clsArr = f2932f;
                int i11 = 0;
                while (true) {
                    if (i11 >= 29) {
                        throw new IllegalArgumentException("Can't put value with type " + bundleSaveState.getClass() + " into saved state");
                    }
                    Class<? extends Object> cls = clsArr[i11];
                    i.c(cls);
                    if (cls.isInstance(bundleSaveState)) {
                        break;
                    }
                    i11++;
                }
            }
            Object obj = o0Var.f2935c.get(str3);
            C0250e0 c0250e0 = obj instanceof C0250e0 ? (C0250e0) obj : null;
            if (c0250e0 != null) {
                c0250e0.m(bundleSaveState);
            } else {
                linkedHashMap.put(str3, bundleSaveState);
            }
            l1 l1Var = (l1) o0Var.f2936d.get(str3);
            if (l1Var != null) {
                l1Var.setValue(bundleSaveState);
            }
        }
    }

    public o0() {
        this.f2933a = new LinkedHashMap();
        this.f2934b = new LinkedHashMap();
        this.f2935c = new LinkedHashMap();
        this.f2936d = new LinkedHashMap();
        this.f2937e = new b.InterfaceC0029b() { // from class: androidx.lifecycle.n0
            @Override // androidx.p003savedstate.b.InterfaceC0029b
            public final Bundle saveState() {
                return o0.a(this.f2931a);
            }
        };
    }
}
