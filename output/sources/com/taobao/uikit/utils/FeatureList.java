package com.taobao.uikit.utils;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import com.aliexpress.app.d;
import com.taobao.uikit.feature.features.AbsFeature;
import com.taobao.uikit.feature.features.FeatureFactory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class FeatureList<T extends View> extends ArrayList<AbsFeature<? super T>> implements Comparator<AbsFeature<? super T>>, IFeatureList<T> {
    private static final long serialVersionUID = 5539018560951385305L;
    private T mHost;

    public FeatureList(T t7) {
        this.mHost = t7;
    }

    @Override // com.taobao.uikit.utils.IFeatureList
    public boolean addFeature(AbsFeature<? super T> absFeature) {
        if (absFeature == null) {
            return false;
        }
        absFeature.setHost(this.mHost);
        return add((AbsFeature) absFeature);
    }

    @Override // com.taobao.uikit.utils.IFeatureList
    public void clearFeatures() {
        clear();
        this.mHost.requestLayout();
    }

    @Override // com.taobao.uikit.utils.IFeatureList
    public AbsFeature<? super T> findFeature(Class<? extends AbsFeature<? super T>> cls) {
        int size = size();
        for (int i12 = 0; i12 < size; i12++) {
            AbsFeature<? super T> absFeature = (AbsFeature) get(i12);
            if (absFeature.getClass() == cls) {
                return absFeature;
            }
        }
        return null;
    }

    @Override // com.taobao.uikit.utils.IFeatureList
    public void init(Context context, AttributeSet attributeSet, int i12) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.I0);
        if (typedArrayObtainStyledAttributes != null) {
            ArrayList arrayListCreator = FeatureFactory.creator(this.mHost.getContext(), typedArrayObtainStyledAttributes);
            int size = arrayListCreator.size();
            for (int i13 = 0; i13 < size; i13++) {
                AbsFeature<? super T> absFeature = (AbsFeature) arrayListCreator.get(i13);
                addFeature(absFeature);
                absFeature.constructor(context, attributeSet, i12);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // com.taobao.uikit.utils.IFeatureList
    public boolean removeFeature(Class<? extends AbsFeature<? super T>> cls) {
        int size = size();
        for (int i12 = 0; i12 < size; i12++) {
            AbsFeature absFeature = get(i12);
            if (absFeature.getClass() == cls) {
                return remove(absFeature);
            }
        }
        return false;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(AbsFeature<? super T> absFeature) {
        int size = size();
        for (int i12 = 0; i12 < size; i12++) {
            AbsFeature absFeature2 = get(i12);
            if (TextUtils.equals(absFeature2.getClass().getName(), absFeature.getClass().getName())) {
                throw new RuntimeException(absFeature2.getClass().getName().concat(" already add to this view"));
            }
        }
        boolean zAdd = super.add(absFeature);
        Collections.sort(this, this);
        return zAdd;
    }

    @Override // java.util.Comparator
    public int compare(AbsFeature<? super T> absFeature, AbsFeature<? super T> absFeature2) {
        return FeatureFactory.getFeaturePriority(absFeature.getClass().getName()) - FeatureFactory.getFeaturePriority(absFeature2.getClass().getName());
    }
}
