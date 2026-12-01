package com.aliexpress.module.wish.service;

import android.app.Activity;
import b61.b;
import com.alibaba.droid.ripper.c;
import com.aliexpress.module.wish.service.pojo.WishlistAddResultWithGroupList;
import com.aliexpress.service.task.task.async.a;
import com.aliexpress.service.utils.Pack;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public abstract class IWishService extends c {
    public static final String ERROR_PRODUCT_ALREADY_ADDED = "102";
    public static final int WISH_LIST_GROUP_LIST_REQUEST_CODE = 276;

    public static class Constants {
        public static final String CLICK_EVENT_VIEW_WISHLIST = "ViewMyWishlist_Click";
    }

    public abstract void addProductToWishList(int i12, String str, b bVar);

    public abstract void addProductToWishList(int i12, String str, Pack<String> pack, b bVar);

    public abstract void addToStoreWishListViaCompanyId(a aVar, b bVar, String str);

    public abstract void addToStoreWishListViaSellerSeq(a aVar, b bVar, String str, Object obj);

    public abstract void addWishListWithGroupList(String str, b bVar);

    public abstract void addWishListWithGroupList(Map<String, String> map, b bVar);

    public abstract void delProductFromWishList(int i12, String str, b bVar);

    public abstract void delProductFromWishList(int i12, String str, Pack<String> pack, b bVar);

    public abstract void delProductFromWishList(int i12, String str, String str2, b bVar);

    public abstract void delStoreWishListViaSellerSeq(a aVar, b bVar, String str, Object obj);

    public abstract void delStoreWishListViaViaCompanyId(a aVar, b bVar, String str);

    public abstract void showAddWishListWithGroupListResult(Activity activity, WishlistAddResultWithGroupList wishlistAddResultWithGroupList, String str);
}
