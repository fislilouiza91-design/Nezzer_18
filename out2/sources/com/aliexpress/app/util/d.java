package com.aliexpress.app.util;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentName;
import android.content.Intent;
import androidx.window.embedding.j;
import androidx.window.embedding.m;
import androidx.window.embedding.o;
import androidx.window.embedding.q;
import androidx.window.embedding.r;
import androidx.window.embedding.s;
import com.alibaba.aliexpress.android.search.ProductListActivity;
import com.alibaba.aliexpress.android.search.nav.SearchActivity;
import com.alibaba.aliexpresshd.home.manager.b0;
import com.alibaba.aliexpresshd.home.ui.MainActivity;
import com.alibaba.aliexpresshd.home.ui.PlaceholderActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.ui.impl.AdcActivity;
import com.aliexpress.android.moduleaidetail.ui.AIProductDetailActivity;
import com.aliexpress.app.FirstActivity;
import com.aliexpress.component.photopickerv2.bean.ImageSet;
import com.aliexpress.module.imagesearchv2.ImageSearchSimilarActivity;
import com.aliexpress.module.myae.MyAEProfileActivity;
import com.aliexpress.module.placeorder.biz.ui.PlaceOrderActivity;
import com.aliexpress.module.qrcode.view.QRCodeImageSearchActivity;
import com.aliexpress.module.settings.SettingsActivity;
import com.aliexpress.service.utils.k;
import com.aliexpress.service.utils.u;
import com.aliexpress.sky.user.ui.SkyShellActivity;
import java.util.HashSet;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d implements qr0.d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final d a = new d();
    public static boolean b;

    @Nullable
    public static o c;

    @Nullable
    public static s d;

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1338260238") ? ((Boolean) iSurgeon.surgeon$dispatch("-1338260238", new Object[]{this})).booleanValue() : k.c();
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2064446017")) {
            iSurgeon.surgeon$dispatch("2064446017", new Object[]{this});
            return;
        }
        s sVar = d;
        if (sVar != null) {
            o oVar = c;
            if (oVar != null) {
                m mVar = oVar.a;
                mVar.getClass();
                CopyOnWriteArraySet copyOnWriteArraySet = mVar.c;
                if (copyOnWriteArraySet.contains(sVar)) {
                    copyOnWriteArraySet.remove(sVar);
                    j jVar = mVar.a;
                    if (jVar != null) {
                        jVar.b(copyOnWriteArraySet);
                    }
                }
            }
            d = null;
        }
        c.a.a();
    }

    public final void c(@NotNull Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1643647818")) {
            iSurgeon.surgeon$dispatch("-1643647818", new Object[]{this, activity});
            return;
        }
        i.f(activity, "context");
        int iA = com.aliexpress.service.utils.a.a(com.aidc.immortal.a.a, 600.0f);
        Intent intent = new Intent(activity, (Class<?>) PlaceholderActivity.class);
        androidx.window.embedding.a aVar = new androidx.window.embedding.a(new ComponentName(activity, (Class<?>) AdcActivity.class));
        androidx.window.embedding.a aVar2 = new androidx.window.embedding.a(new ComponentName(activity, (Class<?>) AIProductDetailActivity.class));
        HashSet hashSet = new HashSet();
        hashSet.add(aVar);
        hashSet.add(aVar2);
        s sVar = new s(hashSet, intent, iA, iA);
        d = sVar;
        o oVar = c;
        if (oVar != null) {
            oVar.a(sVar);
        }
    }

    public final void init(@NotNull Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-343781719")) {
            iSurgeon.surgeon$dispatch("-343781719", new Object[]{this, application});
            return;
        }
        i.f(application, "context");
        if (u.a(application)) {
            int iA = com.aliexpress.service.utils.a.a(com.aidc.immortal.a.a, 600.0f);
            o oVar = o.b;
            o oVarA = o.a.a();
            c = oVarA;
            if (b) {
                return;
            }
            b = true;
            if (oVarA.a.a == null) {
                k.d(false);
                return;
            }
            k.d(new b0().a());
            if (k.a()) {
                if (!k.b().equals(ImageSet.ID_ALL_MEDIA)) {
                    k.e("0");
                }
                c.a.b();
                q qVar = new q(new ComponentName(application, (Class<?>) MainActivity.class), new ComponentName(application, (Class<?>) AIProductDetailActivity.class));
                q qVar2 = new q(new ComponentName(application, (Class<?>) MainActivity.class), new ComponentName(application, (Class<?>) AIProductDetailActivity.class));
                q qVar3 = new q(new ComponentName(application, (Class<?>) MainActivity.class), new ComponentName(application, (Class<?>) QRCodeImageSearchActivity.class));
                q qVar4 = new q(new ComponentName(application, (Class<?>) MainActivity.class), new ComponentName(application, (Class<?>) ImageSearchSimilarActivity.class));
                q qVar5 = new q(new ComponentName(application, (Class<?>) ImageSearchSimilarActivity.class), new ComponentName(application, (Class<?>) AIProductDetailActivity.class));
                q qVar6 = new q(new ComponentName(application, (Class<?>) MainActivity.class), new ComponentName(application, (Class<?>) AdcActivity.class));
                q qVar7 = new q(new ComponentName(application, (Class<?>) AdcActivity.class), new ComponentName(application, (Class<?>) AIProductDetailActivity.class));
                q qVar8 = new q(new ComponentName(application, (Class<?>) MainActivity.class), new ComponentName(application, (Class<?>) SearchActivity.class));
                q qVar9 = new q(new ComponentName(application, (Class<?>) MainActivity.class), new ComponentName(application, (Class<?>) ProductListActivity.class));
                q qVar10 = new q(new ComponentName(application, (Class<?>) ProductListActivity.class), new ComponentName(application, (Class<?>) AIProductDetailActivity.class));
                q qVar11 = new q(new ComponentName(application, (Class<?>) ProductListActivity.class), new ComponentName(application, (Class<?>) AdcActivity.class));
                q qVar12 = new q(new ComponentName(application, (Class<?>) MainActivity.class), new ComponentName(application, (Class<?>) SettingsActivity.class));
                q qVar13 = new q(new ComponentName(application, (Class<?>) MainActivity.class), new ComponentName(application, (Class<?>) SkyShellActivity.class));
                q qVar14 = new q(new ComponentName(application, (Class<?>) MainActivity.class), new ComponentName(application, (Class<?>) MyAEProfileActivity.class));
                q qVar15 = new q(new ComponentName(application, (Class<?>) MainActivity.class), new ComponentName(application, (Class<?>) PlaceOrderActivity.class));
                q qVar16 = new q(new ComponentName(application, (Class<?>) FirstActivity.class), new ComponentName(application, (Class<?>) MainActivity.class));
                q qVar17 = new q(new ComponentName(application, (Class<?>) SettingsActivity.class), new ComponentName(application, (Class<?>) MainActivity.class));
                q qVar18 = new q(new ComponentName(application, (Class<?>) AdcActivity.class), new ComponentName(application, (Class<?>) MainActivity.class));
                q qVar19 = new q(new ComponentName(application, (Class<?>) AIProductDetailActivity.class), new ComponentName(application, (Class<?>) MainActivity.class));
                HashSet hashSet = new HashSet();
                hashSet.add(qVar);
                hashSet.add(qVar2);
                hashSet.add(qVar3);
                hashSet.add(qVar4);
                hashSet.add(qVar5);
                hashSet.add(qVar6);
                hashSet.add(qVar7);
                hashSet.add(qVar8);
                hashSet.add(qVar9);
                hashSet.add(qVar10);
                hashSet.add(qVar11);
                HashSet hashSet2 = new HashSet();
                hashSet2.add(qVar12);
                hashSet2.add(qVar13);
                hashSet2.add(qVar14);
                hashSet2.add(qVar15);
                HashSet hashSet3 = new HashSet();
                hashSet3.add(qVar16);
                hashSet3.add(qVar17);
                if (x40.c.a.i("keepDetailSplitRule", false)) {
                    hashSet3.add(qVar18);
                    hashSet3.add(qVar19);
                }
                r rVar = new r(hashSet, 1, false, iA, iA);
                r rVar2 = new r(hashSet2, 1, true, iA, iA);
                r rVar3 = new r(hashSet3, 0, false, iA, iA);
                o oVar2 = c;
                if (oVar2 != null) {
                    oVar2.a(rVar);
                }
                o oVar3 = c;
                if (oVar3 != null) {
                    oVar3.a(rVar2);
                }
                o oVar4 = c;
                if (oVar4 != null) {
                    oVar4.a(rVar3);
                }
                o oVar5 = c;
                i.c(oVar5);
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1510602160")) {
                    iSurgeon2.surgeon$dispatch("-1510602160", new Object[]{this, application, oVar5});
                    return;
                }
                int iA2 = com.aliexpress.service.utils.a.a(com.aidc.immortal.a.a, 600.0f);
                Intent intent = new Intent(application, (Class<?>) PlaceholderActivity.class);
                androidx.window.embedding.a aVar = new androidx.window.embedding.a(new ComponentName(application, (Class<?>) MainActivity.class));
                androidx.window.embedding.a aVar2 = new androidx.window.embedding.a(new ComponentName(application, (Class<?>) FirstActivity.class));
                HashSet hashSet4 = new HashSet();
                hashSet4.add(aVar);
                hashSet4.add(aVar2);
                oVar5.a(new s(hashSet4, intent, iA2, iA2));
            }
        }
    }
}
