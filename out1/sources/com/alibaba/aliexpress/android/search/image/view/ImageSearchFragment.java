package com.alibaba.aliexpress.android.search.image.view;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.p002lifecycle.Lifecycle;
import com.alibaba.aliexpress.android.search.core.p4p.ProductTag;
import com.alibaba.aliexpress.android.search.image.presenter.ImageSearchV3Presenter;
import com.alibaba.aliexpress.android.search.image.similar.ImageSearchSimilarBeanV3;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.base.AEBasicFragment;
import gb.a;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Set;
import ke.f;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q0.q;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/alibaba/aliexpress/android/search/image/view/ImageSearchFragment;", "Lcom/aliexpress/framework/base/AEBasicFragment;", "Lgb/a;", "<init>", "()V", "module-search-image_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nImageSearchFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageSearchFragment.kt\ncom/alibaba/aliexpress/android/search/image/view/ImageSearchFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,102:1\n1855#2,2:103\n*S KotlinDebug\n*F\n+ 1 ImageSearchFragment.kt\ncom/alibaba/aliexpress/android/search/image/view/ImageSearchFragment\n*L\n69#1:103,2\n*E\n"})
public final class ImageSearchFragment extends AEBasicFragment implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ImageSearchV3Presenter f7329a;

    @Override // gb.a
    @NotNull
    public final Lifecycle getLifeCycle() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "889443581")) {
            return (Lifecycle) iSurgeon.surgeon$dispatch("889443581", new Object[]{this});
        }
        Lifecycle lifecycle = getLifecycle();
        i.e(lifecycle, "lifecycle");
        return lifecycle;
    }

    @NotNull
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1907656120") ? (String) iSurgeon.surgeon$dispatch("1907656120", new Object[]{this}) : "ImageSearchSimilar";
    }

    @Override // gb.a
    @NotNull
    public final f getPageTracker() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1852348859")) {
            return (f) iSurgeon.surgeon$dispatch("-1852348859", new Object[]{this});
        }
        LayoutInflater.Factory factoryRequireActivity = requireActivity();
        f fVar = factoryRequireActivity instanceof f ? (f) factoryRequireActivity : null;
        return fVar == null ? this : fVar;
    }

    @NotNull
    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1840127840") ? (String) iSurgeon.surgeon$dispatch("-1840127840", new Object[]{this}) : "imagesearchsimilar";
    }

    public final void onCreate(@Nullable Bundle bundle) {
        ImageSearchSimilarBeanV3 imageSearchSimilarBeanV3;
        Set<String> setKeySet;
        String string;
        Serializable serializable;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1602890158")) {
            iSurgeon.surgeon$dispatch("-1602890158", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        Context contextRequireContext = requireContext();
        i.e(contextRequireContext, "requireContext()");
        this.f7329a = new ImageSearchV3Presenter(contextRequireContext, this);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-433592450")) {
            iSurgeon2.surgeon$dispatch("-433592450", new Object[]{this});
            return;
        }
        Bundle arguments = getArguments();
        if (arguments == null || (serializable = arguments.getSerializable("imageSearchSimilarBean")) == null) {
            imageSearchSimilarBeanV3 = null;
        } else {
            Object json = JSON.toJSON(serializable);
            i.d(json, "null cannot be cast to non-null type com.alibaba.fastjson.JSONObject");
            imageSearchSimilarBeanV3 = (ImageSearchSimilarBeanV3) ((JSONObject) json).toJavaObject(ImageSearchSimilarBeanV3.class);
        }
        if (imageSearchSimilarBeanV3 == null) {
            Bundle arguments2 = getArguments();
            Serializable serializable2 = arguments2 != null ? arguments2.getSerializable("imageSearchSimilarObject") : null;
            if (serializable2 != null && (serializable2 instanceof JSONObject)) {
                ((JSONObject) serializable2).toJavaObject(ImageSearchSimilarBeanV3.class);
            }
            imageSearchSimilarBeanV3 = l.a;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (imageSearchSimilarBeanV3 instanceof ImageSearchSimilarBeanV3) {
            ImageSearchSimilarBeanV3 imageSearchSimilarBeanV4 = imageSearchSimilarBeanV3;
            String str = imageSearchSimilarBeanV4.productId;
            if (str != null) {
            }
            JSONObject jSONObject = imageSearchSimilarBeanV4.prices;
            if (jSONObject != null && (string = jSONObject.getString("skuId")) != null) {
            }
            ImageSearchSimilarBeanV3.Image image = imageSearchSimilarBeanV4.image;
            String str2 = image != null ? image.imgUrl : null;
            if (str2 != null) {
                linkedHashMap.put(ProductTag.TAG_IMAGE, str2);
            }
        }
        linkedHashMap.put("page", "1");
        linkedHashMap.put("pageSize", q.SECURITY_FAILED);
        linkedHashMap.put("selectedStyleTab", SplashScreen.track.spmD);
        linkedHashMap.put("isNewImageSearch", "true");
        linkedHashMap.put("isSimilarPage", "true");
        Bundle arguments3 = getArguments();
        if (arguments3 != null && (setKeySet = arguments3.keySet()) != null) {
            for (String str3 : setKeySet) {
                if (!i.a(str3, "imageSearchSimilarBean")) {
                    Bundle arguments4 = getArguments();
                    String string2 = arguments4 != null ? arguments4.getString(str3) : null;
                    if (string2 != null) {
                        i.e(str3, "key");
                        linkedHashMap.put(str3, string2);
                    }
                }
            }
        }
        ImageSearchV3Presenter imageSearchV3Presenter = this.f7329a;
        if (imageSearchV3Presenter == null) {
            i.o("presenter");
            throw null;
        }
        imageSearchV3Presenter.g(linkedHashMap);
        ImageSearchV3Presenter imageSearchV3Presenter2 = this.f7329a;
        if (imageSearchV3Presenter2 == null) {
            i.o("presenter");
            throw null;
        }
        imageSearchV3Presenter2.m();
    }

    @NotNull
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "860692978")) {
            return (View) iSurgeon.surgeon$dispatch("860692978", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        i.f(layoutInflater, "inflater");
        ImageSearchV3Presenter imageSearchV3Presenter = this.f7329a;
        if (imageSearchV3Presenter != null) {
            return imageSearchV3Presenter.j();
        }
        i.o("presenter");
        throw null;
    }

    public final void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-319217646")) {
            iSurgeon.surgeon$dispatch("-319217646", new Object[]{this});
            return;
        }
        super.onDestroy();
        ImageSearchV3Presenter imageSearchV3Presenter = this.f7329a;
        if (imageSearchV3Presenter != null) {
            imageSearchV3Presenter.k();
        } else {
            i.o("presenter");
            throw null;
        }
    }
}
