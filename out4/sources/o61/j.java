package o61;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.google.android.gms.auth.GooglePlayServicesAvailabilityException;
import com.google.android.gms.auth.UserRecoverableAuthException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ UserRecoverableAuthException a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ i c;

    public class a implements DialogInterface.OnDismissListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-816852327")) {
                iSurgeon.surgeon$dispatch("-816852327", new Object[]{this, dialogInterface});
                return;
            }
            SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
            snsAuthErrorInfo.err_code = 10006;
            snsAuthErrorInfo.err_msg = "handleGetTokenException The Google Play services APK is old disabled or not present";
            i iVar = j.this.c;
            androidx.credentials.l lVar = i.m;
            iVar.x(snsAuthErrorInfo);
        }
    }

    public j(i iVar, UserRecoverableAuthException userRecoverableAuthException, Activity activity) {
        this.c = iVar;
        this.a = userRecoverableAuthException;
        this.b = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1791702656")) {
            iSurgeon.surgeon$dispatch("1791702656", new Object[]{this});
            return;
        }
        UserRecoverableAuthException userRecoverableAuthException = this.a;
        boolean z = userRecoverableAuthException instanceof GooglePlayServicesAvailabilityException;
        Activity activity = this.b;
        com.aliexpress.sky.user.util.c cVar = com.aliexpress.sky.user.util.c.a;
        if (!z) {
            cVar.k("UserRecoverableAuth");
            tm.a.b("GoogleCredentialManager", "handleGetTokenException Unable to authenticate, such as when the user has not yet granted the app access to the account, but the user can fix this.");
            activity.startActivityForResult(userRecoverableAuthException.getIntent(), 1002);
        } else {
            cVar.k("GooglePlayServicesAvailability");
            tm.a.b("GoogleCredentialManager", "handleGetTokenException The Google Play services APK is old, disabled, or not present");
            AlertDialog alertDialogE = com.google.android.gms.common.j.e(((GooglePlayServicesAvailabilityException) userRecoverableAuthException).getConnectionStatusCode(), 1002, activity);
            alertDialogE.setOnDismissListener(new a());
            alertDialogE.show();
        }
    }
}
