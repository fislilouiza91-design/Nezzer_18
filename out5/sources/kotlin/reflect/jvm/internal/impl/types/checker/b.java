package kotlin.reflect.jvm.internal.impl.types.checker;

import aa0.w0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.y;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.u;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.resolve.constants.IntegerLiteralTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.c1;
import kotlin.reflect.jvm.internal.impl.types.d0;
import kotlin.reflect.jvm.internal.impl.types.e0;
import kotlin.reflect.jvm.internal.impl.types.e1;
import kotlin.reflect.jvm.internal.impl.types.g1;
import kotlin.reflect.jvm.internal.impl.types.h0;
import kotlin.reflect.jvm.internal.impl.types.i0;
import kotlin.reflect.jvm.internal.impl.types.i1;
import kotlin.reflect.jvm.internal.impl.types.k1;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;
import kotlin.reflect.jvm.internal.impl.types.n0;
import kotlin.reflect.jvm.internal.impl.types.p1;
import kotlin.reflect.jvm.internal.impl.types.q0;
import kotlin.reflect.jvm.internal.impl.types.r0;
import kotlin.reflect.jvm.internal.impl.types.s1;
import kotlin.reflect.jvm.internal.impl.types.x;
import kotlin.reflect.jvm.internal.impl.types.x0;
import kotlin.reflect.jvm.internal.v;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface b extends rw1.k {

    @SourceDebugExtension({"SMAP\nClassicTypeSystemContext.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClassicTypeSystemContext.kt\norg/jetbrains/kotlin/types/checker/ClassicTypeSystemContext$DefaultImpls\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ClassicTypeSystemContext.kt\norg/jetbrains/kotlin/types/checker/ClassicTypeSystemContextKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 addToStdlib.kt\norg/jetbrains/kotlin/utils/addToStdlib/AddToStdlibKt\n+ 6 TypeUtils.kt\norg/jetbrains/kotlin/types/typeUtil/TypeUtilsKt\n*L\n1#1,970:1\n1#2:971\n964#3:972\n964#3:973\n964#3:974\n964#3:975\n964#3:976\n964#3:977\n964#3:978\n964#3:979\n964#3:980\n964#3:981\n964#3:982\n964#3:983\n964#3:984\n964#3:985\n964#3:986\n964#3:987\n964#3:988\n964#3:989\n964#3:990\n964#3:991\n964#3:992\n964#3:993\n964#3:994\n964#3:995\n964#3:996\n964#3:997\n964#3:998\n964#3:999\n964#3:1000\n964#3:1001\n964#3:1002\n964#3:1003\n964#3:1004\n964#3:1005\n964#3:1006\n964#3:1007\n964#3:1008\n964#3:1009\n964#3:1010\n964#3:1011\n964#3:1012\n964#3:1013\n964#3:1014\n964#3:1015\n964#3:1016\n964#3:1017\n964#3:1018\n964#3:1019\n964#3:1020\n964#3:1021\n964#3:1022\n964#3:1023\n964#3:1024\n964#3:1025\n964#3:1026\n964#3:1027\n964#3:1028\n964#3:1029\n964#3:1030\n964#3:1031\n964#3:1032\n964#3:1033\n964#3:1034\n964#3:1035\n964#3:1036\n964#3:1037\n964#3:1038\n964#3:1039\n964#3:1040\n964#3:1041\n964#3:1042\n964#3:1043\n964#3:1044\n964#3:1048\n964#3:1049\n964#3:1050\n964#3:1051\n964#3:1052\n964#3:1053\n964#3:1054\n964#3:1055\n964#3:1061\n964#3:1062\n964#3:1063\n964#3:1064\n964#3:1065\n964#3:1066\n964#3:1073\n964#3:1074\n964#3:1075\n964#3:1090\n964#3:1091\n964#3:1092\n964#3:1093\n964#3:1104\n964#3:1105\n964#3:1106\n964#3:1107\n964#3:1108\n964#3:1109\n964#3:1110\n964#3:1111\n964#3:1112\n964#3:1113\n964#3:1114\n964#3:1115\n964#3:1116\n964#3:1117\n964#3:1118\n964#3:1119\n964#3:1120\n964#3:1121\n964#3:1122\n964#3:1123\n964#3:1124\n964#3:1125\n964#3:1126\n964#3:1127\n964#3:1128\n964#3:1129\n827#4:1045\n855#4,2:1046\n774#4:1058\n865#4,2:1059\n1563#4:1069\n1634#4,3:1070\n1563#4:1076\n1634#4,3:1077\n2783#4,7:1080\n827#4:1087\n855#4,2:1088\n1563#4:1094\n1634#4,3:1095\n1285#4,2:1098\n1299#4,4:1100\n21#5,2:1056\n264#6,2:1067\n*S KotlinDebug\n*F\n+ 1 ClassicTypeSystemContext.kt\norg/jetbrains/kotlin/types/checker/ClassicTypeSystemContext$DefaultImpls\n*L\n41#1:972\n46#1:973\n59#1:974\n64#1:975\n70#1:976\n76#1:977\n81#1:978\n86#1:979\n91#1:980\n96#1:981\n101#1:982\n106#1:983\n111#1:984\n120#1:985\n126#1:986\n131#1:987\n136#1:988\n137#1:989\n142#1:990\n147#1:991\n152#1:992\n157#1:993\n166#1:994\n171#1:995\n176#1:996\n181#1:997\n193#1:998\n198#1:999\n203#1:1000\n208#1:1001\n213#1:1002\n218#1:1003\n223#1:1004\n228#1:1005\n233#1:1006\n234#1:1007\n240#1:1008\n246#1:1009\n251#1:1010\n256#1:1011\n261#1:1012\n266#1:1013\n271#1:1014\n276#1:1015\n281#1:1016\n286#1:1017\n291#1:1018\n292#1:1019\n298#1:1020\n299#1:1021\n304#1:1022\n309#1:1023\n314#1:1024\n320#1:1025\n328#1:1026\n334#1:1027\n339#1:1028\n344#1:1029\n349#1:1030\n354#1:1031\n359#1:1032\n364#1:1033\n378#1:1034\n388#1:1035\n393#1:1036\n419#1:1037\n424#1:1038\n429#1:1039\n430#1:1040\n471#1:1041\n477#1:1042\n482#1:1043\n487#1:1044\n493#1:1048\n498#1:1049\n515#1:1050\n521#1:1051\n526#1:1052\n531#1:1053\n542#1:1054\n553#1:1055\n576#1:1061\n581#1:1062\n586#1:1063\n593#1:1064\n598#1:1065\n604#1:1066\n609#1:1073\n636#1:1074\n637#1:1075\n693#1:1090\n698#1:1091\n703#1:1092\n708#1:1093\n746#1:1104\n751#1:1105\n756#1:1106\n761#1:1107\n766#1:1108\n771#1:1109\n776#1:1110\n781#1:1111\n786#1:1112\n791#1:1113\n796#1:1114\n801#1:1115\n806#1:1116\n811#1:1117\n816#1:1118\n821#1:1119\n826#1:1120\n831#1:1121\n836#1:1122\n845#1:1123\n846#1:1124\n857#1:1125\n862#1:1126\n867#1:1127\n898#1:1128\n905#1:1129\n488#1:1045\n488#1:1046,2\n561#1:1058\n561#1:1059,2\n605#1:1069\n605#1:1070,3\n679#1:1076\n679#1:1077,3\n679#1:1080,7\n685#1:1087\n685#1:1088,2\n734#1:1094\n734#1:1095,3\n735#1:1098,2\n735#1:1100,4\n555#1:1056,2\n605#1:1067,2\n*E\n"})
    public static final class a {
        public static boolean A(@NotNull rw1.d receiver) {
            kotlin.jvm.internal.i.f(receiver, "$receiver");
            if (receiver instanceof e0) {
                return i0.a((e0) receiver);
            }
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(receiver);
            sb.append(", ");
            throw new IllegalArgumentException(w0.a(kotlin.jvm.internal.l.a, receiver.getClass(), sb).toString());
        }

        public static boolean B(@NotNull rw1.i receiver) {
            kotlin.jvm.internal.i.f(receiver, "$receiver");
            if (receiver instanceof e1) {
                kotlin.reflect.jvm.internal.impl.descriptors.f fVarB = ((e1) receiver).b();
                kotlin.reflect.jvm.internal.impl.descriptors.d dVar = fVarB instanceof kotlin.reflect.jvm.internal.impl.descriptors.d ? (kotlin.reflect.jvm.internal.impl.descriptors.d) fVarB : null;
                return (dVar != null ? dVar.O() : null) instanceof u;
            }
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(receiver);
            sb.append(", ");
            throw new IllegalArgumentException(w0.a(kotlin.jvm.internal.l.a, receiver.getClass(), sb).toString());
        }

        public static boolean C(@NotNull rw1.i receiver) {
            kotlin.jvm.internal.i.f(receiver, "$receiver");
            if (receiver instanceof e1) {
                return receiver instanceof IntegerLiteralTypeConstructor;
            }
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(receiver);
            sb.append(", ");
            throw new IllegalArgumentException(w0.a(kotlin.jvm.internal.l.a, receiver.getClass(), sb).toString());
        }

        public static boolean D(@NotNull rw1.i receiver) {
            kotlin.jvm.internal.i.f(receiver, "$receiver");
            if (receiver instanceof e1) {
                return receiver instanceof d0;
            }
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(receiver);
            sb.append(", ");
            throw new IllegalArgumentException(w0.a(kotlin.jvm.internal.l.a, receiver.getClass(), sb).toString());
        }

        public static boolean E(@NotNull rw1.d receiver) {
            kotlin.jvm.internal.i.f(receiver, "$receiver");
            return (receiver instanceof n0) && ((n0) receiver).G0();
        }

        public static boolean F(@NotNull rw1.i receiver) {
            kotlin.jvm.internal.i.f(receiver, "$receiver");
            if (receiver instanceof e1) {
                return qv1.l.I((e1) receiver, qv1.n.a.b);
            }
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(receiver);
            sb.append(", ");
            throw new IllegalArgumentException(w0.a(kotlin.jvm.internal.l.a, receiver.getClass(), sb).toString());
        }

        public static boolean G(@NotNull rw1.d receiver) {
            kotlin.jvm.internal.i.f(receiver, "$receiver");
            if (receiver instanceof e0) {
                return p1.e((e0) receiver);
            }
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(receiver);
            sb.append(", ");
            throw new IllegalArgumentException(w0.a(kotlin.jvm.internal.l.a, receiver.getClass(), sb).toString());
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static boolean H(@NotNull rw1.f receiver) {
            kotlin.jvm.internal.i.f(receiver, "$receiver");
            if (receiver instanceof e0) {
                return qv1.l.G((e0) receiver);
            }
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(receiver);
            sb.append(", ");
            throw new IllegalArgumentException(w0.a(kotlin.jvm.internal.l.a, receiver.getClass(), sb).toString());
        }

        public static boolean I(@NotNull rw1.a aVar) {
            if (aVar instanceof h) {
                return ((h) aVar).g;
            }
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(aVar);
            sb.append(", ");
            throw new IllegalArgumentException(w0.a(kotlin.jvm.internal.l.a, aVar.getClass(), sb).toString());
        }

        public static boolean J(@NotNull rw1.h receiver) {
            kotlin.jvm.internal.i.f(receiver, "$receiver");
            if (receiver instanceof i1) {
                return ((i1) receiver).a();
            }
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(receiver);
            sb.append(", ");
            throw new IllegalArgumentException(w0.a(kotlin.jvm.internal.l.a, receiver.getClass(), sb).toString());
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static boolean K(@NotNull rw1.e receiver) {
            kotlin.jvm.internal.i.f(receiver, "$receiver");
            if (receiver instanceof n0) {
                e0 e0Var = (e0) receiver;
                if (e0Var instanceof kotlin.reflect.jvm.internal.impl.types.e) {
                    return true;
                }
                return (e0Var instanceof kotlin.reflect.jvm.internal.impl.types.p) && (((kotlin.reflect.jvm.internal.impl.types.p) e0Var).b instanceof kotlin.reflect.jvm.internal.impl.types.e);
            }
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(receiver);
            sb.append(", ");
            throw new IllegalArgumentException(w0.a(kotlin.jvm.internal.l.a, receiver.getClass(), sb).toString());
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static boolean L(@NotNull rw1.e receiver) {
            kotlin.jvm.internal.i.f(receiver, "$receiver");
            if (receiver instanceof n0) {
                e0 e0Var = (e0) receiver;
                if (e0Var instanceof x0) {
                    return true;
                }
                return (e0Var instanceof kotlin.reflect.jvm.internal.impl.types.p) && (((kotlin.reflect.jvm.internal.impl.types.p) e0Var).b instanceof x0);
            }
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(receiver);
            sb.append(", ");
            throw new IllegalArgumentException(w0.a(kotlin.jvm.internal.l.a, receiver.getClass(), sb).toString());
        }

        @NotNull
        public static n0 M(@NotNull rw1.b bVar) {
            if (bVar instanceof x) {
                return ((x) bVar).b;
            }
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(bVar);
            sb.append(", ");
            throw new IllegalArgumentException(w0.a(kotlin.jvm.internal.l.a, bVar.getClass(), sb).toString());
        }

        @Nullable
        public static s1 N(@NotNull rw1.a aVar) {
            if (aVar instanceof h) {
                return ((h) aVar).d;
            }
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(aVar);
            sb.append(", ");
            throw new IllegalArgumentException(w0.a(kotlin.jvm.internal.l.a, aVar.getClass(), sb).toString());
        }

        @NotNull
        public static s1 O(@NotNull rw1.d dVar) {
            if (dVar instanceof s1) {
                return r0.a((s1) dVar, false);
            }
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(dVar);
            sb.append(", ");
            throw new IllegalArgumentException(w0.a(kotlin.jvm.internal.l.a, dVar.getClass(), sb).toString());
        }

        public static int P(@NotNull rw1.i receiver) {
            kotlin.jvm.internal.i.f(receiver, "$receiver");
            if (receiver instanceof e1) {
                return ((e1) receiver).getParameters().size();
            }
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(receiver);
            sb.append(", ");
            throw new IllegalArgumentException(w0.a(kotlin.jvm.internal.l.a, receiver.getClass(), sb).toString());
        }

        @NotNull
        public static Set Q(@NotNull b bVar, @NotNull rw1.e eVar) {
            e1 e1VarN = bVar.n(eVar);
            if (e1VarN instanceof IntegerLiteralTypeConstructor) {
                return ((IntegerLiteralTypeConstructor) e1VarN).a;
            }
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(eVar);
            sb.append(", ");
            throw new IllegalArgumentException(w0.a(kotlin.jvm.internal.l.a, eVar.getClass(), sb).toString());
        }

        @NotNull
        public static i1 R(@NotNull jw1.b receiver) {
            kotlin.jvm.internal.i.f(receiver, "$receiver");
            if (receiver instanceof k) {
                return ((k) receiver).a;
            }
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(receiver);
            sb.append(", ");
            throw new IllegalArgumentException(w0.a(kotlin.jvm.internal.l.a, receiver.getClass(), sb).toString());
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        public static c S(@NotNull b bVar, @NotNull rw1.e eVar) {
            if (eVar instanceof n0) {
                e0 e0Var = (e0) eVar;
                return new c(bVar, TypeSubstitutor.e(g1.b.a(e0Var.F0(), e0Var.D0())));
            }
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(eVar);
            sb.append(", ");
            throw new IllegalArgumentException(w0.a(kotlin.jvm.internal.l.a, eVar.getClass(), sb).toString());
        }

        @NotNull
        public static Collection T(@NotNull rw1.i receiver) {
            kotlin.jvm.internal.i.f(receiver, "$receiver");
            if (receiver instanceof e1) {
                Collection<e0> supertypes = ((e1) receiver).getSupertypes();
                kotlin.jvm.internal.i.e(supertypes, "getSupertypes(...)");
                return supertypes;
            }
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(receiver);
            sb.append(", ");
            throw new IllegalArgumentException(w0.a(kotlin.jvm.internal.l.a, receiver.getClass(), sb).toString());
        }

        @NotNull
        public static e1 U(@NotNull rw1.e receiver) {
            kotlin.jvm.internal.i.f(receiver, "$receiver");
            if (receiver instanceof n0) {
                return ((n0) receiver).F0();
            }
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(receiver);
            sb.append(", ");
            throw new IllegalArgumentException(w0.a(kotlin.jvm.internal.l.a, receiver.getClass(), sb).toString());
        }

        @NotNull
        public static k V(@NotNull rw1.a receiver) {
            kotlin.jvm.internal.i.f(receiver, "$receiver");
            if (receiver instanceof h) {
                return ((h) receiver).c;
            }
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(receiver);
            sb.append(", ");
            throw new IllegalArgumentException(w0.a(kotlin.jvm.internal.l.a, receiver.getClass(), sb).toString());
        }

        @NotNull
        public static n0 W(@NotNull rw1.b bVar) {
            if (bVar instanceof x) {
                return ((x) bVar).c;
            }
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(bVar);
            sb.append(", ");
            throw new IllegalArgumentException(w0.a(kotlin.jvm.internal.l.a, bVar.getClass(), sb).toString());
        }

        @NotNull
        public static n0 X(@NotNull rw1.e receiver, boolean z) {
            kotlin.jvm.internal.i.f(receiver, "$receiver");
            if (receiver instanceof n0) {
                return ((n0) receiver).J0(z);
            }
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(receiver);
            sb.append(", ");
            throw new IllegalArgumentException(w0.a(kotlin.jvm.internal.l.a, receiver.getClass(), sb).toString());
        }

        @NotNull
        public static rw1.d Y(@NotNull b bVar, @NotNull rw1.d dVar) {
            if (dVar instanceof rw1.e) {
                return bVar.W((rw1.e) dVar);
            }
            if (!(dVar instanceof rw1.b)) {
                throw new IllegalStateException("sealed");
            }
            rw1.b bVar2 = (rw1.b) dVar;
            return bVar.O(bVar.W(bVar.t(bVar2)), bVar.W(bVar.S(bVar2)));
        }

        public static boolean a(@NotNull rw1.i c1, @NotNull rw1.i c2) {
            kotlin.jvm.internal.i.f(c1, "c1");
            kotlin.jvm.internal.i.f(c2, "c2");
            if (!(c1 instanceof e1)) {
                StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                sb.append(c1);
                sb.append(", ");
                throw new IllegalArgumentException(w0.a(kotlin.jvm.internal.l.a, c1.getClass(), sb).toString());
            }
            if (c2 instanceof e1) {
                return c1.equals(c2);
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(c2);
            sb2.append(", ");
            throw new IllegalArgumentException(w0.a(kotlin.jvm.internal.l.a, c2.getClass(), sb2).toString());
        }

        public static int b(@NotNull rw1.d receiver) {
            kotlin.jvm.internal.i.f(receiver, "$receiver");
            if (receiver instanceof e0) {
                return ((e0) receiver).D0().size();
            }
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(receiver);
            sb.append(", ");
            throw new IllegalArgumentException(w0.a(kotlin.jvm.internal.l.a, receiver.getClass(), sb).toString());
        }

        @NotNull
        public static rw1.g c(@NotNull rw1.e receiver) {
            kotlin.jvm.internal.i.f(receiver, "$receiver");
            if (receiver instanceof n0) {
                return (rw1.g) receiver;
            }
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(receiver);
            sb.append(", ");
            throw new IllegalArgumentException(w0.a(kotlin.jvm.internal.l.a, receiver.getClass(), sb).toString());
        }

        @Nullable
        public static rw1.a d(@NotNull b bVar, @NotNull rw1.f receiver) {
            kotlin.jvm.internal.i.f(receiver, "$receiver");
            if (receiver instanceof n0) {
                if (receiver instanceof q0) {
                    return bVar.Y(((q0) receiver).b);
                }
                if (receiver instanceof h) {
                    return (h) receiver;
                }
                return null;
            }
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(receiver);
            sb.append(", ");
            throw new IllegalArgumentException(w0.a(kotlin.jvm.internal.l.a, receiver.getClass(), sb).toString());
        }

        @Nullable
        public static kotlin.reflect.jvm.internal.impl.types.p e(@NotNull rw1.e receiver) {
            kotlin.jvm.internal.i.f(receiver, "$receiver");
            if (receiver instanceof n0) {
                if (receiver instanceof kotlin.reflect.jvm.internal.impl.types.p) {
                    return (kotlin.reflect.jvm.internal.impl.types.p) receiver;
                }
                return null;
            }
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(receiver);
            sb.append(", ");
            throw new IllegalArgumentException(w0.a(kotlin.jvm.internal.l.a, receiver.getClass(), sb).toString());
        }

        @Nullable
        public static kotlin.reflect.jvm.internal.impl.types.u f(@NotNull x xVar) {
            if (xVar instanceof kotlin.reflect.jvm.internal.impl.types.u) {
                return (kotlin.reflect.jvm.internal.impl.types.u) xVar;
            }
            return null;
        }

        @Nullable
        public static x g(@NotNull rw1.d receiver) {
            kotlin.jvm.internal.i.f(receiver, "$receiver");
            if (receiver instanceof e0) {
                s1 s1VarI0 = ((e0) receiver).I0();
                if (s1VarI0 instanceof x) {
                    return (x) s1VarI0;
                }
                return null;
            }
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(receiver);
            sb.append(", ");
            throw new IllegalArgumentException(w0.a(kotlin.jvm.internal.l.a, receiver.getClass(), sb).toString());
        }

        @Nullable
        public static n0 h(@NotNull rw1.d receiver) {
            kotlin.jvm.internal.i.f(receiver, "$receiver");
            if (receiver instanceof e0) {
                s1 s1VarI0 = ((e0) receiver).I0();
                if (s1VarI0 instanceof n0) {
                    return (n0) s1VarI0;
                }
                return null;
            }
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(receiver);
            sb.append(", ");
            throw new IllegalArgumentException(w0.a(kotlin.jvm.internal.l.a, receiver.getClass(), sb).toString());
        }

        @NotNull
        public static k1 i(@NotNull rw1.d receiver) {
            kotlin.jvm.internal.i.f(receiver, "$receiver");
            if (receiver instanceof e0) {
                return sw1.c.a((e0) receiver);
            }
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(receiver);
            sb.append(", ");
            throw new IllegalArgumentException(w0.a(kotlin.jvm.internal.l.a, receiver.getClass(), sb).toString());
        }

        /* JADX WARN: Code duplicated, block: B:6:0x0022  */
        @Nullable
        public static n0 j(@NotNull rw1.e eVar, @NotNull CaptureStatus status) {
            ArrayList arrayList;
            CaptureStatus captureStatus;
            kotlin.jvm.internal.i.f(status, "status");
            if (!(eVar instanceof n0)) {
                StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                sb.append(eVar);
                sb.append(", ");
                throw new IllegalArgumentException(w0.a(kotlin.jvm.internal.l.a, eVar.getClass(), sb).toString());
            }
            n0 n0Var = (n0) eVar;
            v vVar = null;
            if (n0Var.D0().size() != n0Var.F0().getParameters().size()) {
                arrayList = null;
            } else {
                List<i1> listD0 = n0Var.D0();
                List<i1> list = listD0;
                if ((list instanceof Collection) && list.isEmpty()) {
                    arrayList = null;
                } else {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        if (((i1) it.next()).b() != Variance.INVARIANT) {
                            List<z0> parameters = n0Var.F0().getParameters();
                            kotlin.jvm.internal.i.e(parameters, "getParameters(...)");
                            ArrayList<Pair> arrayListO0 = y.o0(list, parameters);
                            arrayList = new ArrayList(kotlin.collections.s.m(arrayListO0));
                            for (Pair pair : arrayListO0) {
                                i1 i1VarA = (i1) pair.component1();
                                z0 z0Var = (z0) pair.component2();
                                if (i1VarA.b() == Variance.INVARIANT) {
                                    captureStatus = status;
                                } else {
                                    s1 s1VarI0 = (i1VarA.a() || i1VarA.b() != Variance.IN_VARIANCE) ? null : i1VarA.getType().I0();
                                    kotlin.jvm.internal.i.c(z0Var);
                                    captureStatus = status;
                                    i1VarA = sw1.c.a(new h(captureStatus, new k(i1VarA, vVar, z0Var, 6), s1VarI0, (c1) null, false, 56));
                                }
                                arrayList.add(i1VarA);
                                status = captureStatus;
                            }
                            TypeSubstitutor typeSubstitutorE = TypeSubstitutor.e(g1.b.a(n0Var.F0(), arrayList));
                            int size = listD0.size();
                            for (int i = 0; i < size; i++) {
                                i1 i1Var = listD0.get(i);
                                i1 i1Var2 = (i1) arrayList.get(i);
                                if (i1Var.b() != Variance.INVARIANT) {
                                    List<e0> upperBounds = n0Var.F0().getParameters().get(i).getUpperBounds();
                                    kotlin.jvm.internal.i.e(upperBounds, "getUpperBounds(...)");
                                    ArrayList arrayList2 = new ArrayList();
                                    Iterator<T> it2 = upperBounds.iterator();
                                    while (it2.hasNext()) {
                                        arrayList2.add(e.a.a.k(typeSubstitutorE.h((e0) it2.next(), Variance.INVARIANT).I0()));
                                    }
                                    if (!i1Var.a() && i1Var.b() == Variance.OUT_VARIANCE) {
                                        arrayList2.add(e.a.a.k(i1Var.getType().I0()));
                                    }
                                    e0 type = i1Var2.getType();
                                    kotlin.jvm.internal.i.d(type, "null cannot be cast to non-null type org.jetbrains.kotlin.types.checker.NewCapturedType");
                                    k kVar = ((h) type).c;
                                    kVar.getClass();
                                    kVar.b = new i(arrayList2, 0);
                                }
                            }
                        }
                    }
                    arrayList = null;
                }
            }
            if (arrayList != null) {
                return h0.c(n0Var.E0(), n0Var.F0(), arrayList, n0Var.G0(), null);
            }
            return null;
        }

        @NotNull
        public static CaptureStatus k(@NotNull rw1.a receiver) {
            kotlin.jvm.internal.i.f(receiver, "$receiver");
            if (receiver instanceof h) {
                return ((h) receiver).b;
            }
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(receiver);
            sb.append(", ");
            throw new IllegalArgumentException(w0.a(kotlin.jvm.internal.l.a, receiver.getClass(), sb).toString());
        }

        @NotNull
        public static s1 l(@NotNull b bVar, @NotNull rw1.f lowerBound, @NotNull rw1.f upperBound) {
            kotlin.jvm.internal.i.f(lowerBound, "lowerBound");
            kotlin.jvm.internal.i.f(upperBound, "upperBound");
            if (!(lowerBound instanceof n0)) {
                StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                sb.append(bVar);
                sb.append(", ");
                throw new IllegalArgumentException(w0.a(kotlin.jvm.internal.l.a, bVar.getClass(), sb).toString());
            }
            if (upperBound instanceof n0) {
                return h0.a((n0) lowerBound, (n0) upperBound);
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(bVar);
            sb2.append(", ");
            throw new IllegalArgumentException(w0.a(kotlin.jvm.internal.l.a, bVar.getClass(), sb2).toString());
        }

        @NotNull
        public static rw1.h m(@NotNull rw1.d receiver, int i) {
            kotlin.jvm.internal.i.f(receiver, "$receiver");
            if (receiver instanceof e0) {
                return ((e0) receiver).D0().get(i);
            }
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(receiver);
            sb.append(", ");
            throw new IllegalArgumentException(w0.a(kotlin.jvm.internal.l.a, receiver.getClass(), sb).toString());
        }

        @NotNull
        public static rw1.j n(@NotNull rw1.i receiver, int i) {
            kotlin.jvm.internal.i.f(receiver, "$receiver");
            if (receiver instanceof e1) {
                z0 z0Var = ((e1) receiver).getParameters().get(i);
                kotlin.jvm.internal.i.e(z0Var, "get(...)");
                return z0Var;
            }
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(receiver);
            sb.append(", ");
            throw new IllegalArgumentException(w0.a(kotlin.jvm.internal.l.a, receiver.getClass(), sb).toString());
        }

        @Nullable
        public static s1 o(@NotNull b bVar, @NotNull rw1.h receiver) {
            kotlin.jvm.internal.i.f(receiver, "$receiver");
            if (bVar.T(receiver)) {
                return null;
            }
            if (receiver instanceof i1) {
                return ((i1) receiver).getType().I0();
            }
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(receiver);
            sb.append(", ");
            throw new IllegalArgumentException(w0.a(kotlin.jvm.internal.l.a, receiver.getClass(), sb).toString());
        }

        @Nullable
        public static z0 p(@NotNull rw1.n nVar) {
            if (nVar instanceof n) {
                return ((n) nVar).a();
            }
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(nVar);
            sb.append(", ");
            throw new IllegalArgumentException(w0.a(kotlin.jvm.internal.l.a, nVar.getClass(), sb).toString());
        }

        @Nullable
        public static z0 q(@NotNull rw1.i receiver) {
            kotlin.jvm.internal.i.f(receiver, "$receiver");
            if (receiver instanceof e1) {
                kotlin.reflect.jvm.internal.impl.descriptors.f fVarB = ((e1) receiver).b();
                if (fVarB instanceof z0) {
                    return (z0) fVarB;
                }
                return null;
            }
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(receiver);
            sb.append(", ");
            throw new IllegalArgumentException(w0.a(kotlin.jvm.internal.l.a, receiver.getClass(), sb).toString());
        }

        @NotNull
        public static TypeVariance r(@NotNull rw1.h receiver) {
            kotlin.jvm.internal.i.f(receiver, "$receiver");
            if (receiver instanceof i1) {
                Variance varianceB = ((i1) receiver).b();
                kotlin.jvm.internal.i.e(varianceB, "getProjectionKind(...)");
                return rw1.l.a(varianceB);
            }
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(receiver);
            sb.append(", ");
            throw new IllegalArgumentException(w0.a(kotlin.jvm.internal.l.a, receiver.getClass(), sb).toString());
        }

        @NotNull
        public static TypeVariance s(@NotNull rw1.j receiver) {
            kotlin.jvm.internal.i.f(receiver, "$receiver");
            if (receiver instanceof z0) {
                Variance varianceI = ((z0) receiver).i();
                kotlin.jvm.internal.i.e(varianceI, "getVariance(...)");
                return rw1.l.a(varianceI);
            }
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(receiver);
            sb.append(", ");
            throw new IllegalArgumentException(w0.a(kotlin.jvm.internal.l.a, receiver.getClass(), sb).toString());
        }

        public static boolean t(@NotNull e0 receiver, @NotNull kotlin.reflect.jvm.internal.impl.name.c fqName) {
            kotlin.jvm.internal.i.f(receiver, "$receiver");
            kotlin.jvm.internal.i.f(fqName, "fqName");
            return receiver.getAnnotations().S(fqName);
        }

        public static boolean u(@NotNull rw1.j jVar, @Nullable rw1.i iVar) {
            if (!(jVar instanceof z0)) {
                StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                sb.append(jVar);
                sb.append(", ");
                throw new IllegalArgumentException(w0.a(kotlin.jvm.internal.l.a, jVar.getClass(), sb).toString());
            }
            z0 z0Var = (z0) jVar;
            if (iVar == null ? true : iVar instanceof e1) {
                return sw1.c.h(z0Var, (e1) iVar, 4);
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(z0Var);
            sb2.append(", ");
            throw new IllegalArgumentException(w0.a(kotlin.jvm.internal.l.a, z0Var.getClass(), sb2).toString());
        }

        public static boolean v(@NotNull rw1.e a, @NotNull rw1.e b) {
            kotlin.jvm.internal.i.f(a, "a");
            kotlin.jvm.internal.i.f(b, "b");
            if (!(a instanceof n0)) {
                StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                sb.append(a);
                sb.append(", ");
                throw new IllegalArgumentException(w0.a(kotlin.jvm.internal.l.a, a.getClass(), sb).toString());
            }
            if (b instanceof n0) {
                return ((n0) a).D0() == ((n0) b).D0();
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(b);
            sb2.append(", ");
            throw new IllegalArgumentException(w0.a(kotlin.jvm.internal.l.a, b.getClass(), sb2).toString());
        }

        public static boolean w(@NotNull rw1.i receiver) {
            kotlin.jvm.internal.i.f(receiver, "$receiver");
            if (receiver instanceof e1) {
                return qv1.l.I((e1) receiver, qv1.n.a.a);
            }
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(receiver);
            sb.append(", ");
            throw new IllegalArgumentException(w0.a(kotlin.jvm.internal.l.a, receiver.getClass(), sb).toString());
        }

        public static boolean x(@NotNull rw1.i receiver) {
            kotlin.jvm.internal.i.f(receiver, "$receiver");
            if (receiver instanceof e1) {
                return ((e1) receiver).b() instanceof kotlin.reflect.jvm.internal.impl.descriptors.d;
            }
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(receiver);
            sb.append(", ");
            throw new IllegalArgumentException(w0.a(kotlin.jvm.internal.l.a, receiver.getClass(), sb).toString());
        }

        public static boolean y(@NotNull rw1.i iVar) {
            if (iVar instanceof e1) {
                kotlin.reflect.jvm.internal.impl.descriptors.f fVarB = ((e1) iVar).b();
                kotlin.reflect.jvm.internal.impl.descriptors.d dVar = fVarB instanceof kotlin.reflect.jvm.internal.impl.descriptors.d ? (kotlin.reflect.jvm.internal.impl.descriptors.d) fVarB : null;
                return (dVar == null || dVar.p() != Modality.FINAL || dVar.getKind() == ClassKind.ENUM_CLASS || dVar.getKind() == ClassKind.ENUM_ENTRY || dVar.getKind() == ClassKind.ANNOTATION_CLASS) ? false : true;
            }
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(iVar);
            sb.append(", ");
            throw new IllegalArgumentException(w0.a(kotlin.jvm.internal.l.a, iVar.getClass(), sb).toString());
        }

        public static boolean z(@NotNull rw1.i receiver) {
            kotlin.jvm.internal.i.f(receiver, "$receiver");
            if (receiver instanceof e1) {
                return ((e1) receiver).c();
            }
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(receiver);
            sb.append(", ");
            throw new IllegalArgumentException(w0.a(kotlin.jvm.internal.l.a, receiver.getClass(), sb).toString());
        }
    }

    @NotNull
    s1 O(@NotNull rw1.f fVar, @NotNull rw1.f fVar2);

    @NotNull
    n0 S(@NotNull rw1.b bVar);

    @NotNull
    n0 W(@NotNull rw1.e eVar);

    @Nullable
    n0 s(@NotNull e0 e0Var);

    @NotNull
    n0 t(@NotNull rw1.b bVar);
}
