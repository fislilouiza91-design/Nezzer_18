package pb;

import android.os.Bundle;
import android.text.TextUtils;
import com.alibaba.aliexpress.android.search.core.net.datasource.constant.SearchPageParams;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import java.util.ListIterator;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.y;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.Regex;
import kotlin.text.t;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final C0177a f15295a = new C0177a();

    /* JADX INFO: renamed from: pb.a$a, reason: collision with other inner class name */
    @SourceDebugExtension({"SMAP\nSearchSrpUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchSrpUtil.kt\ncom/alibaba/aliexpress/android/search/util/SearchSrpUtil$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,502:1\n731#2,9:503\n731#2,9:514\n1855#2,2:525\n37#3,2:512\n37#3,2:523\n215#4,2:527\n*S KotlinDebug\n*F\n+ 1 SearchSrpUtil.kt\ncom/alibaba/aliexpress/android/search/util/SearchSrpUtil$Companion\n*L\n306#1:503,9\n311#1:514,9\n470#1:525,2\n307#1:512,2\n312#1:523,2\n490#1:527,2\n*E\n"})
    public static final class C0177a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void a(@Nullable Bundle bundle, @Nullable String str) {
            List listF0;
            List listF1;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1956657782")) {
                iSurgeon.surgeon$dispatch("1956657782", new Object[]{this, null, bundle, str});
                return;
            }
            if (str != null) {
                try {
                    if (str.length() != 0 && w.u(str, "/wholesale", false)) {
                        if (w.u(str, "w/wholesale-", false)) {
                            b(bundle, str);
                            return;
                        }
                        int iC = w.C(str, "/wholesale", 0, false, 6);
                        if (iC <= 0) {
                            return;
                        }
                        String strSubstring = str.substring(iC);
                        i.e(strSubstring, "this as java.lang.String).substring(startIndex)");
                        List listSplit = new Regex("/").split(strSubstring, 0);
                        if (!listSplit.isEmpty()) {
                            ListIterator listIterator = listSplit.listIterator(listSplit.size());
                            while (true) {
                                if (!listIterator.hasPrevious()) {
                                    listF0 = EmptyList.INSTANCE;
                                    break;
                                } else if (((String) listIterator.previous()).length() != 0) {
                                    listF0 = y.f0(listSplit, listIterator.nextIndex() + 1);
                                    break;
                                }
                            }
                        } else {
                            listF0 = EmptyList.INSTANCE;
                            break;
                        }
                        String[] strArr = (String[]) listF0.toArray(new String[0]);
                        if (strArr.length < 3) {
                            return;
                        }
                        List listSplit2 = new Regex("\\.").split(strArr[2], 0);
                        if (!listSplit2.isEmpty()) {
                            ListIterator listIterator2 = listSplit2.listIterator(listSplit2.size());
                            while (true) {
                                if (!listIterator2.hasPrevious()) {
                                    listF1 = EmptyList.INSTANCE;
                                    break;
                                } else if (((String) listIterator2.previous()).length() != 0) {
                                    listF1 = y.f0(listSplit2, listIterator2.nextIndex() + 1);
                                    break;
                                }
                            }
                        } else {
                            listF1 = EmptyList.INSTANCE;
                            break;
                        }
                        String[] strArr2 = (String[]) listF1.toArray(new String[0]);
                        if (strArr2.length == 0) {
                            return;
                        }
                        String strP = strArr2[0];
                        if (TextUtils.isEmpty(strP)) {
                            return;
                        }
                        if (w.u(strP, "+", false)) {
                            strP = t.p(strP, "+", " ");
                        } else if (w.u(strP, "-", false)) {
                            strP = t.p(strP, "-", " ");
                        }
                        if (TextUtils.isEmpty(strP)) {
                            return;
                        }
                        bundle.putString(SearchPageParams.KEY_QUERY, strP);
                    }
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
        }

        public final void b(Bundle bundle, String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1155302667")) {
                iSurgeon.surgeon$dispatch("1155302667", new Object[]{this, null, bundle, str});
                return;
            }
            try {
                int iC = w.C(str, "-", 0, false, 6) + 1;
                int iC2 = w.C(str, ".html", 0, false, 6);
                if (iC < iC2 && iC2 < str.length()) {
                    String strSubstring = str.substring(iC, iC2);
                    i.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    if (w.v(strSubstring, '/')) {
                        List listN = w.N(strSubstring, new char[]{'/'});
                        if (listN.size() == 2) {
                            strSubstring = (String) listN.get(0);
                        }
                    }
                    if (!TextUtils.isEmpty(strSubstring)) {
                        if (w.u(strSubstring, "+", false)) {
                            strSubstring = t.p(strSubstring, "+", " ");
                        } else if (w.u(strSubstring, "-", false)) {
                            strSubstring = t.p(strSubstring, "-", " ");
                        }
                        bundle.putString(SearchPageParams.KEY_QUERY, strSubstring);
                    }
                }
                Result.constructor-impl(l.a);
            } catch (Throwable th2) {
                Result.constructor-impl(g.a(th2));
            }
        }
    }
}
