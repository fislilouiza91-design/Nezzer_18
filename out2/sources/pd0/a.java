package pd0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.component.photopickerv2.bean.ImageItem;
import com.aliexpress.component.photopickerv2.bean.product.Product;
import com.aliexpress.component.photopickerv2.bean.product.ProductListResponse;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import td0.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lpd0/a;", "Lva0/a;", "Lcom/aliexpress/component/photopickerv2/bean/product/ProductListResponse;", "photo_picker_release"}, k = 1, mv = {1, 4, 0})
public final class a extends va0.a<ProductListResponse> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1699954538")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1699954538", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1973061160")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1973061160", new Object[]{this})).booleanValue();
        }
        return true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    public final Object parseResponse(String str) throws TypeCastException {
        Integer num;
        Integer num2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1111774405")) {
            return (ProductListResponse) iSurgeon.surgeon$dispatch("-1111774405", new Object[]{this, str});
        }
        ProductListResponse productListResponse = (ProductListResponse) super.parseResponse(str);
        if (productListResponse == null) {
            return null;
        }
        ArrayList<Product> list = productListResponse.getList();
        if (list != null) {
            for (Product product : list) {
                product.setItemsList(new ArrayList<>());
                Product.Video videoVo = product.getVideoVo();
                if (videoVo != null) {
                    ImageItem imageItem = new ImageItem();
                    imageItem.path = videoVo.getNormalPlayUrl();
                    imageItem.setVideoImageUri(videoVo.getCoverUrl());
                    Long duration = videoVo.getDuration();
                    long jLongValue = (duration != null ? duration.longValue() : 0L) * ((long) SecExceptionCode.SEC_ERROR_ATLAS_ENC);
                    imageItem.duration = jLongValue;
                    imageItem.durationFormat = g.c(jLongValue);
                    imageItem.setVideo(true);
                    imageItem.isLocal = false;
                    List<Integer> aspectRatioArray = videoVo.getAspectRatioArray();
                    imageItem.width = (aspectRatioArray == null || (num2 = aspectRatioArray.get(0)) == null) ? 0 : num2.intValue();
                    List<Integer> aspectRatioArray2 = videoVo.getAspectRatioArray();
                    imageItem.height = (aspectRatioArray2 == null || (num = aspectRatioArray2.get(1)) == null) ? 0 : num.intValue();
                    Long uploadVideoId = videoVo.getUploadVideoId();
                    imageItem.id = uploadVideoId != null ? uploadVideoId.longValue() : 0L;
                    Long productId = product.getProductId();
                    imageItem.belong2ProductId = productId != null ? productId.longValue() : 0L;
                    imageItem.productDisplayPrice = product.getDisplayPrice();
                    imageItem.productOriginDisplayPrice = product.getOriginDisplayPrice();
                    imageItem._productName = product.getProductName();
                    Product.Pic mainPic = product.getMainPic();
                    imageItem.productMainPic = mainPic != null ? mainPic.getPicUrl() : null;
                    ArrayList<ImageItem> itemsList = product.getItemsList();
                    if (itemsList == null) {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.ArrayList<com.aliexpress.component.photopickerv2.bean.ImageItem> /* = java.util.ArrayList<com.aliexpress.component.photopickerv2.bean.ImageItem> */");
                    }
                    itemsList.add(imageItem);
                }
                List<String> imageURLs = product.getImageURLs();
                if (imageURLs != null) {
                    for (String str2 : imageURLs) {
                        ImageItem imageItem2 = new ImageItem();
                        imageItem2.path = str2;
                        imageItem2.isLocal = false;
                        Long productId2 = product.getProductId();
                        imageItem2.belong2ProductId = productId2 != null ? productId2.longValue() : 0L;
                        imageItem2.productDisplayPrice = product.getDisplayPrice();
                        imageItem2.productOriginDisplayPrice = product.getOriginDisplayPrice();
                        imageItem2._productName = product.getProductName();
                        Product.Pic mainPic2 = product.getMainPic();
                        imageItem2.productMainPic = mainPic2 != null ? mainPic2.getPicUrl() : null;
                        ArrayList<ImageItem> itemsList2 = product.getItemsList();
                        if (itemsList2 == null) {
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.ArrayList<com.aliexpress.component.photopickerv2.bean.ImageItem> /* = java.util.ArrayList<com.aliexpress.component.photopickerv2.bean.ImageItem> */");
                        }
                        itemsList2.add(imageItem2);
                    }
                }
            }
        }
        return productListResponse;
    }
}
