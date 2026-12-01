package com.aliexpress.android.aeaicart.viewmodel;

import android.os.Bundle;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.android.aeaicart.usecase.CartChoiceBarManager;
import com.aliexpress.android.aeaicart.usecase.CheckoutUseCase$handleCheckout$1;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.data.CouponCodeRepository;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface g {

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static void a(@NotNull g gVar, @NotNull String str, @NotNull kv1.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1674123903")) {
                iSurgeon.surgeon$dispatch("1674123903", new Object[]{gVar, str, 1000L, aVar});
            } else {
                i.f(str, CouponCodeRepository.EXTRA_COUPON_INFO);
                aVar.invoke();
            }
        }

        public static void b(@NotNull CartChoiceBarManager cartChoiceBarManager, @NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1608485973")) {
                iSurgeon.surgeon$dispatch("1608485973", new Object[]{cartChoiceBarManager, str});
            }
        }

        public static void c(@NotNull CartChoiceBarManager cartChoiceBarManager, @NotNull Bundle bundle) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "596208069")) {
                iSurgeon.surgeon$dispatch("596208069", new Object[]{cartChoiceBarManager, bundle});
            } else {
                i.f(bundle, "bundle");
            }
        }

        public static boolean d(@NotNull CartChoiceBarManager cartChoiceBarManager) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-23358134")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-23358134", new Object[]{cartChoiceBarManager})).booleanValue();
            }
            return false;
        }

        public static void e(@NotNull CartChoiceBarManager cartChoiceBarManager, long j, @NotNull PageViewModel$prepareReloadState$1 pageViewModel$prepareReloadState$1) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1730526606")) {
                iSurgeon.surgeon$dispatch("-1730526606", new Object[]{cartChoiceBarManager, Long.valueOf(j), pageViewModel$prepareReloadState$1});
            } else {
                pageViewModel$prepareReloadState$1.invoke();
            }
        }

        public static void f(@NotNull CartChoiceBarManager cartChoiceBarManager, @NotNull IAncItemModel iAncItemModel, boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1844238482")) {
                iSurgeon.surgeon$dispatch("-1844238482", new Object[]{cartChoiceBarManager, iAncItemModel, Boolean.valueOf(z)});
            } else {
                i.f(iAncItemModel, "floor");
            }
        }

        public static void g(@NotNull CartChoiceBarManager cartChoiceBarManager) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "495568595")) {
                iSurgeon.surgeon$dispatch("495568595", new Object[]{cartChoiceBarManager});
            }
        }

        public static void h(@NotNull CartChoiceBarManager cartChoiceBarManager, @NotNull JSONObject jSONObject, @NotNull PageViewModel$repackageAndReload$5$1 pageViewModel$repackageAndReload$5$1) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1926699695")) {
                iSurgeon.surgeon$dispatch("1926699695", new Object[]{cartChoiceBarManager, jSONObject, pageViewModel$repackageAndReload$5$1});
            }
        }

        public static void i(@NotNull CartChoiceBarManager cartChoiceBarManager, @NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1947316898")) {
                iSurgeon.surgeon$dispatch("1947316898", new Object[]{cartChoiceBarManager, str});
            }
        }

        public static void j(@NotNull CartChoiceBarManager cartChoiceBarManager, @NotNull JSONArray jSONArray) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-431016707")) {
                iSurgeon.surgeon$dispatch("-431016707", new Object[]{cartChoiceBarManager, jSONArray});
            }
        }

        public static void k(@NotNull CartChoiceBarManager cartChoiceBarManager, @NotNull CheckoutUseCase$handleCheckout$1 checkoutUseCase$handleCheckout$1) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-266039719")) {
                iSurgeon.surgeon$dispatch("-266039719", new Object[]{cartChoiceBarManager, checkoutUseCase$handleCheckout$1});
            }
        }

        public static void l(@NotNull CartChoiceBarManager cartChoiceBarManager) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1761502096")) {
                iSurgeon.surgeon$dispatch("1761502096", new Object[]{cartChoiceBarManager});
            }
        }

        public static void m(@NotNull CartChoiceBarManager cartChoiceBarManager, @NotNull Bundle bundle) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-141321569")) {
                iSurgeon.surgeon$dispatch("-141321569", new Object[]{cartChoiceBarManager, bundle});
            }
        }

        public static void n(@NotNull CartChoiceBarManager cartChoiceBarManager, @NotNull String str, @NotNull String str2, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "652778474")) {
                iSurgeon.surgeon$dispatch("652778474", new Object[]{cartChoiceBarManager, str, str2, Integer.valueOf(i)});
            }
        }
    }

    void C();

    void I0(@NotNull IAncItemModel iAncItemModel, boolean z);

    void K1(@NotNull Bundle bundle);

    void L1();

    void N(@NotNull String str);

    void R(@NotNull String str, @NotNull kv1.a aVar);

    void V1(@NotNull JSONObject jSONObject, @NotNull PageViewModel$repackageAndReload$5$1 pageViewModel$repackageAndReload$5$1);

    void d0(boolean z);

    void g2(@NotNull JSONArray jSONArray);

    void k0(@NotNull CheckoutUseCase$handleCheckout$1 checkoutUseCase$handleCheckout$1);

    void p();

    void p0(int i, @NotNull String str, @NotNull String str2);

    boolean q2();

    void t(@NotNull Bundle bundle);

    void w(@NotNull String str);

    void x1(long j, @NotNull PageViewModel$prepareReloadState$1 pageViewModel$prepareReloadState$1);
}
