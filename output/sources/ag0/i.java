package ag0;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.aliexpress.module.cart.impl.CartChoiceBarView;
import java.util.LinkedHashMap;
import xq0.n;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class i implements d61.f.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f558a;

    public static View a(ViewGroup viewGroup, int i12, ViewGroup viewGroup2, boolean z12) {
        return LayoutInflater.from(viewGroup.getContext()).inflate(i12, viewGroup2, z12);
    }

    public static StringBuilder c(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(str2);
        sb2.append(str3);
        sb2.append(str4);
        sb2.append(str5);
        return sb2;
    }

    public static LinkedHashMap d(String str, String str2, String str3, String str4) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(str, str2);
        linkedHashMap.put(str3, str4);
        return linkedHashMap;
    }

    @Override // d61.f.a
    public Object run(d61.f.b bVar) {
        switch (this.f558a) {
            case 0:
                j.e();
                return null;
            case 4:
                return n.a.a((d61.f.e) bVar);
            default:
                return CartChoiceBarView.h((d61.f.e) bVar);
        }
    }
}
