package uz0;

import aj1.j;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.module_store.SellerStoreActivity;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.utils.l;
import com.aliexpress.service.utils.x;
import com.facebook.m;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static boolean a(Context context, Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2097712587")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2097712587", new Object[]{context, uri})).booleanValue();
        }
        try {
            String string = uri.toString();
            HashMap map = new HashMap();
            map.put("shareUrl", string);
            String queryParameter = uri.getQueryParameter("redirectUrl");
            if (TextUtils.isEmpty(queryParameter)) {
                queryParameter = uri.getQueryParameter("rdtUrl");
            }
            if (TextUtils.isEmpty(queryParameter)) {
                return false;
            }
            if (!queryParameter.startsWith("http://") && !queryParameter.startsWith("https://")) {
                queryParameter = Uri.decode(queryParameter);
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("isFromShareBackFlowActivity", true);
            l.a("shareFlow", "share back origin url = " + queryParameter, new Object[0]);
            Uri.Builder builderBuildUpon = Uri.parse(queryParameter).buildUpon();
            String queryParameter2 = uri.getQueryParameter(SellerStoreActivity.BUSINESS_TYPE);
            if (!TextUtils.isEmpty(queryParameter2)) {
                builderBuildUpon.appendQueryParameter(SellerStoreActivity.BUSINESS_TYPE, queryParameter2);
                bundle.putString(SellerStoreActivity.BUSINESS_TYPE, queryParameter2);
                map.put(SellerStoreActivity.BUSINESS_TYPE, queryParameter2);
            }
            String queryParameter3 = uri.getQueryParameter(SellerStoreActivity.SPREAD_TYPE);
            if (!TextUtils.isEmpty(queryParameter3)) {
                builderBuildUpon.appendQueryParameter(SellerStoreActivity.SPREAD_TYPE, queryParameter3);
                bundle.putString(SellerStoreActivity.SPREAD_TYPE, queryParameter3);
                map.put(SellerStoreActivity.SPREAD_TYPE, queryParameter3);
            }
            String queryParameter4 = uri.getQueryParameter(SellerStoreActivity.INVITATION_CODE);
            String queryParameter5 = Uri.parse(queryParameter).getQueryParameter(SellerStoreActivity.INVITATION_CODE);
            if (!TextUtils.isEmpty(queryParameter4)) {
                builderBuildUpon.appendQueryParameter(SellerStoreActivity.INVITATION_CODE, queryParameter4);
                bundle.putString(SellerStoreActivity.INVITATION_CODE, queryParameter4);
                map.put(SellerStoreActivity.INVITATION_CODE, queryParameter4);
            } else if (!TextUtils.isEmpty(queryParameter5)) {
                builderBuildUpon.appendQueryParameter(SellerStoreActivity.INVITATION_CODE, queryParameter5);
                bundle.putString(SellerStoreActivity.INVITATION_CODE, queryParameter5);
                map.put(SellerStoreActivity.INVITATION_CODE, queryParameter5);
            }
            String queryParameter6 = uri.getQueryParameter("tt");
            if (!TextUtils.isEmpty(queryParameter6)) {
                builderBuildUpon.appendQueryParameter("tt", queryParameter6);
                bundle.putString("tt", queryParameter6);
                map.put("tt", queryParameter6);
            }
            l.a("shareFlow", "share back to open url = " + builderBuildUpon.toString(), new Object[0]);
            if (x.f(queryParameter)) {
                if (queryParameter.startsWith("http://") || queryParameter.startsWith("https://")) {
                    if (context != null) {
                        Nav.d(context).C(bundle).z(builderBuildUpon.toString());
                    } else {
                        Nav.d(com.aidc.immortal.a.f8351a).C(bundle).z(builderBuildUpon.toString());
                    }
                } else if (context != null) {
                    Nav.d(context).C(bundle).z(Uri.decode(builderBuildUpon.toString()));
                } else {
                    Nav.d(com.aidc.immortal.a.f8351a).C(bundle).z(Uri.decode(builderBuildUpon.toString()));
                }
            }
            j.e("ShareUrlBack", map);
            return true;
        } catch (Exception e12) {
            l.a("shareFlow", ah1.d.a(e12, new StringBuilder("ShareBackFlowActivity Error: ")), new Object[0]);
            HashMap map2 = new HashMap();
            m.d(e12, map2, "errorMsg", "ShareBackFlowActivity_Error", map2);
            return false;
        }
    }

    public static boolean b(Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1547935109")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1547935109", new Object[]{uri})).booleanValue();
        }
        return uri != null && "star.aliexpress.com".equals(uri.getHost()) && uri.getPath() != null && uri.getPath().startsWith("/share/share.htm");
    }
}
