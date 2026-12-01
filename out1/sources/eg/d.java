package eg;

import android.text.TextUtils;
import com.alibaba.aliexpresshd.push.pojo.EdmDialogInfo;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.sky.exception.SkyNeedLoginException;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.base.h;
import com.aliexpress.service.task.task.BusinessResult;
import d61.e;
import eu0.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d extends h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ag.a f13203a;

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-515972005")) {
            iSurgeon.surgeon$dispatch("-515972005", new Object[]{this});
        } else {
            bg.a.d().c(((h) this).taskManager, this);
        }
    }

    public final void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1291993194")) {
            iSurgeon.surgeon$dispatch("-1291993194", new Object[]{this, str});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "414985038")) {
            iSurgeon2.surgeon$dispatch("414985038", new Object[]{this, str});
            return;
        }
        String strN = ib0.a.c().n("accountPopTitle", com.aidc.immortal.a.f6247a.getResources().getString(2131887801));
        String strN2 = ib0.a.c().n("accountPopContent", com.aidc.immortal.a.f6247a.getResources().getString(2131887799));
        String strN3 = ib0.a.c().n("geAccountPopContent", com.aidc.immortal.a.f6247a.getResources().getString(2131887803));
        String strN4 = ib0.a.c().n("accountPopYesBtn", com.aidc.immortal.a.f6247a.getResources().getString(2131887802));
        String strN5 = ib0.a.c().n("accountPopNoBtn", com.aidc.immortal.a.f6247a.getResources().getString(2131887800));
        if (ib0.a.c().a("edm_ge_need_email_confirm", false)) {
            this.f13203a.f(str, 3, strN, strN3, strN4, strN5);
        } else {
            this.f13203a.f(str, 2, strN, strN2, strN4, strN5);
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-812560708")) {
            iSurgeon.surgeon$dispatch("-812560708", new Object[]{this});
            return;
        }
        try {
            bg.a.d().e(((h) this).taskManager, this, String.valueOf(j61.a.b().c().memberSeq));
        } catch (SkyNeedLoginException e10) {
            i.a("EdmPresenter_isNeedShowHomePageEdmDialog", e10);
            e10.printStackTrace();
        }
    }

    public final void onBusinessResultImpl(BusinessResult businessResult) {
        EdmDialogInfo edmDialogInfo;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1955302452")) {
            iSurgeon.surgeon$dispatch("1955302452", new Object[]{this, businessResult});
            return;
        }
        if (businessResult == null) {
            return;
        }
        int i10 = businessResult.id;
        if (i10 != 9005) {
            if (i10 != 9007) {
                return;
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "963728074")) {
                iSurgeon2.surgeon$dispatch("963728074", new Object[]{this, businessResult});
                return;
            }
            if (businessResult.mResultCode == 0) {
                EdmDialogInfo edmDialogInfo2 = (EdmDialogInfo) businessResult.getData();
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "371947191")) {
                    iSurgeon3.surgeon$dispatch("371947191", new Object[]{this, edmDialogInfo2});
                    return;
                }
                if (edmDialogInfo2 == null) {
                    return;
                }
                EdmDialogInfo.CopyWrites copyWrites = edmDialogInfo2.copywrites;
                if (edmDialogInfo2.regEnabled != null) {
                    ib0.a.c().u("regEnabled", edmDialogInfo2.regEnabled.booleanValue());
                } else {
                    ib0.a.c().u("regEnabled", false);
                }
                if (edmDialogInfo2.regCheckedDefault != null) {
                    ib0.a.c().u("regCheckedDefault", edmDialogInfo2.regCheckedDefault.booleanValue());
                } else {
                    ib0.a.c().u("regCheckedDefault", false);
                }
                if (copyWrites == null || copyWrites.regCheckBoxTxt == null) {
                    return;
                }
                ib0.a.c().A("regCheckBoxTxt", copyWrites.regCheckBoxTxt);
                return;
            }
            return;
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-1477915337")) {
            iSurgeon4.surgeon$dispatch("-1477915337", new Object[]{this, businessResult});
            return;
        }
        if (businessResult.mResultCode != 0 || (edmDialogInfo = (EdmDialogInfo) businessResult.getData()) == null) {
            return;
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "-673625810")) {
            iSurgeon5.surgeon$dispatch("-673625810", new Object[]{this, edmDialogInfo});
        } else {
            e.b().a(new b(edmDialogInfo.copywrites, edmDialogInfo), new c(), true);
        }
        String strN = ib0.a.c().n("homePopTitle", com.aidc.immortal.a.f6247a.getResources().getString(2131887814));
        String strN2 = ib0.a.c().n("homePopContent", com.aidc.immortal.a.f6247a.getResources().getString(2131887812));
        String strN3 = ib0.a.c().n("geHomePopContent", com.aidc.immortal.a.f6247a.getResources().getString(2131887805));
        String strN4 = ib0.a.c().n("homePopYesBtn", com.aidc.immortal.a.f6247a.getResources().getString(2131887815));
        String strN5 = ib0.a.c().n("homePopNoBtn", com.aidc.immortal.a.f6247a.getResources().getString(2131887813));
        EdmDialogInfo.CopyWrites copyWrites2 = edmDialogInfo.copywrites;
        Boolean bool = edmDialogInfo.showHomePop;
        if (bool == null || !bool.booleanValue()) {
            return;
        }
        Boolean bool2 = edmDialogInfo.needEmailConfirm;
        if (bool2 == null || !bool2.booleanValue()) {
            if (!TextUtils.isEmpty(copyWrites2.homePopTitle)) {
                strN = copyWrites2.homePopTitle;
            }
            String str = strN;
            if (!TextUtils.isEmpty(copyWrites2.homePopContent)) {
                strN2 = copyWrites2.homePopContent;
            }
            String str2 = strN2;
            if (!TextUtils.isEmpty(copyWrites2.homePopYesBtn)) {
                strN4 = copyWrites2.homePopYesBtn;
            }
            String str3 = strN4;
            if (!TextUtils.isEmpty(copyWrites2.homePopNoBtn)) {
                strN5 = copyWrites2.homePopNoBtn;
            }
            this.f13203a.f(CodeInputView.EMPTY_TEXT, 0, str, str2, str3, strN5);
            return;
        }
        if (!TextUtils.isEmpty(copyWrites2.geHomePopTitle)) {
            strN = copyWrites2.geHomePopTitle;
        }
        String str4 = strN;
        if (!TextUtils.isEmpty(copyWrites2.geHomePopContent)) {
            strN3 = copyWrites2.geHomePopContent;
        }
        String str5 = strN3;
        if (!TextUtils.isEmpty(copyWrites2.geHomePopYesBtn)) {
            strN4 = copyWrites2.geHomePopYesBtn;
        }
        String str6 = strN4;
        if (!TextUtils.isEmpty(copyWrites2.geHomePopNoBtn)) {
            strN5 = copyWrites2.geHomePopNoBtn;
        }
        this.f13203a.f(CodeInputView.EMPTY_TEXT, 1, str4, str5, str6, strN5);
    }
}
