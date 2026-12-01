package com.aliexpress.module.dispute.api.pojo;

import android.taobao.windvane.extra.uc.v;
import com.aliexpress.common.apibase.util.CountryUtil;
import com.aliexpress.service.utils.x;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import m0.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class Address {
    public String address;
    public String city;
    public String contactPerson;
    public String country;
    public String fax;
    public String mobile;
    public String phone;
    public String province;
    public String zip;

    public String getCountryFullName() {
        if (!x.f(this.country)) {
            return "";
        }
        String countryName = CountryUtil.getCountryName(this.country);
        return x.f(countryName) ? countryName : this.country;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (x.f(this.contactPerson)) {
            sb2.append(this.contactPerson);
        }
        if (x.f(this.address)) {
            sb2.append('\n');
            sb2.append(this.address);
        }
        String string = "";
        if (x.f(this.city)) {
            string = "" + this.city;
        }
        if (x.f(this.province)) {
            if (x.f(string)) {
                StringBuilder sbB = v.b(string, AVFSCacheConstants.COMMA_SEP);
                sbB.append(this.province);
                string = sbB.toString();
            } else {
                StringBuilder sbA = b.a(string);
                sbA.append(this.province);
                string = sbA.toString();
            }
        }
        if (x.f(this.zip)) {
            if (x.f(string)) {
                StringBuilder sbB2 = v.b(string, AVFSCacheConstants.COMMA_SEP);
                sbB2.append(this.zip);
                string = sbB2.toString();
            } else {
                StringBuilder sbA2 = b.a(string);
                sbA2.append(this.zip);
                string = sbA2.toString();
            }
        }
        if (x.f(string)) {
            sb2.append('\n');
            sb2.append(string);
        }
        if (x.f(this.country)) {
            String countryName = CountryUtil.getCountryName(this.country);
            if (x.f(countryName)) {
                sb2.append('\n');
                sb2.append(countryName);
            } else {
                sb2.append('\n');
                sb2.append(this.country);
            }
        }
        if (x.f(this.phone)) {
            sb2.append('\n');
            sb2.append(this.phone);
        }
        if (x.f(this.fax)) {
            sb2.append('\n');
            sb2.append(this.fax);
        }
        return sb2.toString();
    }

    public String toStringForPrint() {
        StringBuilder sb2 = new StringBuilder();
        if (x.f(this.contactPerson)) {
            sb2.append(this.contactPerson);
            sb2.append('\n');
        }
        if (x.f(this.address)) {
            sb2.append('\n');
            sb2.append(this.address);
        }
        String string = "";
        if (x.f(this.city)) {
            string = "" + this.city;
        }
        if (x.f(this.province)) {
            if (x.f(string)) {
                StringBuilder sbB = v.b(string, AVFSCacheConstants.COMMA_SEP);
                sbB.append(this.province);
                string = sbB.toString();
            } else {
                StringBuilder sbA = b.a(string);
                sbA.append(this.province);
                string = sbA.toString();
            }
        }
        if (x.f(this.zip)) {
            if (x.f(string)) {
                StringBuilder sbB2 = v.b(string, AVFSCacheConstants.COMMA_SEP);
                sbB2.append(this.zip);
                string = sbB2.toString();
            } else {
                StringBuilder sbA2 = b.a(string);
                sbA2.append(this.zip);
                string = sbA2.toString();
            }
        }
        if (x.f(string)) {
            sb2.append('\n');
            sb2.append(string);
        }
        if (x.f(this.country)) {
            String countryName = CountryUtil.getCountryName(this.country);
            if (x.f(countryName)) {
                sb2.append('\n');
                sb2.append(countryName);
            } else {
                sb2.append('\n');
                sb2.append(this.country);
            }
        }
        sb2.append('\n');
        if (x.f(this.phone)) {
            sb2.append('\n');
            sb2.append(this.phone);
        }
        if (x.f(this.fax)) {
            sb2.append('\n');
            sb2.append(this.fax);
        }
        return sb2.toString();
    }
}
