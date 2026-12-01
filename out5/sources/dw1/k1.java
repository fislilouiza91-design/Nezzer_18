package dw1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class k1 {

    @NotNull
    public final LinkedHashMap a = new LinkedHashMap();

    public final class a {

        @NotNull
        public final String a;
        public final /* synthetic */ k1 b;

        /* JADX INFO: renamed from: dw1.k1$a$a, reason: collision with other inner class name */
        @SourceDebugExtension({"SMAP\npredefinedEnhancementInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 predefinedEnhancementInfo.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder$FunctionEnhancementBuilder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,347:1\n1222#2,2:348\n1252#2,4:350\n1222#2,2:354\n1252#2,4:356\n1563#2:360\n1634#2,3:361\n1563#2:364\n1634#2,3:365\n*S KotlinDebug\n*F\n+ 1 predefinedEnhancementInfo.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder$FunctionEnhancementBuilder\n*L\n319#1:348,2\n319#1:350,4\n330#1:354,2\n330#1:356,4\n338#1:360\n338#1:361,3\n339#1:364\n339#1:365,3\n*E\n"})
        public final class C0067a {

            @NotNull
            public final String a;

            @Nullable
            public final String b;

            @NotNull
            public final ArrayList c = new ArrayList();

            @NotNull
            public Pair<String, m1> d = new Pair<>("V", null);

            public C0067a(@NotNull a aVar, @Nullable String str, String str2) {
                this.a = str;
                this.b = str2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final void a(@NotNull String type, @NotNull h... hVarArr) {
                m1 m1Var;
                kotlin.jvm.internal.i.f(type, "type");
                ArrayList arrayList = this.c;
                if (hVarArr.length == 0) {
                    m1Var = null;
                } else {
                    kotlin.collections.b0 b0Var = new kotlin.collections.b0(new kotlin.collections.m(hVarArr));
                    int iA = kotlin.collections.h0.a(kotlin.collections.s.m(b0Var));
                    if (iA < 16) {
                        iA = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
                    Iterator it = b0Var.iterator();
                    while (true) {
                        kotlin.collections.c0 c0Var = (kotlin.collections.c0) it;
                        if (!c0Var.a.hasNext()) {
                            break;
                        }
                        kotlin.collections.a0 a0Var = (kotlin.collections.a0) c0Var.next();
                        linkedHashMap.put(Integer.valueOf(a0Var.a), (h) a0Var.b);
                    }
                    m1Var = new m1(linkedHashMap);
                }
                arrayList.add(new Pair(type, m1Var));
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final void b(@NotNull String type, @NotNull h... hVarArr) {
                kotlin.jvm.internal.i.f(type, "type");
                kotlin.collections.b0 b0Var = new kotlin.collections.b0(new kotlin.collections.m(hVarArr));
                int iA = kotlin.collections.h0.a(kotlin.collections.s.m(b0Var));
                if (iA < 16) {
                    iA = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
                Iterator it = b0Var.iterator();
                while (true) {
                    kotlin.collections.c0 c0Var = (kotlin.collections.c0) it;
                    if (!c0Var.a.hasNext()) {
                        this.d = new Pair<>(type, new m1(linkedHashMap));
                        return;
                    } else {
                        kotlin.collections.a0 a0Var = (kotlin.collections.a0) c0Var.next();
                        linkedHashMap.put(Integer.valueOf(a0Var.a), (h) a0Var.b);
                    }
                }
            }

            public final void c(@NotNull JvmPrimitiveType type) {
                kotlin.jvm.internal.i.f(type, "type");
                String desc = type.getDesc();
                kotlin.jvm.internal.i.e(desc, "getDesc(...)");
                this.d = new Pair<>(desc, null);
            }
        }

        public a(@NotNull k1 k1Var, String className) {
            kotlin.jvm.internal.i.f(className, "className");
            this.b = k1Var;
            this.a = className;
        }

        public final void a(@NotNull String str, @Nullable String str2, @NotNull kv1.l<? super C0067a, kotlin.l> lVar) {
            LinkedHashMap linkedHashMap = this.b.a;
            C0067a c0067a = new C0067a(this, str, str2);
            lVar.invoke(c0067a);
            ArrayList arrayList = c0067a.c;
            ArrayList arrayList2 = new ArrayList(kotlin.collections.s.m(arrayList));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add((String) ((Pair) it.next()).getFirst());
            }
            String ret = c0067a.d.getFirst();
            String str3 = c0067a.a;
            kotlin.jvm.internal.i.f(ret, "ret");
            StringBuilder sb = new StringBuilder();
            sb.append(str3);
            sb.append('(');
            sb.append(kotlin.collections.y.N(arrayList2, "", null, null, kotlin.reflect.jvm.internal.impl.load.kotlin.c0.a, 30));
            sb.append(')');
            if (ret.length() > 1) {
                ret = androidx.room.j.c(';', "L", ret);
            }
            sb.append(ret);
            String jvmDescriptor = sb.toString();
            String internalName = this.a;
            kotlin.jvm.internal.i.f(internalName, "internalName");
            kotlin.jvm.internal.i.f(jvmDescriptor, "jvmDescriptor");
            String str4 = internalName + '.' + jvmDescriptor;
            m1 second = c0067a.d.getSecond();
            ArrayList arrayList3 = new ArrayList(kotlin.collections.s.m(arrayList));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList3.add((m1) ((Pair) it2.next()).getSecond());
            }
            Pair pair = new Pair(str4, new d1(second, arrayList3, c0067a.b));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
    }
}
