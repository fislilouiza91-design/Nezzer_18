package com.alibaba.global.payment.paypal;

import com.aliexpress.module.placeorder.biz.data.GalaxyPlaceOrderRepositoryImpl;
import com.braintreepayments.api.PayPalAccountNonce;
import com.braintreepayments.api.v0;
import java.util.Map;
import kotlin.jvm.internal.Ref;
import uu1.m;
import uu1.n;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class f implements v0, n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f11033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f11035c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f11036d;

    public /* synthetic */ f(Object obj, Object obj2, Object obj3, Object obj4) {
        this.f11033a = obj;
        this.f11034b = obj2;
        this.f11035c = obj3;
        this.f11036d = obj4;
    }

    public void b(String str, Exception exc) {
        PayPalCompatActivity$onResume$successRun$1 payPalCompatActivity$onResume$successRun$1 = (PayPalCompatActivity$onResume$successRun$1) this.f11035c;
        PayPalCompatActivity.n((Exception) this.f11033a, (PayPalCompatActivity$onResume$errorRun$1) this.f11034b, payPalCompatActivity$onResume$successRun$1, (PayPalAccountNonce) this.f11036d, str, exc);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Map] */
    public void subscribe(m mVar) {
        ?? r1 = this.f11035c;
        Ref.ObjectRef objectRef = (Ref.ObjectRef) this.f11036d;
        GalaxyPlaceOrderRepositoryImpl.j((GalaxyPlaceOrderRepositoryImpl) this.f11033a, (bx0.c) this.f11034b, (Map) r1, objectRef, mVar);
    }
}
