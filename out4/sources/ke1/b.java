package ke1;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.common.bean.CountryConfig;
import com.aliexpress.w.library.page.open.bean.OpenSetAddressPageData;
import com.aliexpress.w.library.page.open.bean.ShippingAddress;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.s;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import me1.e;
import me1.f;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SourceDebugExtension({"SMAP\nOpenSetAddressPageData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OpenSetAddressPageData.kt\ncom/aliexpress/w/library/page/open/bean/OpenSetAddressPageDataKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,73:1\n1549#2:74\n1620#2,3:75\n1603#2,9:78\n1855#2:87\n1856#2:89\n1612#2:90\n1#3:88\n1#3:91\n*S KotlinDebug\n*F\n+ 1 OpenSetAddressPageData.kt\ncom/aliexpress/w/library/page/open/bean/OpenSetAddressPageDataKt\n*L\n36#1:74\n36#1:75,3\n50#1:78,9\n50#1:87\n50#1:89\n50#1:90\n50#1:88\n*E\n"})
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final List<e> a(@NotNull OpenSetAddressPageData openSetAddressPageData) {
        ArrayList arrayList;
        ArrayList arrayList2;
        me1.a aVar;
        String strConcat;
        String strConcat2;
        String strConcat3;
        String str;
        char c = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "728658303")) {
            return (List) iSurgeon.surgeon$dispatch("728658303", new Object[]{openSetAddressPageData});
        }
        i.f(openSetAddressPageData, "<this>");
        ArrayList arrayList3 = new ArrayList();
        List<String> countryList = openSetAddressPageData.getCountryList();
        if (countryList != null) {
            List<String> list = countryList;
            arrayList = new ArrayList(s.m(list));
            for (String str2 : list) {
                CountryConfig countryConfig = new CountryConfig();
                countryConfig.setCountryCode(str2);
                arrayList.add(countryConfig);
            }
        } else {
            arrayList = null;
        }
        String title = openSetAddressPageData.getTitle();
        if (title == null) {
            title = "";
        }
        String subTitle = openSetAddressPageData.getSubTitle();
        if (subTitle == null) {
            subTitle = "";
        }
        String countryCode = openSetAddressPageData.getCountryCode();
        if (countryCode == null) {
            countryCode = "";
        }
        if (arrayList == null) {
            arrayList = EmptyList.INSTANCE;
        }
        arrayList3.add(new f(title, subTitle, countryCode, arrayList));
        List<ShippingAddress> shippingAddressItemList = openSetAddressPageData.getShippingAddressItemList();
        if (shippingAddressItemList != null) {
            arrayList2 = new ArrayList();
            for (ShippingAddress shippingAddress : shippingAddressItemList) {
                if (shippingAddress == null) {
                    aVar = null;
                } else {
                    String userAddressId = shippingAddress.getUserAddressId();
                    if (userAddressId == null) {
                        userAddressId = "";
                    }
                    String contactName = shippingAddress.getContactName();
                    if (contactName == null) {
                        contactName = "";
                    }
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1990429375")) {
                        Object[] objArr = new Object[1];
                        objArr[c] = shippingAddress;
                        str = (String) iSurgeon2.surgeon$dispatch("1990429375", objArr);
                    } else {
                        String addressLine1 = shippingAddress.getAddressLine1();
                        if (addressLine1 == null) {
                            addressLine1 = "";
                        }
                        String str3 = TextUtils.isEmpty(shippingAddress.getAddressLine2()) ? "" : AVFSCacheConstants.COMMA_SEP + shippingAddress.getAddressLine2();
                        String location = shippingAddress.getLocation();
                        if (location == null || (strConcat = location.concat(AVFSCacheConstants.COMMA_SEP)) == null) {
                            strConcat = "";
                        }
                        String country = shippingAddress.getCountry();
                        if (country == null || (strConcat2 = country.concat(AVFSCacheConstants.COMMA_SEP)) == null) {
                            strConcat2 = "";
                        }
                        String zipCode = shippingAddress.getZipCode();
                        if (zipCode == null || (strConcat3 = zipCode.concat(AVFSCacheConstants.COMMA_SEP)) == null) {
                            strConcat3 = "";
                        }
                        String str4 = strConcat + strConcat2 + strConcat3;
                        str = addressLine1 + str3 + '\n' + w.V(str4, AVFSCacheConstants.COMMA_SEP, str4);
                    }
                    aVar = new me1.a(userAddressId, contactName, str);
                }
                if (aVar != null) {
                    arrayList2.add(aVar);
                }
                c = 0;
            }
        } else {
            arrayList2 = EmptyList.INSTANCE;
        }
        arrayList3.addAll(arrayList2);
        return arrayList3;
    }
}
