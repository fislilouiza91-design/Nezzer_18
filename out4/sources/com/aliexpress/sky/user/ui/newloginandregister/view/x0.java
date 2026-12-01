package com.aliexpress.sky.user.ui.newloginandregister.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.sky.auth.user.pojo.LoginConfigs;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import kotlin.Result;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class x0 implements zl.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyLoginOrRegisterFragment a;

    public static final class a extends te.d<Bitmap> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ SkyLoginOrRegisterFragment b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(SkyLoginOrRegisterFragment skyLoginOrRegisterFragment, Context context) {
            super(context);
            this.b = skyLoginOrRegisterFragment;
        }

        public final void c(Object obj) {
            kotlin.l lVar;
            Bitmap bitmap = (Bitmap) obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1712311481")) {
                iSurgeon.surgeon$dispatch("-1712311481", new Object[]{this, bitmap});
                return;
            }
            SkyLoginOrRegisterFragment skyLoginOrRegisterFragment = this.b;
            if (skyLoginOrRegisterFragment.isAdded()) {
                try {
                    int i = com.aliexpress.service.utils.a.i(getContext()) - com.aliexpress.service.utils.a.a(getContext(), 32.0f);
                    RemoteImageView remoteImageView = skyLoginOrRegisterFragment.l1;
                    if (remoteImageView != null) {
                        remoteImageView.setImageBitmap(com.aliexpress.sky.user.util.j.a(bitmap, i));
                        lVar = kotlin.l.a;
                    } else {
                        lVar = null;
                    }
                    Result.constructor-impl(lVar);
                } catch (Throwable th) {
                    Result.constructor-impl(kotlin.g.a(th));
                }
            }
        }
    }

    public x0(SkyLoginOrRegisterFragment skyLoginOrRegisterFragment) {
        this.a = skyLoginOrRegisterFragment;
    }

    public final void a(@Nullable LoginConfigs loginConfigs) {
        LoginConfigs.NewbieBenefits newbieBenefits;
        LoginConfigs.NewbieBenefits newbieBenefits2;
        LoginConfigs.NewbieBenefits newbieBenefits3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1747446878")) {
            iSurgeon.surgeon$dispatch("1747446878", new Object[]{this, loginConfigs});
            return;
        }
        SkyLoginOrRegisterFragment skyLoginOrRegisterFragment = this.a;
        if (skyLoginOrRegisterFragment.isAdded()) {
            String houyiTrack = null;
            if (TextUtils.isEmpty((loginConfigs == null || (newbieBenefits3 = loginConfigs.newbieBenefits) == null) ? null : newbieBenefits3.getImage()) || skyLoginOrRegisterFragment.G) {
                RemoteImageView remoteImageView = skyLoginOrRegisterFragment.l1;
                if (remoteImageView != null) {
                    remoteImageView.setVisibility(8);
                }
            } else {
                RemoteImageView remoteImageView2 = skyLoginOrRegisterFragment.l1;
                if (remoteImageView2 != null) {
                    remoteImageView2.setVisibility(0);
                }
                te.g gVarN = te.g.n();
                a aVar = new a(skyLoginOrRegisterFragment, skyLoginOrRegisterFragment.getContext());
                RequestParams requestParamsP = RequestParams.p();
                String image = (loginConfigs == null || (newbieBenefits2 = loginConfigs.newbieBenefits) == null) ? null : newbieBenefits2.getImage();
                if (image == null) {
                    image = "";
                }
                gVarN.q(aVar, requestParamsP.O0(image).e(true));
                String strJ = ke.i.j(skyLoginOrRegisterFragment, "Login_Register", "newUserBenefits", "");
                HashMap map = new HashMap();
                if (loginConfigs != null && (newbieBenefits = loginConfigs.newbieBenefits) != null) {
                    houyiTrack = newbieBenefits.getHouyiTrack();
                }
                map.put("houyiTrack", houyiTrack != null ? houyiTrack : "");
                com.aliexpress.sky.user.util.c0.g(skyLoginOrRegisterFragment.getPage(), "Event_EmbededCell_Exposure", strJ, map);
            }
            skyLoginOrRegisterFragment.V3();
            skyLoginOrRegisterFragment.H3();
            skyLoginOrRegisterFragment.R3();
            SkyLoginOrRegisterFragment.l3(skyLoginOrRegisterFragment, loginConfigs);
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2038415667")) {
            iSurgeon.surgeon$dispatch("-2038415667", new Object[]{this});
        }
    }
}
