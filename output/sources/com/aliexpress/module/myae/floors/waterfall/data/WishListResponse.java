package com.aliexpress.module.myae.floors.waterfall.data;

import com.aliexpress.common.apibase.pojo.AEBigSaleMarkDTO;
import java.io.Serializable;
import java.util.List;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class WishListResponse implements Serializable {

    @Nullable
    public AEBigSaleMarkDTO bigSaleMarkDTO;
    public int totalItem;
    public int totalPage;

    @Nullable
    public List<WishListItemBean> wishList;
}
