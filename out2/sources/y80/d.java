package y80;

import aa0.z0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.r;
import kotlin.collections.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final d a = new d();

    @NotNull
    public static final List<a> b = r.g(new a[]{new a("aeg_address_checkout_std", "https://assets.aliexpress-media.com/g/code/npm/@ali/ahe-card-placeorder_aeg_address_checkout_v2/1.0.1/ahe.placeorder_aeg_address_checkout_v2.10001.zip"), new a("aeg_product_checkout_std", "https://assets.aliexpress-media.com/g/code/npm/@ali/ahe-card-po_aeg_product_checkout_v2/0.1.6/ahe.po_aeg_product_checkout_v2._new_.106.zip"), new a("aeg_shipping_options_std", "https://assets.aliexpress-media.com/g/code/npm/@ali/ahe-card-po_aeg_shipping_options_v2/0.1.2/ahe.po_aeg_shipping_options_v2.102.zip"), new a("aeg_group_info_std", "https://assets.aliexpress-media.com/g/code/npm/@ali/ahe-card-po_aeg_group_info/1.2.2/ahe.po_aeg_group_info._new_.10202.zip"), new a("aeg_shop_title_std", "https://assets.aliexpress-media.com/g/code/npm/@ali/ahe-card-po_aeg_shop_title/0.1.2/ahe.po_aeg_shop_title.102.zip"), new a("aeg_summary_checkout_std", "https://assets.aliexpress-media.com/g/code/npm/@ali/ahe-card-po_aeg_summary_checkout_v2/1.0.4/ahe.po_aeg_summary_checkout_v2._summary_.10004.zip"), new a("aeg_clearance_content_std", "https://assets.aliexpress-media.com/g/code/npm/@ali/ahe-card-po_aeg_clearance_content/0.1.1/ahe.po_aeg_clearance_content.101.zip")});

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;

        @NotNull
        public final String b;

        public a(@NotNull String str, @NotNull String str2) {
            this.a = str;
            this.b = str2;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-264474759") ? (String) iSurgeon.surgeon$dispatch("-264474759", new Object[]{this}) : this.a;
        }

        @NotNull
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-716025161") ? (String) iSurgeon.surgeon$dispatch("-716025161", new Object[]{this}) : this.b;
        }

        public final long c() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1289171084")) {
                return ((Long) iSurgeon.surgeon$dispatch("-1289171084", new Object[]{this})).longValue();
            }
            return 100L;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "344365795")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("344365795", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof a) {
                    a aVar = (a) obj;
                    if (this.a.equals(aVar.a) && this.b.equals(aVar.b)) {
                    }
                }
                return false;
            }
            return true;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1072870554") ? ((Integer) iSurgeon.surgeon$dispatch("1072870554", new Object[]{this})).intValue() : this.b.hashCode() + (((this.a.hashCode() * 31) + ((int) 100)) * 31);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1097886038")) {
                return (String) iSurgeon.surgeon$dispatch("-1097886038", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("TemplateConfig(name=");
            sb.append(this.a);
            sb.append(", version=100, url=");
            return z0.b(sb, this.b, ')');
        }
    }

    @NotNull
    public final List<AHETemplateItem> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1324489899")) {
            return (List) iSurgeon.surgeon$dispatch("-1324489899", new Object[]{this});
        }
        List<a> list = b;
        ArrayList arrayList = new ArrayList(s.m(list));
        for (a aVar : list) {
            AHETemplateItem aHETemplateItem = new AHETemplateItem();
            aHETemplateItem.name = aVar.a();
            aHETemplateItem.version = aVar.c();
            aHETemplateItem.templateUrl = aVar.b();
            arrayList.add(aHETemplateItem);
        }
        return arrayList;
    }
}
