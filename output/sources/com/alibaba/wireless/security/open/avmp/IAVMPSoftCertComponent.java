package com.alibaba.wireless.security.open.avmp;

import com.alibaba.wireless.security.framework.InterfacePluginInfo;
import com.alibaba.wireless.security.open.IComponent;
import com.alibaba.wireless.security.open.SecException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@InterfacePluginInfo(pluginName = "middletier")
@Deprecated
public interface IAVMPSoftCertComponent extends IComponent {
    byte[] generateCSR(String str, String str2, int i12) throws SecException;

    String getCert(String str) throws SecException;

    boolean initAVMPSoftCert(String str) throws SecException;

    boolean installCert(String str, String str2) throws SecException;

    byte[] signWithCert(String str, byte[] bArr, int i12) throws SecException;

    boolean verifyWithCert(String str, byte[] bArr, byte[] bArr2, int i12) throws SecException;
}
