package eg;

import com.alibaba.aliexpresshd.push.pojo.EdmDialogInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import d61.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements f.a<Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EdmDialogInfo.CopyWrites f52182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ EdmDialogInfo f52183b;

    public b(EdmDialogInfo.CopyWrites copyWrites, EdmDialogInfo edmDialogInfo) {
        this.f52182a = copyWrites;
        this.f52183b = edmDialogInfo;
    }

    @Override // d61.f.a
    public final Object run(f.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-495041306")) {
            return iSurgeon.surgeon$dispatch("-495041306", new Object[]{this, bVar});
        }
        EdmDialogInfo.CopyWrites copyWrites = this.f52182a;
        if (copyWrites != null) {
            if (copyWrites.homePopTitle != null) {
                ib0.a.c().A("homePopTitle", copyWrites.homePopTitle);
            }
            if (copyWrites.homePopContent != null) {
                ib0.a.c().A("homePopContent", copyWrites.homePopContent);
            }
            if (copyWrites.homePopYesBtn != null) {
                ib0.a.c().A("homePopYesBtn", copyWrites.homePopYesBtn);
            }
            if (copyWrites.homePopNoBtn != null) {
                ib0.a.c().A("homePopNoBtn", copyWrites.homePopNoBtn);
            }
            if (copyWrites.geHomePopTitle != null) {
                ib0.a.c().A("geHomePopTitle", copyWrites.geHomePopTitle);
            }
            if (copyWrites.geHomePopContent != null) {
                ib0.a.c().A("geHomePopContent", copyWrites.geHomePopContent);
            }
            if (copyWrites.geHomePopYesBtn != null) {
                ib0.a.c().A("geHomePopYesBtn", copyWrites.geHomePopYesBtn);
            }
            if (copyWrites.geHomePopNoBtn != null) {
                ib0.a.c().A("geHomePopNoBtn", copyWrites.geHomePopNoBtn);
            }
            if (copyWrites.accountPopTitle != null) {
                ib0.a.c().A("accountPopTitle", copyWrites.accountPopTitle);
            }
            if (copyWrites.accountPopContent != null) {
                ib0.a.c().A("accountPopContent", copyWrites.accountPopContent);
            }
            if (copyWrites.accountPopYesBtn != null) {
                ib0.a.c().A("accountPopYesBtn", copyWrites.accountPopYesBtn);
            }
            if (copyWrites.accountPopNoBtn != null) {
                ib0.a.c().A("accountPopNoBtn", copyWrites.accountPopNoBtn);
            }
            if (copyWrites.geAccountPopContent != null) {
                ib0.a.c().A("geAccountPopContent", copyWrites.geAccountPopContent);
            }
            if (copyWrites.regCheckBoxTxt != null) {
                ib0.a.c().A("regCheckBoxTxt", copyWrites.regCheckBoxTxt);
            }
            if (copyWrites.switchTxt != null) {
                ib0.a.c().A("switchTxt", copyWrites.switchTxt);
            }
            if (copyWrites.closeTips != null) {
                ib0.a.c().A("closeTips", copyWrites.closeTips);
            }
            if (copyWrites.geCloseTips != null) {
                ib0.a.c().A("geCloseTips", copyWrites.geCloseTips);
            }
            if (copyWrites.geOpenPopTitle != null) {
                ib0.a.c().A("geOpenPopTitle", copyWrites.geOpenPopTitle);
            }
            if (copyWrites.geOpenPopContent != null) {
                ib0.a.c().A("geOpenPopContent", copyWrites.geOpenPopContent);
            }
            if (copyWrites.geOpenPopBtn != null) {
                ib0.a.c().A("geOpenPopBtn", copyWrites.geOpenPopBtn);
            }
            if (copyWrites.geOpenPopTitleNoEmail != null) {
                ib0.a.c().A("geOpenPopTitleNoEmail", copyWrites.geOpenPopTitleNoEmail);
            }
            if (copyWrites.geOpenPopContentNoEmail != null) {
                ib0.a.c().A("geOpenPopContentNoEmail", copyWrites.geOpenPopContentNoEmail);
            }
            if (copyWrites.geOpenPopBtnNoEmail != null) {
                ib0.a.c().A("geOpenPopBtnNoEmail", copyWrites.geOpenPopBtnNoEmail);
            }
        }
        EdmDialogInfo edmDialogInfo = this.f52183b;
        if (edmDialogInfo.regEnabled != null) {
            ib0.a.c().u("regEnabled", edmDialogInfo.regEnabled.booleanValue());
        } else {
            ib0.a.c().u("regEnabled", false);
        }
        if (edmDialogInfo.regCheckedDefault != null) {
            ib0.a.c().u("regCheckedDefault", edmDialogInfo.regCheckedDefault.booleanValue());
        } else {
            ib0.a.c().u("regCheckedDefault", false);
        }
        if (edmDialogInfo.needAddEmail != null) {
            ib0.a.c().u("edm_ge_need_add_email", edmDialogInfo.needAddEmail.booleanValue());
        } else {
            ib0.a.c().u("edm_ge_need_add_email", false);
        }
        if (edmDialogInfo.needEmailConfirm != null) {
            ib0.a.c().u("edm_ge_need_email_confirm", edmDialogInfo.needEmailConfirm.booleanValue());
        } else {
            ib0.a.c().u("edm_ge_need_email_confirm", false);
        }
        if (edmDialogInfo.status == null) {
            return null;
        }
        ib0.a.c().A("edm_email_status", edmDialogInfo.status);
        return null;
    }
}
