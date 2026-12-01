package hw1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.c0;
import kotlin.collections.h0;
import kotlin.collections.r;
import kotlin.collections.s;
import kotlin.collections.y;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nJvmNameResolverBase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JvmNameResolverBase.kt\norg/jetbrains/kotlin/metadata/jvm/deserialization/JvmNameResolverBase\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,106:1\n1222#2,2:107\n1252#2,4:109\n*S KotlinDebug\n*F\n+ 1 JvmNameResolverBase.kt\norg/jetbrains/kotlin/metadata/jvm/deserialization/JvmNameResolverBase\n*L\n101#1:107,2\n101#1:109,4\n*E\n"})
public class f implements gw1.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final List<String> f55339d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String[] f55340a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Set<Integer> f55341b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final ArrayList f55342c;

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f55343a;

        static {
            int[] iArr = new int[JvmProtoBuf.StringTableTypes.Record.Operation.values().length];
            try {
                iArr[JvmProtoBuf.StringTableTypes.Record.Operation.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[JvmProtoBuf.StringTableTypes.Record.Operation.INTERNAL_TO_CLASS_ID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[JvmProtoBuf.StringTableTypes.Record.Operation.DESC_TO_CLASS_ID.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f55343a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        String strN = y.N(r.g('k', 'o', 't', 'l', 'i', 'n'), "", null, null, null, 62);
        List<String> listG = r.g(android.taobao.windvane.jsbridge.api.d.b(strN, "/Any"), android.taobao.windvane.jsbridge.api.d.b(strN, "/Nothing"), android.taobao.windvane.jsbridge.api.d.b(strN, "/Unit"), android.taobao.windvane.jsbridge.api.d.b(strN, "/Throwable"), android.taobao.windvane.jsbridge.api.d.b(strN, "/Number"), android.taobao.windvane.jsbridge.api.d.b(strN, "/Byte"), android.taobao.windvane.jsbridge.api.d.b(strN, "/Double"), android.taobao.windvane.jsbridge.api.d.b(strN, "/Float"), android.taobao.windvane.jsbridge.api.d.b(strN, "/Int"), android.taobao.windvane.jsbridge.api.d.b(strN, "/Long"), android.taobao.windvane.jsbridge.api.d.b(strN, "/Short"), android.taobao.windvane.jsbridge.api.d.b(strN, "/Boolean"), android.taobao.windvane.jsbridge.api.d.b(strN, "/Char"), android.taobao.windvane.jsbridge.api.d.b(strN, "/CharSequence"), android.taobao.windvane.jsbridge.api.d.b(strN, "/String"), android.taobao.windvane.jsbridge.api.d.b(strN, "/Comparable"), android.taobao.windvane.jsbridge.api.d.b(strN, "/Enum"), android.taobao.windvane.jsbridge.api.d.b(strN, "/Array"), android.taobao.windvane.jsbridge.api.d.b(strN, "/ByteArray"), android.taobao.windvane.jsbridge.api.d.b(strN, "/DoubleArray"), android.taobao.windvane.jsbridge.api.d.b(strN, "/FloatArray"), android.taobao.windvane.jsbridge.api.d.b(strN, "/IntArray"), android.taobao.windvane.jsbridge.api.d.b(strN, "/LongArray"), android.taobao.windvane.jsbridge.api.d.b(strN, "/ShortArray"), android.taobao.windvane.jsbridge.api.d.b(strN, "/BooleanArray"), android.taobao.windvane.jsbridge.api.d.b(strN, "/CharArray"), android.taobao.windvane.jsbridge.api.d.b(strN, "/Cloneable"), android.taobao.windvane.jsbridge.api.d.b(strN, "/Annotation"), android.taobao.windvane.jsbridge.api.d.b(strN, "/collections/Iterable"), android.taobao.windvane.jsbridge.api.d.b(strN, "/collections/MutableIterable"), android.taobao.windvane.jsbridge.api.d.b(strN, "/collections/Collection"), android.taobao.windvane.jsbridge.api.d.b(strN, "/collections/MutableCollection"), android.taobao.windvane.jsbridge.api.d.b(strN, "/collections/List"), android.taobao.windvane.jsbridge.api.d.b(strN, "/collections/MutableList"), android.taobao.windvane.jsbridge.api.d.b(strN, "/collections/Set"), android.taobao.windvane.jsbridge.api.d.b(strN, "/collections/MutableSet"), android.taobao.windvane.jsbridge.api.d.b(strN, "/collections/Map"), android.taobao.windvane.jsbridge.api.d.b(strN, "/collections/MutableMap"), android.taobao.windvane.jsbridge.api.d.b(strN, "/collections/Map.Entry"), android.taobao.windvane.jsbridge.api.d.b(strN, "/collections/MutableMap.MutableEntry"), android.taobao.windvane.jsbridge.api.d.b(strN, "/collections/Iterator"), android.taobao.windvane.jsbridge.api.d.b(strN, "/collections/MutableIterator"), android.taobao.windvane.jsbridge.api.d.b(strN, "/collections/ListIterator"), android.taobao.windvane.jsbridge.api.d.b(strN, "/collections/MutableListIterator"));
        f55339d = listG;
        b0 b0VarN0 = y.n0(listG);
        int iA = h0.a(s.m(b0VarN0));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        Iterator it = b0VarN0.iterator();
        while (true) {
            c0 c0Var = (c0) it;
            if (!c0Var.f57919a.hasNext()) {
                return;
            }
            a0 a0Var = (a0) c0Var.next();
            linkedHashMap.put((String) a0Var.f57897b, Integer.valueOf(a0Var.f57896a));
        }
    }

    public f(@NotNull String[] strings, @NotNull Set localNameIndices, @NotNull ArrayList arrayList) {
        i.f(strings, "strings");
        i.f(localNameIndices, "localNameIndices");
        this.f55340a = strings;
        this.f55341b = localNameIndices;
        this.f55342c = arrayList;
    }

    @Override // gw1.d
    public final boolean a(int i12) {
        return this.f55341b.contains(Integer.valueOf(i12));
    }

    @Override // gw1.d
    @NotNull
    public final String b(int i12) {
        return getString(i12);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0035  */
    @Override // gw1.d
    @NotNull
    public final String getString(int i12) {
        String strQ;
        JvmProtoBuf.StringTableTypes.Record record = (JvmProtoBuf.StringTableTypes.Record) this.f55342c.get(i12);
        if (record.hasString()) {
            strQ = record.getString();
        } else if (record.hasPredefinedIndex()) {
            List<String> list = f55339d;
            int size = list.size();
            int predefinedIndex = record.getPredefinedIndex();
            if (predefinedIndex < 0 || predefinedIndex >= size) {
                strQ = this.f55340a[i12];
            } else {
                strQ = list.get(record.getPredefinedIndex());
            }
        } else {
            strQ = this.f55340a[i12];
        }
        if (record.getSubstringIndexCount() >= 2) {
            List<Integer> substringIndexList = record.getSubstringIndexList();
            i.c(substringIndexList);
            Integer num = substringIndexList.get(0);
            Integer num2 = substringIndexList.get(1);
            if (num.intValue() >= 0 && num.intValue() <= num2.intValue() && num2.intValue() <= strQ.length()) {
                strQ = strQ.substring(num.intValue(), num2.intValue());
                i.e(strQ, "substring(...)");
            }
        }
        if (record.getReplaceCharCount() >= 2) {
            List<Integer> replaceCharList = record.getReplaceCharList();
            i.c(replaceCharList);
            Integer num3 = replaceCharList.get(0);
            Integer num4 = replaceCharList.get(1);
            i.c(strQ);
            strQ = t.q(strQ, (char) num3.intValue(), (char) num4.intValue());
        }
        JvmProtoBuf.StringTableTypes.Record.Operation operation = record.getOperation();
        if (operation == null) {
            operation = JvmProtoBuf.StringTableTypes.Record.Operation.NONE;
        }
        int i13 = a.f55343a[operation.ordinal()];
        if (i13 != 1) {
            if (i13 == 2) {
                i.c(strQ);
                strQ = t.q(strQ, '$', '.');
            } else {
                if (i13 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                if (strQ.length() >= 2) {
                    strQ = strQ.substring(1, strQ.length() - 1);
                    i.e(strQ, "substring(...)");
                }
                strQ = t.q(strQ, '$', '.');
            }
        }
        i.c(strQ);
        return strQ;
    }
}
