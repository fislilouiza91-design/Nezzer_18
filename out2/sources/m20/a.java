package m20;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.downgrade.rule.BusinessRule;
import com.aliexpress.android.downgrade.util.AppStatesUtils;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final a a = new a();

    public final int a(String str, String str2) {
        String[] strArr;
        String[] strArr2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1382323624")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1382323624", new Object[]{this, str, str2})).intValue();
        }
        if (w.u(str, ".", false)) {
            Object[] array = w.M(str, new String[]{"."}, 0, 6).toArray(new String[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            strArr = (String[]) array;
        } else {
            strArr = new String[]{str};
        }
        if (w.u(str2, ".", false)) {
            Object[] array2 = w.M(str2, new String[]{"."}, 0, 6).toArray(new String[0]);
            if (array2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            strArr2 = (String[]) array2;
        } else {
            strArr2 = new String[]{str2};
        }
        int length = strArr.length;
        int length2 = strArr2.length;
        if (length > length2) {
            length = length2;
        }
        int i = 0;
        while (true) {
            d dVar = d.b;
            if (i >= length) {
                if (strArr.length > strArr2.length) {
                    dVar.a("CompareUtils", "1 compare: " + strArr + ", " + strArr2);
                    return 1;
                }
                if (strArr.length == strArr2.length) {
                    dVar.a("CompareUtils", "0 compare: " + strArr + ", " + strArr2);
                    return 0;
                }
                dVar.a("CompareUtils", "-1 compare: " + strArr + ", " + strArr2);
                return -1;
            }
            if (!i.a(strArr[i], strArr2[i])) {
                String str3 = strArr[i];
                e eVar = e.a;
                if (eVar.c(-1, str3) > eVar.c(-1, strArr2[i])) {
                    dVar.a("CompareUtils", "1 compare: " + strArr[i] + ", " + strArr2[i]);
                    return 1;
                }
                if (eVar.c(-1, strArr[i]) == eVar.c(-1, strArr2[i])) {
                    dVar.a("CompareUtils", "0 compare: " + strArr[i] + ", " + strArr2[i]);
                    return 0;
                }
                dVar.a("CompareUtils", "-1 compare: " + strArr[i] + ", " + strArr2[i]);
                return -1;
            }
            i++;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:35:0x008e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0090  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final boolean b(@Nullable String str, @Nullable List list) {
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "665915152")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("665915152", new Object[]{this, list, str})).booleanValue();
        }
        if (list == null || list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            BusinessRule.Filter filter = (BusinessRule.Filter) it.next();
            if (filter != null) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (!InstrumentAPI.support(iSurgeon2, "1585885363")) {
                    if (filter.getCompare() != null && filter.getValue() != null && str != null) {
                        String compare = filter.getCompare();
                        if (compare == null) {
                            i.m();
                            throw null;
                        }
                        String value = filter.getValue();
                        if (value == null) {
                            i.m();
                            throw null;
                        }
                        switch (compare.hashCode()) {
                            case -415169006:
                                if (compare.equals("moreAndEqual") && a(str, value) >= 0) {
                                    zBooleanValue = true;
                                } else {
                                    zBooleanValue = false;
                                }
                                break;
                            case 3318169:
                                if (compare.equals("less") && a(str, value) < 0) {
                                    zBooleanValue = true;
                                } else {
                                    zBooleanValue = false;
                                }
                                break;
                            case 3357525:
                                if (compare.equals("more") && a(str, value) > 0) {
                                    zBooleanValue = true;
                                } else {
                                    zBooleanValue = false;
                                }
                                break;
                            case 96757556:
                                if (compare.equals("equal") && str.compareTo(value) == 0) {
                                    zBooleanValue = true;
                                } else {
                                    zBooleanValue = false;
                                }
                                break;
                            case 514320470:
                                if (compare.equals("lessAndEqual") && a(str, value) <= 0) {
                                    zBooleanValue = true;
                                } else {
                                    zBooleanValue = false;
                                }
                                break;
                            case 1552455713:
                                if (compare.equals("notEqual") && str.compareTo(value) != 0) {
                                    zBooleanValue = true;
                                } else {
                                    zBooleanValue = false;
                                }
                                break;
                            default:
                                zBooleanValue = false;
                                break;
                        }
                    } else {
                        zBooleanValue = true;
                    }
                } else {
                    zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("1585885363", new Object[]{this, filter, str})).booleanValue();
                }
                if (zBooleanValue) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:35:0x009d  */
    /* JADX WARN: Code duplicated, block: B:36:0x009f  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final boolean c(@NotNull String str, @Nullable List list) {
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1241371257")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1241371257", new Object[]{this, list, str})).booleanValue();
        }
        i.g(str, "mobileValue");
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                BusinessRule.Filter filter = (BusinessRule.Filter) it.next();
                if (filter != null) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "514094470")) {
                        zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("514094470", new Object[]{this, filter, str})).booleanValue();
                    } else if (filter.getCompare() == null || filter.getValue() == null) {
                        zBooleanValue = false;
                    } else {
                        String compare = filter.getCompare();
                        String value = filter.getValue();
                        e eVar = e.a;
                        float fB = eVar.b(str, -1.0f);
                        if (value == null) {
                            i.m();
                            throw null;
                        }
                        float fB2 = eVar.b(value, -1.0f);
                        if (compare != null) {
                            switch (compare.hashCode()) {
                                case -415169006:
                                    if (compare.equals("moreAndEqual") && Float.compare(fB, fB2) >= 0) {
                                        zBooleanValue = true;
                                    } else {
                                        zBooleanValue = false;
                                    }
                                    break;
                                case 3318169:
                                    if (compare.equals("less") && Float.compare(fB, fB2) < 0) {
                                        zBooleanValue = true;
                                    } else {
                                        zBooleanValue = false;
                                    }
                                    break;
                                case 3357525:
                                    if (compare.equals("more") && Float.compare(fB, fB2) > 0) {
                                        zBooleanValue = true;
                                    } else {
                                        zBooleanValue = false;
                                    }
                                    break;
                                case 96757556:
                                    if (compare.equals("equal") && Float.compare(fB, fB2) == 0) {
                                        zBooleanValue = true;
                                    } else {
                                        zBooleanValue = false;
                                    }
                                    break;
                                case 514320470:
                                    if (compare.equals("lessAndEqual") && Float.compare(fB, fB2) <= 0) {
                                        zBooleanValue = true;
                                    } else {
                                        zBooleanValue = false;
                                    }
                                    break;
                                case 1552455713:
                                    if (compare.equals("notEqual") && Float.compare(fB, fB2) != 0) {
                                        zBooleanValue = true;
                                    } else {
                                        zBooleanValue = false;
                                    }
                                    break;
                                default:
                                    zBooleanValue = false;
                                    break;
                            }
                        } else {
                            zBooleanValue = false;
                        }
                    }
                    if (zBooleanValue) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final boolean d(@Nullable List<BusinessRule.Rule> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1241409764")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1241409764", new Object[]{this, list})).booleanValue();
        }
        d dVar = d.b;
        if (list == null) {
            dVar.a("CompareUtils", "business rule is null");
            return false;
        }
        for (BusinessRule.Rule rule : list) {
            StringBuilder sb = new StringBuilder("os is: ");
            AppStatesUtils.a aVar = AppStatesUtils.f;
            sb.append(aVar.a().p());
            sb.append(", brand is ");
            sb.append(aVar.a().l());
            sb.append(", device is ");
            sb.append(aVar.a().m());
            sb.append(", appversion is ");
            sb.append(aVar.a().a());
            dVar.a("CompareUtils", sb.toString());
            if (b(aVar.a().p(), rule.getOsFilters()) && b(aVar.a().l(), rule.getBrandFilters()) && b(aVar.a().m(), rule.getDeviceFilters()) && b(aVar.a().a(), rule.getAppVersionFilters())) {
                return true;
            }
        }
        return false;
    }

    public final boolean e(@Nullable List<BusinessRule.Time> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-562256976")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-562256976", new Object[]{this, list})).booleanValue();
        }
        if (list != null && !list.isEmpty()) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);
            try {
                for (BusinessRule.Time time : list) {
                    Date date = simpleDateFormat.parse(time.getStartTime());
                    Date date2 = simpleDateFormat.parse(time.getEndTime());
                    Date date3 = simpleDateFormat.parse(AppStatesUtils.f.a().e());
                    if (!date.before(date3) || !date2.after(date3)) {
                    }
                }
            } catch (ParseException e) {
                e.printStackTrace();
            }
            return false;
        }
        return true;
    }
}
