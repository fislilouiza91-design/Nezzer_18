package kotlin.collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.SinceKotlin;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\n_Arrays.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,25321:1\n12687#1,2:25322\n12697#1,2:25324\n1310#1,2:25326\n1318#1,2:25328\n1326#1,2:25330\n1334#1,2:25332\n1342#1,2:25334\n1350#1,2:25336\n1358#1,2:25338\n1366#1,2:25340\n1374#1,2:25342\n2353#1,5:25344\n2366#1,5:25349\n2379#1,5:25354\n2392#1,5:25359\n2405#1,5:25364\n2418#1,5:25369\n2431#1,5:25374\n2444#1,5:25379\n2457#1,5:25384\n4344#1,2:25390\n4354#1,2:25392\n4364#1,2:25394\n4374#1,2:25396\n4384#1,2:25398\n4394#1,2:25400\n4404#1,2:25402\n4414#1,2:25404\n4424#1,2:25406\n4011#1:25408\n13537#1,2:25409\n4012#1,2:25411\n13539#1:25413\n4014#1:25414\n4025#1:25415\n13547#1,2:25416\n4026#1,2:25418\n13549#1:25420\n4028#1:25421\n4039#1:25422\n13557#1,2:25423\n4040#1,2:25425\n13559#1:25427\n4042#1:25428\n4053#1:25429\n13567#1,2:25430\n4054#1,2:25432\n13569#1:25434\n4056#1:25435\n4067#1:25436\n13577#1,2:25437\n4068#1,2:25439\n13579#1:25441\n4070#1:25442\n4081#1:25443\n13587#1,2:25444\n4082#1,2:25446\n13589#1:25448\n4084#1:25449\n4095#1:25450\n13597#1,2:25451\n4096#1,2:25453\n13599#1:25455\n4098#1:25456\n4109#1:25457\n13607#1,2:25458\n4110#1,2:25460\n13609#1:25462\n4112#1:25463\n4123#1:25464\n13617#1,2:25465\n4124#1,2:25467\n13619#1:25469\n4126#1:25470\n13537#1,3:25471\n13547#1,3:25474\n13557#1,3:25477\n13567#1,3:25480\n13577#1,3:25483\n13587#1,3:25486\n13597#1,3:25489\n13607#1,3:25492\n13617#1,3:25495\n4144#1,2:25498\n4254#1,2:25500\n4264#1,2:25502\n4274#1,2:25504\n4284#1,2:25506\n4294#1,2:25508\n4304#1,2:25510\n4314#1,2:25512\n4324#1,2:25514\n4334#1,2:25516\n9251#1,4:25518\n9266#1,4:25522\n9281#1,4:25526\n9296#1,4:25530\n9311#1,4:25534\n9326#1,4:25538\n9341#1,4:25542\n9356#1,4:25546\n9371#1,4:25550\n8964#1,4:25554\n8980#1,4:25558\n8996#1,4:25562\n9012#1,4:25566\n9028#1,4:25570\n9044#1,4:25574\n9060#1,4:25578\n9076#1,4:25582\n9092#1,4:25586\n9108#1,4:25590\n9124#1,4:25594\n9140#1,4:25598\n9156#1,4:25602\n9172#1,4:25606\n9188#1,4:25610\n9204#1,4:25614\n9220#1,4:25618\n9236#1,4:25622\n9539#1,4:25626\n10557#1,5:25630\n10568#1,5:25635\n10579#1,5:25640\n10590#1,5:25645\n10601#1,5:25650\n10612#1,5:25655\n10623#1,5:25660\n10634#1,5:25665\n10645#1,5:25670\n10660#1,5:25675\n10901#1,3:25680\n10904#1,3:25690\n10918#1,3:25693\n10921#1,3:25703\n10935#1,3:25706\n10938#1,3:25716\n10952#1,3:25719\n10955#1,3:25729\n10969#1,3:25732\n10972#1,3:25742\n10986#1,3:25745\n10989#1,3:25755\n11003#1,3:25758\n11006#1,3:25768\n11020#1,3:25771\n11023#1,3:25781\n11037#1,3:25784\n11040#1,3:25794\n11055#1,3:25797\n11058#1,3:25807\n11073#1,3:25810\n11076#1,3:25820\n11091#1,3:25823\n11094#1,3:25833\n11109#1,3:25836\n11112#1,3:25846\n11127#1,3:25849\n11130#1,3:25859\n11145#1,3:25862\n11148#1,3:25872\n11163#1,3:25875\n11166#1,3:25885\n11181#1,3:25888\n11184#1,3:25898\n11199#1,3:25901\n11202#1,3:25911\n11563#1,3:26040\n11573#1,3:26043\n11583#1,3:26046\n11593#1,3:26049\n11603#1,3:26052\n11613#1,3:26055\n11623#1,3:26058\n11633#1,3:26061\n11643#1,3:26064\n11429#1,4:26067\n11442#1,4:26071\n11455#1,4:26075\n11468#1,4:26079\n11481#1,4:26083\n11494#1,4:26087\n11507#1,4:26091\n11520#1,4:26095\n11533#1,4:26099\n11418#1:26103\n13537#1,2:26104\n13539#1:26107\n11419#1:26108\n13537#1,3:26109\n11554#1:26112\n13472#1:26113\n13473#1:26115\n11555#1:26116\n13472#1,2:26117\n13537#1,3:26119\n13547#1,3:26122\n13557#1,3:26125\n13567#1,3:26128\n13577#1,3:26131\n13587#1,3:26134\n13597#1,3:26137\n13607#1,3:26140\n13617#1,3:26143\n21540#1,2:26146\n21542#1,6:26149\n21756#1,2:26155\n21758#1,6:26158\n23933#1,6:26164\n23949#1,6:26170\n23965#1,6:26176\n23981#1,6:26182\n23997#1,6:26188\n24013#1,6:26194\n24029#1,6:26200\n24045#1,6:26206\n24061#1,6:26212\n24167#1,8:26218\n24185#1,8:26226\n24203#1,8:26234\n24221#1,8:26242\n24239#1,8:26250\n24257#1,8:26258\n24275#1,8:26266\n24293#1,8:26274\n24311#1,8:26282\n24409#1,6:26290\n24425#1,6:26296\n24441#1,6:26302\n24457#1,6:26308\n24473#1,6:26314\n24489#1,6:26320\n24505#1,6:26326\n24521#1,6:26332\n1#2:25389\n1#2:26106\n1#2:26114\n1#2:26148\n1#2:26157\n384#3,7:25683\n384#3,7:25696\n384#3,7:25709\n384#3,7:25722\n384#3,7:25735\n384#3,7:25748\n384#3,7:25761\n384#3,7:25774\n384#3,7:25787\n384#3,7:25800\n384#3,7:25813\n384#3,7:25826\n384#3,7:25839\n384#3,7:25852\n384#3,7:25865\n384#3,7:25878\n384#3,7:25891\n384#3,7:25904\n384#3,7:25914\n384#3,7:25921\n384#3,7:25928\n384#3,7:25935\n384#3,7:25942\n384#3,7:25949\n384#3,7:25956\n384#3,7:25963\n384#3,7:25970\n384#3,7:25977\n384#3,7:25984\n384#3,7:25991\n384#3,7:25998\n384#3,7:26005\n384#3,7:26012\n384#3,7:26019\n384#3,7:26026\n384#3,7:26033\n*S KotlinDebug\n*F\n+ 1 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n557#1:25322,2\n566#1:25324,2\n860#1:25326,2\n870#1:25328,2\n880#1:25330,2\n890#1:25332,2\n900#1:25334,2\n910#1:25336,2\n920#1:25338,2\n930#1:25340,2\n940#1:25342,2\n950#1:25344,5\n960#1:25349,5\n970#1:25354,5\n980#1:25359,5\n990#1:25364,5\n1000#1:25369,5\n1010#1:25374,5\n1020#1:25379,5\n1030#1:25384,5\n3829#1:25390,2\n3838#1:25392,2\n3847#1:25394,2\n3856#1:25396,2\n3865#1:25398,2\n3874#1:25400,2\n3883#1:25402,2\n3892#1:25404,2\n3901#1:25406,2\n3912#1:25408\n3912#1:25409,2\n3912#1:25411,2\n3912#1:25413\n3912#1:25414\n3923#1:25415\n3923#1:25416,2\n3923#1:25418,2\n3923#1:25420\n3923#1:25421\n3934#1:25422\n3934#1:25423,2\n3934#1:25425,2\n3934#1:25427\n3934#1:25428\n3945#1:25429\n3945#1:25430,2\n3945#1:25432,2\n3945#1:25434\n3945#1:25435\n3956#1:25436\n3956#1:25437,2\n3956#1:25439,2\n3956#1:25441\n3956#1:25442\n3967#1:25443\n3967#1:25444,2\n3967#1:25446,2\n3967#1:25448\n3967#1:25449\n3978#1:25450\n3978#1:25451,2\n3978#1:25453,2\n3978#1:25455\n3978#1:25456\n3989#1:25457\n3989#1:25458,2\n3989#1:25460,2\n3989#1:25462\n3989#1:25463\n4000#1:25464\n4000#1:25465,2\n4000#1:25467,2\n4000#1:25469\n4000#1:25470\n4011#1:25471,3\n4025#1:25474,3\n4039#1:25477,3\n4053#1:25480,3\n4067#1:25483,3\n4081#1:25486,3\n4095#1:25489,3\n4109#1:25492,3\n4123#1:25495,3\n4135#1:25498,2\n4154#1:25500,2\n4163#1:25502,2\n4172#1:25504,2\n4181#1:25506,2\n4190#1:25508,2\n4199#1:25510,2\n4208#1:25512,2\n4217#1:25514,2\n4226#1:25516,2\n8570#1:25518,4\n8585#1:25522,4\n8600#1:25526,4\n8615#1:25530,4\n8630#1:25534,4\n8645#1:25538,4\n8660#1:25542,4\n8675#1:25546,4\n8690#1:25550,4\n8705#1:25554,4\n8720#1:25558,4\n8735#1:25562,4\n8750#1:25566,4\n8765#1:25570,4\n8780#1:25574,4\n8795#1:25578,4\n8810#1:25582,4\n8825#1:25586,4\n8839#1:25590,4\n8853#1:25594,4\n8867#1:25598,4\n8881#1:25602,4\n8895#1:25606,4\n8909#1:25610,4\n8923#1:25614,4\n8937#1:25618,4\n8951#1:25622,4\n9390#1:25626,4\n10135#1:25630,5\n10144#1:25635,5\n10153#1:25640,5\n10162#1:25645,5\n10171#1:25650,5\n10180#1:25655,5\n10189#1:25660,5\n10198#1:25665,5\n10207#1:25670,5\n10220#1:25675,5\n10676#1:25680,3\n10676#1:25690,3\n10688#1:25693,3\n10688#1:25703,3\n10700#1:25706,3\n10700#1:25716,3\n10712#1:25719,3\n10712#1:25729,3\n10724#1:25732,3\n10724#1:25742,3\n10736#1:25745,3\n10736#1:25755,3\n10748#1:25758,3\n10748#1:25768,3\n10760#1:25771,3\n10760#1:25781,3\n10772#1:25784,3\n10772#1:25794,3\n10785#1:25797,3\n10785#1:25807,3\n10798#1:25810,3\n10798#1:25820,3\n10811#1:25823,3\n10811#1:25833,3\n10824#1:25836,3\n10824#1:25846,3\n10837#1:25849,3\n10837#1:25859,3\n10850#1:25862,3\n10850#1:25872,3\n10863#1:25875,3\n10863#1:25885,3\n10876#1:25888,3\n10876#1:25898,3\n10889#1:25901,3\n10889#1:25911,3\n11228#1:26040,3\n11238#1:26043,3\n11248#1:26046,3\n11258#1:26049,3\n11268#1:26052,3\n11278#1:26055,3\n11288#1:26058,3\n11298#1:26061,3\n11308#1:26064,3\n11318#1:26067,4\n11328#1:26071,4\n11338#1:26075,4\n11348#1:26079,4\n11358#1:26083,4\n11368#1:26087,4\n11378#1:26091,4\n11388#1:26095,4\n11398#1:26099,4\n11408#1:26103\n11408#1:26104,2\n11408#1:26107\n11408#1:26108\n11418#1:26109,3\n11546#1:26112\n11546#1:26113\n11546#1:26115\n11546#1:26116\n11554#1:26117,2\n19826#1:26119,3\n19838#1:26122,3\n19850#1:26125,3\n19862#1:26128,3\n19874#1:26131,3\n19886#1:26134,3\n19898#1:26137,3\n19910#1:26140,3\n19922#1:26143,3\n22370#1:26146,2\n22370#1:26149,6\n22523#1:26155,2\n22523#1:26158,6\n23842#1:26164,6\n23852#1:26170,6\n23862#1:26176,6\n23872#1:26182,6\n23882#1:26188,6\n23892#1:26194,6\n23902#1:26200,6\n23912#1:26206,6\n23922#1:26212,6\n24076#1:26218,8\n24086#1:26226,8\n24096#1:26234,8\n24106#1:26242,8\n24116#1:26250,8\n24126#1:26258,8\n24136#1:26266,8\n24146#1:26274,8\n24156#1:26282,8\n24328#1:26290,6\n24338#1:26296,6\n24348#1:26302,6\n24358#1:26308,6\n24368#1:26314,6\n24378#1:26320,6\n24388#1:26326,6\n24398#1:26332,6\n11408#1:26106\n11546#1:26114\n22370#1:26148\n22523#1:26157\n10676#1:25683,7\n10688#1:25696,7\n10700#1:25709,7\n10712#1:25722,7\n10724#1:25735,7\n10736#1:25748,7\n10748#1:25761,7\n10760#1:25774,7\n10772#1:25787,7\n10785#1:25800,7\n10798#1:25813,7\n10811#1:25826,7\n10824#1:25839,7\n10837#1:25852,7\n10850#1:25865,7\n10863#1:25878,7\n10876#1:25891,7\n10889#1:25904,7\n10903#1:25914,7\n10920#1:25921,7\n10937#1:25928,7\n10954#1:25935,7\n10971#1:25942,7\n10988#1:25949,7\n11005#1:25956,7\n11022#1:25963,7\n11039#1:25970,7\n11057#1:25977,7\n11075#1:25984,7\n11093#1:25991,7\n11111#1:25998,7\n11129#1:26005,7\n11147#1:26012,7\n11165#1:26019,7\n11183#1:26026,7\n11201#1:26033,7\n*E\n"})
public class o extends l {

    /* JADX INFO: Add missing generic type declarations: [T] */
    @SourceDebugExtension({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,22:1\n24938#2:23\n*E\n"})
    public static final class a<T> implements kotlin.sequences.i<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object[] f57949a;

        public a(Object[] objArr) {
            this.f57949a = objArr;
        }

        @Override // kotlin.sequences.i
        public final Iterator<T> iterator() {
            return kotlin.jvm.internal.b.a(this.f57949a);
        }
    }

    @NotNull
    public static <T> Set<T> A(@NotNull T[] tArr) {
        kotlin.jvm.internal.i.f(tArr, "<this>");
        int length = tArr.length;
        if (length == 0) {
            return EmptySet.INSTANCE;
        }
        if (length == 1) {
            return o0.e(tArr[0]);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(h0.a(tArr.length));
        y(tArr, linkedHashSet);
        return linkedHashSet;
    }

    @NotNull
    public static <T> kotlin.sequences.i<T> i(@NotNull T[] tArr) {
        return tArr.length == 0 ? kotlin.sequences.d.f59719a : new a(tArr);
    }

    public static double j(@NotNull float[] fArr) {
        double d12 = 0.0d;
        int i12 = 0;
        for (float f12 : fArr) {
            d12 += (double) f12;
            i12++;
        }
        if (i12 == 0) {
            return Double.NaN;
        }
        return d12 / ((double) i12);
    }

    public static boolean k(Object obj, @NotNull Object[] objArr) {
        kotlin.jvm.internal.i.f(objArr, "<this>");
        return q(objArr, obj) >= 0;
    }

    @NotNull
    public static ArrayList l(@NotNull Object[] objArr) {
        kotlin.jvm.internal.i.f(objArr, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static <T> T m(@NotNull T[] tArr) {
        kotlin.jvm.internal.i.f(tArr, "<this>");
        if (tArr.length != 0) {
            return tArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @Nullable
    public static <T> T n(@NotNull T[] tArr) {
        kotlin.jvm.internal.i.f(tArr, "<this>");
        if (tArr.length == 0) {
            return null;
        }
        return tArr[0];
    }

    @Nullable
    public static Integer o(@NotNull int[] iArr, int i12) {
        kotlin.jvm.internal.i.f(iArr, "<this>");
        if (i12 < 0 || i12 >= iArr.length) {
            return null;
        }
        return Integer.valueOf(iArr[i12]);
    }

    @Nullable
    public static Object p(int i12, @NotNull Object[] objArr) {
        kotlin.jvm.internal.i.f(objArr, "<this>");
        if (i12 < 0 || i12 >= objArr.length) {
            return null;
        }
        return objArr[i12];
    }

    public static <T> int q(@NotNull T[] tArr, T t7) {
        kotlin.jvm.internal.i.f(tArr, "<this>");
        int i12 = 0;
        if (t7 == null) {
            int length = tArr.length;
            while (i12 < length) {
                if (tArr[i12] == null) {
                    return i12;
                }
                i12++;
            }
            return -1;
        }
        int length2 = tArr.length;
        while (i12 < length2) {
            if (t7.equals(tArr[i12])) {
                return i12;
            }
            i12++;
        }
        return -1;
    }

    @NotNull
    public static final void r(@NotNull Object[] objArr, @NotNull StringBuilder sb2, @NotNull CharSequence charSequence, @NotNull CharSequence charSequence2, @NotNull CharSequence charSequence3, @NotNull CharSequence charSequence4, @Nullable kv1.l lVar) {
        kotlin.jvm.internal.i.f(objArr, "<this>");
        sb2.append(charSequence2);
        int i12 = 0;
        for (Object obj : objArr) {
            i12++;
            if (i12 > 1) {
                sb2.append(charSequence);
            }
            kotlin.text.o.a(sb2, obj, lVar);
        }
        sb2.append(charSequence3);
    }

    public static String s(byte[] bArr, kv1.l lVar) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) "");
        int i12 = 0;
        for (byte b12 : bArr) {
            i12++;
            if (i12 > 1) {
                sb2.append((CharSequence) "");
            }
            if (lVar != null) {
                sb2.append((CharSequence) lVar.invoke(Byte.valueOf(b12)));
            } else {
                sb2.append((CharSequence) String.valueOf((int) b12));
            }
        }
        sb2.append((CharSequence) "");
        return sb2.toString();
    }

    public static String t(Object[] objArr, String str, String str2, String str3, kv1.l lVar, int i12) {
        String str4 = (i12 & 2) != 0 ? "" : str2;
        String str5 = (i12 & 4) != 0 ? "" : str3;
        if ((i12 & 32) != 0) {
            lVar = null;
        }
        kotlin.jvm.internal.i.f(objArr, "<this>");
        StringBuilder sb2 = new StringBuilder();
        r(objArr, sb2, str, str4, str5, "...", lVar);
        return sb2.toString();
    }

    public static <T> T u(@NotNull T[] tArr) {
        kotlin.jvm.internal.i.f(tArr, "<this>");
        if (tArr.length != 0) {
            return tArr[tArr.length - 1];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @SinceKotlin(version = "1.4")
    @Nullable
    public static Integer v(@NotNull int[] iArr) {
        kotlin.jvm.internal.i.f(iArr, "<this>");
        if (iArr.length == 0) {
            return null;
        }
        int i12 = iArr[0];
        int i13 = 1;
        int length = iArr.length - 1;
        if (1 <= length) {
            while (true) {
                int i14 = iArr[i13];
                if (i12 < i14) {
                    i12 = i14;
                }
                if (i13 == length) {
                    break;
                }
                i13++;
            }
        }
        return Integer.valueOf(i12);
    }

    public static <T> T w(@NotNull T[] tArr) {
        kotlin.jvm.internal.i.f(tArr, "<this>");
        int length = tArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return tArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    @NotNull
    public static <T> List<T> x(@NotNull T[] tArr, @NotNull Comparator<? super T> comparator) {
        if (tArr.length != 0) {
            tArr = (T[]) Arrays.copyOf(tArr, tArr.length);
            kotlin.jvm.internal.i.e(tArr, "copyOf(...)");
            if (tArr.length > 1) {
                Arrays.sort(tArr, comparator);
            }
        }
        return l.a(tArr);
    }

    @NotNull
    public static final void y(@NotNull Object[] objArr, @NotNull HashSet hashSet) {
        kotlin.jvm.internal.i.f(objArr, "<this>");
        for (Object obj : objArr) {
            hashSet.add(obj);
        }
    }

    @NotNull
    public static <T> List<T> z(@NotNull T[] tArr) {
        kotlin.jvm.internal.i.f(tArr, "<this>");
        int length = tArr.length;
        if (length != 0) {
            return length != 1 ? new ArrayList(new i(tArr, false)) : q.b(tArr[0]);
        }
        return EmptyList.INSTANCE;
    }
}
