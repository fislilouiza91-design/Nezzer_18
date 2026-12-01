package su1;

import android.content.Context;
import android.text.TextUtils;
import com.alibaba.wireless.security.open.SecurityGuardManager;
import com.alibaba.wireless.security.open.SecurityGuardParamContext;
import com.alibaba.wireless.security.open.securesignature.ISecureSignatureComponent;
import com.alibaba.wireless.security.open.staticdataencrypt.IStaticDataEncryptComponent;
import com.ta.utdid2.device.UTDevice;
import com.uploader.export.UploaderGlobal;
import hu1.j;
import java.util.HashMap;
import org.android.spdy.SpdyProtocol;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b extends j {
    public final Context a;
    public volatile String b;
    public volatile int c = 0;

    public b(Context context) {
        if (context == null) {
            this.a = UploaderGlobal.d();
        } else {
            this.a = context;
        }
    }

    @Override // com.uploader.export.IUploaderEnvironment
    public final byte[] decrypt(Context context, String str, byte[] bArr) {
        try {
            IStaticDataEncryptComponent staticDataEncryptComp = SecurityGuardManager.getInstance(context).getStaticDataEncryptComp();
            a().getClass();
            return staticDataEncryptComp.staticBinarySafeDecryptNoB64(16, SpdyProtocol.TNET_PUBKEY_SG_KEY, bArr, "");
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // com.uploader.export.IUploaderEnvironment
    public final boolean enableFlowControl() {
        return false;
    }

    @Override // com.uploader.export.IUploaderEnvironment
    public final String getAppVersion() {
        Context context = this.a;
        try {
            String str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            return TextUtils.isEmpty(str) ? "0" : str;
        } catch (Throwable unused) {
            return "0";
        }
    }

    @Override // com.uploader.export.IUploaderEnvironment
    public final int getEnvironment() {
        return this.c;
    }

    @Override // com.uploader.export.IUploaderEnvironment
    public final byte[] getSslTicket(Context context, String str) {
        try {
            return SecurityGuardManager.getInstance(context).getDynamicDataStoreComp().getByteArray("ARUP_SSL_TICKET_KEY");
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // com.uploader.export.IUploaderEnvironment
    public final String getUserId() {
        return null;
    }

    @Override // com.uploader.export.IUploaderEnvironment
    public final String getUtdid() {
        if (this.b != null) {
            return this.b;
        }
        try {
            this.b = UTDevice.getUtdid(this.a);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return this.b;
    }

    @Override // com.uploader.export.IUploaderEnvironment
    public final int putSslTicket(Context context, String str, byte[] bArr) {
        try {
            return SecurityGuardManager.getInstance(context).getDynamicDataStoreComp().putByteArray("ARUP_SSL_TICKET_KEY", bArr);
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    @Override // com.uploader.export.IUploaderEnvironment
    public final String signature(String str) {
        HashMap map = new HashMap(1);
        map.put("INPUT", str);
        SecurityGuardParamContext securityGuardParamContext = new SecurityGuardParamContext();
        securityGuardParamContext.appKey = a().b;
        securityGuardParamContext.paramMap = map;
        securityGuardParamContext.requestType = 3;
        try {
            ISecureSignatureComponent secureSignatureComp = SecurityGuardManager.getInstance(this.a).getSecureSignatureComp();
            a().getClass();
            return secureSignatureComp.signRequest(securityGuardParamContext, "");
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
